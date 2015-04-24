package com.kempf.uva12015;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int cases = Integer.parseInt( Main.readln().trim() );
		SearchResult[] results = new SearchResult[ 10 ];

		for ( int i = 1; i <= cases; ++i ) {
			System.out.println( String.format( "Case #%d:", i ) );

			for ( int j = 0; j < 10; ++j ) {
				String[] res = Main.readln().split( " " );
				results[j] = new SearchResult( res[0], Integer.parseInt( res[1].trim() ), j );
			}

			Arrays.sort( results );
			int winnerRank = results[0].rank;

			for ( int j = 0; j < 10 && results[j].rank == winnerRank; ++j ) {
				System.out.println( results[j].url );
			}
		}
	}

	private static class SearchResult implements Comparable<SearchResult> {
		private String url;
		private int rank;
		private int id;

		public SearchResult( String url, int rank, int id ) {
			this.url = url;
			this.rank = rank;
			this.id = id;
		}

		@Override
		public int compareTo( SearchResult o ) {
			int dif = o.rank - rank;

			if ( dif != 0 ) {
				return dif;
			}

			return id - o.id;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
