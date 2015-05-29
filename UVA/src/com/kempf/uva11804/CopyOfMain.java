package com.kempf.uva11804;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Player> players = new ArrayList<Player>( 10 );
		Set<Player> playerSet = new HashSet<Player>();

		for ( int i = 1; i <= cases; ++i ) {
			players.clear();
			playerSet.clear();
			Formation bestFormation = null;

			for ( int j = 0; j < 10; ++j ) {
				players.add( new Player( reader ) );
			}

			for ( int a = 0; a < 10; ++a ) {
				for ( int b = 0; b < 10; ++b ) {
					if ( b == a ) {
						continue;
					}

					for ( int c = 0; c < 10; ++c ) {
						if ( b == c || a == c ) {
							continue;
						}

						for ( int d = 0; d < 10; ++d ) {
							if ( c == d || b == d || a == d ) {
								continue;
							}

							for ( int e = 0; e < 10; ++e ) {
								if ( d == e || c == e || b == e || a == e ) {
									continue;
								}

								playerSet.clear();
								playerSet.addAll( players );

								List<Player> attack = new ArrayList<Player>();
								attack.add( players.get( a ) );
								attack.add( players.get( b ) );
								attack.add( players.get( c ) );
								attack.add( players.get( d ) );
								attack.add( players.get( e ) );

								playerSet.removeAll( attack );
								List<Player> defend = new ArrayList<Player>( playerSet );
								Formation next = new Formation( attack, defend );

								if ( bestFormation == null || bestFormation.isBetter( next ) ) {
									bestFormation = next;
								}
							}
						}
					}
				}
			}

			System.out.println( "Case " + i + ":" );
			System.out.println( bestFormation );
		}
	}

	private static class Formation {
		private static final int UNSET = -1;

		private List<Player> attack = new ArrayList<Player>();
		private List<Player> defend = new ArrayList<Player>();
		private int attackScore = UNSET;
		private int defendScore = UNSET;

		public Formation( List<Player> attack, List<Player> defend ) {
			this.attack = attack;
			this.defend = defend;
			Collections.sort( attack );
			Collections.sort( defend );
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 256 );

			appendNames( attack, buffer );
			appendNames( defend, buffer );

			return buffer.toString();
		}

		private void appendNames( List<Player> players, StringBuilder buffer ) {
			buffer.append( '(' );

			for ( int i = 0; i < 5; ++i ) {
				if ( i == 0 ) {
					buffer.append( players.get( i ).name );
				} else {
					buffer.append( ", " ).append( players.get( i ).name );
				}
			}

			buffer.append( ")\n" );
		}

		public boolean isBetter( Formation other ) {
			int attackDif = other.getAttackScore() - this.getAttackScore();

			if ( attackDif != 0 ) {
				return attackDif > 0;
			}

			int defendDif = other.getDefendScore() - this.getDefendScore();

			if ( defendDif != 0 ) {
				return defendDif > 0;
			}

			for ( int i = 0; i < 5; ++i ) {
				int nameDif = other.attack.get( i ).name.compareTo( attack.get( i ).name );

				if ( nameDif != 0 ) {
					return nameDif < 0;
				}
			}

			return false;
		}

		public int getAttackScore() {
			if ( attackScore == UNSET ) {
				attackScore = 0;

				for ( Player player : attack ) {
					attackScore += player.attack;
				}
			}

			return attackScore;
		}

		public int getDefendScore() {
			if ( defendScore == UNSET ) {
				defendScore = 0;

				for ( Player player : defend ) {
					defendScore += player.defend;
				}
			}

			return defendScore;
		}

	}

	private static class Player implements Comparable<Player> {
		private String name;
		private int attack;
		private int defend;

		public Player( InputReader reader ) {
			name = reader.next();
			attack = reader.nextInt();
			defend = reader.nextInt();
		}

		@Override
		public int compareTo( Player o ) {
			int dif = o.attack - attack;
			
			if ( dif != 0 ) {
				 return dif;
			}
			
			dif = o.defend - defend;
			
			if ( dif != 0 ) {
				return dif;
			}
			
			return name.compareTo( o.name );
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
