package org.example;

import java.util.LinkedList;

public class LinkedListJava {
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<String>();

        // LinkedList as a Stack
        /*linkedList.push("A");
        linkedList.push("B");
        linkedList.push("C");
        linkedList.push("D");
        linkedList.push("F");
        linkedList.pop();*/

        // LinkedList as a Queue
        linkedList.offer("A");
        linkedList.offer("B");
        linkedList.offer("C");
        linkedList.offer("D");
        linkedList.offer("F");
        //linkedList.poll();

        linkedList.add(4, "E"); // Adicionar um elemento num determinado index
        linkedList.remove("E"); // Remover um elemento

        System.out.println(linkedList.indexOf("F")); // Procurar o indice do elemento

        System.out.println(linkedList.peekFirst()); // Procurar o primeiro nó
        System.out.println(linkedList.peekLast()); // Procurar o último nó

        linkedList.addFirst("0"); // Adicionar diretamente à primeira posição
        linkedList.addLast("G"); // Adicionar diretamente à última posição

        System.out.println(linkedList);
    }
}
