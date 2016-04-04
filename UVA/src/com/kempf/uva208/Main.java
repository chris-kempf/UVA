package com.kempf.uva208;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int routes;
	private IGraph G;
	private boolean[] seen;
	private int[] edgeTo;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int fire;
		int serial = 1;

		while ( ( fire = reader.nextInt() ) != -1 ) {
			G = new Graph( 22 );
			seen = new boolean[ 22 ];
			edgeTo = new int[ 22 ];
			edgeTo[0] = -1;

			buffer.append( "CASE " ).append( serial++ ).append( ":\n" );
			while ( true ) {
				int v = reader.nextInt();
				int w = reader.nextInt();

				if ( v == 0 && w == 0 ) {
					break;
				}

				G.addEdge( v - 1, w - 1 );
			}

			routes = 0;
			dfsBacktrack( 0, fire - 1 );
			buffer.append( "There are " ).append( routes ).append( " routes from the firestation to the streetcorner " ).append( fire )
					.append( ".\n" );
		}

		System.out.print( buffer );
	}

	private void dfsBacktrack( int v, int fire ) {
		if ( v == fire ) {
			++routes;
			printRoute( fire );
		} else {
			seen[v] = true;

			for ( int w : G.adj( v ) ) {
				if ( !seen[w] ) {
					edgeTo[w] = v;
					seen[w] = true;
					dfsBacktrack( w, fire );
					seen[w] = false;
				}
			}
		}
	}

	private void printRoute( int fire ) {
		Stack<Integer> route = new Stack<Integer>();
		route.push( fire );

		while ( edgeTo[fire] != -1 ) {
			fire = edgeTo[fire];
			route.push( fire );

			if ( fire == 0 ) {
				break;
			}
		}

		boolean apped = false;
		while ( !route.isEmpty() ) {
			if ( apped ) {
				buffer.append( ' ' );
			}

			buffer.append( route.pop() + 1 );
			apped = true;
		}

		buffer.append( '\n' );
	}

	protected static interface IGraph {

		public int V();

		public Collection<Integer> adj( int v );

		public void addEdge( int v, int w );

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Set[] verts;
		@SuppressWarnings( "rawtypes" )
		private List[] orderedVerts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			verts = new Set[ V ];
			orderedVerts = new List[ V ];
			this.type = type;
		}

		@Override
		public int V() {
			return verts.length;
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Collection<Integer> adj( int v ) {
			if ( !getAdjSet( v ).isEmpty() ) {
				List<Integer> list = orderedVerts[v];

				if ( list == null ) {
					list = new ArrayList<Integer>( verts[v] );
					orderedVerts[v] = list;
					Collections.sort( list );
				}

				return list;
			}

			return Collections.emptyList();
		}

		@Override
		public void addEdge( int v, int w ) {
			addDirectedEdge( v, w );

			if ( type == GraphType.Undirected ) {
				addDirectedEdge( w, v );
			}
		}

		private void addDirectedEdge( int v, int w ) {
			getAdjSet( v ).add( w );
		}

		@SuppressWarnings( "unchecked" )
		private Set<Integer> getAdjSet( int v ) {
			if ( verts[v] == null ) {
				verts[v] = new HashSet<Integer>();
			}

			return verts[v];
		}

	}

	protected static class Bag<T> implements Iterable<T> {
		private Node<T> root;
		private Node<T> last;
		private int size;

		public void add( T item ) {
			Node<T> next = new Node<T>( item );

			if ( last != null ) {
				last.next = next;
				last = next;
			} else {
				root = next;
				last = root;
			}

			++size;
		}

		public Iterator<T> iterator() {
			return new BagIterator<T>( root );
		}

		public int size() {
			return size;
		}

		private static class BagIterator<T> implements Iterator<T> {
			private Node<T> cur;

			public BagIterator( Node<T> root ) {
				this.cur = root;
			}

			@Override
			public boolean hasNext() {
				return cur != null;
			}

			@Override
			public T next() {
				T val = cur.t;
				cur = cur.next;
				return val;
			}

		}

		private static class Node<T> {
			private T t;
			private Node<T> next;

			public Node( T t ) {
				this.t = t;
			}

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
		new Main().solve();
	}

}
