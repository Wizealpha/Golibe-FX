package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.input.rest.mappers;



import dev.golibe_fx.user_profile_microservice.domain.vo.DateOfBirth;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface DateOfBirthMapper {

    @Named("stringToDateOfBirth")
    default DateOfBirth toDateOfBirth(String dob) {
        return dob != null ? new DateOfBirth(LocalDate.parse(dob)) : null;
    }

    @Named("dateOfBirthToString")
    default String fromDateOfBirth(DateOfBirth dob) {
        return dob != null ? dob.value().toString() : null;
    }
}

