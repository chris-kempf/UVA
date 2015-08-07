package com.kempf.uva12291;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int n = reader.nextInt();
			int m = reader.nextInt();

			if ( n == 0 && m == 0 ) {
				break;
			}

			char[][] board = new char[ n ][ n ];
			for ( int i = 0; i < n; ++i ) {
				char[] next = reader.readln().trim().toCharArray();
				board[i] = new char[ n ];
				System.arraycopy( next, 0, board[i], 0, next.length );
			}

			char[][] poly = new char[ m ][ m ];
			for ( int i = 0; i < m; ++i ) {
				char[] next = reader.readln().trim().toCharArray();
				poly[i] = new char[ m ];
				System.arraycopy( next, 0, poly[i], 0, next.length );
			}

			boolean fit = tetrisize( board, shift( poly, m ), n, m );
			System.out.println( fit ? 1 : 0 );
		}
	}

	private char[][] shift( char[][] poly, int m ) {
		int nr = 0;

		for ( int r = 0; r < m; ++r ) {
			boolean empty = true;
			for ( int c = 0; c < m; ++c ) {
				if ( poly[r][c] == '*' ) {
					empty = false;
				}
			}

			if ( empty ) {
				++nr;
			} else {
				break;
			}
		}

		int nc = 0;
		for ( int c = 0; c < m; ++c ) {
			boolean empty = true;
			for ( int r = 0; r < m; ++r ) {
				if ( poly[r][c] == '*' ) {
					empty = false;
				}
			}

			if ( empty ) {
				++nc;
			} else {
				break;
			}
		}

		char[][] np = new char[ m - nr ][ m - nc ];
		for ( int r = 0; r < m - nr; ++r ) {
			for ( int c = 0; c < m - nc; ++c ) {
				np[r][c] = poly[r + nr][c + nc];
			}
		}

		return np;
	}

	private boolean tetrisize( char[][] bo, char[][] poly, int n, int m ) {
		char[][] placed = new char[ n ][ n ];

		for ( int r1 = 0; r1 < n; ++r1 ) {
			for ( int c1 = 0; c1 < n; ++c1 ) {
				for ( int r2 = 0; r2 < n; ++r2 ) {
					for ( int c2 = 0; c2 < n; ++c2 ) {
						placed = new char[ n ][ n ];

						if ( placePoly( r1, c1, placed, poly, n, m ) && placePoly( r2, c2, placed, poly, n, m ) ) {
							if ( fits( bo, placed, n ) ) {
								return true;
							}
						}
					}
				}
			}
		}

		return false;
	}

	private boolean placePoly( int r, int c, char[][] bo, char[][] poly, int n, int m ) {
		int pr = poly.length;
		int pc = poly[0].length;
		if ( n - r < pr || n - c < pc) {
			return false;
		}

		for ( int ri = 0; ri < pr; ++ri ) {
			for ( int ci = 0; ci < pc; ++ci ) {
				char ch = poly[ri][ci];

				if ( ch == '*' ) {
					if ( bo[ri + r][ci + c] == '*' ) {
						return false;
					} else {
						bo[ri + r][ci + c] = '*';
					}
				}
			}
		}

		return true;
	}

	private boolean fits( char[][] bo, char[][] placed, int n ) {
		for ( int r = 0; r < n; ++r ) {
			for ( int c = 0; c < n; ++c ) {
				if ( bo[r][c] == '*' && placed[r][c] != '*' ) {
					return false;
				}
			}
		}

		return true;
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
