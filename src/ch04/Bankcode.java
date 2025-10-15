package ch04;

import java.util.Scanner;

public class Bankcode {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean run = true;
        int saving = 20000;

        while (run) {
            System.out.println("---------------------------");
            System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
            System.out.println("---------------------------");
            System.out.print("선택: ");

            String strNum = scanner.nextLine();

            if (strNum.equals("1")) { // 예금
                System.out.print("예금액 입력: ");
                int amount = Integer.parseInt(scanner.nextLine());
                saving += amount;
                System.out.println("현재 잔고는 : " + saving);
            } else if (strNum.equals("2")) { // 출금
                System.out.print("출금액 입력: ");
                int amount = Integer.parseInt(scanner.nextLine());
                saving -= amount;
                System.out.println("현재 잔고는 : " + saving);
            } else if (strNum.equals("3")) { // 잔고 확인
                System.out.println("잔고는 : " + saving);
            } else if (strNum.equals("4")) { // 종료
                System.out.println("종료");
                run = false;
            }
        }

        System.out.println("프로그램 종료");
        scanner.close();
    }
}