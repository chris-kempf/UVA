package com.kempf.uva11039;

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

		List<Floor> floors = new ArrayList<Floor>( 500000 );

		for ( int i = 0; i < cases; ++i ) {

			floors.clear();

			int N = reader.nextInt();

			for ( int j = 0; j < N; ++j ) {

				floors.add( new Floor( reader.nextInt() ) );

			}

			Collections.sort( floors );

			int maxRun = 1;

			for ( Color start : Color.values() ) {

				Color needed = start;

				int curRun = 0;

				for ( int k = 0; k < N; ++k ) {

					if ( floors.get( k ).getColor() == needed ) {

						++curRun;

						needed = needed.next();

					}

				}

				if ( curRun > maxRun ) {

					maxRun = curRun;

				}

			}

			System.out.println( maxRun );

		}

	}

	private static enum Color {

		Red {

			@Override
			public Color next() {

				return Blue;

			}

		},

		Blue {

			@Override
			public Color next() {

				return Red;

			}

		};

		public abstract Color next();

	}

	private static class Floor implements Comparable<Floor> {

		private int sizeColor;

		public Floor( int sizeColor ) {

			this.sizeColor = sizeColor;

		}

		public Color getColor() {

			if ( sizeColor < 0 ) {

				return Color.Red;

			} else {

				return Color.Blue;

			}

		}

		public int getSize() {

			return Math.abs( sizeColor );

		}

		@Override
		public int compareTo( Floor o ) {

			return o.getSize() - this.getSize();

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