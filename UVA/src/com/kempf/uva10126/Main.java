package com.kempf.uva10126;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Map<String, Integer> wordToCount = new TreeMap<String, Integer>();
		StringBuilder wordBuffer = new StringBuilder( 256 );
		StringBuilder ansBuffer = new StringBuilder( 16384 );
		boolean first = true;

		while ( true ) {
			wordToCount.clear();
			int N = reader.nextInt();

			if ( N == -1 ) {
				break;
			}

			if ( !first ) {
				ansBuffer.append( '\n' );
			}

			String line;
			while ( ( line = reader.readln() ) != null ) {
				if ( "EndOfText".equals( line ) ) {
					appendZipf( N, wordToCount, ansBuffer );
					break;
				} else {
					processWords( line.toLowerCase(), wordToCount, wordBuffer );
				}
			}

			first = false;
		}

		System.out.print( ansBuffer );
	}

	private void appendZipf( int count, Map<String, Integer> wordToCount, StringBuilder ansBuffer ) {
		List<String> ws = new ArrayList<String>();

		for ( String key : wordToCount.keySet() ) {
			if ( wordToCount.get( key ) == count ) {
				ws.add( key );
			}
		}

		if ( ws.size() == 0 ) {
			ansBuffer.append( "There is no such word.\n" );
		}

		Collections.sort( ws );
		for ( String s : ws ) {
			ansBuffer.append( s ).append( '\n' );
		}
	}

	private void processWords( String line, Map<String, Integer> wordToCount, StringBuilder wordBuffer ) {
		wordBuffer.setLength( 0 );

		for ( char ch : line.toCharArray() ) {
			if ( ch >= 'a' && ch <= 'z' ) {
				wordBuffer.append( ch );
			} else {
				processBuffer( wordToCount, wordBuffer );
			}
		}

		processBuffer( wordToCount, wordBuffer );
	}

	private void processBuffer( Map<String, Integer> wordToCount, StringBuilder wordBuffer ) {
		if ( wordBuffer.length() == 0 ) {
			return;
		}

		String w = wordBuffer.toString();
		Integer c = wordToCount.get( w );

		if ( c == null ) {
			c = 0;
		}

		wordToCount.put( w, c + 1 );
		wordBuffer.setLength( 0 );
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
