package com.it.reservation.service;

import java.util.List;

import com.it.reservation.dto.request.StudentReqDTO;
import com.it.reservation.dto.response.StudentResDTO;
import com.it.reservation.entities.StudentEntities;

public interface CalculateService {
    public int sum(int value1, int value2);

    public List<StudentEntities> getAllStudents();

    public StudentResDTO getById(Long id);

    public List<StudentResDTO> searchByFirstName(String firstName);

    public Integer saveStudent(StudentReqDTO studentReq);

    public void deleteById(Long id) throws Exception;

    public Integer updateStudent(StudentReqDTO studentReq, Long id) throws Exception;
}
