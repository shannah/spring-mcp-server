package com.example.mcp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringMcpServerApplication {

    public static void main(String[] args) {
        String mode = System.getProperty("jdeploy.mode", "gui");

        if ("gui".equals(mode)) {
            javax.swing.SwingUtilities.invokeLater(() -> {
                javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Spring MCP Server v0.0.1\n\n"
                        + "This is an MCP server.\n"
                        + "Configure it in your AI tool's MCP settings.",
                    "About Spring MCP Server",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE
                );
                System.exit(0);
            });
            return;
        }

        SpringApplication.run(SpringMcpServerApplication.class, args);
    }
}
