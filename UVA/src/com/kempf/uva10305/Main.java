package com.kempf.uva10305;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int n = reader.nextInt();
			int m = reader.nextInt();

			if ( n == 0 && m == 0 ) {
				break;
			}

			int[] inDegrees = new int[ n ];
			Order[] orders = new Order[ m ];

			for ( int i = 0; i < m; ++i ) {
				orders[i] = new Order( reader );
				++inDegrees[orders[i].secondTaskId];
			}

			calcPartialOrdering( n, inDegrees, orders );
		}
	}

	private void calcPartialOrdering( int n, int[] inDegrees, Order[] orders ) {
		List<Integer> tasks = new ArrayList<Integer>( n );
		pluckZeros( n, inDegrees, tasks, orders );

		while ( true ) {
			int minInDegrees = Integer.MAX_VALUE;

			for ( int i = 0; i < n; ++i ) {
				if ( inDegrees[i] != -1 && inDegrees[i] < minInDegrees ) {
					minInDegrees = inDegrees[i];
				}
			}

			if ( minInDegrees == Integer.MAX_VALUE ) {
				break;
			}

			for ( Order order : orders ) {
				if ( inDegrees[order.secondTaskId] == minInDegrees && inDegrees[order.firstTaskId] <= 0 ) {
					--inDegrees[order.secondTaskId];
					break;
				}
			}

			pluckZeros( n, inDegrees, tasks, orders );
		}

		print( tasks );
	}

	private void print( List<Integer> tasks ) {
		StringBuilder buffer = new StringBuilder( 1024 );

		for ( int task : tasks ) {
			buffer.append( task ).append( ' ' );
		}

		System.out.println( buffer.toString().trim() );
	}

	private void pluckZeros( int n, int[] inDegrees, List<Integer> tasks, Order[] orders ) {
		for ( int i = 0; i < n; ++i ) {
			if ( inDegrees[i] == 0 ) {
				tasks.add( i + 1 );
				inDegrees[i] = -1;
				decrementInDegreesForCompletedTask( i, inDegrees, orders );
				i = -1;
			}
		}
	}

	private void decrementInDegreesForCompletedTask( int idx, int[] inDegrees, Order[] orders ) {
		for ( int i = 0; i < orders.length; ++i ) {
			if ( orders[i].firstTaskId == idx ) {
				--inDegrees[orders[i].secondTaskId];
			}
		}
	}

	private static class Order {
		private int firstTaskId;
		private int secondTaskId;

		public Order( InputReader reader ) {
			firstTaskId = reader.nextInt() - 1;
			secondTaskId = reader.nextInt() - 1;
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
