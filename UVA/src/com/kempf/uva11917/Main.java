package com.kempf.uva11917;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Map<String, Integer> sMap = new HashMap<String, Integer>();

		for ( int i = 1; i <= cases; ++i ) {
			sMap.clear();
			int s = reader.nextInt();

			for ( int j = 0; j < s; ++j ) {
				sMap.put( reader.next(), reader.nextInt() );
			}

			int D = reader.nextInt();
			String subjectDue = reader.next();
			Integer finishes = sMap.get( subjectDue );

			if ( finishes == null ) {
				finishes = Integer.MAX_VALUE;
			}

			if ( finishes <= D ) {
				System.out.println( String.format( "Case %d: Yesss", i ) );
			} else if ( finishes <= D + 5 ) {
				System.out.println( String.format( "Case %d: Late", i ) );
			} else {
				System.out.println( String.format( "Case %d: Do your own homework!", i ) );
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
