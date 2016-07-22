package com.kempf.uva413;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	@SuppressWarnings( "incomplete-switch" )
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int first;

		while ( ( first = reader.nextInt() ) != 0 ) {
			int run = 1;
			int last = first;
			RunType runType = RunType.None;
			double upLen = 0;
			double ups = 0;
			double downLen = 0;
			double downs = 0;
			int nrs = 1;

			int next;
			while ( ( next = reader.nextInt() ) != 0 ) {
				++nrs;

				if ( next < last && runType.continueDown() ) {
					++run;
					runType = RunType.Down;
				} else if ( next > last && runType.continueUp() ) {
					++run;
					runType = RunType.Up;
				} else if ( next == last ) {
					++run;
				} else if ( next > last && runType.continueDown() ) {
					downLen += run - 1;
					++downs;
					run = 2;
					runType = RunType.Up;
				} else if ( next < last && runType.continueUp() ) {
					upLen += run - 1;
					++ups;
					run = 2;
					runType = RunType.Down;
				}

				last = next;
			}

			if ( run > 0 ) {
				switch ( runType ) {
					case Up :
						upLen += run - 1;
						++ups;
						break;
					case Down :
						downLen += run - 1;
						++downs;
				}
			}

			double avgup = ups > 0.0 ? upLen / ups : 0.0;
			double avgdown = downs > 0.0 ? downLen / downs : 0.0;
			buffer.append( "Nr values = " ).append( nrs ).append( ":  " ).append( String.format( "%.6f %.6f%n", avgup, avgdown ) );
		}

		System.out.print( buffer );
	}

	private static enum RunType {
		Up {
			@Override
			public boolean continueUp() {
				return true;
			}

			@Override
			public boolean continueDown() {
				return false;
			}
		},
		Down {
			@Override
			public boolean continueUp() {
				return false;
			}

			@Override
			public boolean continueDown() {
				return true;
			}
		},
		None {
			@Override
			public boolean continueUp() {
				return true;
			}

			@Override
			public boolean continueDown() {
				return true;
			}
		};

		public abstract boolean continueUp();

		public abstract boolean continueDown();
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
