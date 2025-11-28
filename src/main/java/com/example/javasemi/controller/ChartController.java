package com.example.javasemi.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/api/charts")
public class ChartController {

    private final JdbcTemplate jdbcTemplate;

    public ChartController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Record to hold chart data (labels and values)
    record ChartData(List<String> labels, List<Number> data) {}

    // Record to hold service descriptions
    record ServiceDescription(String wtype, String description) {}

    @GetMapping("/calendar-by-service")
    @ResponseBody
    public ChartData getCalendarByServiceData() {
        String sql = "SELECT s.wtype, COUNT(c.servid) AS count " +
                     "FROM calendar c JOIN services s ON c.servid = s.id " +
                     "GROUP BY s.wtype ORDER BY count DESC";
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);

        List<String> labels = rows.stream()
                                .map(row -> (String) row.get("wtype"))
                                .collect(Collectors.toList());
        List<Number> data = rows.stream()
                                .map(row -> (Long) row.get("count")) // COUNT returns BIGINT/Long
                                .collect(Collectors.toList());

        return new ChartData(labels, data);
    }

    @GetMapping("/service-descriptions")
    @ResponseBody
    public List<ServiceDescription> getServiceDescriptions() {
        String sql = "SELECT wtype, description FROM services ORDER BY wtype ASC";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new ServiceDescription(
            rs.getString("wtype"),
            rs.getString("description")
        ));
    }
}
