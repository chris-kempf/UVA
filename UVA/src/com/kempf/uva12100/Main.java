package com.kempf.uva12100;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int jobs = reader.nextInt();
			int targetJob = reader.nextInt();
			Printer printer = new Printer( targetJob );

			for ( int j = 0; j < jobs; ++j ) {
				printer.addJob( new PrintJob( j, reader.nextInt() ) );
			}

			printer.print();
			System.out.println( printer.elapsed );
		}
	}

	private static class Printer {
		private int targetJob;
		private Queue<PrintJob> jobs = new LinkedList<PrintJob>();
		private int[] priorities = new int[ 10 ];
		private int elapsed;
		private int maxPriority;

		public Printer( int targetJob ) {
			this.targetJob = targetJob;
		}

		public void print() {
			while ( true ) {
				PrintJob job = jobs.remove();

				if ( maxPriority > job.priority ) {
					jobs.add( job );
				} else {
					++elapsed;

					if ( job.id == targetJob ) {
						break;
					}
					--priorities[job.priority];

					while ( priorities[maxPriority] == 0 ) {
						--maxPriority;
					}
				}
			}
		}

		public void addJob( PrintJob job ) {
			jobs.add( job );
			++priorities[job.priority];

			if ( job.priority > maxPriority ) {
				maxPriority = job.priority;
			}
		}
	}

	public static class PrintJob {
		private int id;
		private int priority;

		public PrintJob( int id, int priority ) {
			this.id = id;
			this.priority = priority;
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
