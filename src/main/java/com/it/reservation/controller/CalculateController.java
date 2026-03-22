package com.it.reservation.controller;

import org.springframework.web.bind.annotation.RestController;

import com.it.reservation.common.AbstractCommon;
import com.it.reservation.dto.request.ReservationReqDTO;
import com.it.reservation.dto.request.StudentReqDTO;
import com.it.reservation.dto.response.StudentResDTO;
import com.it.reservation.entities.StudentEntities;
import com.it.reservation.payload.ApiResponse;
import com.it.reservation.payload.CustomerUserAttr;
import com.it.reservation.service.CalculateService;
import com.it.reservation.util.AppConstants;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.websocket.server.PathParam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping(value = AppConstants.PROJECT_VERSION + "/calculate")
public class CalculateController extends AbstractCommon{
    
    @Autowired
    private CalculateService calculateService;

    @GetMapping("/sum")
    public int sum(@RequestParam int value1, @RequestParam int value2) {
        return calculateService.sum(value1, value2);
    }

    @GetMapping("/getAllStudents")
    public List<StudentEntities> getAllStudents() {
        return calculateService.getAllStudents();
    }
    
    @GetMapping("/getById")
    public StudentResDTO getById(@RequestParam Long id) {
        return calculateService.getById(id);
    }

    @GetMapping("/searchByFirstName")
    public List<StudentResDTO> searchByFirstName(@RequestParam String firstName) {
        return calculateService.searchByFirstName(firstName);
    }

    @PostMapping("/saveStudent")
    public ResponseEntity<ApiResponse> saveStudent(@RequestBody StudentReqDTO studentReq) throws Exception {
        ApiResponse response;

        try {
            response = getOkResponseData(calculateService.saveStudent(studentReq));
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deleteById/{id}")
    public void deleteById(@PathVariable Long id) throws Exception {

       calculateService.deleteById(id);
    }

    @PutMapping(value = ("/update/{id}"))
    public ResponseEntity<ApiResponse> update(HttpServletRequest request, @RequestBody StudentReqDTO req, @PathVariable Long id) throws Exception {

        ApiResponse response;

        try {
            response = getOkResponseData(calculateService.updateStudent(req, id));
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return ResponseEntity.ok(response);
    }
    
    
}
