package com.kempf.uva10158;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class CopyOfMain {

	private static final int MAX = 10000;
	private static int[] SELVES = new int[ MAX ];
	private static int[] SZ = new int[ MAX ];

	static {
		for ( int i = 0; i < SELVES.length; ++i ) {
			SELVES[i] = i;
			SZ[i] = 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] friends = new int[ MAX ];
		int[] szFriends = new int[ MAX ];
		int[] enemies = new int[ MAX ];
		int[] szEnemies = new int[ MAX ];

		int n = reader.nextInt();
		System.arraycopy( SELVES, 0, friends, 0, n );
		System.arraycopy( SZ, 0, szFriends, 0, n );
		UF ufFriends = new UF( friends, szFriends );

		System.arraycopy( SELVES, 0, enemies, 0, n );
		System.arraycopy( SZ, 0, szEnemies, 0, n );
		UF ufEnemies = new UF( enemies, szEnemies );

		while ( true ) {
			int c = reader.nextInt();
			int x = reader.nextInt();
			int y = reader.nextInt();

			if ( c == 0 && x == 0 && y == 0 ) {
				break;
			}

			switch ( c ) {
				case 1 :
					if ( ufEnemies.connected( x, y ) ) {
						System.out.println( -1 );
					} else {
						ufFriends.union( x, y );
					}
					break;
				case 2 :
					if ( ufFriends.connected( x, y ) ) {
						System.out.println( -1 );
					} else {
						ufEnemies.union( x, y );
					}
					break;
				case 3 :
					if ( ufFriends.connected( x, y ) ) {
						System.out.println( 1 );
					} else {
						System.out.println( 0 );
					}
					break;
				case 4 :
					if ( ufEnemies.connected( x, y ) ) {
						System.out.println( 1 );
					} else {
						System.out.println( 0 );
					}
			}
		}
	}

	public class UF {
		private int[] id;
		private int[] sz;

		public UF( int[] id, int[] sz ) {
			this.id = id;
			this.sz = sz;
		}

		private int root( int i ) {
			while ( i != id[i] ) {
				id[i] = id[id[i]];
				i = id[i];
			}

			return i;
		}

		public int size( int p ) {
			return sz[root( p )];
		}

		public boolean connected( int p, int q ) {
			return root( p ) == root( q );
		}

		public void union( int p, int q ) {
			int i = root( p );
			int j = root( q );

			if ( i == j ) {
				return;
			}

			if ( sz[i] < sz[j] ) {
				id[i] = j;
				sz[j] += sz[i];
			} else {
				id[j] = i;
				sz[i] += sz[j];
			}
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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
