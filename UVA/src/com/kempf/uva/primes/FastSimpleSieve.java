package com.kempf.uva.primes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FastSimpleSieve {
	static class Pair {
		int p1;
		int p2;

		public Pair( int p1, int p2 ) {
			this.p1 = p1;
			this.p2 = p2;
		}

		public String toString() {
			return "(" + this.p1 + ", " + this.p2 + ")";
		}
	}

	static List<Pair> twins( int N ) {
		boolean[] prime = new boolean[ N + 1 ];
		Arrays.fill( prime, true );

		prime[0] = prime[1] = false;
		for ( int p = 2; p * p <= N; ++p ) {
			if ( prime[p] ) {
				for ( int i = p * p; i <= N; i += p ) {
					prime[i] = false;
				}
			}
		}

		List<Pair> twins = new ArrayList<Pair>();
		for ( int i = 0; i <= N - 2; ++i ) {
			if ( prime[i] && prime[i + 2] ) {
				twins.add( new Pair( i, i + 2 ) );
			}
		}

		return twins;
	}
}
