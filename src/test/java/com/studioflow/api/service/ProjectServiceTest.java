package com.studioflow.api.service;

import com.studioflow.api.dto.ProjectRequestDTO;
import com.studioflow.api.entity.ProjectStatus;
import com.studioflow.api.entity.ProjectType;
import com.studioflow.api.exception.InvalidProjectDataException;
import com.studioflow.api.mapper.ProjectMapper;
import com.studioflow.api.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjectServiceTest {
 private final ProjectService service=new ProjectService(mock(ProjectRepository.class),mock(ClientService.class),new ProjectMapper());
 @Test void rejectsNegativeBudget(){var request=request(new BigDecimal("-0.01"),LocalDate.parse("2026-01-01"),LocalDate.parse("2026-02-01"));assertThrows(InvalidProjectDataException.class,()->service.validate(request));}
 @Test void rejectsExpectedEndBeforeStart(){var request=request(BigDecimal.ZERO,LocalDate.parse("2026-02-01"),LocalDate.parse("2026-01-01"));assertThrows(InvalidProjectDataException.class,()->service.validate(request));}
 @Test void acceptsZeroBudgetAndValidDateRange(){assertDoesNotThrow(()->service.validate(request(BigDecimal.ZERO,LocalDate.parse("2026-01-01"),LocalDate.parse("2026-02-01"))));}
 private ProjectRequestDTO request(BigDecimal budget,LocalDate start,LocalDate end){return new ProjectRequestDTO("Project",null,1L,ProjectType.OFFICE,ProjectStatus.PLANNING,budget,start,end);}
}
