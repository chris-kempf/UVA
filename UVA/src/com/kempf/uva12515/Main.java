package com.kempf.uva12515;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int numMovies = reader.nextInt();
		int numClips = reader.nextInt();

		char[][] movies = new char[ numMovies ][];
		for ( int i = 0; i < numMovies; ++i ) {
			movies[i] = reader.next().toCharArray();
		}

		for ( int clip = 0; clip < numClips; ++clip ) {
			matchClip( movies, reader.next().toCharArray() );
		}
	}

	private void matchClip( char[][] movies, char[] clip ) {
		int matchIdx = 0;
		int bestHamming = Integer.MAX_VALUE;

		for ( int movieIdx = 0; movieIdx < movies.length; ++movieIdx ) {
			if ( movies[movieIdx].length >= clip.length ) {
				int ham = hamming( movies[movieIdx], clip );

				if ( ham < bestHamming ) {
					bestHamming = ham;
					matchIdx = movieIdx;
				}
			}
		}

		System.out.println( matchIdx + 1 );
	}

	private int hamming( char[] movie, char[] clip ) {
		int bestHam = Integer.MAX_VALUE;

		for ( int start = 0; start <= movie.length - clip.length; ++start ) {
			int curHam = 0;

			for ( int idx = 0; idx < clip.length; ++idx ) {
				if ( clip[idx] != movie[start + idx] ) {
					++curHam;
				}
			}

			if ( curHam < bestHam ) {
				bestHam = curHam;
			}
		}

		return bestHam;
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
