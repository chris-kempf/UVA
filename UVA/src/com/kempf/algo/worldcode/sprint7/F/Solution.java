package com.kempf.algo.worldcode.sprint7.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int seasons = reader.nextInt();
		List<Episode> episodes = new ArrayList<Episode>();

		for ( int s = 0; s < seasons; ++s ) {
			episodes.clear();
			int ne = reader.nextInt();
			Episode[][] byShow = new Episode[ ne + 1 ][ 2 ];

			for ( int e = 0; e < ne; ++e ) {
				Episode premier = new Episode( e + 1, reader.nextInt(), reader.nextInt() );
				episodes.add( premier );
				byShow[e + 1][0] = premier;

				Episode rerun = new Episode( e + 1, reader.nextInt(), reader.nextInt() );
				episodes.add( rerun );
				byShow[e + 1][1] = rerun;
			}

			Collections.sort( episodes );
			int e1 = 1;
			int e2 = 1;
			int run = 1;

			for ( int start = 0, limit = episodes.size(); start < limit; ++start ) {
				Episode cur = episodes.get( start );

				int serial = cur.serial;
				int next = serial + 1;

				boolean record = true;
				while ( record && next <= ne ) {
					record = false;
					Episode best = best( cur, byShow[next] );

					if ( best != null ) {
						cur = best;
						next = cur.serial + 1;
						record = true;
					}
				}

				int curRun = cur.serial - serial + 1;
				if ( curRun > run || ( curRun == run && serial < e1 ) ) {
					e1 = serial;
					e2 = cur.serial;
					run = curRun;
				}
			}

			buffer.append( e1 ).append( ' ' ).append( e2 ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private Episode best( Episode cur, Episode[] next ) {
		if ( cur.isBefore( next[0] ) && cur.isBefore( next[1] ) ) {
			if ( next[0].e < next[1].e ) {
				return next[0];
			} else {
				return next[1];
			}
		} else if ( cur.isBefore( next[0] ) ) {
			return next[0];
		} else if ( cur.isBefore( next[1] ) ) {
			return next[1];
		} else {
			return null;
		}
	}

	private static class Episode implements Comparable<Episode> {
		private int serial;
		private int s;
		private int e;

		public Episode( int serial, int s, int e ) {
			this.serial = serial;
			this.s = s;
			this.e = e;
		}

		public boolean isBefore( Episode o ) {
			return e < o.s;
		}

		@Override
		public int compareTo( Episode o ) {
			return s - o.s;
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
		new Solution().solve();
	}

}
