package com.kempf.algo.worldcode.dojo.primes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private static List<Long> ps;
	private static long[] mults;

	static {
		ps = new ArrayList<Long>();

		boolean[] sieve = new boolean[ 100000 ];
		Arrays.fill( sieve, true );
		int lim = (int) Math.ceil( Math.sqrt( 100000 ) );
		for ( int i = 2; i <= lim; ++i ) {
			for ( int p = i + i; p < 100000; p += i ) {
				sieve[p] = false;
			}
		}

		for ( int i = 2; i < sieve.length; ++i ) {
			if ( sieve[i] ) {
				ps.add( (long) i );
			}
		}

		mults = new long[ ps.size() ];
		Arrays.fill( mults, Long.MAX_VALUE );
		mults[0] = 1;
		for ( int i = 1; i <= ps.size(); ++i ) {
			mults[i] = mults[i - 1] * ps.get( i - 1 );
			if ( mults[i] < 0 ) {
				mults[i] = Long.MAX_VALUE;
				break;
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			long N = reader.nextLong();
			int ct = 0;

			for ( int j = 1; j < mults.length; ++j ) {
				if ( mults[j] <= N ) {
					++ct;
				} else {
					break;
				}
			}

			buffer.append( ct ).append( '\n' );
		}

		System.out.print( buffer );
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
		new Solution().solve();
	}

}
