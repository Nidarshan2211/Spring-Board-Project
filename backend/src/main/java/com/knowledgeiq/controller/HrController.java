package com.knowledgeiq.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/hr")
@PreAuthorize("hasAnyRole('HR_SPECIALIST', 'SYSTEM_ADMIN')")
public class HrController {

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getHrDashboard() {
        Map<String, Object> data = new HashMap<>();

        data.put("name", "Priya Nair");
        data.put("title", "HR Operations Lead");
        data.put("initials", "PN");
        data.put("totalEmployees", 1284);
        data.put("criticalGaps", 37);
        data.put("avgCompletion", 78);
        data.put("roi", "3.4x");

        List<Map<String, Object>> departments = Arrays.asList(
                createDept("Engineering", 412, 82, 18),
                createDept("Product", 96, 74, 22),
                createDept("Sales", 210, 65, 35),
                createDept("Customer Success", 158, 71, 28),
                createDept("Design", 64, 88, 12),
                createDept("Data & Analytics", 88, 69, 31)
        );
        data.put("departments", departments);

        Map<String, Object> heatmap = new HashMap<>();
        heatmap.put("rows", Arrays.asList("Engineering", "Product", "Sales", "Design", "Data"));
        heatmap.put("cols", Arrays.asList("Cloud", "Security", "AI / ML", "Comm.", "Leadership"));
        heatmap.put("values", Arrays.asList(
                Arrays.asList(82, 60, 55, 70, 48),
                Arrays.asList(65, 50, 42, 80, 66),
                Arrays.asList(40, 35, 30, 85, 60),
                Arrays.asList(70, 55, 45, 75, 58),
                Arrays.asList(75, 58, 72, 62, 50)
        ));
        data.put("heatmap", heatmap);

        List<Map<String, String>> alerts = Arrays.asList(
                Map.of("title", "Cloud proficiency critically low in Sales", "sev", "Critical", "dept", "Sales"),
                Map.of("title", "AI/ML gap widening in Data & Analytics", "sev", "High", "dept", "Data & Analytics"),
                Map.of("title", "Leadership readiness below target org-wide", "sev", "Medium", "dept", "All Depts")
        );
        data.put("alerts", alerts);

        List<Map<String, Object>> certStatus = Arrays.asList(
                Map.of("name", "Active", "value", 842, "color", "#65D46E"),
                Map.of("name", "Expiring", "value", 96, "color", "#F59E0B"),
                Map.of("name", "Expired", "value", 41, "color", "#F43F5E")
        );
        data.put("certStatus", certStatus);

        List<Map<String, Object>> directory = Arrays.asList(
                createEmp("Ava Chen", "Engineering", "Sr Product Engineer", 82, "On Track"),
                createEmp("Marcus Lee", "Sales", "Account Executive", 54, "At Risk"),
                createEmp("Sofia Ruiz", "Design", "Product Designer", 91, "On Track"),
                createEmp("Daniel Osei", "Data & Analytics", "Data Analyst", 63, "Needs Review"),
                createEmp("Grace Kim", "Customer Success", "CS Manager", 76, "On Track"),
                createEmp("Ravi Shah", "Product", "PM II", 58, "At Risk")
        );
        data.put("directory", directory);

        List<Map<String, Object>> training = Arrays.asList(
                Map.of("month", "Jan", "value", 72),
                Map.of("month", "Feb", "value", 75),
                Map.of("month", "Mar", "value", 74),
                Map.of("month", "Apr", "value", 78),
                Map.of("month", "May", "value", 80),
                Map.of("month", "Jun", "value", 78),
                Map.of("month", "Jul", "value", 82)
        );
        data.put("training", training);

        List<Map<String, Object>> severityMix = Arrays.asList(
                Map.of("name", "Critical", "value", 37, "color", "#F43F5E"),
                Map.of("name", "High", "value", 64, "color", "#F59E0B"),
                Map.of("name", "Medium", "value", 120, "color", "#818CF8"),
                Map.of("name", "Low", "value", 210, "color", "#65D46E")
        );
        data.put("severityMix", severityMix);

        return ResponseEntity.ok(data);
    }

    private Map<String, Object> createDept(String name, int headcount, int completion, int gap) {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("headcount", headcount);
        map.put("completion", completion);
        map.put("gap", gap);
        return map;
    }

    private Map<String, Object> createEmp(String name, String dept, String role, int score, String status) {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("dept", dept);
        map.put("role", role);
        map.put("score", score);
        map.put("status", status);
        return map;
    }
}
