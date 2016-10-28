package com.kempf.uva13124;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main2 {
	private static final int[] dr = new int[] { 0, 1, 1, 1 };
	private static final int[] dc = new int[] { 1, 0, 1, -1 };

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int R = reader.nextInt();

			if ( R == -1 ) {
				break;
			}

			int C = reader.nextInt();
			int W = reader.nextInt();
			char[][] grid = new char[ R ][];
			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.readln().trim().toCharArray();
			}

			int found = 0;
			Set<Word> words = loadWords( grid, R, C );
			for ( int w = 0; w < W; ++w ) {
				Word target = new Word( reader.readln().trim() );

				if ( words.contains( target ) ) {
					++found;
				}
			}

			buffer.append( found ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private Set<Word> loadWords( char[][] grid, int R, int C ) {
		Set<Word> w = new HashSet<Word>();
		int[] cts = new int[ 26 ];

		for ( int sr = 0; sr < R; ++sr ) {
			for ( int sc = 0; sc < C; ++sc ) {
				for ( int del = 0; del < dr.length; ++del ) {
					Arrays.fill( cts, 0 );
					int wr = sr;
					int wc = sc;

					while ( wr < R && wc < C && wc >= 0 ) {
						++cts[grid[wr][wc] - 'a'];
						w.add( new Word( cts ) );
						wr += dr[del];
						wc += dc[del];
					}
				}
			}
		}

		return w;
	}

	private static class Word {
		private int[] cts = new int[ 26 ];

		public Word( String w ) {
			for ( char c : w.toCharArray() ) {
				++cts[c - 'a'];
			}
		}

		public Word( int[] cts ) {
			System.arraycopy( cts, 0, this.cts, 0, cts.length );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( cts );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Word other = (Word) obj;
			if ( !Arrays.equals( cts, other.cts ) )
				return false;
			return true;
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
		new Main2().solve();
	}

}
