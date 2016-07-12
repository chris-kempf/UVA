package com.kempf.algo.worldcode.dojo.libfine;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int rd = reader.nextInt();
		int rm = reader.nextInt();
		int ry = reader.nextInt();

		int dd = reader.nextInt();
		int dm = reader.nextInt();
		int dy = reader.nextInt();

		if ( ry > dy ) {
			buffer.append( 10000 ).append( '\n' );
		} else if ( rm > dm && ry == dy ) {
			buffer.append( ( rm - dm ) * 500 ).append( '\n' );
		} else if ( rd > dd && rm == dm && ry == dy ) {
			buffer.append( ( rd - dd ) * 15 ).append( '\n' );
		} else {
			buffer.append( "0\n" );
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
