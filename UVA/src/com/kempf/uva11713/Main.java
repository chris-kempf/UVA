package com.kempf.uva11713;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final String VOW = "aeiou";

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();

		for ( int i = 0; i < N; ++i ) {
			String a = reader.next();
			String b = reader.next();

			if ( a.length() != b.length() ) {
				System.out.println( "No" );
			} else {
				int len = a.length();
				boolean subs = true;

				for ( int j = 0; j < len; ++j ) {
					char ac = a.charAt( j );
					char bc = b.charAt( j );
					boolean av = VOW.indexOf( ac ) != -1;
					boolean bv = VOW.indexOf( bc ) != -1;

					if ( av != bv ) {
						subs = false;
						break;
					}

					if ( !av && !bv && ac != bc ) {
						subs = false;
						break;
					}
				}

				System.out.println( subs ? "Yes" : "No" );
			}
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
