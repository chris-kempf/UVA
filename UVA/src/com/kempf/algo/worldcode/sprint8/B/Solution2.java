package com.kempf.algo.worldcode.sprint8.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Map<Integer, Score> stos = new HashMap<Integer, Score>();
		int P = reader.nextInt();

		for ( int p = 0; p < P; ++p ) {
			int s = reader.nextInt();

			Score score = stos.get( s );
			if ( score == null ) {
				score = new Score( s );
				stos.put( s, score );
			}

			score.addScore();
		}

		List<Score> sl = new ArrayList<Score>( stos.values() );
		Collections.sort( sl );
		int[] scs = new int[ sl.size() ];
		for ( int i = 0; i < sl.size(); ++i ) {
			scs[i] = sl.get( i ).sc;
		}

		int[] ahead = new int[ sl.size() ];
		int idx = ahead.length - 2;
		while ( idx >= 0 ) {
			Score sc = sl.get( idx + 1 );
			int above = sc.ct + ahead[idx + 1];
			ahead[idx] = above;
			--idx;
		}

		int S = reader.nextInt();
		for ( int s = 0; s < S; ++s ) {
			int a = reader.nextInt();
			int targ = Arrays.binarySearch( scs, a );

			if ( targ >= 0 ) {
				buffer.append( ahead[targ] + 1 );
			} else {
				int appendLoc = -( targ + 1 );
				if ( appendLoc == 0 ) {
					buffer.append( sl.size() + 1 );
				} else if ( appendLoc == sl.size() ) {
					buffer.append( 1 );
				} else {
					buffer.append( scs[appendLoc] + 1 );
				}
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Score implements Comparable<Score> {
		private int sc;
		private int ct;

		public Score( int sc ) {
			this.sc = sc;
		}

		public void addScore() {
			++ct;
		}

		@Override
		public int compareTo( Score o ) {
			return sc - o.sc;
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
		new Solution2().solve();
	}

}
