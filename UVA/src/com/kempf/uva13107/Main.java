package com.kempf.uva13107;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 100000 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String ad;

		while ( ( ad = reader.readln() ) != null ) {
			if ( "-1".equals( ad ) ) {
				break;
			}

			new Translator().translate( ad.trim().toCharArray(), buffer );
		}

		System.out.print( buffer );
	}

	private static class Translator {
		private static final int[] subs;

		static {
			subs = new int[ 27 ];
			subs[2] = 5;
			subs[5] = 2;
			subs[6] = 9;
			subs[9] = 6;
			subs[12] = 15;
			subs[15] = 12;
			subs[16] = 19;
			subs[19] = 16;
			subs[20] = 50;
			subs[21] = 51;
			subs[22] = 55;
			subs[23] = 53;
			subs[24] = 54;
			subs[25] = 52;
			subs[26] = 59;
		}

		private int[] trans = new int[ 26 ];
		private int id = 1;

		public void translate( char[] ad, StringBuilder buffer ) {
			for ( int i = 0; i < ad.length; ++i ) {
				buffer.append( translate( ad[i] ) );
			}

			buffer.append( '\n' );
		}

		private int translate( char c ) {
			int t = trans[c - 'a'];

			if ( t == 0 ) {
				trans[c - 'a'] = id++;
				t = trans[c - 'a'];
			}

			if ( subs[t] != 0 ) {
				return subs[t];
			}

			return t;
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
