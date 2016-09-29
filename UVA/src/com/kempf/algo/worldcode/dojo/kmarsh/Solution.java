package com.kempf.algo.worldcode.dojo.kmarsh;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private int R;
	private int C;
	private int[][] colJumps;
	private int[][] rowJumps;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		R = reader.nextInt();
		C = reader.nextInt();

		char[][] m = new char[ R ][];
		for ( int r = 0; r < R; ++r ) {
			m[r] = reader.readln().trim().toCharArray();
		}
		fillJumpTables( m );

		int best = 0;
		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( m[r][c] == '.' ) {
					int bestPerimeter = calcBest( new Coord( r, c ) );

					if ( bestPerimeter > best ) {
						best = bestPerimeter;
					}
				}
			}
		}

		System.out.println( best > 0 ? best : "impossible" );
	}

	private int calcBest( Coord ul ) {
		int maxCol = colJumps[ul.r][ul.c];
		if ( maxCol == -1 ) {
			return 0;
		}

		int best = 0;
		Coord ur = new Coord( ul.r, maxCol );

		while ( !ul.equals( ur ) ) {
			int curPerimeter = bestPerimeter( ul, ur );

			if ( curPerimeter > best ) {
				best = curPerimeter;
			}

			--ur.c;
		}

		return best;
	}

	private int bestPerimeter( Coord ul, Coord ur ) {
		int bottomRow = Math.min( rowJumps[ul.r][ul.c], rowJumps[ur.r][ur.c] );

		while ( bottomRow > ul.r ) {
			if ( colJumps[bottomRow][ul.c] >= ur.c ) {
				int ans = perimeter( bottomRow - ul.r, ur.c - ul.c );

				return ans;
			}

			--bottomRow;
		}

		return 0;
	}

	private int perimeter( int len, int width ) {
		if ( len == 0 || width == 0 ) {
			return 0;
		}

		return len * 2 + width * 2;
	}

	private void fillJumpTables( char[][] marsh ) {
		buildRowJumpTable( marsh );
		buildColJumpTable( marsh );
	}

	private void buildRowJumpTable( char[][] marsh ) {
		rowJumps = new int[ R ][ C ];
		for ( int r = 0; r < R; ++r ) {
			Arrays.fill( rowJumps[r], -1 );
		}

		for ( int c = 0; c < C; ++c ) {
			for ( int r = 0; r < R; ++r ) {
				if ( marsh[r][c] == '.' ) {
					int endr = r;

					while ( endr < R && marsh[endr][c] == '.' ) {
						++endr;
					}

					--endr;
					for ( int nr = endr; nr >= r; --nr ) {
						rowJumps[nr][c] = endr;
					}
				}
			}
		}
	}

	private void buildColJumpTable( char[][] marsh ) {
		colJumps = new int[ R ][ C ];
		for ( int r = 0; r < R; ++r ) {
			Arrays.fill( colJumps[r], -1 );
		}

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( marsh[r][c] == '.' ) {
					int endc = c;

					while ( endc < C && marsh[r][endc] == '.' ) {
						++endc;
					}

					--endc;
					for ( int nc = endc; nc >= c; --nc ) {
						colJumps[r][nc] = endc;
					}
				}
			}
		}
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( int x, int y ) {
			this.r = x;
			this.c = y;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + r;
			result = prime * result + c;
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
			Coord other = (Coord) obj;
			if ( r != other.r )
				return false;
			if ( c != other.c )
				return false;
			return true;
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

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
