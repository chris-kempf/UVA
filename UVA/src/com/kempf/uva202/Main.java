package com.kempf.uva202;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private StringBuilder repeats = new StringBuilder( 128 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int num = reader.nextInt();

			if ( num == -1 ) {
				break;
			}

			int denom = reader.nextInt();
			buffer.append( num ).append( '/' ).append( denom ).append( " = " );
			int leading = num / denom;
			int[] quotient = new int[ 100 ];
			int rem = num % denom;
			repeats.setLength( 0 );

			for ( int i = 0; i < 100; ++i ) {
				rem *= 10;
				quotient[i] = rem / denom;
				repeats.append( quotient[i] );
				rem -= quotient[i] * denom;
			}

			findRepeat( leading );
		}

		System.out.print( buffer );
	}

	private void findRepeat( int leading ) {
		int repeatStart = 0;
		int repeatLen = 50;
		String reps = repeats.toString();
		boolean found = false;

		for ( int len = 1; len <= 50 && !found; ++len ) {
			for ( int startIdx = 0; startIdx < 50 - len && !found; ++startIdx ) {
				String rep = reps.substring( startIdx, startIdx + len );
				boolean gotOne = true;
				int idx = startIdx;

				while ( idx < 50 ) {
					if ( reps.indexOf( rep, idx ) != idx ) {
						gotOne = false;
						break;
					}

					idx += len;
				}

				if ( gotOne ) {
					repeatStart = startIdx;
					repeatLen = len;
					found = true;
				}
			}
		}

		buffer.append( leading ).append( '.' );
		if ( found ) {
			for ( int i = 0; i < repeatStart; ++i ) {
				buffer.append( reps.charAt( i ) );
			}

			buffer.append( '(' );
			int ap = 0;
			while ( ap < repeatLen ) {
				buffer.append( reps.charAt( ap + repeatStart ) );
				++ap;
			}

			buffer.append( '\n' );
		} else {

		}

		buffer.append( leading ).append( '.' );
		buffer.append( '\n' );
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
