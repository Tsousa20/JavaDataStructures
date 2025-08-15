package org.example;

import java.util.Stack;

public class StackJava {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<String>();

        stack.push("Minecraft");
        stack.push("Skyrim");
        stack.push("DOOM");
        stack.push("Borderlands");
        stack.push("FFVII");

        //System.out.println(stack.peek()); // Mostra o objeto que está no topo do stack

        System.out.println(stack.search("FFVII"));

        System.out.println(stack);
    }
}
