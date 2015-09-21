package com.kempf.uva10961;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		String burn;

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			Location gioStart = new Location( reader.nextInt(), reader.nextInt() );
			Location lepStart = new Location( reader.nextInt(), reader.nextInt() );

			Path lepPath = loadPath( lepStart, reader );
			Path other = loadPath( gioStart, reader );

			while ( ( burn = reader.readln() ) != null ) {
				if ( burn.isEmpty() ) {
					break;
				}
			}
			
//			if ( other.collides( lepPath ) ) {
//				buffer.append( "No\n" );
//			} else {
//				buffer.append( "Yes\n" );
//			}
			
			if ( lepPath.collides( other ) ) {
				buffer.append( "No\n" );
			} else {
				buffer.append( "Yes\n" );
			}
		}

		System.out.print( buffer );
	}

	private Path loadPath( Location previousLoc, InputReader reader ) {
		int stops = reader.nextInt();
		Path path = new Path( stops );
		int time = 0;

		for ( int idx = 1; idx <= stops; ++idx ) {
			Location nextLoc = new Location( reader.nextInt(), reader.nextInt() );

			path.segments[idx - 1] = new PathSegment( previousLoc, nextLoc, time );
			time += previousLoc.distance( nextLoc );
			previousLoc = nextLoc;
		}

		return path;
	}

	protected static class Path {
		private PathSegment[] segments;
		private int endTime;

		public Path( int numLocs ) {
			segments = new PathSegment[ numLocs ];
		}

		public boolean collides( Path other ) {
			PathSegment end = segments[segments.length - 1];
			endTime = end.endTime;

			for ( int i = 0; i < segments.length; ++i ) {
				PathSegment seg = segments[i];

				for ( int j = 0; j < other.segments.length; ++j ) {
					int intersect = seg.intersectionTime( other.segments[j] );

					if ( intersect != PathSegment.NO_INTERSECTION && intersect != endTime ) {
						return true;
					}
				}
			}

			return false;
		}
	}

	protected static class PathSegment {
		private static final int NO_INTERSECTION = -1;

		protected Location start;
		protected Location end;
		protected int startTime;
		protected int endTime;
		protected Bearing bearing;

		public PathSegment( Location start, Location end, int startTime ) {
			this.start = start;
			this.end = end;
			this.startTime = startTime;

			endTime = startTime + end.distance( start );
			bearing = Bearing.bearing( start, end );
		}

		public int length() {
			return start.distance( end );
		}

		public int intersectionTime( PathSegment other ) {
			if ( !timeOverlap( other ) ) {
				return NO_INTERSECTION;
			}

			return lineIntersectionTime( other );
		}

		protected int lineIntersectionTime( PathSegment other ) {
			if ( possibleCrossingIntersection( other ) ) {
				return crossingIntersectionTime( other );
			}

			if ( possibleSameLineIntersection( other ) ) {
				return sameLineIntersectionTime( other );
			}

			return NO_INTERSECTION;
		}

		protected int sameLineIntersectionTime( PathSegment other ) {
			if ( bearing == other.bearing ) {
				if ( start.row == other.start.row && start.col == other.start.col && startTime == other.startTime ) {
					return this.startTime;
				}

				return NO_INTERSECTION;
			}

			if ( start.row == other.start.row && start.col == other.start.col && startTime == other.startTime ) {
				return this.startTime;
			}

			return haveSameLineIntersection( other );
		}

		protected int crossingIntersectionTime( PathSegment other ) {
			switch ( bearing ) {
				case North :
				case South :
					return haveCrossingIntersection( other, new Location( other.start.row, start.col ) );
				case East :
				case West :
					return haveCrossingIntersection( other, new Location( start.row, other.start.col ) );
				default:
					return NO_INTERSECTION;
			}
		}

		protected int haveSameLineIntersection( PathSegment other ) {
			if ( bearing == Bearing.South && other.bearing == Bearing.North ) {
				if ( !onSameCol( other ) ) {
					return NO_INTERSECTION;
				}

				return haveSameLineNorthSouthIntersection( other );
			}

			if ( bearing == Bearing.North && other.bearing == Bearing.South ) {
				if ( !onSameCol( other ) ) {
					return NO_INTERSECTION;
				}

				return other.haveSameLineNorthSouthIntersection( this );
			}

			if ( bearing == Bearing.East && other.bearing == Bearing.West ) {
				if ( !onSameRow( other ) ) {
					return NO_INTERSECTION;
				}

				return haveSameLineEastWestIntersection( other );
			}

			if ( bearing == Bearing.West && other.bearing == Bearing.East ) {
				if ( !onSameRow( other ) ) {
					return NO_INTERSECTION;
				}

				return other.haveSameLineEastWestIntersection( this );
			}

			return NO_INTERSECTION;
		}

		protected int haveSameLineEastWestIntersection( PathSegment other ) {
			if ( onSegment( other.start ) || onSegment( other.end ) || other.onSegment( start ) || other.onSegment( end ) ) {
				int row = (int) start.row;
				Location segStart = null;
				Location segEnd = null;

				if ( start.col <= other.end.col ) {
					segStart = new Location( row, other.end.col );
				} else {
					segStart = new Location( row, start.col );
				}

				if ( end.col >= other.start.col ) {
					segEnd = new Location( row, other.start.col );
				} else {
					segEnd = new Location( row, end.col );
				}

				int intersectTime = startTime + start.distance( segStart );
				if ( intersectTime == other.startTime + other.start.distance( segEnd ) ) {
					return intersectTime;
				}

				return NO_INTERSECTION;
			}

			return NO_INTERSECTION;
		}

		protected int haveSameLineNorthSouthIntersection( PathSegment other ) {
			if ( onSegment( other.start ) || onSegment( other.end ) || other.onSegment( start ) || other.onSegment( end ) ) {
				int col = (int) start.col;
				Location segStart = null;
				Location segEnd = null;

				if ( start.row <= other.end.row ) {
					segStart = new Location( other.end.row, col );
				} else {
					segStart = new Location( start.row, col );
				}

				if ( end.row >= other.start.row ) {
					segEnd = new Location( other.start.row, col );
				} else {
					segEnd = new Location( start.row, col );
				}

				int intersectionTime = startTime + start.distance( segStart );
				if ( intersectionTime == other.startTime + other.start.distance( segEnd ) ) {
					return intersectionTime;
				}

				return NO_INTERSECTION;
			}

			return NO_INTERSECTION;
		}

		protected boolean onSameCol( PathSegment other ) {
			return start.col == other.start.col;
		}

		protected boolean onSameRow( PathSegment other ) {
			return start.row == other.start.row;
		}

		protected int haveCrossingIntersection( PathSegment other, Location point ) {
			if ( onSegment( point ) ) {
				if ( startTime + start.distance( point ) == other.startTime + other.start.distance( point ) ) {
					return startTime + start.distance( point );
				}
			}

			return NO_INTERSECTION;
		}

		protected boolean onSegment( Location point ) {
			if ( !point.collinear( start, end ) ) {
				return false;
			}

			if ( start.compareTo( end ) < 0 ) {
				return onSegment( start, end, point );
			} else {
				return onSegment( end, start, point );
			}
		}

		protected boolean onSegment( Location start, Location end, Location point ) {
			return point.row >= start.row && point.col >= start.col && point.row <= end.row && point.col <= end.col;
		}

		protected boolean possibleSameLineIntersection( PathSegment other ) {
			return bearing.isHorizontal() && other.bearing.isHorizontal() || bearing.isVertical() && other.bearing.isVertical();
		}

		protected boolean possibleCrossingIntersection( PathSegment other ) {
			return bearing.isVertical() && other.bearing.isHorizontal() || bearing.isHorizontal() && other.bearing.isVertical();
		}

		protected boolean timeOverlap( PathSegment other ) {
			return ( startTime <= other.startTime && endTime >= other.startTime ) || ( other.startTime <= startTime && other.endTime >= startTime );
		}
	}

	protected static class Location implements Comparable<Location> {
		protected long row;
		protected long col;

		public Location( long row, long col ) {
			this.row = row;
			this.col = col;
		}

		public int distance( Location other ) {
			if ( col - other.col == 0 ) {
				return (int) Math.abs( row - other.row );
			} else {
				return (int) Math.abs( col - other.col );
			}
		}

		public boolean collinear( Location B, Location C ) {
			return row * ( B.col - C.col ) + B.row * ( C.col - col ) + C.row * ( col - B.col ) == 0;
		}

		private boolean onSameRow( Location o ) {
			return row == o.row;
		}

		private boolean onSameCol( Location o ) {
			return col == o.col;
		}

		@Override
		public int compareTo( Location o ) {
			if ( onSameCol( o ) ) {
				return (int) ( row - o.row );
			}

			return (int) ( col - o.col );
		}

	}

	protected static enum Bearing {
		North {
			@Override
			public boolean isVertical() {
				return true;
			}

			@Override
			public boolean isHorizontal() {
				return false;
			}
		},
		West {
			@Override
			public boolean isVertical() {
				return false;
			}

			@Override
			public boolean isHorizontal() {
				return true;
			}
		},
		South {
			@Override
			public boolean isVertical() {
				return true;
			}

			@Override
			public boolean isHorizontal() {
				return false;
			}
		},
		East {
			@Override
			public boolean isVertical() {
				return false;
			}

			@Override
			public boolean isHorizontal() {
				return true;
			}
		},
		None {
			@Override
			public boolean isVertical() {
				return false;
			}

			@Override
			public boolean isHorizontal() {
				return false;
			}
		};

		public static Bearing bearing( Location start, Location end ) {
			if ( start.row != end.row ) {
				if ( start.row - end.row < 0 ) {
					return Bearing.South;
				} else {
					return Bearing.North;
				}
			} else if ( start.col != end.col ) {
				if ( start.col - end.col < 0 ) {
					return Bearing.East;
				} else {
					return Bearing.West;
				}
			} else {
				return Bearing.None;
			}
		}

		public abstract boolean isVertical();

		public abstract boolean isHorizontal();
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
