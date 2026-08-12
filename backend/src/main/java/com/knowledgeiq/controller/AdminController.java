package com.knowledgeiq.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('SYSTEM_ADMIN')")
public class AdminController {

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getAdminDashboard() {
        Map<String, Object> data = new HashMap<>();

        data.put("name", "Noah Bennett");
        data.put("title", "Platform Administrator");
        data.put("initials", "NB");
        data.put("totalUsers", 1312);
        data.put("activeSessions", 214);
        data.put("uptime", "99.98%");
        data.put("pendingApprovals", 9);

        List<Map<String, Object>> roleDist = Arrays.asList(
                Map.of("name", "Employee", "value", 1148, "color", "#65D46E"),
                Map.of("name", "Manager", "value", 112, "color", "#818CF8"),
                Map.of("name", "HR", "value", 44, "color", "#F59E0B"),
                Map.of("name", "Admin", "value", 8, "color", "#3B82F6")
        );
        data.put("roleDist", roleDist);

        List<Map<String, Object>> usage = Arrays.asList(
                Map.of("month", "Jan", "value", 420),
                Map.of("month", "Feb", "value", 460),
                Map.of("month", "Mar", "value", 505),
                Map.of("month", "Apr", "value", 540),
                Map.of("month", "May", "value", 610),
                Map.of("month", "Jun", "value", 650),
                Map.of("month", "Jul", "value", 690)
        );
        data.put("usage", usage);

        List<Map<String, String>> users = Arrays.asList(
                Map.of("name", "Ava Chen", "email", "ava.chen@northwind.io", "role", "Employee", "status", "Active", "last", "2h ago"),
                Map.of("name", "Priya Nair", "email", "priya.nair@northwind.io", "role", "HR", "status", "Active", "last", "40m ago"),
                Map.of("name", "Marcus Lee", "email", "marcus.lee@northwind.io", "role", "Employee", "status", "Suspended", "last", "5d ago"),
                Map.of("name", "Noah Bennett", "email", "noah.b@northwind.io", "role", "Admin", "status", "Active", "last", "Just now"),
                Map.of("name", "Sofia Ruiz", "email", "sofia.ruiz@northwind.io", "role", "Manager", "status", "Active", "last", "1d ago"),
                Map.of("name", "Daniel Osei", "email", "daniel.osei@northwind.io", "role", "Employee", "status", "Pending", "last", "—")
        );
        data.put("users", users);

        List<Map<String, Object>> roles = Arrays.asList(
                Map.of("name", "Admin", "users", 8, "perms", "Full system access"),
                Map.of("name", "HR", "users", 44, "perms", "People, reports, org data"),
                Map.of("name", "Manager", "users", 112, "perms", "Team dashboards, approvals"),
                Map.of("name", "Employee", "users", 1148, "perms", "Self-service learning")
        );
        data.put("roles", roles);

        List<Map<String, String>> audit = Arrays.asList(
                Map.of("actor", "N. Bennett", "action", "Updated role permissions for \"HR\"", "time", "10:42 AM"),
                Map.of("actor", "System", "action", "Nightly skill-score recalculation completed", "time", "03:00 AM"),
                Map.of("actor", "P. Nair", "action", "Exported Q3 department report", "time", "Yesterday"),
                Map.of("actor", "System", "action", "Flagged 3 accounts for inactivity", "time", "Yesterday"),
                Map.of("actor", "N. Bennett", "action", "Suspended account marcus.lee@northwind.io", "time", "2 days ago")
        );
        data.put("audit", audit);

        return ResponseEntity.ok(data);
    }
}
