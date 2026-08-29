package view;

import java.util.Scanner;
import Controller.TalentController;
import Model.Contestant;

public class TalentView {

    private TalentController controller;
    private Scanner scanner;

    public TalentView(TalentController controller) {
        this.controller = controller;
        scanner = new Scanner(System.in);
    }


    public void page() {

        System.out.println("\n===== Ladkrabang's Got Talent =====");
        System.out.println("1. ดูรายชื่อผู้เข้าแข่งขัน");
        System.out.println("0. ออก");
        System.out.print("เลือกเมนู: ");

        String menu = scanner.nextLine();

        if (menu.equals("1")) {
            showContestants();
        }
        else if (menu.equals("0")) {
            System.out.println("end");
        }
    }


    public void showContestants() {

    System.out.println("Contestants");

    for (Contestant c : controller.getContestants()) {
        System.out.println(
            c.getId() + " " +
            c.getName() + " " +
            c.getPerformance()
        );
    }
}

    

    
}
