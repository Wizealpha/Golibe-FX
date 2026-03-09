package dev.golibe_fx.user_profile_microservice.domain.entity;

                        import dev.golibe_fx.user_profile_microservice.domain.event.*;
                        import dev.golibe_fx.user_profile_microservice.domain.specification.EmailFormatSpecification;
                        import dev.golibe_fx.user_profile_microservice.domain.specification.PhoneNumberSpecification;
                        import dev.golibe_fx.user_profile_microservice.domain.vo.*;

                        import java.time.Instant;
                        import java.util.ArrayList;
                        import java.util.List;
                        import java.util.Objects;

public final class UserProfile {

                            public enum Status { ACTIVE, LOCKED, SUSPENDED, DEACTIVATED, DELETED }

                            private final UserId userId;
                            private Username username;
                            private EmailAddress email;
                            private PhoneNumber phoneNumber;
                            private Address address;
                            private DateOfBirth dateOfBirth;
                            //private boolean kycVerified;
                            private Status status;
                            private int failedLoginAttempts;
                            private final List<DomainEvent> uncommittedEvents = new ArrayList<>();
                            private Instant createdAt;
                            private Instant updatedAt;

                            // Constructor for new profile
                            private UserProfile(UserId userId,
                                                Username username,
                                                EmailAddress email,
                                                PhoneNumber phoneNumber,
                                                Address address,
                                                DateOfBirth dateOfBirth) {
                                this.userId = Objects.requireNonNull(userId, "userId");
                                this.username = Objects.requireNonNull(username, "username");
                                this.email = Objects.requireNonNull(email, "email");
                                this.phoneNumber = Objects.requireNonNull(phoneNumber, "phoneNumber");
                                this.address = Objects.requireNonNull(address, "address");
                                this.dateOfBirth = Objects.requireNonNull(dateOfBirth, "dateOfBirth");
                                //this.kycVerified = false;
                                this.status = Status.ACTIVE;
                                this.failedLoginAttempts = 0;
                                this.createdAt = Instant.now();
                                this.updatedAt = createdAt;
                            }

                            // Factory
                            public static UserProfile create(UserId id,
                                                             Username username,
                                                             EmailAddress email,
                                                             PhoneNumber phoneNumber,
                                                             Address address,
                                                             DateOfBirth dob) {
                                UserProfile p = new UserProfile(id, username, email, phoneNumber, address, dob);
                                p.recordEvent(new UserProfileCreatedEvent(p.userId));
                                return p;
                            }

                            // Rehydrate (from repository)
                            public static UserProfile rehydrate(UserId id,
                                                                Username username,
                                                                EmailAddress email,
                                                                PhoneNumber phoneNumber,
                                                                Address address,
                                                                DateOfBirth dob,
                                                                //boolean kycVerified,
                                                                Status status,
                                                                int failedLoginAttempts,
                                                                Instant createdAt,
                                                                Instant updatedAt) {
                                UserProfile p = new UserProfile(id, username, email, phoneNumber, address, dob);
                                //p.kycVerified = kycVerified;
                                p.status = status;
                                p.failedLoginAttempts = failedLoginAttempts;
                                p.createdAt = createdAt;
                                p.updatedAt = updatedAt;
                                p.clearUncommittedEvents();
                                return p;
                            }

                            // --- Domain behaviors ---

                            public void updateContactDetails(EmailAddress newEmail, PhoneNumber newPhone) {
                                if (!this.email.equals(newEmail) || !this.phoneNumber.equals(newPhone)) {
                                    this.email = newEmail;
                                    this.phoneNumber = newPhone;
                                    touch();
                                    recordEvent(new UserContactUpdatedEvent(userId));
                                }
                            }

                            public void updateAddress(Address newAddress) {
                                if (!this.address.equals(newAddress)) {
                                    this.address = newAddress;
                                    touch();
                                    recordEvent(new UserAddressUpdatedEvent(userId));
                                }
                            }

                            public void updateUsername(Username newUsername) {
                                if (!this.username.equals(newUsername)) {
                                    this.username = newUsername;
                                    touch();
                                    recordEvent(new UserNameUpdatedEvent(userId));
                                }
                            }

                            public void updateDateOfBirth(DateOfBirth newDob) {
                                if (!this.dateOfBirth.equals(newDob)) {
                                    this.dateOfBirth = newDob;
                                    touch();
                                    recordEvent(new UserDobUpdatedEvent(userId));
                                }
                            }
                        public void updateEmailAddress(EmailAddress newEmail, EmailFormatSpecification emailSpec) {
                            if (!emailSpec.isSatisfiedBy(newEmail.getEmail())) {
                                throw new IllegalArgumentException("Email address does not meet specification");
                            }
                            if (!this.email.equals(newEmail)) {
                                this.email = newEmail;
                                touch();
                                recordEvent(new UserEmailUpdatedEvent(userId, newEmail));
                            }
                        }

