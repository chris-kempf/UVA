package com.kempf.uva1047;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static int[] masks;

	static {
		masks = new int[ 20 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int towersPlanned = reader.nextInt();
			int built = reader.nextInt();

			if ( towersPlanned == 0 && built == 0 ) {
				break;
			}

			pickTowers( new TowerManager( towersPlanned, reader ), built );
		}
	}

	private void pickTowers( TowerManager manager, int built ) {
		List<Tower> towers = new ArrayList<Tower>( 32 );
		int numTowers = manager.numTowers();
		int limit = (int) Math.pow( 2, numTowers );

		for ( int state = 1; state < limit; ++state ) {
			towers.clear();

			for ( int i = 0; i < numTowers; ++i ) {
				if ( ( masks[i] & state ) == masks[i] ) {
					towers.add( manager.towers[i] );
				}
			}

			if ( towers.size() == built ) {
				//check totals
			}
		}
	}

	private static class TowerManager {
		private Tower[] towers;
		private CommonServiceArea[] csas;

		public TowerManager( int towersPlanned, InputReader reader ) {
			towers = new Tower[ towersPlanned ];

			for ( int i = 0; i < towersPlanned; ++i ) {
				towers[i] = new Tower( i + 1, reader.nextInt() );
			}

			csas = new CommonServiceArea[ reader.nextInt() ];
			for ( int i = 0; i < csas.length; ++i ) {
				csas[i] = new CommonServiceArea( reader );
			}
		}

		public int numTowers() {
			return towers.length;
		}
	}

	private static class CommonServiceArea {
		private int[] towerIds;
		private int peopleCovered;

		public CommonServiceArea( InputReader reader ) {
			towerIds = new int[ reader.nextInt() ];

			for ( int i = 0; i < towerIds.length; ++i ) {
				towerIds[i] = reader.nextInt();
			}

			peopleCovered = reader.nextInt();
		}
	}

	private static class Tower {
		private int id;
		private int people;

		public Tower( int id, int people ) {
			this.id = id;
			this.people = people;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
