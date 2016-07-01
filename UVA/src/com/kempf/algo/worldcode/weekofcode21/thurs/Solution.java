package com.kempf.algo.worldcode.weekofcode21.thurs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private static long[] masks;

	static {
		masks = new long[ 34 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = 1 << i;
		}
	}

	private Graph G;
	private int V;
	private int[] cs;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		V = reader.nextInt();
		int E = reader.nextInt();
		cs = new int[ V ];

		for ( int v = 0; v < V; ++v ) {
			cs[v] = reader.nextInt();
		}

		G = new Graph( V );
		for ( int e = 0; e < E; ++e ) {
			G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
		}

		robSuperHeros();
	}

	private void robSuperHeros() {
		WeightedSetManager wsm = new WeightedSetManager( G, V, cs );
		wsm.augmentSets();

		System.out.println( wsm.maxValue + " " + wsm.count );
	}

	private static class WeightedSetManager {
		private Map<Long, WeightedSet> idToSet = new HashMap<Long, WeightedSet>();
		private Map<Long, WeightedSet> maximal = new HashMap<Long, WeightedSet>();
		private int V;
		private int[] cs;
		private Graph G;
		private int maxValue;
		private int count;

		public WeightedSetManager( Graph G, int V, int[] cs ) {
			this.G = G;
			this.V = V;
			this.cs = cs;

			init();
		}

		public void augmentSets() {
			boolean augmented = true;

			for ( int sz = 1; augmented && sz <= V; ++sz ) {
				augmented = false;
				Map<Long, WeightedSet> augmentedSets = new HashMap<Long, WeightedSet>();

				for ( WeightedSet ws : idToSet.values() ) {
					maximal.put( ws.members, ws );

					for ( int v = 0; v < V; ++v ) {
						if ( ws.canAdd( v ) ) {
							WeightedSet wsaug = new WeightedSet( ws );
							wsaug.addVertex( G, v, cs[v] );
							augmentedSets.put( wsaug.members, wsaug );
							augmented = true;
						}
					}
				}

				idToSet = augmentedSets;
			}

			prepareResults();
		}

		private void prepareResults() {
			maximal.putAll( idToSet );
			maxValue = 0;
			count = 0;

			for ( WeightedSet ws : maximal.values() ) {
				if ( ws.value > maxValue ) {
					maxValue = ws.value;
					count = 1;
				} else if ( ws.value == maxValue ) {
					++count;
				}
			}
		}

		private void init() {
			for ( int v = 0; v < V; ++v ) {
				WeightedSet ws = new WeightedSet( G, v, cs[v] );
				idToSet.put( ws.members, ws );
			}
		}

	}

	private static class WeightedSet implements Comparable<WeightedSet> {
		private int value;
		private long members;
		private long excluded;

		public WeightedSet( WeightedSet parent ) {
			this.value = parent.value;
			this.members = parent.members;
			this.excluded = parent.excluded;
		}

		public WeightedSet( Graph G, int v, int c ) {
			addVertex( G, v, c );
		}

		@Override
		public int compareTo( WeightedSet o ) {
			return o.value - value;
		}

		public boolean isExcluded( int v ) {
			return ( excluded & masks[v] ) == masks[v];
		}

		public boolean isMember( int v ) {
			return ( members & masks[v] ) == masks[v];
		}

		public boolean canAdd( int v ) {
			return !( isMember( v ) || isExcluded( v ) );
		}

		public void addVertex( Graph G, int v, int c ) {
			value += c;
			members |= masks[v];

			for ( int w : G.adj( v ) ) {
				excluded |= masks[w];
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + (int) ( members ^ ( members >>> 32 ) );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			WeightedSet other = (WeightedSet) obj;
			return members == other.members;
		}

	}

	protected static class Graph {

		@SuppressWarnings( "rawtypes" )
		private Set[] outVerts;

		public Graph( int V ) {
			outVerts = new Set[ V ];
		}

		public int V() {
			return outVerts.length;
		}

		@SuppressWarnings( "unchecked" )
		public Set<Integer> adj( int v ) {
			if ( outVerts[v] == null ) {
				return Collections.emptySet();
			}

			return outVerts[v];
		}

		public void addEdge( int v, int w ) {
			addDirectedEdge( v, w );
			addDirectedEdge( w, v );
		}

		@SuppressWarnings( "unchecked" )
		private void addDirectedEdge( int v, int w ) {
			if ( outVerts[v] == null ) {
				outVerts[v] = new HashSet<Integer>();
			}

			outVerts[v].add( w );
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
