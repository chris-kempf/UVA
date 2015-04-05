package com.kempf.uva11991;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class MainOriginal {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = MainOriginal.readln() ) != null ) {
			data = new StringTokenizer( input );

			int els = Integer.parseInt( data.nextToken() );
			int qs = Integer.parseInt( data.nextToken() );
			Map<OccuranceKey, OccuranceCounter> keyToCounter = new HashMap<OccuranceKey, OccuranceCounter>();
			data = new StringTokenizer( MainOriginal.readln() );

			for ( int i = 1; i <= els; ++i ) {
				int next = Integer.parseInt( data.nextToken() );
				OccuranceCounter counter = getCounter( next, keyToCounter );
				counter.addOccurance( i );
			}

			for ( int i = 0; i < qs; ++i ) {
				data = new StringTokenizer( MainOriginal.readln() );
				int occ = Integer.parseInt( data.nextToken() );
				int num = Integer.parseInt( data.nextToken() );

				OccuranceCounter counter = getCounter( num, keyToCounter );
				System.out.println( counter.getOccuranceOrder( occ ) );
			}
		}
	}

	private OccuranceCounter getCounter( int num, Map<OccuranceKey, OccuranceCounter> keyToCounter ) {
		OccuranceKey key = new OccuranceKey( num );
		OccuranceCounter counter = keyToCounter.get( key );

		if ( counter == null ) {
			counter = new OccuranceCounter();
			keyToCounter.put( key, counter );
		}

		return counter;
	}

	private static class OccuranceKey {
		private int num;

		public OccuranceKey( int num ) {
			this.num = num;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + num;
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
			OccuranceKey other = (OccuranceKey) obj;
			if ( num != other.num )
				return false;
			return true;
		}

	}

	private static class OccuranceCounter {
		private int[] occLocations = new int[ 10 ];
		private int nextFree;

		public int getOccuranceOrder( int occ ) {
			if ( nextFree >= occ ) {
				return occLocations[occ - 1];
			}

			return 0;
		}

		public void addOccurance( int order ) {
			if ( occLocations.length <= nextFree ) {
				int[] nextOcc = new int[ occLocations.length * 2 ];
				System.arraycopy( occLocations, 0, nextOcc, 0, occLocations.length );
				occLocations = nextOcc;
			}

			occLocations[nextFree] = order;
			++nextFree;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		MainOriginal solver = new MainOriginal();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
