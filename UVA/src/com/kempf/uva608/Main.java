package com.kempf.uva608;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final char[] ALL = "ABCDEFGHIJKL".toCharArray();

	void solve() throws IOException {
		int n = Integer.parseInt( Main.readln() );

		for ( int i = 0; i < n; ++i ) {
			Weighing one = new Weighing( Main.readln() );
			Weighing two = new Weighing( Main.readln() );
			Weighing three = new Weighing( Main.readln() );

			char counterfeit = '0';
			int maxOccCount = 0;
			CounterfeitType counterfeitType = CounterfeitType.unset;
			Set<Character> evens = new HashSet<Character>();

			for ( Weighing weighing : new Weighing[] { one, two, three } ) {
				evens.addAll( weighing.getEvens() );
			}

			for ( char currentCounterfeit : ALL ) {
				if ( evens.contains( currentCounterfeit ) ) {
					continue;
				}

				int currentOccCount = 0;
				CounterfeitType currentType = CounterfeitType.unset;

				for ( Weighing weighing : new Weighing[] { one, two, three } ) {
					if ( weighing.contains( currentCounterfeit ) && weighing.isUnEven() ) {
						CounterfeitType current = weighing.getType( currentCounterfeit );

						if ( current != CounterfeitType.unset ) {
							if ( currentType == CounterfeitType.unset ) {
								currentType = current;
							} else if ( current != currentType ) {
								currentOccCount = 0;
								break;
							}

							++currentOccCount;
						}
					}
				}

				if ( currentOccCount > maxOccCount ) {
					counterfeit = currentCounterfeit;
					maxOccCount = currentOccCount;
					counterfeitType = currentType;
				}
			}

			System.out.println( counterfeit + " is the counterfeit coin and it is " + counterfeitType + "." );
		}
	}

	private static enum CounterfeitType {
		heavy, light, unset;
	}

	private static class Weighing {
		private Set<Character> evens = new HashSet<Character>();
		private String left;
		private String right;
		private WeighResult result;

		public Weighing( String desc ) {
			init( desc );
		}

		public Set<Character> getEvens() {
			return evens;
		}

		public boolean isUnEven() {
			return result == WeighResult.down || result == WeighResult.up;
		}

		public boolean contains( char c ) {
			return ( left + right ).indexOf( c ) != -1;
		}

		private CounterfeitType getType( char counterfeit ) {
			if ( isUnEven() ) {
				if ( isOnLeft( counterfeit ) ) {
					if ( result == WeighResult.up ) {
						return CounterfeitType.heavy;
					} else {
						return CounterfeitType.light;
					}
				} else {
					if ( result == WeighResult.up ) {
						return CounterfeitType.light;
					} else {
						return CounterfeitType.heavy;
					}
				}
			}

			return CounterfeitType.unset;
		}

		private boolean isOnLeft( char targ ) {
			return left.indexOf( targ ) != -1;
		}

		private boolean isOnRight( char targ ) {
			return right.indexOf( targ ) != -1;
		}

		private void init( String desc ) {
			StringTokenizer toke = new StringTokenizer( desc );

			left = toke.nextToken();
			right = toke.nextToken();
			result = WeighResult.valueOf( toke.nextToken() );

			if ( result == WeighResult.even ) {
				for ( char c : ( left + right ).toCharArray() ) {
					evens.add( c );
				}
			}
		}
	}

	private static enum WeighResult {
		even, up, down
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
