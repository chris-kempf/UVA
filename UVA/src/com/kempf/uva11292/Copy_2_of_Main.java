package com.kempf.uva11292;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Copy_2_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int heads;
		int numKnights;
		PriorityQueue<Integer> knightQ = new PriorityQueue<Integer>( 20000, new GreaterThanComparator() );
		PriorityQueue<Integer> dragonQ = new PriorityQueue<Integer>( 20000, new GreaterThanComparator() );

		while ( true ) {
			knightQ.clear();
			dragonQ.clear();
			heads = reader.nextInt();
			numKnights = reader.nextInt();

			if ( heads == 0 && numKnights == 0 ) {
				break;
			}

			for ( int i = 0; i < heads; ++i ) {
				dragonQ.add( reader.nextInt() );
			}
			for ( int i = 0; i < numKnights; ++i ) {
				knightQ.add( reader.nextInt() );
			}

			long cost = 0;
			boolean dragonLives = false;

			while ( !dragonQ.isEmpty() ) {
				int nextHead = dragonQ.remove();

				int nextKnight = -1;
				while ( !knightQ.isEmpty() && knightQ.peek() >= nextHead ) {
					nextKnight = knightQ.remove();

					if ( nextKnight == nextHead ) {
						break;
					}
				}

				if ( nextKnight == -1 ) {
					dragonLives = true;
					break;
				}

				cost += (long) nextKnight;
			}

			if ( dragonLives ) {
				System.out.println( "Loowater is doomed!" );
			} else {
				System.out.println( cost );
			}
		}
	}

	private static class GreaterThanComparator implements Comparator<Integer> {

		@Override
		public int compare( Integer o1, Integer o2 ) {
			return o2 - o1;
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
