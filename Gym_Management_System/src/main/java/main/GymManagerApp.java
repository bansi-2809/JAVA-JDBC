package main;

import dao.MemberDAO;
import model.Member;
import util.InputValidator;
import java.util.Date;
import java.util.Scanner;

public class GymManagerApp {
    private static Scanner sc = new Scanner(System.in);
    private static MemberDAO memberDAO = new MemberDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("=== Gym Management System ===");
            System.out.println("1. Add Member");
            System.out.println("2. View Members");
            System.out.println("3. Exit");

            int choice = InputValidator.getInt("Enter choice: ");

            switch (choice) {
                case 1:
                    addMember();
                    break;
                case 2:
                    memberDAO.viewMembers();
                    break;
                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);
            }
        }
    }

    private static void addMember() {
        System.out.print("Name: ");
        String name = sc.next();
        int age = InputValidator.getInt("Age: ");
        System.out.print("Contact: ");
        String contact = sc.next();
        System.out.print("Plan Type: ");
        String plan = sc.next();

        Member m = new Member(0, name, age, contact, plan, new Date());
        memberDAO.addMember(m);
    }
}
