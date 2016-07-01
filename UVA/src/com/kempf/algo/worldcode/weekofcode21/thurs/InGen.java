package com.kempf.algo.worldcode.weekofcode21.thurs;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class InGen {

	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		int V = 34;
		int E = intInRange( 1, V * ( V - 1 ) / 2 );
		//		int E = V + 5;
		System.out.println( V + " " + E );

		for ( int v = 0; v < V; ++v ) {
			if ( v > 0 ) {
				System.out.print( " " );
			}
			System.out.print( intInRange( 0, 15 ) );
			//			System.out.print( 9 );
		}

		System.out.println();
		Set<Edge> used = new HashSet<Edge>();
		for ( int e = 0; e < E; ++e ) {
			Edge n = new Edge( intInRange( 1, V ), intInRange( 1, V ) );

			if ( n.w == n.v || used.contains( n ) ) {
				--e;
			} else {
				System.out.println( n.v + " " + n.w );
				used.add( n );
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

	private static class Edge {
		private int v;
		private int w;

		public Edge( int v, int w ) {
			this.v = v;
			this.w = w;

			if ( v > w ) {
				this.v = w;
				this.w = v;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + v;
			result = prime * result + w;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Edge other = (Edge) obj;
			if ( v != other.v )
				return false;
			if ( w != other.w )
				return false;
			return true;
		}

	}

}
