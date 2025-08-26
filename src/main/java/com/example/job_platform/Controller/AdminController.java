
package com.example.job_platform.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.job_platform.DTO.AdminDTO;
import com.example.job_platform.DTO.SystemStatusDTO;
import com.example.job_platform.DTO.UserStatusUpdateDTO;
import com.example.job_platform.Enum.Role;
import com.example.job_platform.Service.AdminService;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // ✅ Get all users
    @GetMapping("/users")
    public ResponseEntity<List<AdminDTO>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    // ✅ Get users by role
    @GetMapping("/users/role")
    public ResponseEntity<List<AdminDTO>> getUsersByRole(@RequestParam("role") Role role) {
        return ResponseEntity.ok(adminService.getUserByRole(role));
    }

    // ✅ Update user status
    @PutMapping("/users/status")s
    public ResponseEntity<AdminDTO> updateUserStatus(@RequestBody UserStatusUpdateDTO dto) {
        return ResponseEntity.ok(adminService.updateUserStatus(dto));
    }

    // ✅ Get system status
    @GetMapping("/status")
    public ResponseEntity<SystemStatusDTO> getSystemStatus() {
        return ResponseEntity.ok(adminService.getSystemStatus());
    }
}
