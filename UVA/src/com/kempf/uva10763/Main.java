package com.kempf.uva10763;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int n;
		LocationCounter from = new LocationCounter();
		LocationCounter to = new LocationCounter();

		while ( ( n = reader.nextInt() ) != 0 ) {
			from.clear();
			to.clear();

			for ( int i = 0; i < n; ++i ) {
				from.inc( reader.nextInt() );
				to.inc( reader.nextInt() );
			}

			exchange( from, to );
		}
	}

	private void exchange( LocationCounter from, LocationCounter to ) {
		Set<Integer> locs = new HashSet<Integer>( from.idToCount.keySet() );
		locs.addAll( to.idToCount.keySet() );
		boolean xed = true;

		for ( int loc : locs ) {
			if ( from.getCountForId( loc ) != to.getCountForId( loc ) ) {
				xed = false;
				break;
			}
		}

		System.out.println( xed ? "YES" : "NO" );
	}

	protected static class LocationCounter {
		private Map<Integer, Integer> idToCount = new HashMap<Integer, Integer>();

		public void clear() {
			idToCount.clear();
		}

		public int getCountForId( int id ) {
			Integer count = idToCount.get( id );

			if ( count == null ) {
				return 0;
			}

			return count;
		}

		public void inc( int id ) {
			int count = getCountForId( id );
			++count;
			idToCount.put( id, count );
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
