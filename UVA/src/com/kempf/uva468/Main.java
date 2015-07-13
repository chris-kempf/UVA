package com.kempf.uva468;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 1024 );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			decrypt( reader.next(), reader.next(), buffer );
		}
	}

	private void decrypt( String plain, String enc, StringBuilder buffer ) {
		buffer.setLength( 0 );
		Map<Character, Character> cipher = cipher( plain.length(), enc.length(), count( plain ), count( enc ) );

		for ( char encC : enc.toCharArray() ) {
			buffer.append( cipher.get( encC ) );
		}

		System.out.println( buffer );
	}

	private Map<Character, Character> cipher( int lenP, int lenC, Map<Character, Integer> plainC, Map<Character, Integer> encC ) {
		Map<Character, Character> cipher = new HashMap<Character, Character>();
		List<RelFreq> pf = freqs( plainC, lenP );
		List<RelFreq> ef = freqs( encC, lenC );
		int lim = Math.min( pf.size(), ef.size() );

		for ( int i = 0; i < lim; ++i ) {
			cipher.put( ef.get( i ).c, pf.get( i ).c );
		}

		return cipher;
	}

	private List<RelFreq> freqs( Map<Character, Integer> dic, int len ) {
		List<RelFreq> freqs = new ArrayList<RelFreq>();

		for ( char ch : dic.keySet() ) {
			int count = dic.get( ch );
			double freq = (double) count / (double) len;
			freqs.add( new RelFreq( freq, ch ) );
		}

		Collections.sort( freqs );
		return freqs;
	}

	private Map<Character, Integer> count( String str ) {
		Map<Character, Integer> charToOcc = new HashMap<Character, Integer>();

		for ( char ch : str.toCharArray() ) {
			Integer c = charToOcc.get( ch );

			if ( c == null ) {
				c = 0;
			}

			++c;
			charToOcc.put( ch, c );
		}

		return charToOcc;
	}

	private static class RelFreq implements Comparable<RelFreq> {
		private double occP;
		private char c;

		public RelFreq( double occP, char c ) {
			this.occP = occP;
			this.c = c;
		}

		@Override
		public int compareTo( RelFreq o ) {
			double dif = o.occP - occP;

			if ( dif >= 0.0 ) {
				return 1;
			} else {
				return -1;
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
