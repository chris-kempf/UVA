package com.kempf.algo.worldcode.dojo.ema;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private char[][] g;
	private int R;
	private int C;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		R = reader.nextInt();
		C = reader.nextInt();

		g = new char[ R ][];
		for ( int r = 0; r < R; ++r ) {
			g[r] = reader.next().toCharArray();
		}

		List<Plus> ps = new ArrayList<Plus>();

		for ( int sr = 0; sr < R; ++sr ) {
			for ( int sc = 0; sc < C; ++sc ) {
				if ( g[sr][sc] == 'G' ) {
					ps.addAll( ps( sr, sc ) );
				}
			}
		}

		int max = 0;
		for ( int i = 0, lim = ps.size(); i < lim; ++i ) {
			for ( int j = 0; j < lim; ++j ) {
				if ( i != j ) {
					if ( ps.get( i ).disjoint( ps.get( j ) ) ) {
						int cur = ps.get( i ).area * ps.get( j ).area;

						if ( cur > max ) {
							max = cur;
						}
					}
				}
			}
		}

		System.out.println( max );
	}

	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };

	private Collection<Plus> ps( int sr, int sc ) {
		List<Plus> ps = new ArrayList<Plus>();
		boolean[][] used = new boolean[ R ][ C ];
		int area = 1;
		used[sr][sc] = true;

		ps.add( new Plus( area, used ) );
		for ( int sz = 1;; ++sz ) {
			boolean good = true;

			for ( int del = 0; del < dr.length; ++del ) {
				int nr = sr + dr[del] * sz;
				int nc = sc + dc[del] * sz;

				if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
					if ( g[nr][nc] != 'G' ) {
						good = false;
					}
				} else {
					good = false;
				}
			}

			if ( good ) {
				area += 4;
				for ( int del = 0; del < dr.length; ++del ) {
					int nr = sr + dr[del] * sz;
					int nc = sc + dc[del] * sz;
					used[nr][nc] = true;
				}
				ps.add( new Plus( area, used ) );
			} else {
				break;
			}
		}

		return ps;
	}

	private static class Plus {
		private int area;
		private boolean[][] used;

		public Plus( int area, boolean[][] used ) {
			this.area = area;
			this.used = new boolean[ used.length ][ used[0].length ];

			for ( int r = 0; r < used.length; ++r ) {
				System.arraycopy( used[r], 0, this.used[r], 0, used[r].length );
			}
		}

		public boolean disjoint( Plus other ) {
			for ( int r = 0; r < used.length; ++r ) {
				for ( int c = 0; c < used[0].length; ++c ) {
					if ( used[r][c] && other.used[r][c] ) {
						return false;
					}
				}
			}

			return true;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
