package com.kempf.uva12243;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String sentence;
		StringBuilder buffer = new StringBuilder( 1024 );
		StringBuilder word = new StringBuilder( 64 );

		while ( ( sentence = reader.readln() ) != null ) {
			if ( "*".equals( sentence ) ) {
				break;
			}

			tautogram( sentence, buffer, word );
		}

		System.out.print( buffer );
	}

	private void tautogram( String line, StringBuilder buffer, StringBuilder word ) {
		List<String> words = words( line.toUpperCase().toCharArray(), word );
		char taut = words.get( 0 ).charAt( 0 );
		boolean isTaut = true;

		for ( int i = 1, lim = words.size(); i < lim; ++i ) {
			if ( words.get( i ).charAt( 0 ) != taut ) {
				isTaut = false;
				break;
			}
		}

		buffer.append( isTaut ? 'Y' : 'N' ).append( '\n' );
	}

	private List<String> words( char[] line, StringBuilder word ) {
		List<String> words = new ArrayList<String>();
		word.setLength( 0 );

		for ( int i = 0; i < line.length; ++i ) {
			if ( line[i] >= 'A' && line[i] <= 'Z' ) {
				word.append( line[i] );
			} else {
				if ( word.length() > 0 ) {
					words.add( word.toString() );
					word.setLength( 0 );
				}
			}
		}

		if ( word.length() > 0 ) {
			words.add( word.toString() );
		}

		return words;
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
