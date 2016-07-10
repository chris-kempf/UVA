package com.kempf.algo.worldcode.dojo.anotherclockproblem;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String time = reader.readln().trim();
		boolean am = time.endsWith( "AM" );
		time = time.substring( 0, 8 );

		String[] comps = time.split( ":" );
		if ( am ) {
			if ( comps[0].equals( "12" ) ) {
				buffer.append( "00:" ).append( comps[1] ).append( ':' ).append( comps[2] ).append( '\n' );
			} else {
				buffer.append( time ).append( '\n' );
			}
		} else {
			if ( comps[0].equals( "12" ) ) {
				buffer.append( time ).append( '\n' );
			} else {
				buffer.append( 12 + Integer.parseInt( comps[0] ) ).append( ':' ).append( comps[1] ).append( ':' ).append( comps[2] ).append( '\n' );
			}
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
