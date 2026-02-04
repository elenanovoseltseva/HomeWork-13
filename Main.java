//import java.util.ArrayList;
//import java.util.Collections;
import java.util.List;

import java.util.ArrayDeque;
import java.util.Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        List<String> firstClients = List.of("Anya", "Sveta", "Olya",
                "Alexandra", "Ruslana", "Olesya", "Vika");

        Queue<String> qClients = new ArrayDeque<>(firstClients);

        String client;
        while (!qClients.isEmpty()) {
            client = qClients.poll();
            System.out.println(client + " сделала новый маникюр.");

            if (Math.random() < 0.5) {
                qClients.add("friend of " + client);
            }
        }
    }
}
