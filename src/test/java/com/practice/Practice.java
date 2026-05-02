package com.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Practice {

	class Parent {
	    void display() {
	        System.out.println("Parent method");
	    }
	}

	class Child extends Parent {
	    void display() {
	        System.out.println("Child method");
	    }

	    void show() {
	        super.display();
	        display();
	    }
	}

	public static class Test {
	    public static void main(String[] args) {
	        Child obj = new Child();
	        obj.show();
	    }
	}
}

	


