package com.example.mcp;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpToolsConfig {

    @Tool(description = "Say hello to someone")
    public String greet(@ToolParam(description = "The name of the person to greet") String name) {
        return "Hello, " + name + "! Welcome to the Spring Boot MCP Server.";
    }
}
