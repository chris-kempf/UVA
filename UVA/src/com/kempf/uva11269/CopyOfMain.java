package com.kempf.uva11269;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			Task[] t = new Task[ N ];
			for ( int i = 0; i < N; ++i ) {
				t[i] = new Task( reader.nextInt() );
			}

			for ( int i = 0; i < N; ++i ) {
				t[i].gtime = reader.nextInt();
			}

			Arrays.sort( t );
			int stime = 0;
			int gtime = 0;
			for ( int i = 0; i < N; ++i ) {
				stime += t[i].stime;
				if ( gtime < stime ) {
					gtime = stime;
				}

				gtime += t[i].gtime;
			}

			System.out.println( gtime );
		}
	}

	private static class Task implements Comparable<Task> {
		private int stime;
		private int gtime;
		private double ratio = Double.NaN;

		public Task( int stime ) {
			this.stime = stime;
		}

		public double getRatio() {
			if ( Double.isNaN( ratio ) ) {
				ratio = (double) stime / (double) gtime;
			}

			return ratio;
		}

		@Override
		public int compareTo( Task o ) {
			double dif = getRatio() - o.getRatio();

			if ( dif < 0.0 ) {
				return -1;
			} else if ( dif > 0.0 ) {
				return 1;
			} else {
				return 0;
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

		public String readln() throws IOException {
			return reader.readLine();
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
