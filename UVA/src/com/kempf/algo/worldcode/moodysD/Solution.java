package com.kempf.algo.worldcode.moodysD;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Solution {
	private IGraph G;
	private boolean[] colored;
	private long[] peeps;
	private boolean[] seen;
	private int V;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		V = reader.nextInt();
		int E = reader.nextInt();
		peeps = new long[ V ];

		List<Weight> weights = new ArrayList<Weight>( V );
		for ( int v = 0; v < V; ++v ) {
			peeps[v] = reader.nextInt();
			weights.add( new Weight( v, peeps[v] ) );
		}

		G = new Graph( V );
		for ( int e = 0; e < E; ++e ) {
			G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
		}

		List<OutCount> outs = new ArrayList<OutCount>( V );
		for ( int v = 0; v < V; ++v ) {
			outs.add( new OutCount( v, G.adj( v ).size() ) );
		}
		Collections.sort( outs );
		Collections.sort( weights );
		int maxDfs = 50;
		int dfs = 0;
		seen = new boolean[ V ];
		colored = new boolean[ V ];
		long maxPeeps = 0;

		//		for ( Weight w : weights ) {
		for ( OutCount out : outs ) {
			int v = out.v;

			dfs( v );
			long guests = count();

			if ( guests > maxPeeps ) {
				maxPeeps = guests;
			}

			Arrays.fill( seen, false );
			Arrays.fill( colored, false );
			++dfs;
			if ( dfs > maxDfs ) {
				break;
			}
		}

		System.out.println( maxPeeps );
	}

	private long count() {
		long total = 0;

		for ( int v = 0; v < V; ++v ) {
			if ( colored[v] ) {
				total += peeps[v];
			}
		}

		return total;
	}

	private void dfs( int v ) {
		seen[v] = true;

		if ( canColor( v ) ) {
			colored[v] = true;
			long cur = peeps[v];
			long loss = 0;
			for ( int w : G.adj( v ) ) {
				if ( !colored[w] ) {
					loss = Math.max( loss, peeps[w] );
				}
			}

			if ( loss > cur ) {
				colored[v] = false;
			}
		}

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( w );
			}
		}
	}

	private boolean canColor( int v ) {
		for ( int w : G.adj( v ) ) {
			if ( colored[w] ) {
				return false;
			}
		}

		return true;
	}

	private static class Weight implements Comparable<Weight> {
		private int v;
		private long weight;

		public Weight( int v, long peeps ) {
			this.v = v;
			this.weight = peeps;
		}

		@Override
		public int compareTo( Weight o ) {
			return (int) ( o.weight - weight );
		}

	}

	private static class OutCount implements Comparable<OutCount> {
		private int v;
		private int outs;

		public OutCount( int v, int outs ) {
			this.v = v;
			this.outs = outs;
		}

		@Override
		public int compareTo( OutCount o ) {
			return outs - o.outs;
		}

	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public void addEdge( int v, int w );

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
		new Solution().solve();
	}

}
