package com.kempf.uva11660;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 8096 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int x1 = reader.nextInt();
			int term = reader.nextInt();
			int digitidx = reader.nextInt();

			if ( x1 == 0 && term == 0 && digitidx == 0 ) {
				break;
			}

			int termid = 1;
			String xstr = String.valueOf( x1 );
			while ( termid < term ) {
				aux.setLength( 0 );

				if ( xstr.length() == 1 ) {
					xstr = "1" + xstr;
					++termid;
				} else {
					char cur = xstr.charAt( 0 );
					int run = 1;

					for ( int i = 1, lim = xstr.length(); i < lim; ++i ) {
						if ( xstr.charAt( i ) != cur ) {
							aux.append( run ).append( cur );
							cur = xstr.charAt( i );
							run = 1;
						} else {
							++run;
						}

						if ( i == lim - 1 ) {
							aux.append( run ).append( cur );
						}
					}

					++termid;
					xstr = aux.toString();
					if ( xstr.length() > 1100 ) {
						xstr = xstr.substring( 0, 1100 );
					}
				}
			}

			buffer.append( xstr.charAt( digitidx - 1 ) ).append( '\n' );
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
