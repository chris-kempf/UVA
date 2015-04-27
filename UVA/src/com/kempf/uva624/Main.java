package com.kempf.uva624;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private long timeUsed;
	private boolean[] tracksIncluded = new boolean[ 20 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		long N;
		long[] tracks = new long[ 20 ];

		while ( ( N = reader.nextLong() ) != -1 ) {
			int numTracks = reader.nextInt();

			for ( int i = 0; i < numTracks; ++i ) {
				tracks[i] = reader.nextInt();
			}

			boolean[] inc = new boolean[ 20 ];
			timeUsed = 0;
			backtrack( tracks, inc, N, numTracks, 0, 0 );

			print( numTracks, tracks );
		}
	}

	private void print( int numTracks, long[] tracks ) {
		StringBuilder buffer = new StringBuilder();

		for ( int i = 0; i < numTracks; ++i ) {
			if ( tracksIncluded[i] ) {
				buffer.append( tracks[i] ).append( ' ' );
			}
		}

		buffer.append( "sum:" ).append( timeUsed );
		System.out.println( buffer );
	}

	private void backtrack( long[] tracks, boolean[] inc, long N, int numTracks, long time, int nextTrack ) {
		if ( time >= timeUsed ) {
			timeUsed = time;
			System.arraycopy( inc, 0, tracksIncluded, 0, nextTrack );
		}

		if ( nextTrack == numTracks ) {
			return;
		}

		if ( nextTrack < numTracks ) {
			long timeWithTrack = time + tracks[nextTrack];

			if ( timeWithTrack <= N ) {
				inc[nextTrack] = true;
				backtrack( tracks, inc, N, numTracks, timeWithTrack, nextTrack + 1 );
				inc[nextTrack] = false;
				backtrack( tracks, inc, N, numTracks, time, nextTrack + 1 );
			} else {
				backtrack( tracks, inc, N, numTracks, time, nextTrack + 1 );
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
