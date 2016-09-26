package com.kempf.algo.worldcode.sprint7.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution {
	private Map<Integer, List<Track>> tracks = new HashMap<Integer, List<Track>>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		long R = reader.nextInt();
		long C = reader.nextInt();
		int nt = reader.nextInt();

		for ( int t = 0; t < nt; ++t ) {
			addTrack( new Track( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
		}

		long lights = R * C;
		for ( Integer row : tracks.keySet() ) {
			for ( Track t : tracks.get( row ) ) {
				lights -= t.len();
			}
		}

		System.out.println( lights );
	}

	private void addTrack( Track track ) {
		List<Track> trackList = tracks.get( track.r );

		if ( trackList == null ) {
			trackList = new ArrayList<Track>();
			trackList.add( track );
			tracks.put( track.r, trackList );
		} else {
			boolean overlap = false;

			for ( Track t : trackList ) {
				if ( track.overlap( t ) ) {
					overlap = true;
					break;
				}
			}

			if ( overlap ) {
				tracks.put( track.r, overlapAll( trackList, track ) );
			} else {
				trackList.add( track );
			}
		}
	}

	private List<Track> overlapAll( List<Track> list, Track track ) {
		list.add( track );
		boolean overlap = true;

		while ( overlap ) {
			overlap = false;

			for ( int i = 0; i < list.size() && !overlap; ++i ) {
				for ( int j = i + 1; j < list.size() && !overlap; ++j ) {
					Track it = list.get( i );
					Track jt = list.get( j );

					if ( it.overlap( jt ) ) {
						list.remove( it );
						list.remove( jt );
						list.add( it.getOverlap( jt ) );
						overlap = true;
						break;
					}
				}
			}
		}

		return list;
	}

	private static class Track implements Comparable<Track> {
		private int r;
		private int c1;
		private int c2;

		public Track( int r, int c1, int c2 ) {
			this.r = r;
			this.c1 = c1;
			this.c2 = c2;
		}

		public int len() {
			return c2 - c1 + 1;
		}

		public Track getOverlap( Track other ) {
			int nc1 = Math.min( c1, other.c1 );
			int nc2 = Math.max( c2, other.c2 );
			return new Track( r, nc1, nc2 );
		}

		public boolean overlap( Track other ) {
			if ( this.compareTo( other ) <= 0 ) {
				return overlap( this, other );
			} else {
				return overlap( other, this );
			}
		}

		private boolean overlap( Track a, Track b ) {
			return ( b.c1 >= a.c1 && b.c1 <= a.c2 ) || a.c2 == b.c1 - 1;
		}

		@Override
		public int compareTo( Track o ) {
			return c1 - o.c1;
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
