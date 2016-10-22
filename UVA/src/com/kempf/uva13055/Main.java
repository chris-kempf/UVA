package com.kempf.uva13055;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		Stack<String> dreams = new Stack<String>();

		for ( int n = 0; n < N; ++n ) {
			Ins ins = Ins.valueOf( reader.next() );

			switch ( ins ) {
				case Sleep :
					dreams.add( reader.next() );
					break;
				case Kick :
					if ( !dreams.isEmpty() ) {
						dreams.pop();
					}
					break;
				case Test :
					if ( !dreams.isEmpty() ) {
						buffer.append( dreams.peek() ).append( '\n' );
					} else {
						buffer.append( "Not in a dream\n" );
					}
			}
		}

		System.out.print( buffer );
	}

	private static enum Ins {
		Sleep, Test, Kick;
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
