package com.kempf.uva11786;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static final char UP = '/';
	private static final char DOWN = '\\';
	private static final char FLAT = '_';

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			String terrain = reader.readln().trim();
			Topography tops = new Topography( terrain );

			int area = 0;
			for ( int x = 0, lim = terrain.length(); x < lim; ++x ) {
				area += tops.getArea( x );
			}

			buffer.append( area ).append( '\n' );
		}

		System.out.print( buffer );
	}

	protected static class Topography {
		private Map<Integer, Integer> xToElevation = new HashMap<>();
		private Map<Integer, Delta> xToDelta = new HashMap<>();
		private Map<Integer, List<Integer>> elevationToX = new HashMap<>();

		public Topography( String desc ) {
			init( desc );
		}

		public Delta getDelta( int x ) {
			return xToDelta.get( x );
		}

		public int getElevation( int x ) {
			return xToElevation.get( x );
		}

		public int getArea( int x ) {
			Delta delta = xToDelta.get( x );

			if ( delta != Delta.Down ) {
				return 0;
			}

			int elevation = getElevation( x );
			if ( elevation > 0 ) {
				int nextXAtElevation = getNextXAtElevation( elevation, x );
				if ( nextXAtElevation != -1 ) {
					return nextXAtElevation - x - 1;
				}
			}

			return 0;
		}

		public int getNextXAtElevation( int elevation, int currentX ) {
			List<Integer> xsForElevation = elevationToX.get( elevation );
			int loc = Collections.binarySearch( xsForElevation, currentX );

			if ( loc < 0 ) {
				return -1;
			}

			if ( loc + 1 == xsForElevation.size() ) {
				return -1;
			}

			return xsForElevation.get( loc + 1 );
		}

		private void init( String desc ) {
			collectDeltas( desc );
			normalize( calculateElevations() );
			buildReverseMap();
		}

		@SuppressWarnings( "incomplete-switch" )
		private int calculateElevations() {
			int elevation = 0;
			int min = 0;
			xToElevation.put( 0, elevation );

			for ( int x = 1, lim = xToDelta.size(); x <= lim; ++x ) {
				Delta delta = xToDelta.get( x - 1 );

				switch ( delta ) {
					case Up :
						++elevation;
						break;
					case Down :
						--elevation;
						break;
				}

				min = Math.min( min, elevation );
				xToElevation.put( x, elevation );
			}

			return min;
		}

		private void collectDeltas( String desc ) {
			for ( int x = 0, lim = desc.length(); x < lim; ++x ) {
				char next = desc.charAt( x );

				switch ( next ) {
					case UP :
						xToDelta.put( x, Delta.Up );
						break;
					case DOWN :
						xToDelta.put( x, Delta.Down );
						break;
					case FLAT :
						xToDelta.put( x, Delta.Flat );
				}
			}
		}

		private void normalize( int minElevation ) {
			int bump = -minElevation;

			for ( int x = 0, lim = xToElevation.size(); x < lim; ++x ) {
				xToElevation.put( x, xToElevation.get( x ) + bump );
			}
		}

		private void buildReverseMap() {
			for ( int x = 0, lim = xToElevation.size(); x < lim; ++x ) {
				int elevation = xToElevation.get( x );
				List<Integer> xsForElevation = elevationToX.getOrDefault( elevation, new ArrayList<Integer>() );
				xsForElevation.add( x );
				elevationToX.put( elevation, xsForElevation );
			}
		}
	}

	protected static enum Delta {
		Up, Down, Flat;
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
