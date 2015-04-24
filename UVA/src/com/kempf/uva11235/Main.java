package com.kempf.uva11235;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeMap;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int n;
		TreeMap<Integer, Integer> keyToOcc = new TreeMap<Integer, Integer>();

		while ( ( n = reader.nextInt() ) != 0 ) {
			keyToOcc.clear();
			int q = reader.nextInt();

			int max = buildMap( keyToOcc, n, reader );
			processQs( keyToOcc, q, reader, max );
		}
	}

	private void processQs( TreeMap<Integer, Integer> keyToOcc, int q, InputReader reader, int max ) {
		StringBuilder buffer = new StringBuilder( 16000 );

		for ( int k = 0; k < q; ++k ) {
			int maxOcc = 0;

			for ( int occ : keyToOcc.subMap( reader.nextInt(), true, reader.nextInt(), true ).values() ) {
				if ( occ > maxOcc ) {
					maxOcc = occ;
				}

				if ( maxOcc == max ) {
					break;
				}
			}

			buffer.append( maxOcc ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int buildMap( TreeMap<Integer, Integer> keyToOcc, int n, InputReader reader ) {
		int maxOcc = 0;

		for ( int i = 0; i < n; ++i ) {
			int key = reader.nextInt();
			Integer occ = keyToOcc.get( key );

			if ( occ == null ) {
				occ = 0;
			}

			++occ;
			if ( occ > maxOcc ) {
				maxOcc = occ;
			}

			keyToOcc.put( key, occ );
		}

		return maxOcc;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
