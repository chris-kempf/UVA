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

			Set<Character> allCoins = getCoinSet();
			allCoins.removeAll( one.getProper() );
			allCoins.removeAll( two.getProper() );
			allCoins.removeAll( three.getProper() );

			char counterfeit = 'A';
			for ( char rem : allCoins ) {
				counterfeit = rem;
			}

			CounterfeitType type = CounterfeitType.unset;
			for ( Weighing weighing : new Weighing[] { one, two, three } ) {
				CounterfeitType cur = getType( weighing, counterfeit );

				if ( cur != CounterfeitType.unset ) {
					type = cur;
					break;
				}
			}

			System.out.println( counterfeit + " is the counterfeit coin and it is " + type + "." );
		}
	}

	private Set<Character> getCoinSet() {
		Set<Character> coins = new HashSet<Character>();

		for ( char c : ALL ) {
			coins.add( c );
		}

		return coins;
	}

	private CounterfeitType getType( Weighing weigh, char counterfeit ) {
		if ( weigh.isUnEven() ) {
			if ( weigh.isOnLeft( counterfeit ) ) {
				if ( weigh.result == WeighResult.up ) {
					return CounterfeitType.heavy;
				} else {
					return CounterfeitType.light;
				}
			} else {
				if ( weigh.result == WeighResult.up ) {
					return CounterfeitType.light;
				} else {
					return CounterfeitType.heavy;
				}
			}
		}

		return CounterfeitType.unset;
	}

	private static enum CounterfeitType {
		heavy, light, unset;
	}

	private static class Weighing {
		private Set<Character> proper = new HashSet<Character>();
		private String left;
		private String right;
		private WeighResult result;

		public Weighing( String desc ) {
			init( desc );
		}

		public boolean isUnEven() {
			return result == WeighResult.down || result == WeighResult.up;
		}

		public WeighResult getResult() {
			return result;
		}

		public Set<Character> getProper() {
			return proper;
		}

		public boolean isOnLeft( char targ ) {
			return left.indexOf( targ ) != -1;
		}

		public boolean isOnRight( char targ ) {
			return right.indexOf( targ ) != -1;
		}

		private void init( String desc ) {
			StringTokenizer toke = new StringTokenizer( desc );

			left = toke.nextToken();
			right = toke.nextToken();
			result = WeighResult.valueOf( toke.nextToken() );

			if ( result == WeighResult.even ) {
				for ( char c : ( left + right ).toCharArray() ) {
					proper.add( c );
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
