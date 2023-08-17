package com.kempf.uva.graph.clean;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class GraphStandalones {

	protected static class Graph {

		@SuppressWarnings( "rawtypes" )
		private Set[] neighbors;

		public Graph( int V ) {
			neighbors = new Set[ V ];
		}

		public int V() {
			return neighbors.length;
		}

		@SuppressWarnings( "unchecked" )
		public Set<Integer> adj( int v ) {
			if ( neighbors[v] == null ) {
				return Collections.emptySet();
			}

			return neighbors[v];
		}

		public void addEdge( int v, int w ) {
			addDirectedEdge( v, w );
			addDirectedEdge( w, v );
		}

		@SuppressWarnings( "unchecked" )
		private void addDirectedEdge( int v, int w ) {  
			if ( neighbors[v] == null ) {
				neighbors[v] = new HashSet<Integer>();
			}

			neighbors[v].add( w );
		}

	}

}
