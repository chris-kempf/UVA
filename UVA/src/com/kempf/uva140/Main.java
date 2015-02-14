package com.kempf.uva140;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			processGraph( input );
		}
	}

	private void processGraph( String input ) {
		SimpleGraph graph = new SimpleGraph( input );
		int[] ids = graph.getSortedIdArray();
		Ordering bestOrdering = graph.buildOrdering( ids );

		PermutationGenerator generator = new DijkstrasPermutationGenerator( ids );
		while ( generator.hasNextPermutation() ) {
			Permutation perm = generator.nextPermutation();
			Ordering next = graph.buildOrdering( perm.getPermIndices() );

			if ( next.isBetterOrdering( bestOrdering ) ) {
				bestOrdering = next;
			}
		}

		System.out.println( bestOrdering.ordering + "-> " + bestOrdering.bandwidth );
	}

	private static class Ordering {
		private static final Ordering NULL_ORDERING = new Ordering( Integer.MAX_VALUE, "" );

		private final int bandwidth;
		private final String ordering;

		public Ordering( int bandwidth, String ordering ) {
			this.bandwidth = bandwidth;
			this.ordering = ordering;
		}

		public boolean isBetterOrdering( Ordering other ) {
			if ( this.bandwidth < other.bandwidth ) {
				return true;
			}

			if ( this.bandwidth == other.bandwidth ) {
				return this.ordering.compareTo( other.ordering ) < 0;
			}

			return false;
		}

	}

	private static class SimpleGraph {
		private SymbolTable table = new SymbolTable();
		private Map<Integer, Set<Integer>> idToAdjacent = new HashMap<Integer, Set<Integer>>();

		public SimpleGraph( String graph ) {
			init( graph );
		}

		public Ordering buildOrdering( int[] permutedIndices ) {
			Map<Integer, Integer> idToLocationInPermutedArray = buildPermutedIdxMap( permutedIndices );
			StringBuilder buffer = new StringBuilder( 32 );
			int bandwidth = 0;

			for ( int i = 0; i < permutedIndices.length; ++i ) {
				int currentId = permutedIndices[i];
				buffer.append( table.getSymbolForId( currentId ) ).append( ' ' );
				Set<Integer> adj = idToAdjacent.get( currentId );

				for ( int edge : adj ) {
					int locationOfVertex = idToLocationInPermutedArray.get( edge );
					int curBandwidth = Math.abs( i - locationOfVertex );

					if ( curBandwidth > bandwidth ) {
						bandwidth = curBandwidth;
					}
				}
			}

			return new Ordering( bandwidth, buffer.toString() );
		}

		private Map<Integer, Integer> buildPermutedIdxMap( int[] permutedIndices ) {
			Map<Integer, Integer> idToLocationInPermutedArray = new HashMap<Integer, Integer>();

			for ( int i = 0; i < permutedIndices.length; ++i ) {
				idToLocationInPermutedArray.put( permutedIndices[i], i );
			}

			return idToLocationInPermutedArray;
		}

		public int[] getSortedIdArray() {
			return table.getSortedIdArray();
		}

		private void init( String graph ) {
			String[] vertices = graph.split( ";" );

			for ( String vertex : vertices ) {
				String[] vertexAndArcs = vertex.split( ":" );

				String vertexName = vertexAndArcs[0].trim();
				int id = table.getIdForSymbol( vertexName );
				String arcs = vertexAndArcs[1].trim();
				Set<Integer> adjacencySet = getAdjacencySet( id );

				for ( int i = 0; i < arcs.length(); ++i ) {
					int otherVertex = table.getIdForSymbol( arcs.charAt( i ) + "" );
					adjacencySet.add( otherVertex );
					getAdjacencySet( otherVertex ).add( id );
				}
			}
		}

		private Set<Integer> getAdjacencySet( int id ) {
			Set<Integer> set = idToAdjacent.get( id );

			if ( set == null ) {
				set = new HashSet<Integer>();
				idToAdjacent.put( id, set );
			}

			return set;
		}

	}

	private static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int[] getSortedIdArray() {
			int[] nodes = new int[ nameToId.size() ];
			int idx = 0;

			for ( int id : nameToId.values() ) {
				nodes[idx++] = id;
			}

			Arrays.sort( nodes );
			return nodes;
		}

		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

		public int getIdForSymbol( String symbol ) {
			Integer id = nameToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				nameToId.put( symbol, id );
				idToName.put( id, symbol );
				++nextId;
			}

			return id;
		}
	}

	private static class DijkstrasPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;

		public DijkstrasPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasNextPermutation() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public Permutation nextPermutation() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}

			return new Permutation( indices );
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
		}

	}

	private static class Permutation {
		private final int[] permIndices;

		public Permutation( int[] permIndices ) {
			this.permIndices = permIndices;
		}

		public int[] getPermIndices() {
			return permIndices;
		}

		@Override
		public String toString() {
			return "Permutation [permIndices=" + Arrays.toString( permIndices ) + "]";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( permIndices );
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
			Permutation other = (Permutation) obj;
			if ( !Arrays.equals( permIndices, other.permIndices ) )
				return false;
			return true;
		}

	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
