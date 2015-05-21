package com.kempf.uva10026;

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
		int cases = reader.nextInt();
		List<Job> jobs = new ArrayList<Job>();
		StringBuilder buffer = new StringBuilder( 1000 );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			jobs.clear();
			int N = reader.nextInt();

			for ( int j = 1; j <= N; ++j ) {
				jobs.add( new Job( j, reader.nextInt(), reader.nextInt() ) );
			}

			Collections.sort( jobs );
			buffer.setLength( 0 );

			for ( int j = 0, len = jobs.size(); j < len; ++j ) {
				buffer.append( jobs.get( j ).id );

				if ( j < len - 1 ) {
					buffer.append( ' ' );
				}
			}

			System.out.println( buffer );
		}
	}

	private static class Job implements Comparable<Job> {
		private int id;
		private double finePerUnitTime;

		public Job( int id, int time, int fine ) {
			this.id = id;

			finePerUnitTime = (double) fine / (double) time;
		}

		@Override
		public int compareTo( Job o ) {
			double dif = o.finePerUnitTime - finePerUnitTime;

			if ( Math.abs( dif ) < 10e-10 ) {
				return id - o.id;
			}

			return dif < 0 ? -1 : 1;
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
