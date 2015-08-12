package com.kempf.uva11100;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int N;
		List<Luggage> luggage = new ArrayList<Luggage>( 10000 );
		Luggage placeHolder = new Luggage( 10 );

		while ( ( N = reader.nextInt() ) != 0 ) {
			for ( int i = 0; i < N; ++i ) {
				luggage.add( new Luggage( reader.nextInt() ) );
			}

			Collections.sort( luggage );
			while ( true ) {
				Luggage first = luggage.get( 0 );
				placeHolder.size = first.size + 1;
				int idx = Collections.binarySearch( luggage, placeHolder );

				if ( idx > 0 ) {
					luggage.get( idx ).combine( first );
					luggage.remove( 0 );
				} else {
					idx = -idx - 1;

					if ( idx < luggage.size() ) {
						luggage.get( idx ).combine( first );
						luggage.remove( 0 );
					} else {
						break;
					}
				}
			}

			System.out.println( luggage.size() );
		}
	}

	private static class Luggage implements Comparable<Luggage> {
		private int size;
		private ResizingIntArray pieces;

		public Luggage( int size ) {
			this.size = size;
			pieces = new ResizingIntArray( 16 );
			pieces.add( size );
		}

		public void combine( Luggage other ) {
			for ( int i = 0; i < other.pieces.size(); ++i ) {
				pieces.add( other.pieces.get( i ) );
			}
		}

		@Override
		public int compareTo( Luggage o ) {
			return size - o.size;
		}
	}

	private static class ResizingIntArray {
		private static final int DEFAULT_SZ = 32;

		private int[] array;
		private int sz;

		public ResizingIntArray() {
			this( DEFAULT_SZ );
		}

		public ResizingIntArray( int size ) {
			array = new int[ size ];
		}

		public void add( int i ) {
			if ( sz == array.length ) {
				doubleBacking();
			}

			array[sz++] = i;
		}

		public int size() {
			return sz;
		}

		public int get( int idx ) {
			return array[idx];
		}

		private void doubleBacking() {
			int[] doubled = new int[ array.length * 2 ];
			System.arraycopy( array, 0, doubled, 0, array.length );
			array = doubled;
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
