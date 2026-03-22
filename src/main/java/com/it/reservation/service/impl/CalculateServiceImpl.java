package com.it.reservation.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.it.reservation.dto.request.StudentReqDTO;
import com.it.reservation.dto.response.StudentResDTO;
import com.it.reservation.entities.ReservationEntities;
import com.it.reservation.entities.StudentEntities;
import com.it.reservation.repository.StudentRepository;
import com.it.reservation.service.CalculateService;

@Service
public class CalculateServiceImpl implements CalculateService{

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public int sum(int value1, int value2) {
        int result = value1 + value2;
        return result;
    }

    @Override
    public List<StudentEntities> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public StudentResDTO getById(Long id) {
        // data in db
        Optional<StudentEntities> result = studentRepository.findById(id);

        StudentResDTO studentResDTO = new StudentResDTO();

        if (result.isPresent()) {
            // logic
            // studentResDTO ส่วนของ response
            //result.get().getAge() มันที่มาจาก db
            studentResDTO.setId(result.get().getId());
            studentResDTO.setAge(result.get().getAge());
            studentResDTO.setFirstName(result.get().getFirstName());
            studentResDTO.setLastName(result.get().getLastName());
            studentResDTO.setFullName(result.get().getFirstName() + " " + result.get().getLastName());
        }
        return studentResDTO;
    }

    @Override
    public List<StudentResDTO> searchByFirstName(String firstName) {
        // data in db
        List<StudentEntities> studentEntitiesList = studentRepository.searchByFirstName(firstName);

        List<StudentResDTO> studentResDTOList = new ArrayList<>();

        if (CollectionUtils.isNotEmpty(studentEntitiesList)) {
            // logic
            // studentResDTO ส่วนของ response
            //result.get().getAge() มันที่มาจาก db
            for (StudentEntities studentEntities : studentEntitiesList) {
                StudentResDTO studentResDTO = new StudentResDTO();
                studentResDTO.setId(studentEntities.getId());
                studentResDTO.setAge(studentEntities.getAge());
                studentResDTO.setFirstName(studentEntities.getFirstName());
                studentResDTO.setLastName(studentEntities.getLastName());
                studentResDTO.setFullName(studentEntities.getFirstName() + " " + studentEntities.getLastName());
                studentResDTOList.add(studentResDTO);
            }
        }
        return studentResDTOList;
    }

    @Override
    public Integer saveStudent(StudentReqDTO studentReq) {
        int resultId = 0;

        if(null != studentReq){
            StudentEntities entity = new StudentEntities();
            entity.setFirstName(studentReq.getFirstName());
            entity.setLastName(studentReq.getLastName());
            entity.setAge(studentReq.getAge());
            entity = studentRepository.save(entity);
            resultId= entity.getId().intValue();
        }
        return resultId;
    }

    @Override
    public void deleteById(Long id) throws Exception {
        studentRepository.deleteById(id);
    }

    @Override
    public Integer updateStudent(StudentReqDTO studentReq, Long id) throws Exception {
        Integer resp = null;
		
		if(null != id) {
			Optional<StudentEntities> studentOpt = studentRepository.findById(id);
			
			if(studentOpt.isPresent()) {
				StudentEntities studentEntities = studentOpt.get();
				studentEntities.setFirstName(studentReq.getFirstName());
				studentEntities.setLastName(studentReq.getLastName());
				studentEntities.setAge(studentReq.getAge());
				studentEntities = studentRepository.saveAndFlush(studentEntities);
				resp = studentEntities.getId().intValue();
			}
		}
		
		return resp;
    }
    
}
