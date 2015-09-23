package com.kempf.uva11520;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private Set<Character> adj = new HashSet<Character>();
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case " ).append( i ).append( ":\n" );
			int N = reader.nextInt();

			char[][] grid = new char[ N ][ N ];
			for ( int j = 0; j < N; ++j ) {
				char[] line = reader.next().toCharArray();

				for ( int k = 0; k < N; ++k ) {
					if ( line[k] != '.' ) {
						grid[j][k] = line[k];
					}
				}
			}

			fill( N, grid );
			for ( int m = 0; m < N; ++m ) {
				buffer.append( new String( grid[m] ) ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void fill( int N, char[][] grid ) {
		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				if ( grid[r][c] != 0 ) {
					continue;
				}

				adj.clear();
				for ( int del = 0; del < dr.length; ++del ) {
					int nr = r + dr[del];
					int nc = c + dc[del];

					if ( nr >= 0 && nr < N && nc >= 0 && nc < N ) {
						if ( grid[nr][nc] != 0 ) {
							adj.add( grid[nr][nc] );
						}
					}

					for ( int i = 0; i < al.length; ++i ) {
						if ( !adj.contains( al[i] ) ) {
							grid[r][c] = al[i];
							break;
						}
					}
				}
			}
		}
	}

	private static char[] al = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
	private static int[] dr = new int[] { -1, 0, 1, 0 };
	private static int[] dc = new int[] { 0, -1, 0, 1 };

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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
