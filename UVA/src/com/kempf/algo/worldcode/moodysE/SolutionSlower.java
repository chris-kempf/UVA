package com.kempf.algo.worldcode.moodysE;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class SolutionSlower {
	private IGraph G;
	private long sum;
	private int[] colors;
	private boolean[] seen;
	private int V;
	private Map<Integer, Integer> allColors = new HashMap<Integer, Integer>();
	private int colorCount;
	private Map<Integer, Integer>[] cmaps;

	@SuppressWarnings( "unchecked" )
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		V = reader.nextInt();
		colors = new int[ V ];
		seen = new boolean[ V ];
		cmaps = new Map[ V ];

		for ( int v = 0; v < V; ++v ) {
			colors[v] = reader.nextInt();
			addColor( colors[v], allColors );
			cmaps[v] = new HashMap<Integer, Integer>();
			cmaps[v].put( colors[v], 1 );
		}

		colorCount = allColors.size();
		G = new Graph( V );
		for ( int v = 0; v < V - 1; ++v ) {
			G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
		}

		dfs( findLeaf() );
		System.out.println( sum );
	}

	private void dfs( int v ) {
		seen[v] = true;
		Map<Integer, Integer> countsBelow = cmaps[v];
		countsBelow.put( colors[v], 1 );

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( w );
				combine( countsBelow, cmaps[w] );
			}
		}

		sumDif( countsBelow );
	}

	private void combine( Map<Integer, Integer> above, Map<Integer, Integer> below ) {
		for ( int bk : below.keySet() ) {
			Integer aCount = above.get( bk );

			if ( aCount == null ) {
				aCount = 0;
			}

			above.put( bk, aCount + below.get( bk ) );
		}
	}

	private void sumDif( Map<Integer, Integer> countsBelow ) {
		long total = colorCount;

		for ( int k : countsBelow.keySet() ) {
			if ( countsBelow.get( k ) == allColors.get( k ) ) {
				--total;
			}
		}

		sum += total * (long) countsBelow.size();
	}

	private void addColor( int color, Map<Integer, Integer> colors ) {
		Integer count = colors.get( color );

		if ( count == null ) {
			count = 0;
		}

		++count;
		colors.put( color, count );
	}

	private int findLeaf() {
		for ( int v = 0; v < V; ++v ) {
			if ( G.adj( v ).size() == 1 ) {
				return v;
			}
		}

		return 0;
	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public void addEdge( int v, int w );

	}

	protected static interface EdgeWeightProvider {

		public int getWeight( int v, int w );

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Set[] outVerts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			outVerts = new Set[ V ];

			this.type = type;
		}

		@Override
		public int V() {
			return outVerts.length;
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Set<Integer> adj( int v ) {
			if ( outVerts[v] == null ) {
				return Collections.emptySet();
			}

			return outVerts[v];
		}

		@Override
		public void addEdge( int v, int w ) {
			addDirectedEdge( v, w );

			if ( type == GraphType.Undirected ) {
				addDirectedEdge( w, v );
			}
		}

		@SuppressWarnings( "unchecked" )
		private void addDirectedEdge( int v, int w ) {
			if ( outVerts[v] == null ) {
				outVerts[v] = new HashSet<Integer>();
			}
			outVerts[v].add( w );
		}

	}

	protected static interface ISymbolTable {

		public int getSymbolCount();

		public String getSymbolForId( int id );

		public int getIdForSymbol( String symbol );

	}

	protected static class SymbolTable implements ISymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		@Override
		public int getSymbolCount() {
			return nameToId.size();
		}

		@Override
		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

		@Override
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}

	}

	public static void main( String args[] ) throws IOException {
		new SolutionSlower().solve();
	}

}
