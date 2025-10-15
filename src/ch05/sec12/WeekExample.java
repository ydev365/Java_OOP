package ch05.sec12;

import java.util.Calendar;

public class WeekExample {
    public static void main(String[] args) {
        // Week 열거 타입 변수 선언
        Week today = null;

        // Calendar 얻기
        Calendar now = Calendar.getInstance();

        // 날짜 및 시간 정보 얻기
        int year   = now.get(Calendar.YEAR);                 // 연
        int month  = now.get(Calendar.MONTH) + 1;            // 월(0~11이므로 +1)
        int day    = now.get(Calendar.DAY_OF_MONTH);         // 일
        int week   = now.get(Calendar.DAY_OF_WEEK);          // 요일(1~7)
        int hour   = now.get(Calendar.HOUR_OF_DAY);          // 시(24시간제)
        int minute = now.get(Calendar.MINUTE);               // 분
        int second = now.get(Calendar.SECOND);               // 초

        // 숫자를 열거 상수로 변경해서 변수에 대입
        switch (week) {
            case 1: today = Week.SUNDAY;    break;
            case 2: today = Week.MONDAY;    break;
            case 3: today = Week.TUESDAY;   break;
            case 4: today = Week.WEDNESDAY; break;
            case 5: today = Week.THURSDAY;  break;
            case 6: today = Week.FRIDAY;    break;
            case 7: today = Week.SATURDAY;  break;
        }

        // 날짜/시간 출력(옵션)
        System.out.printf("%d년 %d월 %d일 %02d:%02d:%02d%n", year, month, day, hour, minute, second);

        // 열거 타입 변수 사용
        if (today == Week.SUNDAY) {
            System.out.println(today);
            System.out.println("일요일에는 축구를 합니다.");
        } else {
            System.out.println(today);
            System.out.println("열심히 자바 공부합니다.");
        }
    }
}