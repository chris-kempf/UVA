package com.kempf.uva12608;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int i = 0; i < T; ++i ) {
			int maxLoad = reader.nextInt();
			int stops = reader.nextInt();
			GarbageCan[] cans = new GarbageCan[ stops ];

			for ( int j = 0; j < stops; ++j ) {
				cans[j] = new GarbageCan( reader );
			}

			pickup( stops - 1, maxLoad, cans );
		}
	}

	private void pickup( int lastStopIdx, int maxLoad, GarbageCan[] cans ) {
		int dist = 0;
		int load = 0;
		int lastStopX = 0;

		for ( int i = 0; i < cans.length; ++i ) {
			dist += ( cans[i].x - lastStopX );

			if ( cans[i].weight + load > maxLoad ) {
				dist += cans[i].x * 2;
				load = cans[i].weight;
			} else if ( cans[i].weight + load == maxLoad ) {
				if ( i == lastStopIdx ) {
					dist += cans[i].x;
				} else {
					dist += cans[i].x * 2;
					load = 0;
				}
			} else {
				load += cans[i].weight;
			}

			lastStopX = cans[i].x;
		}

		System.out.println( dist );
	}

	private static class GarbageCan {
		private int x;
		private int weight;

		public GarbageCan( InputReader reader ) {
			this( reader.nextInt(), reader.nextInt() );
		}

		public GarbageCan( int x, int weight ) {
			this.x = x;
			this.weight = weight;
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
