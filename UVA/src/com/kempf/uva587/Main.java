package com.kempf.uva587;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int mapId = 1;

		while ( true ) {
			String line = reader.readln();

			if ( "END".equals( line ) ) {
				break;
			}

			if ( line.endsWith( "." ) ) {
				line = line.substring( 0, line.length() - 1 );
			}

			buffer.append( "Map #" ).append( mapId++ ).append( '\n' );
			String[] moveSpecs = line.split( "," );
			Point cur = new Point( 0.0, 0.0 );

			for ( String move : moveSpecs ) {
				MoveInfo info = MoveInfo.parse( move );
				cur = info.move.move( cur, info.dist );
			}

			buffer.append( String.format( "The treasure is located at (%.3f,%.3f).\n", cur.x, cur.y ) );
			buffer.append( String.format( "The distance to the treasure is %.3f.\n\n", Math.sqrt( cur.x * cur.x + cur.y * cur.y ) ) );
		}

		System.out.print( buffer );
	}

	private static class MoveInfo {
		private static final String[] MOVE_NAMES = new String[] { "NW", "NE", "SE", "SW", "S", "N", "W", "E" };
		private static final Move[] MOVE = new Move[] { Move.NW, Move.NE, Move.SE, Move.SW, Move.S, Move.N, Move.W, Move.E };

		private double dist;
		private Move move;

		public static MoveInfo parse( String move ) {
			for ( int i = 0; i < MOVE_NAMES.length; ++i ) {
				if ( move.endsWith( MOVE_NAMES[i] ) ) {
					move = move.replaceAll( MOVE_NAMES[i], "" );
					return new MoveInfo( Double.parseDouble( move ), MOVE[i] );
				}
			}

			return null;
		}

		public MoveInfo( double dist, Move move ) {
			this.dist = dist;
			this.move = move;
		}

	}

	private static enum Move {
		N {

			@Override
			public Point move( Point start, double dist ) {
				return new Point( start.x, start.y + dist );
			}

		},
		NE {

			@Override
			public Point move( Point start, double dist ) {
				double ab = Math.sqrt( dist * dist / 2 );
				return new Point( start.x + ab, start.y + ab );
			}

		},
		E {

			@Override
			public Point move( Point start, double dist ) {
				return new Point( start.x + dist, start.y );
			}

		},
		SE {

			@Override
			public Point move( Point start, double dist ) {
				double ab = Math.sqrt( dist * dist / 2 );
				return new Point( start.x + ab, start.y - ab );
			}

		},
		S {

			@Override
			public Point move( Point start, double dist ) {
				return new Point( start.x, start.y - dist );
			}

		},
		SW {

			@Override
			public Point move( Point start, double dist ) {
				double ab = Math.sqrt( dist * dist / 2 );
				return new Point( start.x - ab, start.y - ab );
			}

		},
		W {

			@Override
			public Point move( Point start, double dist ) {
				return new Point( start.x - dist, start.y );
			}

		},
		NW {

			@Override
			public Point move( Point start, double dist ) {
				double ab = Math.sqrt( dist * dist / 2 );
				return new Point( start.x - ab, start.y + ab );
			}
		};

		public abstract Point move( Point start, double dist );
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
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
