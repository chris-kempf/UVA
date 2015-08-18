package com.kempf.uva10313;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static long[][] changinWays;

	static { 
		changinWays = new long[ 301 ][ 301 ];
		changinWays[0][0] = 1;

		for ( int value = 0; value <= 300; ++value ) {
			for ( int coin = 1; coin <= 300; ++coin ) {
				if ( value == 0 ) {
					changinWays[value][coin] = 1;
				} else if ( coin > value ) {
					changinWays[value][coin] = changinWays[value][coin - 1];
				} else {
					changinWays[value][coin] = changinWays[value - coin][coin] + changinWays[value][coin - 1];
				}
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String line;

		while ( ( line = reader.readln() ) != null ) {
			int[] args = getArgs( line );

			if ( args.length == 1 ) {
				System.out.println( changinWays[args[0]][300] );
			} else if ( args.length == 2 ) {
				System.out.println( changinWays[args[0]][args[1]] );
			} else if ( args.length == 3 ) {
				if ( args[1] == 0 ) {
					System.out.println( changinWays[args[0]][args[2]] );
				} else {
					System.out.println( changinWays[args[0]][args[2]] - changinWays[args[0]][args[1] - 1] );
				}
			}
		}
	}

	private int[] getArgs( String line ) {
		StringTokenizer tokes = new StringTokenizer( line );
		int[] args = new int[ tokes.countTokens() ];

		for ( int i = 0; i < args.length; ++i ) {
			args[i] = Integer.parseInt( tokes.nextToken() );
			if ( args[i] > 300 ) {
				args[i] = 300;
			}
		}

		return args;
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
