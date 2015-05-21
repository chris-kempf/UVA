package com.kempf.uva10026;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		LinkedList<Job> jobs = new LinkedList<Job>();
		StringBuilder buffer = new StringBuilder( 1000 );

		for ( int i = 0; i < cases; ++i ) {
			jobs.clear();
			int N = reader.nextInt();

			for ( int j = 1; j <= N; ++j ) {
				jobs.add( new Job( j, reader.nextInt(), reader.nextInt() ) );
			}

			jobs = order( jobs );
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

	private LinkedList<Job> order( LinkedList<Job> jobs ) {
		LinkedList<Job> ordered = new LinkedList<Job>();
		int day = 1;

		while ( !jobs.isEmpty() ) {
			Job next = jobs.peek();
			int curPenalty = next.getPenalty( day );

			for ( Job job : jobs ) {
				int nextPenalty = job.getPenalty( day );

				if ( nextPenalty > curPenalty ) {
					next = job;
					curPenalty = nextPenalty;
				}
			}

			day += next.time;
			ordered.add( next );
			jobs.remove( next );
		}

		return ordered;
	}

	private static class Job {
		private int id;
		private int time;
		private int fine;

		public Job( int id, int time, int fine ) {
			this.id = id;
			this.time = time;
			this.fine = fine;
		}

		public int getPenalty( int day ) {
			return ( day + time ) * fine;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
