package com.kempf.uva11475;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Copy_2_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String pal;
		StringBuilder buffer = new StringBuilder( 100000 );

		while ( ( pal = reader.readln() ) != null ) {
			buffer.setLength( 0 );
			char[] palc = pal.toLowerCase().toCharArray();
			int start = padToPal( palc );
			buffer.append( pal );

			if ( start > 0 ) {
				for ( int i = start - 1; i >= 0; --i ) {
					buffer.append( pal.charAt( i ) );
				}
			}

			System.out.println( buffer );
		}
	}

	private int padToPal( char[] palc ) {
		for ( int start = 0; start < palc.length; ++start ) {
			if ( isPal( start, palc ) ) {
				return start;
			}
		}

		return palc.length - 1;
	}

	private boolean isPal( int start, char[] palc ) {
		int end = palc.length - 1;
		//		int lim = start + ( palc.length - start ) / 2;

		int lim = palc.length / 2;

		for ( int i = start; i <= lim; ++i ) {
			if ( palc[i] != palc[end - i] ) {
				return false;
			}
		}

		return true;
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
