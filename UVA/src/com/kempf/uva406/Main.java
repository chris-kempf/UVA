package com.kempf.uva406;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Integer> ps = primesToN( 3000 );
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			int N = reader.nextInt();

			if ( N == -1 ) {
				break;
			}

			int C = reader.nextInt();

			buffer.append( N ).append( ' ' ).append( C ).append( ":" );
			int endIdx = 0;
			while ( ps.get( endIdx ) < N ) {
				++endIdx;
			}

			if ( ps.get( endIdx ) > N ) {
				--endIdx;
			}
			int len = endIdx + 1;

			if ( len % 2 == 0 ) {
				int numsInRange = C * 2;
				int startIdx = len / 2 - C;
				appendNums( buffer, ps, startIdx, startIdx + numsInRange, len );
			} else {
				int numsInRange = C * 2 - 1;
				int startIdx = len / 2 - ( C - 1 );
				appendNums( buffer, ps, startIdx, startIdx + numsInRange, len );
			}

			buffer.append( '\n' );
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void appendNums( StringBuilder buffer, List<Integer> ps, int startIdx, int endIdx, int len ) {
		for ( int i = startIdx; i < endIdx; ++i ) {
			if ( i >= 0 && i < len ) {
				buffer.append( ' ' ).append( ps.get( i ) );
			}
		}
	}

	private List<Integer> primesToN( int N ) {
		List<Integer> primes = new ArrayList<Integer>();
		primes.add( 1 );
		int[] sieve = new int[ N ];
		int limit = (int) Math.sqrt( N );

		for ( int i = 2; i < limit; ++i ) {
			for ( int j = i + i; j < N; j += i ) {
				sieve[j] = 1;
			}
		}

		for ( int i = 2; i < sieve.length; ++i ) {
			if ( sieve[i] == 0 ) {
				primes.add( i );
			}
		}

		return primes;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
