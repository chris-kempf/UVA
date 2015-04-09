package com.kempf.uva11572;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.LinkedHashSet;

class Main {

	void solve() throws IOException {
		int cases = Integer.parseInt( Main.readln().trim() );
		for ( int i = 0; i < cases; ++i ) {
			int f = Integer.parseInt( Main.readln().trim() );
			LinkedHashSet<Integer> flakes = new LinkedHashSet<Integer>();

			int flakeBag = 0;

			for ( int j = 0; j < f; ++j ) {
				int next = Integer.parseInt( Main.readln() );

				if ( flakes.contains( next ) ) {
					if ( flakes.size() > flakeBag ) {
						flakeBag = flakes.size();
					}

					boolean done = false;
					for ( Iterator<Integer> fIt = flakes.iterator(); fIt.hasNext() && !done; ) {
						int fnext = fIt.next();

						if ( fnext == next ) {
							done = true;
						}

						fIt.remove();
					}
				}
				flakes.add( next );
			}

			if ( flakes.size() > flakeBag ) {
				System.out.println( flakes.size() );
			} else {
				System.out.println( flakeBag );
			}
		}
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
