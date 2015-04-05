package com.kempf.uva10855;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );
			int N = Integer.parseInt( data.nextToken() );
			int n = Integer.parseInt( data.nextToken() );

			if ( N == 0 && n == 0 ) {
				break;
			}

			char[][] bigGrid = new char[ N ][];
			char[][] lilGrid = new char[ n ][];

			for ( int i = 0; i < N; ++i ) {
				bigGrid[i] = Main.readln().trim().toCharArray();
			}

			for ( int i = 0; i < n; ++i ) {
				lilGrid[i] = Main.readln().trim().toCharArray();
			}

			StringBuilder buffer = new StringBuilder( 128 );
			for ( int rot = 0; rot < 4; ++rot ) {
				buffer.append( countOccs( bigGrid, lilGrid ) ).append( ' ' );
				lilGrid = rotate90( lilGrid );
			}

			System.out.println( buffer.toString().trim() );
		}
	}

	protected int countOccs( char[][] bigGrid, char[][] lilGrid ) {
		int idxLimit = bigGrid.length - lilGrid.length;
		int szLil = lilGrid.length;
		int occs = 0;

		for ( int sr = 0; sr <= idxLimit; ++sr ) {
			for ( int sc = 0; sc <= idxLimit; ++sc ) {
				boolean matches = true;

				for ( int rl = 0; rl < szLil && matches; ++rl ) {
					for ( int cl = 0; cl < szLil; ++cl ) {
						if ( lilGrid[rl][cl] != bigGrid[sr + rl][sc + cl] ) {
							matches = false;
							break;
						}
					}
				}

				if ( matches ) {
					++occs;
				}
			}
		}

		return occs;
	}

	protected char[][] rotate90( char[][] chars ) {
		int size = chars.length;
		char[][] rot = new char[ size ][ size ];
		int curCol = size - 1;

		for ( int r = 0; r < size; ++r ) {
			for ( int c = 0; c < size; ++c ) {
				rot[c][curCol] = chars[r][c];
			}

			--curCol;
		}

		return rot;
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
