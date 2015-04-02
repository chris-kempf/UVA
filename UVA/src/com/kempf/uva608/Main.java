package com.kempf.uva608;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		int n = Integer.parseInt( Main.readln() );

		for ( int i = 0; i < n; ++i ) {
			Weighing one = new Weighing( Main.readln() );
			Weighing two = new Weighing( Main.readln() );
			Weighing three = new Weighing( Main.readln() );

			Set<Character> allCoins = getCoinSet();
			allCoins.removeAll( one.getProper() );
			allCoins.removeAll( two.getProper() );
			allCoins.removeAll( three.getProper() );

			WeighResult nonEven;
			if ( one.getResult() != WeighResult.even ) {
				nonEven = one.getResult();
			} else if ( two.getResult() != WeighResult.even ) {
				nonEven = two.getResult();
			} else {
				nonEven = three.getResult();
			}

			char counterfeit = 'A';
			for ( char rem : allCoins ) {
				counterfeit = rem;
			}

			if ( nonEven == WeighResult.down ) {
				
			}
			System.out.println( counterfeit + " is the counterfeit coin and it is light." );
		}
	}

	private Set<Character> getCoinSet() {
		Set<Character> coins = new HashSet<Character>();

		for ( char c : "ABCDEFGHIJKL".toCharArray() ) {
			coins.add( c );
		}

		return coins;
	}

	private static class Weighing {
		private Set<Character> proper = new HashSet<Character>();
		private WeighResult result;

		public Weighing( String desc ) {
			init( desc );
		}

		public WeighResult getResult() {
			return result;
		}

		public Set<Character> getProper() {
			return proper;
		}

		private void init( String desc ) {
			StringTokenizer toke = new StringTokenizer( desc );

			String left = toke.nextToken();
			String right = toke.nextToken();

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
