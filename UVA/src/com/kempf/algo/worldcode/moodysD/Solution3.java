package com.kempf.algo.worldcode.moodysD;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

class Solution3 {
	private IGraph G;
	private int[] colors;
	private long[] peeps;
	private int maxColor = 0;
	private PriorityQueue<Coloring> q = new PriorityQueue<Coloring>();;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V = reader.nextInt();
		int E = reader.nextInt();
		peeps = new long[ V ];

		for ( int v = 0; v < V; ++v ) {
			peeps[v] = reader.nextInt();
		}

		G = new Graph( V );
		for ( int e = 0; e < E; ++e ) {
			G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
		}

		colors = new int[ V ];
		color();

		System.out.println( maxInvites() );
	}

	private long maxInvites() {
		long[] counts = new long[ maxColor + 1 ];

		for ( int v = 0; v < colors.length; ++v ) {
			counts[colors[v]] += peeps[v];
		}

		long max = 0;
		for ( int c = 0; c <= maxColor; ++c ) {
			if ( counts[c] > max ) {
				max = counts[c];
			}
		}

		return max;
	}

	private void color() {
		for ( int v = 0; v < colors.length; ++v ) {
			if ( colors[v] == 0 ) {
				color( v );
			}
		}
	}

	private void color( int v ) {
		boolean colored = false;
		Iterator<Coloring> cit = q.iterator();

		while ( !colored && cit.hasNext() ) {
			Coloring coloring = cit.next();
			int c = coloring.color;

			if ( safe( v, c ) ) {
				colors[v] = c;
				colored = true;
				q.remove( coloring );
				coloring.count += peeps[v];
				q.add( coloring );

				if ( c > maxColor ) {
					maxColor = c;
				}

				for ( int w : G.adj( v ) ) {
					if ( colors[w] == 0 ) {
						color( w );
					}
				}

				return;
			}
		}

		++maxColor;
		colors[v] = maxColor;
		Coloring coloring = new Coloring();
		coloring.color = maxColor;
		coloring.count = peeps[v];
		q.add( coloring );
	}

	private boolean safe( int v, int color ) {
		for ( int w : G.adj( v ) ) {
			int colorW = colors[w];

			if ( colorW == color ) {
				return false;
			}
		}

		return true;
	}

	private static class Coloring implements Comparable<Coloring> {
		private int color;
		private long count;

		@Override
		public int compareTo( Coloring o ) {
			return (int) ( o.color - count );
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
		new Solution3().solve();
	}

}
