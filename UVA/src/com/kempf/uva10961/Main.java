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

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			Location gioStart = new Location( reader.nextInt(), reader.nextInt() );
			Location lepStart = new Location( reader.nextInt(), reader.nextInt() );

			Path lepPath = loadPath( lepStart, reader );
			Path other = loadPath( gioStart, reader );

			if ( lepPath.collides( other ) ) {
				buffer.append( "Yes\n" );
			} else {
				buffer.append( "No\n" );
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

			time += previousLoc.distance( nextLoc );
			path.segments[idx - 1] = new PathSegment( previousLoc, nextLoc, time );
			previousLoc = nextLoc;
		}

		return path;
	}

	protected static class Path {
		private PathSegment[] segments;

		public Path( int numLocs ) {
			segments = new PathSegment[ numLocs ];
		}

		public boolean collides( Path other ) {
			for ( PathSegment seg : segments ) {
				for ( int i = 0; i < other.segments.length; ++i ) {
					if ( seg.intersects( other.segments[i] ) ) {
						return true;
					}
				}
			}

			return false;
		}
	}

	protected static class PathSegment {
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

		public boolean intersects( PathSegment other ) {
			if ( !timeOverlap( other ) ) {
				return false;
			}

			return linesIntersect( other );
		}

		protected boolean linesIntersect( PathSegment other ) {
			if ( possibleCrossingIntersection( other ) ) {
				return checkCrossingIntersection( other );
			}

			if ( possibleSameLineIntersection( other ) ) {
				return checkSameLineIntersection( other );
			}

			return false;
		}

		protected boolean checkSameLineIntersection( PathSegment other ) {
			if ( bearing == other.bearing ) {
				return start.row == other.start.row && start.col == other.start.col && startTime == other.startTime;
			}

			switch ( bearing ) {
				case North :
					if ( other.bearing != Bearing.South ) {
						return false;
					}
					return haveIntersection( other, new Location( Math.abs( start.row - other.start.row ), start.col ) );

				default:
					return false;
			}
		}

		protected boolean checkCrossingIntersection( PathSegment other ) {
			switch ( bearing ) {
				case North :
				case South :
					return haveIntersection( other, new Location( other.start.row, start.col ) );
				case East :
				case West :
					return haveIntersection( other, new Location( start.row, other.start.col ) );
				default:
					return false;
			}
		}

		protected boolean haveIntersection( PathSegment other, Location point ) {
			if ( onSegment( point ) ) {
				return startTime + other.start.distance( point ) == other.startTime + other.start.distance( point );
			}

			return false;
		}

		protected boolean onSegment( Location point ) {
			return point.row >= start.row && point.col <= start.col && point.row <= end.row && point.col <= end.col;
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

	protected static class Location {
		private int row;
		private int col;

		public Location( int row, int col ) {
			this.row = row;
			this.col = col;
		}

		public int distance( Location other ) {
			if ( col - other.col == 0 ) {
				return Math.abs( row - other.row );
			} else {
				return Math.abs( col - other.col );
			}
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
