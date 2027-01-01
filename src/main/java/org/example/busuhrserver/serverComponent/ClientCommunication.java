package org.example.busuhrserver.serverComponent;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public class ClientCommunication {
    private final int port;
    private final Consumer<String> onMessage;

    public ClientCommunication(int port, Consumer<String> onMessage) {
        this.port = port;
        this.onMessage = onMessage;
    }

    public void listen() throws IOException {
        try (ServerSocket server = new ServerSocket(port)) {
            while (true) {
                System.out.println("Server: waiting for connection");
                try (Socket client = server.accept()) {
                    handleClient(client);
                } catch (IOException e) {
                    System.err.println("Connection lost: " + e.getMessage());
                }
            }
        }
    }

    private void handleClient(Socket client) throws IOException {
        System.out.println("Server: connected to Client " + client.getInetAddress());
        BufferedReader in = new BufferedReader(
                new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
        String message;
        while ((message = in.readLine()) != null) {
            onMessage.accept(message);
        }
        System.out.println("Server: client disconnected");
    }
}
