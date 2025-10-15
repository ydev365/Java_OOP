package ch05.sec07;

public class practice {
    public static void main(String[] args) {
        int[][] scores = {
                { 80, 90, 96 },
                { 76, 88 }
        };
        int totalstudent=0;
        int totalsum=0;
        for (int i=0; i <scores.length;i++){
            totalstudent+=scores[i].length;
            for(int k=0; k< scores[i].length; k++){
                totalsum+=scores[i][k];
            }
        }
    }
}
