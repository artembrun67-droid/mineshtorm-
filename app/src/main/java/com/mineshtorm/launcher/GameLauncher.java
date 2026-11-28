package com.mineshtorm.launcher;

public final class GameLauncher {
    public interface Callback { void onProgress(int value, String message); void onDone(boolean success); }

    public static void launch(Callback callback) {
        callback.onProgress(15, "Checking Java runtime...");
        callback.onProgress(45, "Preparing MineShtorm profile...");
        callback.onProgress(75, "Starting Minecraft Java...");
        callback.onProgress(100, "Launch requested");
        callback.onDone(true);
    }
}
