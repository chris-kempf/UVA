package com.kempf.uva11100;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 8096 );

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int N;

		Map<Integer, Integer> counts = new HashMap<Integer, Integer>();
		List<Integer> pieces = new ArrayList<Integer>( 10000 );
		boolean processedOne = false;

		while ( ( N = reader.nextInt() ) != 0 ) {
			if ( processedOne ) {
				buffer.append( '\n' );
			}

			counts.clear();
			pieces.clear();
			int maxCount = 0;
			int mostOccurringVal = 0;

			for ( int i = 0; i < N; ++i ) {
				int next = reader.nextInt();

				pieces.add( next );
				Integer count = counts.get( next );
				if ( count == null ) {
					count = 0;
				}

				++count;
				counts.put( next, count );

				if ( count > maxCount ) {
					maxCount = count;
					mostOccurringVal = next;
				}
			}

			Collections.sort( pieces );
			parcel( mostOccurringVal, maxCount, pieces );
			processedOne = true;
		}

		System.out.print( buffer );
	}

	private void parcel( int mostOccuringVal, int occs, List<Integer> pieces ) {
		Luggage[] lugs = init( occs );
		Integer most = new Integer( mostOccuringVal );

		for ( Luggage lug : lugs ) {
			lug.pieces.add( mostOccuringVal );
			pieces.remove( most );
		}

		for ( int i = 0, limit = pieces.size(); i < limit; ++i ) {
			lugs[i % occs].pieces.add( pieces.get( i ) );
		}

		output( lugs );
	}

	private void output( Luggage[] lugs ) {
		buffer.append( lugs.length ).append( '\n' );
		Arrays.sort( lugs );

		for ( Luggage lug : lugs ) {
			lug.sort();
			for ( int i = 0, limit = lug.pieces.size(); i < limit; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( lug.pieces.get( i ) );
			}

			buffer.append( '\n' );
		}
	}

	private Luggage[] init( int occs ) {
		Luggage[] lugs = new Luggage[ occs ];

		for ( int i = 0; i < occs; ++i ) {
			lugs[i] = new Luggage();
		}

		return lugs;
	}

	private static class Luggage implements Comparable<Luggage> {
		private List<Integer> pieces = new ArrayList<Integer>();

		public void sort() {
			Collections.sort( pieces );
		}

		@Override
		public int compareTo( Luggage o ) {
			return o.pieces.size() - pieces.size();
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
