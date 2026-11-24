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

    public class Cell {
        int value;
        boolean flag;
        public Cell(int value) {
            this.value = value;
            this.flag = false;
        }
    }

    static int N, res;
    static int[] dr = {-1, 1, 0, 0}, dc = {0, 0, -1, 1};
    public void solution() throws Exception {
        br = new BufferedReader(new InputStreamReader(System.in));
        //br = new BufferedReader(new InputStreamReader(new FileInputStream("src/main/java/BOJ_12100_2048/input.txt")));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        
        N = Integer.parseInt(br.readLine());

        Cell[][] board = new Cell[N][N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                board[i][j] = new Cell(Integer.parseInt(st.nextToken()));
            }
        }

        res = Integer.MIN_VALUE;

        dfs(0, board);

        bw.write(res + "\n");
        bw.flush();
        bw.close();
        br.close();
    }

    void dfs(int round, Cell[][] board) {
        if (round == 5) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (board[i][j].value > res) {
                        res = Math.max(res, board[i][j].value);
                    }
                }
            }
            return;
        }

        // 상, 하, 좌, 우
        for (int k = 0; k < 4; k++) {
            Cell[][] newBoard = move(board, k);
            dfs(round + 1, newBoard);
        }
    }

    private Cell[][] move(Cell[][] board, int k) {
        Cell[][] tmp = new Cell[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                tmp[i][j] = new Cell(board[i][j].value);
            }
        }
        // 상
        if (k==0) {
            for (int j = 0; j < N; j++) {
                for (int i = 1; i < N; i++) {
                    if (tmp[i][j].value != 0) {
                        slide(tmp, i, j, k);
                    }
                }
            }
        }
        // 하
        else if (k==1) {
            for (int j = 0; j < N; j++) {
                for (int i = N-2; i >= 0; i--) {
                    if (tmp[i][j].value != 0) {
                        slide(tmp, i, j, k);
                    }
                }
            }
        }
        // 좌
        else if (k==2) {
            for (int i = 0; i < N; i++) {
                for (int j = 1; j < N; j++) {
                    if (tmp[i][j].value != 0) {
                        slide(tmp, i, j, k);
                    }
                }
            }
        }
        // 우
        else if (k==3) {
            for (int i = 0; i < N; i++) {
                for (int j = N-2; j >= 0; j--) {
                    if (tmp[i][j].value != 0) {
                        slide(tmp, i, j, k);
                    }
                }
            }
        }

        return tmp;
    }

    private void slide(Cell[][] tmp, int r, int c, int k) {
        while(true) {
            int nr = r + dr[k];
            int nc = c + dc[k];

            if (!isValid(nr, nc)) break;

            Cell curr = tmp[r][c];
            Cell next = tmp[nr][nc];

            if (next.value == 0) { // 빈칸 계속이동
                next.value = curr.value;
                curr.value = 0;
                r = nr;
                c = nc;
            }
            else if (next.value == curr.value && !next.flag && !curr.flag) { // 합치고 끝
                next.value *= 2;
                next.flag = true;
                curr.value = 0;
                break;
            }
            else {
                break;
            }
        }
    }

    private boolean isValid(int r, int c) {
        return r >= 0 && r < N && c >= 0 && c < N;
    }
}