package com.kempf.uva10973;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class InGen {

	public static void main( String[] args ) {
		int CASES = Integer.parseInt( args[0] );
		int VERTS = Integer.parseInt( args[1] );
		int EDGES = Integer.parseInt( args[2] );

		Random randy = new Random( System.currentTimeMillis() );
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			System.out.println( VERTS + " " + EDGES );
			Set<Edge> used = new HashSet<Edge>();

			for ( int j = 0; j < EDGES; ++j ) {
				Edge edge = new Edge( randy.nextInt( VERTS ) + 1, randy.nextInt( VERTS ) + 1 );

				if ( edge.e != edge.s && !used.contains( edge ) ) {
					used.add( edge );
					System.out.println( edge.s + " " + edge.e );
				} else {
					--j;
				}
			}
		}
	}

	private static class Edge {
		private int s;
		private int e;

		public Edge( int s, int e ) {
			this.s = s;
			this.e = e;

			if ( s > e ) {
				this.s = e;
				this.e = s;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + e;
			result = prime * result + s;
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
			if ( e != other.e )
				return false;
			if ( s != other.s )
				return false;
			return true;
		}

	}

}
