package com.kempf.uva11233;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	private static String cons = "bcdfghjklmnpqrstvwxz";

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int L = reader.nextInt();
		int N = reader.nextInt();

		Map<String, String> ir = new HashMap<String, String>();
		for ( int i = 0; i < L; ++i ) {
			ir.put( reader.next(), reader.next() );
		}

		StringBuilder buffer = new StringBuilder( 8096 );
		for ( int i = 0; i < N; ++i ) {
			buffer.append( plural( reader.next(), ir ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private String plural( String word, Map<String, String> ir ) {
		if ( ir.containsKey( word ) ) {
			return ir.get( word );
		}

		int len = word.length();
		char last = word.charAt( len - 1 );
		if ( len >= 2 ) {
			char pen = word.charAt( len - 2 );

			if ( last == 'y' && cons.indexOf( pen ) != -1 ) {
				return word.substring( 0, len - 1 ) + "ies";
			}

			if ( pen == 'c' && last == 'h' || pen == 's' && last == 'h' ) {
				return word + "es";
			}
		}

		if ( last == 'o' || last == 's' || last == 'x' ) {
			return word + "es";
		}

		return word + 's';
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
