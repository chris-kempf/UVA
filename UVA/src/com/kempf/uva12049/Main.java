package com.kempf.uva12049;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Map<Integer, Integer> one = new HashMap<Integer, Integer>();
		Map<Integer, Integer> two = new HashMap<Integer, Integer>();
		StringBuilder buffer = new StringBuilder( 4096 );

		for ( int i = 0; i < cases; ++i ) {
			int listOneSz = reader.nextInt();
			int listTwoSz = reader.nextInt();

			loadMap( one, listOneSz, reader );
			loadMap( two, listTwoSz, reader );

			buffer.append( getNumElementsToRemove( one, two ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void loadMap( Map<Integer, Integer> map, int els, InputReader reader ) throws IOException {
		map.clear();

		for ( int j = 0; j < els; ++j ) {
			int next = reader.nextInt();
			Integer c = map.get( next );

			if ( c == null ) {
				c = 0;
			}

			++c;
			map.put( next, c );
		}
	}

	private int getNumElementsToRemove( Map<Integer, Integer> one, Map<Integer, Integer> two ) {
		return inOneNotInOther( one, two, false ) + inOneNotInOther( two, one, true );
	}

	private int inOneNotInOther( Map<Integer, Integer> one, Map<Integer, Integer> two, boolean onlyEmpties ) {
		int count = 0;

		for ( Integer key : one.keySet() ) {
			Integer c1 = one.get( key );
			Integer c2 = two.get( key );

			if ( c2 == null ) {
				c2 = 0;
			}

			if ( c1 != 0 && c2 != 0 && !onlyEmpties ) {
				count += Math.abs( c1 - c2 );
			} else if ( c2 == 0 ) {
				count += c1;
			}
		}

		return count;
	}

	static class InputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public InputReader( InputStream stream ) {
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
