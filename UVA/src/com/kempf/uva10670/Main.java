package com.kempf.uva10670;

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
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Agency> ags = new ArrayList<Agency>();
		StringBuilder buffer = new StringBuilder( 8192 );

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case " ).append( i ).append( '\n' );
			ags.clear();
			int start = reader.nextInt();
			int end = reader.nextInt();
			int na = reader.nextInt();

			for ( int j = 0; j < na; ++j ) {
				ags.add( new Agency( reader.readln().trim(), start, end ) );
			}

			Collections.sort( ags );
			for ( Agency a : ags ) {
				buffer.append( a.name ).append( ' ' ).append( a.minCost ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class Agency implements Comparable<Agency> {
		private String name;
		private int minCost;

		public Agency( String agency, int start, int end ) {
			String[] cs = agency.split( ":" );
			name = cs[0];
			String[] ab = cs[1].split( "," );
			calcMinCost( Integer.parseInt( ab[0] ), Integer.parseInt( ab[1] ), start, end );
		}

		private void calcMinCost( int A, int B, int start, int end ) {
			int cost = 0;

			while ( start > end ) {
				int rem = start % 2;
				start /= 2;
				int costByOne = ( start + rem ) * A;

				if ( start < end ) {
					costByOne -= ( Math.abs( start - end ) * A );
					cost += costByOne;
				} else if ( B < costByOne ) {
					cost += B;
				} else {
					cost += costByOne;
				}
			}

			minCost = cost;
		}

		@Override
		public int compareTo( Agency o ) {
			int dif = minCost - o.minCost;

			if ( dif != 0 ) {
				return dif;
			}

			return name.compareTo( o.name );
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
