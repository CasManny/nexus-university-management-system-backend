package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.request.CreateFacultyRequest;
import com.nums.nexusums.faculty.dto.request.EditFacultyRequest;
import com.nums.nexusums.faculty.dto.response.FacultyDTOResponse;
import com.nums.nexusums.faculty.mapper.FacultyMapper;
import com.nums.nexusums.faculty.model.Faculty;
import com.nums.nexusums.faculty.repository.FacultyRepository;
import com.nums.nexusums.faculty.service.FacultyService;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.repository.LecturerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FacultyServiceImpl implements FacultyService {
    private final FacultyRepository facultyRepository;
    private final LecturerRepository lecturerRepository;
    private final FacultyMapper facultyMapper;

    @Override
    public ApiResponse<FacultyDTOResponse> addFaculty(CreateFacultyRequest request) {
        boolean nameAlreadyExist = facultyRepository.existsByNameIgnoreCase(request.name());
        if(nameAlreadyExist) {
            throw new ResourceAlreadyExistsException("Faculty Name already exist");
        }

        Faculty newFaculty = facultyMapper.toEntity(request);
        Faculty savedFaculty = facultyRepository.save(newFaculty);
        FacultyDTOResponse response = facultyMapper.toResponseDTO(savedFaculty);
        return ApiResponse.of(response, "New Faculty created");
    }

    @Override
    @Transactional
    public ApiResponse<FacultyDTOResponse> editFacultyDetails(UUID facultyId, EditFacultyRequest request) {
        Faculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty Not found"));

        if(request.name() != null) {
            faculty.setName(request.name());
        }

        if(request.deanId() != null) {
            Lecturer lecturer = lecturerRepository.findById(request.deanId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lecturer not found"));
            faculty.setDean(lecturer);
        }

        FacultyDTOResponse response = facultyMapper.toResponseDTO(faculty);
        return ApiResponse.of(response, "Faculty details updated");
    }

    @Override
    public void deleteFaculty(UUID facultyId) {
        facultyRepository.deleteById(facultyId);
    }
}
