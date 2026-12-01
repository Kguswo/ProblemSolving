/**
 * Author: nowalex322, Kim HyeonJae
 */

import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br;
    static BufferedWriter bw;
    static StringTokenizer st;

    public static void main(String[] args) throws Exception {
        new Main().solution();
    }

    static int white, blue;
    static int[][] board;
    public void solution() throws Exception {
        br = new BufferedReader(new InputStreamReader(System.in));
        //br = new BufferedReader(new InputStreamReader(new FileInputStream("src/main/java/BOJ_2630_색종이만들기/input.txt")));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = Integer.parseInt(br.readLine());
        board = new int[N][N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        divide(0, 0, N);
        System.out.println(white);
        System.out.println(blue);

        bw.close();
        br.close();
    }

    static void divide(int r, int c, int size) {
        if (isSame(r, c, size)) {
            if (board[r][c] == 0) {
                white++;
            }
            else {
                blue++;
            }
            return;
        }
        int half = size/2;

        divide(r, c, half);
        divide(r, c+half, half);
        divide(r+half, c, half);
        divide(r+half, c+half, half);
    }

    static boolean isSame(int r, int c, int size) {
        int color = board[r][c];
        for (int i=r; i<r+size; i++) {
            for (int j=c; j<c+size; j++) {
                if (board[i][j] != color) {
                    return false;
                }
            }
        }
        return true;
    }
}