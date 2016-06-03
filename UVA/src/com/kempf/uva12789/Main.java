package com.kempf.uva12789;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int R;
	private int C;
	private UF uf;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			R = reader.nextInt();

			if ( R == -1 ) {
				break;
			}

			C = reader.nextInt();
			int S = reader.nextInt();

			char[][] shield = new char[ R ][];
			for ( int r = 0; r < R; ++r ) {
				shield[r] = reader.readln().trim().toCharArray();
			}

			init( shield );
			int alien = 0;
			int nost = R * C + 1;
			Battle battle = new Battle();

			if ( uf.connected( alien, nost ) ) {
				battle.status = "0";
			}

			for ( int s = 1; s <= S; ++s ) {
				int shot = reader.nextInt();

				if ( !battle.decided() ) {
					processShot( shot, shield );

					if ( uf.connected( alien, nost ) ) {
						if ( shot > 0 ) {
							battle.status = String.valueOf( s );
						} else {
							battle.status = String.valueOf( -s );
						}
					}
				}
			}

			if ( battle.decided() ) {
				buffer.append( battle.status );
			} else {
				buffer.append( 'X' );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void processShot( int col, char[][] shield ) {
		if ( col > 0 ) {
			--col;
			for ( int r = 0; r < R; ++r ) {
				if ( shield[r][col] == '#' ) {
					shield[r][col] = '.';
					unionNeighborCells( shield, r, col );
					return;
				}
			}
		} else {
			col = -col;
			--col;
			for ( int r = R - 1; r >= 0; --r ) {
				if ( shield[r][col] == '#' ) {
					shield[r][col] = '.';
					unionNeighborCells( shield, r, col );
					return;
				}
			}
		}
	}

	private void init( char[][] shield ) {
		int shieldCells = R * C;
		uf = new UF( shieldCells + 2 );

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( shield[r][c] == '.' ) {
					unionNeighborCells( shield, r, c );
				}
			}
		}
	}

	private void unionNeighborCells( char[][] shield, int r, int c ) {
		for ( int del = 0; del < dr.length; ++del ) {
			int v = vert( r, c );
			int nr = r + dr[del];
			int nc = c + dc[del];

			if ( nr >= 0 && nr < R && nc >= 0 && nc < C && shield[nr][nc] == '.' ) {
				uf.union( v, vert( nr, nc ) );
			} else if ( nr == -1 && nc >= 0 && nc < C ) {
				uf.union( v, 0 );
			} else if ( nr == R && nc >= 0 && nc < C ) {
				uf.union( v, R * C + 1 );
			}
		}
	}

	private int vert( int r, int c ) {
		return r * C + c + 1;
	}

	private static class Battle {
		private String status;

		public boolean decided() {
			return status != null;
		}
	}

	private static class UF {
		private int[] id;
		private int[] sz;

		public UF( int N ) {
			id = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				id[i] = i;
			}

			sz = new int[ N ];
			Arrays.fill( sz, 1 );
		}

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

	private static class SymbolTable {
		private Map<String, Integer> symbolToId = new HashMap<String, Integer>();
		private int nextId;

		public int getId( String symbol ) {
			Integer id = symbolToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				symbolToId.put( symbol, nextId++ );
			}

			return id;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) throws UnsupportedEncodingException {
			reader = new BufferedReader( new InputStreamReader( stream, "ISO-8859-1" ), 65536 );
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

			try {
				return Integer.parseInt( next );
			} catch ( Throwable t ) {
				return -1;
			}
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
