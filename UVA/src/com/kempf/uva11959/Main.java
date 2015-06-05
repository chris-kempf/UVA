package com.kempf.uva11959;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			String die1 = reader.next();
			String die2 = reader.next();

			Set<String> rotations = new Die( die1 ).rotations();
			boolean same = rotations.contains( new Die( die2 ).desc );

			System.out.println( same ? "Equal" : "Not Equal" );
		}
	}

	private static class Die {
		private static int[] transIdx = new int[] { 0, 2, 3, 5, 4, 1 };
		private static int[][] rotDescs = new int[][] { new int[] { 1, 3, 5, 2, 4, 6 }, new int[] { 1, 5, 4, 3, 2, 6 },
				new int[] { 1, 4, 2, 5, 3, 6 }, new int[] { 1, 2, 3, 4, 5, 6 }, new int[] { 2, 6, 3, 4, 1, 5 }, new int[] { 2, 3, 1, 6, 4, 5 },
				new int[] { 2, 1, 4, 3, 6, 5 }, new int[] { 2, 4, 6, 1, 3, 5 }, new int[] { 3, 2, 6, 1, 5, 4 }, new int[] { 3, 6, 5, 2, 1, 4 },
				new int[] { 3, 5, 1, 6, 2, 4 }, new int[] { 3, 1, 2, 5, 6, 4 }, new int[] { 4, 6, 2, 5, 1, 3 }, new int[] { 4, 2, 1, 6, 5, 3 },
				new int[] { 4, 1, 5, 2, 6, 3 }, new int[] { 4, 5, 6, 1, 2, 3 }, new int[] { 5, 6, 4, 3, 1, 2 }, new int[] { 5, 4, 1, 6, 3, 2 },
				new int[] { 5, 1, 3, 4, 6, 2 }, new int[] { 5, 3, 6, 1, 4, 2 }, new int[] { 6, 3, 2, 5, 4, 1 }, new int[] { 6, 2, 4, 3, 5, 1 },
				new int[] { 6, 4, 5, 2, 3, 1 }, new int[] { 6, 5, 3, 4, 2, 1 } };

		private String desc;

		public Die( String originalDesc ) {
			StringBuilder buffer = new StringBuilder( 6 );

			for ( int idx : transIdx ) {
				buffer.append( originalDesc.charAt( idx ) );
			}

			desc = buffer.toString();
		}

		public Set<String> rotations() {
			Set<String> rots = new HashSet<String>();
			rots.add( desc );
			StringBuilder buffer = new StringBuilder( 6 );

			for ( int i = 0; i < rotDescs.length; ++i ) {
				buffer.setLength( 0 );

				for ( int j = 0; j < rotDescs[i].length; ++j ) {
					buffer.append( desc.charAt( rotDescs[i][j] - 1 ) );
				}

				rots.add( buffer.toString() );
			}

			return rots;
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
