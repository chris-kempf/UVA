package com.kempf.uva314;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 50;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] obstacle;
	private int rows;
	private int cols;
	private int[][] time;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			rows = reader.nextInt();
			cols = reader.nextInt();

			if ( rows == 0 && cols == 0 ) {
				break;
			}

			obstacle = new boolean[ rows ][ cols ];
			for ( int r = 0; r < rows; ++r ) {
				for ( int c = 0; c < cols; ++c ) {
					if ( reader.nextInt() == 1 ) {
						obstacle[r][c] = true;
					}
				}
			}
			//
			//			Loc start = new Loc( reader.nextInt() - 1, reader.nextInt() );
			//			Loc end = new Loc( reader.nextInt() - 1, reader.nextInt() );
			Loc start = new Loc( reader.nextInt(), reader.nextInt() );
			Loc end = new Loc( reader.nextInt(), reader.nextInt() );
			if ( obstacle[start.r][start.c] || obstacle[end.r][end.c] ) {
				buffer.append( -1 ).append( '\n' );
				reader.next();
			} else {
				moveRobot( rows, cols, obstacle, new RobotState( false, 0, start, Dir.valueOf( reader.next() ) ), end );
			}
		}

		System.out.print( buffer );
	}

	private void moveRobot( int rows, int cols, boolean[][] obs, RobotState start, Loc end ) {
		Queue<RobotState> moves = new LinkedList<RobotState>();
		moves.add( start );
		time = new int[ rows ][ cols ];

		for ( int r = 0; r < rows; ++r ) {
			Arrays.fill( time[r], INF );
		}

		while ( !moves.isEmpty() ) {
			RobotState state = moves.remove();

			if ( state.lastWasTurn ) {
				move( moves, state );
			} else {
				if ( state.time <= time[state.loc.r][state.loc.c] ) {
					time[state.loc.r][state.loc.c] = state.time;
					move( moves, state );
					turn( moves, state );
				}
			}
		}

		//		debug( time );
		if ( time[end.r][end.c] == INF ) {
			buffer.append( -1 ).append( '\n' );
		} else {
			buffer.append( time[end.r][end.c] ).append( '\n' );
		}
	}

	private void debug( int[][] time ) {
		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				System.out.print( time[r][c] + "\t" );
			}
			System.out.println();
		}
		System.out.println();
	}

	private void turn( Queue<RobotState> moves, RobotState cur ) {
		moves.add( new RobotState( true, cur.time + 1, cur.loc, cur.heading.left() ) );
		moves.add( new RobotState( true, cur.time + 1, cur.loc, cur.heading.right() ) );
	}

	private void move( Queue<RobotState> moves, RobotState cur ) {
		for ( int del = 1; del <= 3; ++del ) {
			Loc next = nextLoc( cur.loc.r, cur.loc.c, cur.heading, del );

			if ( canMoveTo( next, cur.heading ) ) {
				if ( cur.time + 1 <= time[next.r][next.c] ) {
					moves.add( new RobotState( false, cur.time + 1, next, cur.heading ) );
				}
			} else {
				break;
			}
		}
	}

	private boolean canMoveTo( Loc loc, Dir heading ) {
		int r = loc.r;
		int c = loc.c;

		if ( r >= 1 && r < rows - 1 && c >= 1 && c < cols - 1 ) {
			for ( Loc pos : offLimits( r, c, heading ) ) {
				if ( obstacle[pos.r][pos.c] ) {
					return false;
				}
			}

			return true;
		} else {
			return false;
		}
	}

	private Set<Loc> offLimits( int r, int c, Dir heading ) {
		Set<Loc> off = new HashSet<Loc>();

		switch ( heading ) {
			case north :
				off.add( new Loc( r, c ) );
				off.add( new Loc( r, c - 1 ) );
				//				off.add( new Loc( r - 1, c ) );
				//				off.add( new Loc( r - 1, c - 1 ) );
				break;
			case south :
				off.add( new Loc( r, c ) );
				off.add( new Loc( r, c - 1 ) );
				//				off.add( new Loc( r + 1, c ) );
				//				off.add( new Loc( r + 1, c - 1 ) );
				break;
			case west :
				off.add( new Loc( r, c ) );
				off.add( new Loc( r - 1, c ) );
				//				off.add( new Loc( r, c + 1 ) );
				//				off.add( new Loc( r - 1, c + 1 ) );
				break;
			case east :
				off.add( new Loc( r, c ) );
				off.add( new Loc( r - 1, c ) );
				//				off.add( new Loc( r, c + 1 ) );
				//				off.add( new Loc( r - 1, c + 1 ) );
				break;
		}

		return off;
	}

	private Loc nextLoc( int r, int c, Dir dir, int del ) {
		int nr = r + dir.dr * del;
		int nc = c + dir.dc * del;

		return new Loc( nr, nc );
	}

	private static class RobotState {
		private boolean lastWasTurn;
		private int time;
		private Loc loc;
		private Dir heading;

		public RobotState( boolean lastWasTurn, int time, Loc loc, Dir heading ) {
			this.lastWasTurn = lastWasTurn;
			this.time = time;
			this.loc = loc;
			this.heading = heading;
		}

	}

	private static class Loc {
		private int r;
		private int c;

		public Loc( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + c;
			result = prime * result + r;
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
			Loc other = (Loc) obj;
			if ( c != other.c )
				return false;
			if ( r != other.r )
				return false;
			return true;
		}

	}

	private static enum Dir {
		north( -1, 0 ) {
			@Override
			public Dir left() {
				return west;
			}

			@Override
			public Dir right() {
				return east;
			}
		},
		west( 0, -1 ) {
			@Override
			public Dir left() {
				return south;
			}

			@Override
			public Dir right() {
				return north;
			}
		},
		south( 1, 0 ) {
			@Override
			public Dir left() {
				return east;
			}

			@Override
			public Dir right() {
				return west;
			}
		},
		east( 0, 1 ) {
			@Override
			public Dir left() {
				return north;
			}

			@Override
			public Dir right() {
				return south;
			}
		};

		public abstract Dir left();

		public abstract Dir right();

		private int dr;
		private int dc;

		private Dir( int dr, int dc ) {
			this.dr = dr;
			this.dc = dc;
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
