package com.kempf.uva514;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int N = Integer.parseInt( input );

			if ( N == 0 ) {
				break;
			}

			while ( true ) {
				List<Integer> originalCarOrder = getInitialCarList( N );
				List<Integer> desiredCarOrder = desired( Main.readln(), N );

				if ( desiredCarOrder == null ) {
					System.out.println();
					break;
				}

				Stack<Integer> station = new Stack<Integer>();
				boolean failed = false;

				int originalCarIdx = 0;
				int desiredCardIdx = 0;
				while ( desiredCardIdx < N ) {
					int nextDesired = desiredCarOrder.get( desiredCardIdx );

					if ( !station.isEmpty() && station.peek() == nextDesired ) {
						station.pop();
					} else {
						while ( originalCarIdx < N && nextDesired != originalCarOrder.get( originalCarIdx ) ) {
							station.push( originalCarOrder.get( originalCarIdx++ ) );
						}

						if ( originalCarIdx < N ) {
							station.push( originalCarOrder.get( originalCarIdx++ ) );
						}

						if ( station.peek() != nextDesired ) {
							failed = true;
							break;
						}

						station.pop();
					}

					++desiredCardIdx;
				}

				if ( failed ) {
					System.out.println( "No" );
				} else {
					System.out.println( "Yes" );
				}
			}
		}
	}

	private List<Integer> desired( String s, int N ) {
		List<Integer> cars = new ArrayList<Integer>();
		StringTokenizer data = new StringTokenizer( s );

		while ( data.hasMoreTokens() ) {
			cars.add( Integer.parseInt( data.nextToken() ) );
		}

		if ( cars.size() == 1 && cars.get( 0 ) == 0 ) {
			return null;
		}

		return cars;
	}

	private List<Integer> getInitialCarList( int N ) {
		List<Integer> cars = new ArrayList<Integer>();

		for ( int i = 1; i <= N; ++i ) {
			cars.add( i );
		}

		return cars;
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