                    public void updatePhoneNumber(PhoneNumber newPhone, PhoneNumberSpecification phoneSpec) {
                        if (!phoneSpec.isSatisfiedBy(newPhone.getValue())) {
                            throw new IllegalArgumentException("Phone number does not meet specification");
                        }
                        if (!this.phoneNumber.equals(newPhone)) {
                            this.phoneNumber = newPhone;
                            touch();
                            recordEvent(new UserPhoneUpdatedEvent(userId, newPhone));
                        }
                    }


                            public void lock(String reason) {
                                if (this.status != Status.LOCKED) {
                                    this.status = Status.LOCKED;
                                    touch();
                                    recordEvent(new UserLockedEvent(userId, reason));
                                }
                            }

                            public void unlock() {
                                if (this.status == Status.LOCKED) {
                                    this.status = Status.ACTIVE;
                                    this.failedLoginAttempts = 0;
                                    touch();
                                    recordEvent(new UserUnlockedEvent(userId));
                                }
                            }

                            public void suspend(String reason) {
                                if (this.status != Status.SUSPENDED) {
                                    this.status = Status.SUSPENDED;
                                    touch();
                                    recordEvent(new UserSuspendedEvent(userId, reason));
                                }
                            }

                            public void reactivate() {
                                if (this.status == Status.DEACTIVATED || this.status == Status.SUSPENDED) {
                                    this.status = Status.ACTIVE;
                                    touch();
                                    recordEvent(new UserReactivatedEvent(userId));
                                }
                            }

                            public void deactivate(String reason) {
                                if (this.status != Status.DEACTIVATED) {
                                    this.status = Status.DEACTIVATED;
                                    touch();
                                    recordEvent(new UserDeactivatedEvent(userId, reason));
                                }
                            }

                            public void softDelete(String reason) {
                                if (this.status != Status.DELETED) {
                                    this.status = Status.DELETED;
                                    touch();
                                    recordEvent(new UserDeletedEvent(userId, reason));
                                }
                            }

                            public void restoreFromDelete() {
                                if (this.status == Status.DELETED) {
                                    this.status = Status.ACTIVE;
                                    touch();
                                    recordEvent(new UserRestoredEvent(userId));
                                }
                            }

                            public void incrementFailedLoginAttempts(int limitToLock) {
                                this.failedLoginAttempts++;
                                touch();
                                recordEvent(new UserFailedLoginAttemptEvent(userId, failedLoginAttempts));
                                if (this.failedLoginAttempts >= limitToLock) {
                                    lock("Too many failed login attempts");
                                }
                            }

                            public void resetFailedLoginAttempts() {
                                if (this.failedLoginAttempts != 0) {
                                    this.failedLoginAttempts = 0;
                                    touch();
                                    recordEvent(new UserFailedLoginAttemptsResetEvent(userId));
                                }
                            }

                            public void  mergeFrom(UserProfile other) {
                                if (other == null || !this.userId.equals(other.userId)) {
                                    throw new IllegalArgumentException("Cannot merge from unrelated profile");
                                }
                                if (!this.address.equals(other.address)) {
                                    this.address = other.address;
                                    recordEvent(new UserAddressUpdatedEvent(userId));
                                }
                                touch();
                            }

                            private void touch() {
                                this.updatedAt = Instant.now();
                            }

                            private void recordEvent(DomainEvent e) {
                                this.uncommittedEvents.add(e);
                            }

                            public List<DomainEvent> pullUncommittedEvents() {
                                List<DomainEvent> copy = new ArrayList<>(this.uncommittedEvents);
                                clearUncommittedEvents();
                                return copy;
                            }

                            private void clearUncommittedEvents() {
                                this.uncommittedEvents.clear();
                            }

                            public UserId getUserId() { return userId; }
                            public Username getUsername() { return username; }
                            public EmailAddress getEmail() { return email; }
                            public PhoneNumber getPhoneNumber() { return phoneNumber; }
                            public Address getAddress() { return address; }
                            public DateOfBirth getDateOfBirth() { return dateOfBirth; }
                            //public boolean isKycVerified() { return kycVerified; }
                            public Status getStatus() { return status; }
                            public int getFailedLoginAttempts() { return failedLoginAttempts; }
                            public Instant getCreatedAt() { return createdAt; }
                            public Instant getUpdatedAt() { return updatedAt; }
                        }