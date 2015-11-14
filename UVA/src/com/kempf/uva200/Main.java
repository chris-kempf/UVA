package com.kempf.uva200;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[] seen;
	private Stack<Integer> topological;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<String> words = new ArrayList<String>();
		String next;

		while ( ( next = reader.readln() ) != null ) {
			next = next.trim();

			if ( "done".equals( next ) ) {
				break;
			}

			if ( "#".equals( next ) ) {
				topologicalSort( words );
				words.clear();
			} else {
				words.add( next );
			}
		}

		if ( !words.isEmpty() ) {
			topologicalSort( words );
		}

		System.out.print( buffer );
	}

	private void topologicalSort( List<String> words ) {
		SymbolTable table = buildTable( words );
		Graph graph = buildGraph( words, table );
		seen = new boolean[ table.getSymbolCount() ];
		topological = new Stack<Integer>();

		for ( int vert = 0, lim = table.getSymbolCount(); vert < lim; ++vert ) {
			if ( !seen[vert] ) {
				dfs( graph, vert );
			}
		}

		while ( !topological.isEmpty() ) {
			buffer.append( table.getSymbolForId( topological.pop() ) );
		}

		buffer.append( '\n' );
	}

	private void dfs( Graph G, int start ) {
		seen[start] = true;

		for ( int v : G.adj( start ) ) {
			if ( !seen[v] ) {
				dfs( G, v );
			}
		}

		topological.push( start );
	}

	private Graph buildGraph( List<String> words, SymbolTable table ) {
		Graph graph = new DirectedGraph( table.getSymbolCount() );

		for ( int i = 0, lim = words.size() - 1; i < lim; ++i ) {
			String w1 = words.get( i );
			String w2 = words.get( i + 1 );

			int len = Math.min( w1.length(), w2.length() );
			for ( int j = 0; j < len; ++j ) {
				String w1name = String.valueOf( w1.charAt( j ) );
				String w2name = String.valueOf( w2.charAt( j ) );

				if ( w1name.equals( w2name ) ) {
					continue;
				} else {
					int w1id = table.getIdForSymbol( w1name );
					int w2id = table.getIdForSymbol( w2name );

					if ( !graph.haveEdge( w1id, w2id ) ) {
						graph.addEdge( w1id, w2id );
					}

					break;
				}
			}
		}

		return graph;
	}

	private SymbolTable buildTable( List<String> words ) {
		SymbolTable table = new SymbolTable();

		for ( String word : words ) {
			for ( char c : word.toCharArray() ) {
				table.getIdForSymbol( String.valueOf( c ) );
			}
		}

		return table;
	}

	protected static interface Graph {

		public int V();

		public int E();

		public Collection<Integer> adj( int vertex );

		public void addEdge( int v1, int v2 );

		public boolean haveEdge( int v1, int v2 );

	}

	protected static class UndirectedGraph extends DirectedGraph {

		public UndirectedGraph( int V ) {
			super( V );
		}

		@SuppressWarnings("unchecked")
		@Override
		public void addEdge( int v1, int v2 ) {
			super.addEdge( v1, v2 );

			++E;
			adjSets[v2].add( v1 );
		}

	}

	@SuppressWarnings("rawtypes")
	protected static class DirectedGraph implements Graph {
		protected Set[] adjSets;
		protected int E;

		public DirectedGraph( int V ) {
			adjSets = new Set[ V ];

			for ( int i = 0; i < V; ++i ) {
				adjSets[i] = new HashSet<Integer>();
			}
		}

		@Override
		public int V() {
			return adjSets.length;
		}

		@Override
		public int E() {
			return E;
		}

		@SuppressWarnings("unchecked")
		@Override
		public Collection<Integer> adj( int vertex ) {
			return adjSets[vertex];
		}

		@SuppressWarnings("unchecked")
		@Override
		public void addEdge( int v1, int v2 ) {
			++E;
			adjSets[v1].add( v2 );
		}

		@Override
		public boolean haveEdge( int v1, int v2 ) {
			return adjSets[v1].contains( v2 );
		}

	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int getSymbolCount() {
			return nameToId.size();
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

	protected static class UF {
		private int[] id;
		private int[] sz;

		public UF( int N ) {
			id = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				id[i] = i;
			}

			sz = new int[ N ];
			Arrays.fill( sz, 1 );
		}

		public UF( int[] id, int[] sz ) {
			this.id = id;
			this.sz = sz;
		}

		private int root( int i ) {
			while ( i != id[i] ) {
				id[i] = id[id[i]];
				i = id[i];
			}

			return i;
		}

		public int size( int p ) {
			return sz[root( p )];
		}

		public boolean connected( int p, int q ) {
			return root( p ) == root( q );
		}

		public void union( int p, int q ) {
			int i = root( p );
			int j = root( q );

			if ( i == j ) {
				return;
			}

			if ( sz[i] < sz[j] ) {
				id[i] = j;
				sz[j] += sz[i];
			} else {
				id[j] = i;
				sz[i] += sz[j];
			}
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
