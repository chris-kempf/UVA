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

			Bend cur = Bend.start();
			Bend[] bends = getBends( numBends - 1 );
			for ( int j = numBends - 2; j >= 0; --j ) {
				if ( bends[j] != Bend.No ) {
					Bend next = bends[j];

					if ( next == Bend.pz ) {
						if ( cur == Bend.pz ) {
							cur = Bend.mx;
						} else if ( cur == Bend.mz ) {
							cur = Bend.px;
						} else {
							cur = next;
						}
					} else if ( next == Bend.mz ) {
						if ( cur == Bend.mz ) {
							cur = Bend.mx;
						} else if ( cur == Bend.pz ) {
							cur = Bend.px;
						} else {
							cur = next;
						}
					} else if ( next == Bend.py ) {
						if ( cur == Bend.py ) {
							cur = Bend.mx;
						} else if ( cur == Bend.my ) {
							cur = Bend.px;
						} else {
							cur = next;
						}
					} else {
						if ( cur == Bend.py ) {
							cur = Bend.px;
						} else if ( cur == Bend.my ) {
							cur = Bend.py;
						} else {
							cur = next;
						}
					}
				}
			}

			System.out.println( cur.bendName );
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
		pz( "+z" ), mz( "-1" ), py( "+y" ), my( "-y" ), px( "+x" ), mx( "-x" ), No( "No" );

		private String bendName;

		public static Bend fromBend( String str ) {
			if ( "+z".equals( str ) ) {
				return pz;
			} else if ( "-z".equals( str ) ) {
				return mz;
			} else if ( "+y".equals( str ) ) {
				return py;
			} else if ( "-y".equals( str ) ) {
				return my;
			} else if ( "+x".equals( str ) ) {
				return px;
			} else if ( "-x".equals( str ) ) {
				return mx;
			} else {
				return No;
			}
		}

		public static Bend next( Bend current, Bend dir ) {
			switch ( current ) {
				case pz :
					return fromPz( dir );
				case mz :
					return fromMz( dir );
				case mx :
					return fromMx( dir );
				case px :
					return fromPx( dir );
				case my :
					return fromMy( dir );
				case py :
					return fromPy( dir );
				default:
					return current;
			}
		}

		private static Bend fromPy( Bend dir ) {
			switch ( dir ) {
				case py :
					return mx;
				case my :
					return px;
				default:
					return dir;
			}
		}

		private static Bend fromMy( Bend dir ) {
			switch ( dir ) {
				case py :
					return px;
				case my :
					return mx;
				default:
					return dir;
			}
		}

		private static Bend fromPx( Bend dir ) {
			switch ( dir ) {
				case px :
					return pz;
				case mx :
					return mz;
				default:
					return dir;
			}
		}

		private static Bend fromMx( Bend dir ) {
			switch ( dir ) {
				case px :
					return mz;
				case mx :
					return pz;
				default:
					return dir;
			}
		}

		private static Bend fromMz( Bend dir ) {
			switch ( dir ) {
				case pz :
					return px;
				case mz :
					return mx;
				default:
					return mz;
			}
		}

		private static Bend fromPz( Bend dir ) {
			switch ( dir ) {
				case mz :
					return px;
				case pz :
					return mx;
				default:
					return pz;
			}
		}

		public static Bend start() {
			return px;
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
