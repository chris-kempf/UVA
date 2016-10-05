package com.kempf.uva13086;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final long MOD = 1000007;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private long I;
	private long SI;
	private long P;
	private long Q;
	private long R;
	private long X;
	private long Y;
	private long Z;
	private boolean[] smalls;
	private long[] populations;
	private long smallestNonSmallIdx;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int t = 0; t < cases; ++t ) {
			I = reader.nextInt();
			SI = reader.nextInt();

			P = reader.nextInt();
			Q = reader.nextInt();
			R = reader.nextInt();

			X = reader.nextInt();
			Y = reader.nextInt();
			Z = reader.nextInt();

			initSmalls();
			initPopulations();
			long gold = 0;

			for ( int i = 1; i <= I; ++i ) {
				if ( i != smallestNonSmallIdx ) {
					gold += populations[i] * populations[(int) smallestNonSmallIdx];
				}
			}

			buffer.append( "Case " ).append( t + 1 ).append( ": " ).append( gold ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void initPopulations() {
		populations = new long[ (int) ( I + 1 ) ];
		long smallestNonSmall = Long.MAX_VALUE;

		for ( int i = 1; i <= I; ++i ) {
			long ai = ( ( P * i * i ) + ( Q * i ) + R ) % MOD;
			populations[i] = ai;

			if ( !smalls[i] && populations[i] < smallestNonSmall ) {
				smallestNonSmall = populations[i];
				smallestNonSmallIdx = i;
			}
		}
	}

	private void initSmalls() {
		smalls = new boolean[ (int) ( I + 1 ) ];

		for ( int i = 1; i <= SI; ++i ) {
			smalls[(int) ( ( ( X * i * i ) + ( Y * i ) + Z ) % I + 1 )] = true;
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
		new Main().solve();
	}

}
