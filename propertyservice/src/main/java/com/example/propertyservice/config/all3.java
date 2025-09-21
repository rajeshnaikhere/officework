package com.example.propertyservice.config;

import org.springframework.stereotype.Component;

import java.util.Arrays;

public class all3 {
    public static void main(String[] args){

        int[] arr = {1,3,4,5,6,7};

        int[] sorted = Arrays.stream(arr).sorted().toArray();

        System.out.println(" "+ Arrays.toString(sorted));
    }
}
