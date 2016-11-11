package com.kempf.algo.worldcode.week25.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution3 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private long[] S;
	private boolean won;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		long pile = reader.nextLong();
		int numDivs = reader.nextInt();

		S = new long[ numDivs ];
		for ( int i = 0; i < numDivs; ++i ) {
			S[i] = reader.nextLong();
		}

		won = false;
		play( pile );

		buffer.append( won ? "First" : "Second" ).append( '\n' );
		System.out.print( buffer );
	}

	private void play( long num ) {
		Set<Long> p2 = new HashSet<Long>();
		p2.add( num );
		boolean p1 = true;

		while ( !p2.isEmpty() ) {
			Set<Long> next = new HashSet<Long>();

			for ( long n : p2 ) {
				for ( long s : S ) {
					if ( n % s == 0 && s % 2 == 0 ) {
						if ( n / s == 1 && p1 ) {
							won = true;
							return;
						}
						next.add( n / s );
					}
				}
			}

			if ( !next.isEmpty() ) {
				p1 = !p1;
			}

			p2 = next;
		}

		won = !p1;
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
		new Solution3().solve();
	}

}
