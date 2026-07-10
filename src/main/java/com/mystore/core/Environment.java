package com.mystore.core;

public enum Environment {
    LOCAL, REMOTE;

    public static Environment from(String value) {
        return switch (value.trim().toLowerCase()) {
            case "local" -> LOCAL;
            // "docker" and "aws" are legacy names for the remote Selenoid environment
            case "remote", "docker", "aws" -> REMOTE;
            default -> throw new IllegalArgumentException(
                    "Unknown environment '" + value + "'. Supported: local, remote");
        };
    }
}
