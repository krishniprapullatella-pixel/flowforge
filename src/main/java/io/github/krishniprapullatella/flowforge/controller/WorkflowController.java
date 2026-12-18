package io.github.krishniprapullatella.flowforge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/workflows")
public class WorkflowController {

    @GetMapping
    public String getWorkflows() {
        return "FlowForge Workflow API is running!";
    }
}