package com.kempf.uva1586;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static Map<Character, Double> weight;

	static {
		weight = new HashMap<Character, Double>();

		weight.put( 'C', 12.01 );
		weight.put( 'H', 1.008 );
		weight.put( 'O', 16.00 );
		weight.put( 'N', 14.01 );
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			String org = reader.next().toUpperCase();

			double molar = 0.0;
			for ( int j = 0, len = org.length(); j < len; ++j ) {
				char atom = org.charAt( j );

				if ( j + 1 < len && Character.isDigit( org.charAt( j + 1 ) ) ) {
					if ( j + 2 < len && Character.isDigit( org.charAt( j + 2 ) ) ) {
						molar += weight.get( atom ) * ( ( org.charAt( j + 1 ) - '0' ) * 10 + org.charAt( j + 2 ) - '0' );
						j += 2;
					} else {
						molar += weight.get( atom ) * ( org.charAt( j + 1 ) - '0' );
						++j;
					}
				} else {
					molar += weight.get( atom );
				}
			}

			buffer.append( String.format( "%.3f\n", molar ) );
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
