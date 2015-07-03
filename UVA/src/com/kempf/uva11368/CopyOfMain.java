package com.kempf.uva11368;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<NestedDoll> dolls = new ArrayList<NestedDoll>( 20000 );

		for ( int i = 0; i < cases; ++i ) {
			int numDolls = reader.nextInt();

			for ( int j = 0; j < numDolls; ++j ) {
				dolls.add( new NestedDoll( reader.nextInt(), reader.nextInt() ) );
			}

			playWithDolls( dolls );
		}
	}

	private void playWithDolls( List<NestedDoll> dolls ) {
		Collections.sort( dolls );
		int totalPos = 0;
		List<Integer> removalIdxs = new ArrayList<Integer>( 20000 );
		DollHeightComparator heightComp = new DollHeightComparator();
		NestedDoll dollKey = new NestedDoll( -1, -1 );

		while ( !dolls.isEmpty() ) {
			removalIdxs.clear();
			++totalPos;
			removalIdxs.add( 0 );
			NestedDoll smallestDoll = dolls.get( 0 );
			int curDollIdx = 0;

			boolean foundBigger = true;
			while ( foundBigger ) {
				foundBigger = false;
				dollKey.w = smallestDoll.w + 1;
				dollKey.h = smallestDoll.h + 1;

				curDollIdx = getNextDollidx( curDollIdx, dolls, dollKey, heightComp );

				if ( curDollIdx < dolls.size() ) {
					foundBigger = true;
					removalIdxs.add( curDollIdx );
					smallestDoll = dolls.get( curDollIdx );
				}
			}

			for ( int i = removalIdxs.size() - 1; i >= 0; --i ) {
				dolls.remove( (int) removalIdxs.get( i ) );
			}
		}

		System.out.println( totalPos );
	}

	private int getNextDollidx( int startIdx, List<NestedDoll> dolls, NestedDoll dollKey, DollHeightComparator heightComp ) {
		int nextTallerIdx = Collections.binarySearch( dolls, dollKey, heightComp );

		if ( nextTallerIdx < 0 ) {
			nextTallerIdx = -nextTallerIdx - 1;
		}

		if ( nextTallerIdx >= dolls.size() ) {
			return nextTallerIdx;
		}

		int low = nextTallerIdx;
		int high = dolls.size() - 1;

		while ( low <= high ) {
			int mid = ( low + high ) / 2;
			NestedDoll next = dolls.get( mid );

			if ( next.w < dollKey.w ) {
				low = mid + 1;
			} else if ( next.w > dollKey.w ) {
				high = mid - 1;
			} else {
				return mid;
			}
		}

		int insertionPoint = -( low + 1 );
		return -insertionPoint - 1;
	}

	private static class DollHeightComparator implements Comparator<NestedDoll> {

		@Override
		public int compare( NestedDoll o1, NestedDoll o2 ) {
			return o1.h - o2.h;
		}

	}

	private static class NestedDoll implements Comparable<NestedDoll> {
		private int w;
		private int h;

		public NestedDoll( int w, int h ) {
			this.w = w;
			this.h = h;
		}

		public boolean fitsIn( NestedDoll other ) {
			return h < other.h && w < other.w;
		}

		@Override
		public int compareTo( NestedDoll o ) {
			int dif = h - o.h;

			if ( dif != 0 ) {
				return dif;
			}

			return w - o.w;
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

	public static void main( String args[] ) {
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
