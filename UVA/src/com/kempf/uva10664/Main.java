package com.kempf.uva10664;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] scs = new int[ 20 ];

		for ( int i = 0; i < cases; ++i ) {
			int n = read( reader.readln(), scs );
			System.out.println( canPartitionEvenly( n, scs ) ? "YES" : "NO" );
		}
	}

	private boolean canPartitionEvenly( int n, int[] scs ) {
		int totalLuggageWeight = sum( n, scs );

		if ( n == 1 || totalLuggageWeight % 2 != 0 ) {
			return false;
		}

		boolean[][] partitions = new boolean[ totalLuggageWeight / 2 + 1 ][ n + 1 ];
		for ( int i = 0; i < n + 1; ++i ) {
			partitions[0][i] = true;
		}

		for ( int i = 1; i <= totalLuggageWeight / 2; i++ ) {
			for ( int j = 1; j <= n; j++ ) {
				if ( scs[j - 1] <= i ) {
					partitions[i][j] = partitions[i][j - 1] || partitions[i - scs[j - 1]][j - 1];
				} else {
					partitions[i][j] = partitions[i][j - 1];
				}
			}
		}

		return partitions[totalLuggageWeight / 2][n];
	}

	public boolean balancePartition( int n, int[] S ) {
		int N = sum( n, S );
		boolean[][] P = new boolean[ N / 2 + 1 ][ n + 1 ];

		for ( int i = 0; i < n + 1; i++ )
			P[0][i] = true;

		for ( int i = 1; i <= N / 2; i++ )
			for ( int j = 1; j <= n; j++ )
				if ( S[j - 1] <= i )
					P[i][j] = P[i][j - 1] || P[i - S[j - 1]][j - 1];
				else
					P[i][j] = P[i][j - 1];

		return P[N / 2][n];
	}

	private int sum( int n, int[] scs ) {
		int luggage = 0;

		for ( int i = 0; i < n; ++i ) {
			luggage += scs[i];
		}

		return luggage;
	}

	private int read( String luggage, int[] scs ) {
		StringTokenizer toke = new StringTokenizer( luggage );
		int idx = 0;

		while ( toke.hasMoreTokens() ) {
			scs[idx++] = Integer.parseInt( toke.nextToken() );
		}

		return idx;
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
