package com.kempf.uva11507;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int numBends = Integer.parseInt( input );

			if ( numBends == 0 ) {
				break;
			}

			Bend[] bends = getBends( numBends - 1 );
			Bend currentDirection = Bend.PlusX;

			for ( int j = 0; j < bends.length; ++j ) {
				if ( bends[j] != Bend.No ) {
					Bend nextBend = bends[j];
					currentDirection = Bend.next( currentDirection, nextBend );
				}
			}

			System.out.println( currentDirection.bendName );
		}
	}

	private Bend[] getBends( int num ) throws IOException {
		Bend[] bend = new Bend[ num ];
		int idx = 0;
		StringTokenizer data = new StringTokenizer( Main.readln() );

		while ( data.hasMoreTokens() ) {
			Bend dir = Bend.fromBend( data.nextToken() );
			bend[idx++] = dir;
		}

		return bend;
	}

	private static enum Bend {
		PlusZ( "+z" ), MinusZ( "-z" ), PlusY( "+y" ), MinusY( "-y" ), PlusX( "+x" ), MinusX( "-x" ), No( "No" );

		private String bendName;

		public static Bend fromBend( String str ) {
			if ( "+z".equals( str ) ) {
				return PlusZ;
			} else if ( "-z".equals( str ) ) {
				return MinusZ;
			} else if ( "+y".equals( str ) ) {
				return PlusY;
			} else if ( "-y".equals( str ) ) {
				return MinusY;
			} else if ( "+x".equals( str ) ) {
				return PlusX;
			} else if ( "-x".equals( str ) ) {
				return MinusX;
			} else {
				return No;
			}
		}

		public static Bend next( Bend current, Bend dir ) {
			switch ( current ) {
				case PlusZ :
					return fromPlusZ( dir );
				case MinusZ :
					return fromMinusZ( dir );
				case MinusX :
					return fromMinusX( dir );
				case PlusX :
					return fromPlusX( dir );
				case MinusY :
					return fromMinusY( dir );
				case PlusY :
					return fromPlusY( dir );
				default:
					return current;
			}
		}

		//checked
		private static Bend fromPlusY( Bend dir ) {
			switch ( dir ) {
				case PlusY :
					return MinusX;
				case MinusY :
					return PlusX;
				default:
					return PlusY;
			}
		}

		//checked
		private static Bend fromMinusY( Bend dir ) {
			switch ( dir ) {
				case PlusY :
					return PlusX;
				case MinusY :
					return MinusX;
				default:
					return MinusY;
			}
		}

		//checked
		private static Bend fromPlusX( Bend dir ) {
			return dir;
		}

		private static Bend fromMinusX( Bend dir ) {
			switch ( dir ) {
				case PlusZ :
					return MinusZ;
				case MinusZ :
					return PlusZ;
				case PlusY :
					return MinusY;
				case MinusY :
					return PlusY;
			}
			return dir;
		}

		//checked
		private static Bend fromMinusZ( Bend dir ) {
			switch ( dir ) {
				case PlusZ :
					return PlusX;
				case MinusZ :
					return MinusX;
				default:
					return MinusZ;
			}
		}

		private static Bend fromPlusZ( Bend dir ) {
			switch ( dir ) {
				case PlusZ :
					return MinusX;
				case MinusZ :
					return PlusX;
				default:
					return PlusZ;
			}
		}

		private Bend( String bendName ) {
			this.bendName = bendName;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
