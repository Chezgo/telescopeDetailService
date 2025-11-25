package com.example.telescopeDetailService.controller;

import com.example.telescopeDetailService.dto.CreateTelescopeDetailRequest;
import com.example.telescopeDetailService.dto.TelescopeDetailUpdateRequest;
import com.example.telescopeDetailService.repository.TelescopeDetail;
import com.example.telescopeDetailService.service.TelescopeDetailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(path = "api/Detail")
public class TelescopeDetailController {

    private final TelescopeDetailService telescopeDetailService;

    public TelescopeDetailController(TelescopeDetailService telescopeDetailService) {
        this.telescopeDetailService = telescopeDetailService;
    }

    @GetMapping
        public List<TelescopeDetail> findAllTelescopeDetail(){
        return telescopeDetailService.findAllTelescopeDetail();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TelescopeDetail> getTelescopeDetailById(@PathVariable Long id) {
        TelescopeDetail detail = telescopeDetailService.getTelescopeDetailById(id);
        return ResponseEntity.ok(detail);
    }

    @PostMapping
    public TelescopeDetail createTelescopeDetail(@Valid @RequestBody CreateTelescopeDetailRequest request) {
        return telescopeDetailService.createTelescopeDetail(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTelescopeDetail(@PathVariable Long id) {
        telescopeDetailService.deleteTelescopeDetail(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TelescopeDetail> updateTelescopeDetail(
            @PathVariable Long id,
            @Valid @RequestBody TelescopeDetailUpdateRequest request) {
        TelescopeDetail updated = telescopeDetailService.updateTelescopeDetail(id, request);
        return ResponseEntity.ok(updated);
    }

}
