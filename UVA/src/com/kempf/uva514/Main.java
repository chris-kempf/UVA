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
				Stack<Integer> desired = desired( Main.readln(), N );

				if ( desired == null ) {
					break;
				}

				Stack<Integer> incoming = getNStack( N );

				while ( !desired.isEmpty() ) {
					int nextNeeded = desired.pop();
				}
			}
		}
	}

	private Stack<Integer> desired( String s, int N ) {
		Stack<Integer> cars = new Stack<Integer>();
		StringTokenizer data = new StringTokenizer( s );
		List<Integer> list = new ArrayList<Integer>( N );

		while ( data.hasMoreTokens() ) {
			list.add( Integer.parseInt( data.nextToken() ) );
		}

		if ( list.size() == 1 && list.get( 0 ) == 0 ) {
			return null;
		}

		for ( int j = N - 1; j >= 0; --j ) {
			cars.push( list.get( j ) );
		}

		return cars;
	}

	private Stack<Integer> getNStack( int N ) {
		Stack<Integer> cars = new Stack<Integer>();

		for ( int i = N; i > 0; --N ) {
			cars.push( i );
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
