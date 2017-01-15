package com.kempf.algo.worldcode.woc28.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution2 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private char[] aux = new char[ 1001 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			char[] s = reader.readln().trim().toCharArray();
			char[] sorted = new char[ s.length ];
			System.arraycopy( s, 0, sorted, 0, s.length );
			Arrays.sort( sorted );

			int rots = 0;
			for ( int i = 0; i < s.length; ++i ) {
				if ( s[i] != sorted[i] ) {
					++rots;
					rotate( i, sorted[i], s );
				}
			}

			buffer.append( rots ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void rotate( int i, char targ, char[] ar ) {
		int N = ar.length;

		while ( ar[i] != targ ) {
			System.arraycopy( ar, i, aux, i, N - i );

			ar[i] = aux[N - 1];
			for ( int j = i; j < N - 1; ++j ) {
				ar[j + 1] = aux[j];
			}
		}
	}

	protected static class Rotation {
		private char[] cs;
		private char[] targ;

		public Rotation( char[] cs, char[] targ ) {
			this.cs = cs;
			this.targ = targ;
		}
		
		public int rotations() {
			
			return 0;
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
		new Solution2().solve();
	}

}
