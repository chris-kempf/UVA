package com.kempf.uva12189;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		List<Poll> polls = new ArrayList<Poll>();

		while ( ( N = reader.nextInt() ) != 0 ) {
			polls.clear();
			int Es = N / 2;

			for ( int n = 0; n < N; ++n ) {
				Poll next = new Poll( reader.next(), HallType.classify( reader.next().charAt( 0 ) ) );
				polls.add( next );

				if ( next.type == HallType.E ) {
					--Es;
				}
			}

			Collections.sort( polls );

			int maxIn = 0;
			int in = 0;
			for ( Poll p : polls ) {
				if ( p.type == HallType.X ) {
					--in;
				} else if ( p.type == HallType.E ) {
					++in;
				} else if ( Es > 0 ) {
					++in;
					--Es;
				} else {
					--in;
				}

				if ( in > maxIn ) {
					maxIn = in;
				}
			}

			buffer.append( maxIn ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Poll implements Comparable<Poll> {
		private static final int SEC_HOUR = 3600;
		private static final int SEC_MIN = 60;

		private int time;
		private HallType type;

		public Poll( String time, HallType type ) {
			this.time = calc( time );
			this.type = type;
		}

		private int calc( String time ) {
			String[] cs = time.split( ":" );
			return Integer.parseInt( cs[0] ) * SEC_HOUR + Integer.parseInt( cs[1] ) * SEC_MIN + Integer.parseInt( cs[2] );
		}

		@Override
		public int compareTo( Poll o ) {
			return time - o.time;
		}
	}

	private static enum HallType {
		X, E, U;

		public static HallType classify( char c ) {
			switch ( c ) {
				case 'X' :
					return X;
				case 'E' :
					return E;
				default:
					return U;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
