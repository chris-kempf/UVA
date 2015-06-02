package com.kempf.uva1047;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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
		int caseId = 1;

		while ( true ) {
			int towersPlanned = reader.nextInt();
			int built = reader.nextInt();

			if ( towersPlanned == 0 && built == 0 ) {
				break;
			}

			System.out.println( String.format( "Case Number  %d", caseId++ ) );
			pickTowers( new TowerManager( towersPlanned, reader ), built );
			System.out.println();
		}
	}

	private void pickTowers( TowerManager manager, int built ) {
		List<Tower> towers = new ArrayList<Tower>( 32 );
		int numTowers = manager.numTowers();
		int limit = (int) Math.pow( 2, numTowers );
		TowerConfig bestConfig = null;

		for ( int state = 1; state < limit; ++state ) {
			towers.clear();

			for ( int i = 0; i < numTowers; ++i ) {
				if ( ( masks[i] & state ) == masks[i] ) {
					towers.add( manager.towers[i] );
				}
			}

			if ( towers.size() == built ) {
				TowerConfig newConfig = manager.score( towers );

				if ( bestConfig == null || newConfig.compareTo( bestConfig ) < 0 ) {
					bestConfig = newConfig;
				}
			}
		}

		System.out.println( "Number of Customers: " + bestConfig.peopleServed );
		System.out.println( "Locations recommended:" + bestConfig.locationString );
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

		public TowerConfig score( List<Tower> towers ) {
			int people = 0;

			for ( Tower tower : towers ) {
				people += tower.people;
			}

			for ( CommonServiceArea csa : csas ) {
				int towerMembers = 0;

				for ( Tower tower : towers ) {
					if ( csa.containsTower( tower.id ) ) {
						++towerMembers;
					}
				}

				if ( towerMembers > 0 ) {
					people -= ( towerMembers - 1 ) * csa.peopleCovered;
				}
			}

			return new TowerConfig( people, buildLocationString( towers ) );
		}

		private String buildLocationString( List<Tower> towers ) {
			StringBuilder buffer = new StringBuilder( 128 );

			for ( Tower tower : towers ) {
				buffer.append( ' ' ).append( tower.id );
			}

			return buffer.toString();
		}

		public int numTowers() {
			return towers.length;
		}
	}

	private static class TowerConfig implements Comparable<TowerConfig> {
		private int peopleServed;
		private String locationString;

		public TowerConfig( int peopleServed, String locationString ) {
			this.peopleServed = peopleServed;
			this.locationString = locationString;
		}

		@Override
		public int compareTo( TowerConfig o ) {
			int dif = o.peopleServed - peopleServed;

			if ( dif != 0 ) {
				return dif;
			}

			return locationString.compareTo( o.locationString );
		}

	}

	private static class CommonServiceArea {
		private Set<Integer> towerIds = new HashSet<Integer>();
		private int peopleCovered;

		public CommonServiceArea( InputReader reader ) {
			int numTowers = reader.nextInt();

			for ( int i = 0; i < numTowers; ++i ) {
				towerIds.add( reader.nextInt() );
			}

			peopleCovered = reader.nextInt();
		}

		public boolean containsTower( int towerId ) {
			return towerIds.contains( towerId );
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
