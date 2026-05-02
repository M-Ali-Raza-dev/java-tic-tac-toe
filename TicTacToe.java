import java.util.Scanner;

public class TicTacToe {
    static char[] board = {'1','2','3','4','5','6','7','8','9'};

    static void draw() {
        System.out.println();
        for (int i = 0; i < 9; i += 3)
            System.out.println(" " + board[i] + " | " + board[i+1] + " | " + board[i+2]);
    }

    static boolean win(char p) {
        int[][] L = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
        for (int[] l : L) if (board[l[0]]==p && board[l[1]]==p && board[l[2]]==p) return true;
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char turn = 'X';
        for (int moves = 0; moves < 9; moves++) {
            draw();
            int pos;
            while (true) {
                System.out.print("Player " + turn + " pick (1-9): ");
                pos = sc.nextInt() - 1;
                if (pos >= 0 && pos < 9 && board[pos] != 'X' && board[pos] != 'O') break;
                System.out.println("Invalid.");
            }
            board[pos] = turn;
            if (win(turn)) { draw(); System.out.println("Player " + turn + " wins!"); return; }
            turn = (turn == 'X') ? 'O' : 'X';
        }
        draw(); System.out.println("Draw!");
    }
}