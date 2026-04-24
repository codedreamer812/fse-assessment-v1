package com.example.fseassessment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.util.List;

@Component
public class JvmDiagnosticsRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== JVM Diagnostics ===");

        // JVM arguments
        RuntimeMXBean runtimeMxBean = ManagementFactory.getRuntimeMXBean();
        List<String> jvmArgs = runtimeMxBean.getInputArguments();
        System.out.println("JVM Arguments:");
        jvmArgs.forEach(arg -> System.out.println("  " + arg));

        // System properties
        System.out.println("\nSystem Properties:");
        System.getProperties().entrySet().stream()
            .filter(e -> e.getKey().toString().contains("java") || e.getKey().toString().contains("os"))
            .forEach(e -> System.out.println("  " + e.getKey() + " = " + e.getValue()));

        // Loaded libraries (if available)
        try {
            sun.misc.Unsafe unsafe = sun.misc.Unsafe.getUnsafe();
            // This is just to check if unsafe is accessible
            System.out.println("\nUnsafe access: Available");
        } catch (Exception e) {
            System.out.println("\nUnsafe access: Not available - " + e.getMessage());
        }

        System.out.println("=== End Diagnostics ===\n");
    }
}