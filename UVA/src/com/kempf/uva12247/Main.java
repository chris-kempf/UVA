package com.kempf.uva12247;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static int[][] plays = new int[][] { new int[] { 0, 1, 2 }, new int[] { 0, 2, 1 }, new int[] { 1, 0, 2 }, new int[] { 1, 2, 0 },
			new int[] { 2, 0, 1 }, new int[] { 2, 1, 0 } };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] sis = new int[ 3 ];
	private int[] prince = new int[ 3 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Set<Integer> used = new HashSet<Integer>();

		while ( true ) {
			used.clear();
			sis[0] = reader.nextInt();
			sis[1] = reader.nextInt();
			sis[2] = reader.nextInt();

			prince[0] = reader.nextInt();
			prince[1] = reader.nextInt();

			if ( sis[0] == 0 && sis[1] == 0 && sis[2] == 0 && prince[0] == 0 && prince[1] == 0 ) {
				break;
			}

			for ( int c : sis ) {
				used.add( c );
			}

			used.add( prince[0] );
			used.add( prince[1] );
			buffer.append( play( used ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int play( Set<Integer> used ) {
		for ( int z = 1; z <= 52; ++z ) {
			if ( !used.contains( z ) ) {
				if ( princelyWin( z ) ) {
					return z;
				}
			}
		}

		return -1;
	}

	private boolean princelyWin( int z ) {
		prince[2] = z;

		for ( int i = 0; i < plays.length; ++i ) {
			int roundsTaken = 0;

			for ( int k = 0; k < plays[i].length; ++k ) {
				if ( prince[plays[i][k]] > sis[k] ) {
					++roundsTaken;
				}
			}

			if ( roundsTaken < 2 ) {
				return false;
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
