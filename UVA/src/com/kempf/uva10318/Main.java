package com.kempf.uva10318;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { 0, -1, 0, 1, 1, 1, 0, -1, -1 };
	private static final int[] dc = new int[] { 0, -1, -1, -1, 0, 1, 1, 1, 0 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] button;
	private InputReader reader;
	private boolean allOn;
	private boolean[][] pad;
	private boolean[][] flipped;
	private boolean[][] ans;
	private int rows;
	private int cols;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			rows = reader.nextInt();
			cols = reader.nextInt();

			if ( rows == 0 && cols == 0 ) {
				break;
			}

			pad = new boolean[ rows ][ cols ];
			flipped = new boolean[ rows ][ cols ];
			loadState();
			allOn = false;
			backtrack( 0, 0 );

			buffer.append( "Case #" ).append( serial++ ).append( '\n' );
			if ( allOn ) {
				boolean appended = false;
				int bidx = 0;

				for ( int r = 0; r < rows; ++r ) {
					for ( int c = 0; c < cols; ++c ) {
						++bidx;

						if ( ans[r][c] ) {
							if ( appended ) {
								buffer.append( ' ' );
							}

							buffer.append( bidx );
							appended = true;
						}
					}
				}
			} else {
				buffer.append( "Impossible." );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void backtrack( int r, int c ) {
		if ( c == cols ) {
			backtrack( r + 1, 0 );
		} else if ( r == rows ) {
			if ( allOn( rows, cols ) ) {
				allOn = true;
				copy();
			}
		} else {
			boolean prune = false;

			if ( !allOn( r - 2, c - 2 ) ) {
				prune = true;
			}

			if ( !prune ) {
				//flipped switch
				flip( r, c );
				flipped[r][c] = true;
				backtrack( r, c + 1 );

				//didn't flip switch
				flip( r, c );
				flipped[r][c] = false;
				backtrack( r, c + 1 );
			}
		}
	}

	private void copy() {
		ans = new boolean[ rows ][ cols ];
		for ( int r = 0; r < rows; ++r ) {
			System.arraycopy( flipped[r], 0, ans[r], 0, cols );
		}
	}

	private void flip( int r, int c ) {
		for ( int del = 0; del < dr.length; ++del ) {
			int flipr = 1 + dr[del];
			int flipc = 1 + dc[del];

			if ( button[flipr][flipc] ) {
				int nr = r + dr[del];
				int nc = c + dc[del];

				if ( nr >= 0 && nr < rows && nc >= 0 && nc < cols ) {
					pad[nr][nc] = !pad[nr][nc];
				}
			}
		}
	}

	private boolean allOn( int er, int ec ) {
		for ( int r = 0; r < er; ++r ) {
			for ( int c = 0; c < ec; ++c ) {
				if ( !pad[r][c] ) {
					return false;
				}
			}
		}

		return true;
	}

	private void loadState() {
		button = new boolean[ 3 ][ 3 ];

		for ( int r = 0; r < 3; ++r ) {
			String line = reader.next();

			for ( int c = 0; c < 3; ++c ) {
				if ( line.charAt( c ) == '*' ) {
					button[r][c] = true;
				}
			}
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
