package com.kempf.uva10313;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static long[] changinWays;

//	ways[value][coin] = ways[value-coin][coin] + ways[value][coin-1] 

	static {
		changinWays = new long[ 301 ];
		changinWays[0] = 1;

		for ( int denom = 1; denom <= 300; ++denom ) {
			for ( int amount = 0; amount <= 300; ++amount ) {
				if ( denom + amount <= 300 ) {
					changinWays[denom + amount] += changinWays[amount];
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
				System.out.println( changinWays[args[0]] );
			} else if ( args.length == 2 ) {
				System.out.println( NUsingL1OrLess( args[0], args[1] ) );
			} else {
				System.out.println( NUsingL1ToL2( args[0], args[1], args[2] ) );
			}
		}
	}

	private long NUsingL1ToL2( int N, int L1, int L2 ) {
		long[] ways = new long[ N + 1 ];
		ways[0] = 1;

		for ( int denom = L1; denom <= L2; ++denom ) {
			for ( int amount = 0; amount <= N; ++amount ) {
				if ( denom + amount <= N ) {
					ways[denom + amount] += ways[amount];
				}
			}
		}

		return ways[N];
	}

	private long NUsingL1OrLess( int N, int L1 ) {
		long[] ways = new long[ N + 1 ];
		ways[0] = 1;

		for ( int denom = 1; denom <= L1; ++denom ) {
			for ( int amount = 0; amount <= N; ++amount ) {
				if ( denom + amount <= N ) {
					ways[denom + amount] += ways[amount];
				}
			}
		}

		return ways[N];
	}

	private int[] getArgs( String line ) {
		StringTokenizer tokes = new StringTokenizer( line );
		int[] args = new int[ tokes.countTokens() ];

		for ( int i = 0; i < args.length; ++i ) {
			args[i] = Integer.parseInt( tokes.nextToken() );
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
