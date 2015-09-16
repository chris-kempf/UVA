package com.kempf.uva10567;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	@SuppressWarnings("rawtypes")
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List[] locs = locationsByState( reader );
		int q = reader.nextInt();

		for ( int i = 0; i < q; ++i ) {
			String target = reader.readln();
			int start = findNext( target.charAt( 0 ), locs, -1 );
			int cur = start;

			for ( int j = 1, lim = target.length(); j < lim && cur != -1; ++j ) {
				cur = findNext( target.charAt( j ), locs, cur );
			}

			if ( start != -1 && cur != -1 ) {
				buffer.append( "Matched " ).append( start ).append( ' ' ).append( cur ).append( '\n' );
			} else {
				buffer.append( "Not matched\n" );
			}
		}

		System.out.print( buffer );
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private int findNext( char ch, List[] locs, int startIdx ) {
		++startIdx;
		int idx = getIdx( ch );

		int location = Collections.binarySearch( locs[idx], startIdx );
		if ( location >= 0 ) {
			return (int) locs[idx].get( location );
		} else {
			location = -( location + 1 );

			if ( location >= locs[idx].size() || location < 0 ) {
				return -1;
			} else {
				return (int) locs[idx].get( location );
			}
		}
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private List[] locationsByState( InputReader reader ) throws IOException {
		List[] states = new List[ 52 ];
		for ( int i = 0; i < 52; ++i ) {
			states[i] = new ArrayList<Integer>();
		}

		String order = reader.readln();

		for ( int i = 0, lim = order.length(); i < lim; ++i ) {
			states[getIdx( order.charAt( i ) )].add( i );
		}

		return states;
	}

	private int getIdx( char c ) {
		if ( c >= 'A' && c <= 'Z' ) {
			return c - 'A';
		}

		if ( c >= 'a' && c <= 'z' ) {
			return c - 'a' + 26;
		}

		return -1;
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
