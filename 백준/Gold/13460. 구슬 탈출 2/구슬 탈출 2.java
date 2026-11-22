/**
 * Author: nowalex322, Kim HyeonJae
 */

import java.io.*;
import java.util.*;

public class Main {
	static BufferedReader br;
	static StringTokenizer st;
	static int N, M, Rr, Rc, Br, Bc;
	static int[] dr = {0, -1, 0, 1}, dc = {-1, 0, 1, 0};
	static char[][] board;

	public static void main(String[] args) throws Exception {
		new Main().solution();
	}

	public void solution() throws Exception {
		extracted();
		//br = new BufferedReader(new InputStreamReader(new FileInputStream("src/main/java/BOJ_13460_구슬탈출2/input.txt")));
		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		board = new char[N][M];
		for (int i = 0; i < N; i++) {
			String input = br.readLine();
			for (int j = 0; j < M; j++) {
				board[i][j] = input.charAt(j);
				if (board[i][j] == 'R') {
					Rr = i;
					Rc = j;
					board[i][j] = '.';
				} else if (board[i][j] == 'B') {
					Br = i;
					Bc = j;
					board[i][j] = '.';
				}
			}
		}

		int[][][][] visited = new int[N][M][N][M];
		for (int a = 0; a < N; a++) {
			for (int b = 0; b < M; b++) {
				for (int c = 0; c < N; c++) {
					for (int d = 0; d < M; d++) {
						visited[a][b][c][d] = -1;
					}
				}
			}
		}
		Queue<int[]> queue = new ArrayDeque<>(); // {Rr, Rc, Br, Bc, depth}
		int[] start = new int[]{Rr, Rc, Br, Bc, 0};
		queue.offer(start);
		visited[Rr][Rc][Br][Bc] = 0;

		while (!queue.isEmpty()) {
			int[] curr = queue.poll();
			if (curr[4] >= 10) continue;
			for (int k = 0; k < 4; k++) {
				/* 방문하지 않았(-1)거나 0보다는크지만 지금 depth보다 크다면 이동
					다음칸이 벽이면 stop, 이번칸이 구멍이면 min값 갱신
					k=0 왼쪽 - 왼쪽 구슬부터 이동
					k=1 위 	- 위쪽 구슬부터 이동
					k=2 오른 - 오른쪽 구슬부터 이동
					k=3 아래 - 아래쪽 구슬부터 이동
				* */
				// 왼쪽
				int[] red = new int[3];
				int[] blue = new int[3];
				if (k == 0) {
					if (curr[1] < curr[3]) {
						red = move(k, curr[0], curr[1], curr[4], -1, -1);
						blue = move(k, curr[2], curr[3], curr[4], red[0], red[1]);
					} else {
						blue = move(k, curr[2], curr[3], curr[4], -1, -1);
						red = move(k, curr[0], curr[1], curr[4], blue[0], blue[1]);
					}
				}
				// 위
				else if (k == 1) {
					if (curr[0] < curr[2]) {
						red = move(k, curr[0], curr[1], curr[4], -1, -1);
						blue = move(k, curr[2], curr[3], curr[4], red[0], red[1]);
					} else {
						blue = move(k, curr[2], curr[3], curr[4], -1, -1);
						red = move(k, curr[0], curr[1], curr[4], blue[0], blue[1]);
					}
				}
				// 오른쪽
				else if (k == 2) {
					if (curr[1] > curr[3]) {
						red = move(k, curr[0], curr[1], curr[4], -1, -1);
						blue = move(k, curr[2], curr[3], curr[4], red[0], red[1]);
					} else {
						blue = move(k, curr[2], curr[3], curr[4], -1, -1);
						red = move(k, curr[0], curr[1], curr[4], blue[0], blue[1]);
					}
				}
				// 아래
				else if (k == 3) {
					if (curr[0] > curr[2]) {
						red = move(k, curr[0], curr[1], curr[4], -1, -1);
						blue = move(k, curr[2], curr[3], curr[4], red[0], red[1]);
					} else {
						blue = move(k, curr[2], curr[3], curr[4], -1, -1);
						red = move(k, curr[0], curr[1], curr[4], blue[0], blue[1]);
					}
				}

				// 파란 구슬 구멍에 들어감
				if (blue[2] == 1) {
					continue;
				}
				if (red[2] == 1) {
					System.out.println(curr[4] + 1);
					return;
				}
				if (visited[red[0]][red[1]][blue[0]][blue[1]] == -1) {
					visited[red[0]][red[1]][blue[0]][blue[1]] = curr[4] + 1;
					queue.offer(new int[]{red[0], red[1], blue[0], blue[1], curr[4] + 1});
				}
			}
		}

		System.out.println("-1");
	}

	private static void extracted() {
		br = new BufferedReader(new InputStreamReader(System.in));
	}

	private static int[] move(int dir, int r, int c, int depth, int beforeR, int beforeC) {
		// 왼쪽
		if (dir == 0) {
			while (true) {
				int nc = c - 1;
				if (board[r][nc] == '#' || (r == beforeR && nc == beforeC)) {
					break;
				}
				c = nc;
				if (board[r][c] == 'O') return new int[]{-1, -1, 1};
			}
		}
		// 위
		else if (dir == 1) {
			while (true) {
				int nr = r - 1;
				if (board[nr][c] == '#' || (nr == beforeR && c == beforeC)) {
					break;
				}
				r = nr;
				if (board[r][c] == 'O') return new int[]{-1, -1, 1};
			}
		}
		// 오른쪽
		else if (dir == 2) {
			while (true) {
				int nc = c + 1;
				if (board[r][nc] == '#' || (r == beforeR && nc == beforeC)) {
					break;
				}
				c = nc;
				if (board[r][c] == 'O') return new int[]{-1, -1, 1};
			}
		}
		// 아래
		else if (dir == 3) {
			while (true) {
				int nr = r + 1;
				if (board[nr][c] == '#' || (nr == beforeR && c == beforeC)) {
					break;
				}
				r = nr;
				if (board[r][c] == 'O') return new int[]{-1, -1, 1};
			}
		}
		return new int[]{r, c, 0};
	}
}