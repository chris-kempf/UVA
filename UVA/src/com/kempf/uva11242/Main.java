package com.kempf.uva11242;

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

		int[] fCluster = new int[ 10 ];
		int[] rCluster = new int[ 10 ];
		List<Drive> drives = new ArrayList<Drive>( 100 );
		int front;

		while ( ( front = reader.nextInt() ) != 0 ) {
			drives.clear();
			int rear = reader.nextInt();
			loadCluster( fCluster, front, reader );
			loadCluster( rCluster, rear, reader );

			for ( int i = 0; i < front; ++i ) {
				for ( int j = 0; j < rear; ++j ) {
					drives.add( new Drive( fCluster[i], rCluster[j] ) );
				}
			}

			Collections.sort( drives );
			double ratio = drives.get( 0 ).getRatio( drives.get( 1 ) );

			for ( int i = 1, limit = drives.size() - 1; i < limit; ++i ) {
				double cur = drives.get( i ).getRatio( drives.get( i + 1 ) );

				if ( cur > ratio ) {
					ratio = cur;
				}
			}
			
			System.out.println( String.format( "%.2f", ratio ) );
		}
	}

	private void loadCluster( int[] c, int count, InputReader reader ) {
		for ( int i = 0; i < count; ++i ) {
			c[i] = reader.nextInt();
		}
	}

	private static class Drive implements Comparable<Drive> {
		private int frontTeeth;
		private int backTeeth;
		private double spread;

		public Drive( int frontTeeth, int backTeeth ) {
			this.frontTeeth = frontTeeth;
			this.backTeeth = backTeeth;

			spread = (double) frontTeeth / (double) backTeeth;
		}

		public double getRatio( Drive o ) {
			return o.spread / spread;
		}

		@Override
		public int compareTo( Drive o ) {
			return Double.compare( spread, o.spread );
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
