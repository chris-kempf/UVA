package com.kempf.uva11492;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private String startLanguage;
	private String endLanguage;
	private LanguageManager translator;
	private int V;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( ( V = reader.nextInt() ) != 0 ) {
			startLanguage = reader.next();
			endLanguage = reader.next();
			translator = new LanguageManager();

			for ( int v = 0; v < V; ++v ) {
				String l1 = reader.next();
				String l2 = reader.next();
				String word = reader.next();

				translator.addWord( l1, word );
				translator.addWord( l2, word );
			}

			findMinimumTranslation();
		}

		System.out.print( buffer );
	}

	private void findMinimumTranslation() {
		ISymbolTable symbols = new SymbolTable();
		IGraph G = new Graph( V );
		VertKeyProvider weights = new VertKeyProvider();

		for ( String word : translator.wordsToLanguages.keySet() ) {
			int v = symbols.getIdForSymbol( word );

			for ( String language : translator.wordsToLanguages.get( word ) ) {
				for ( String wordEdge : translator.languageToWords.get( language ) ) {
					int w = symbols.getIdForSymbol( wordEdge );

					if ( v != w ) {
						if ( word.charAt( 0 ) != wordEdge.charAt( 0 ) ) {
							G.addEdge( v, w );
							weights.addWeight( v, w, wordEdge.length() );
							weights.addWeight( w, v, word.length() );
						}
					}
				}
			}
		}

		int shortest = Integer.MAX_VALUE;
		int times = 0;
		boolean[] offLimits = offLimits( translator.getWordsForLanguage( startLanguage ), symbols );
		for ( String start : translator.getWordsForLanguage( startLanguage ) ) {
			int startLen = start.length();
			DijkstrasSP dij = new DijkstrasSP( G, symbols.getIdForSymbol( start ), weights, offLimits );
			int curShortest = shortest;

			for ( String end : translator.getWordsForLanguage( endLanguage ) ) {
				int w = symbols.getIdForSymbol( end );

				if ( dij.cost[w] != -1 && dij.cost[w] + startLen < shortest ) {
					shortest = dij.cost[w] + startLen;
				}
			}

			if ( curShortest != Integer.MAX_VALUE ) {
				if ( curShortest == shortest ) {
					++times;
				} else {
					times = 0;
				}
			}

			if ( times > 10 ) {
				break;
			}
		}

		if ( shortest == Integer.MAX_VALUE ) {
			buffer.append( "impossivel" ).append( '\n' );
		} else {
			buffer.append( shortest ).append( '\n' );
		}
	}

	private boolean[] offLimits( Collection<String> words, ISymbolTable symbols ) {
		boolean[] off = new boolean[ symbols.getSymbolCount() ];

		for ( String w : words ) {
			off[symbols.getIdForSymbol( w )] = true;
		}

		return off;
	}

	private static class LanguageManager {
		private Map<String, Collection<String>> languageToWords = new HashMap<String, Collection<String>>();
		private Map<String, Collection<String>> wordsToLanguages = new HashMap<String, Collection<String>>();

		public void addWord( String language, String word ) {
			getCollection( language, languageToWords ).add( word );
			getCollection( word, wordsToLanguages ).add( language );
		}

		private Collection<String> getWordsForLanguage( String language ) {
			return getCollection( language, languageToWords );
		}

		private Collection<String> getCollection( String language, Map<String, Collection<String>> map ) {
			Collection<String> strCollection = map.get( language );

			if ( strCollection == null ) {
				strCollection = new HashSet<String>();
				map.put( language, strCollection );
			}

			return strCollection;
		}
	}

	protected static interface EdgeWeightProvider {

		public int getWeight( int v, int w );

	}

	protected static class VertKeyProvider implements EdgeWeightProvider {
		private Map<Key, Integer> keyToCost = new HashMap<Key, Integer>();
		private Key lookup = new Key( 0, 0 );

		public void addWeight( int v, int w, int weight ) {
			keyToCost.put( new Key( v, w ), weight );
		}

		@Override
		public int getWeight( int v, int w ) {
			lookup.v = v;
			lookup.w = w;

			return keyToCost.get( lookup );
		}

		private static class Key {
			private int v;
			private int w;

			public Key( int v, int w ) {
				this.v = v;
				this.w = w;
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
				Key other = (Key) obj;
				if ( v != other.v )
					return false;
				if ( w != other.w )
					return false;
				return true;
			}

		}
	}

	protected static class GridEdgeWeightProvider implements EdgeWeightProvider {
		private int[][] weights;

		public GridEdgeWeightProvider( int[][] weights ) {
			this.weights = weights;
		}

		@Override
		public int getWeight( int v, int w ) {
			return weights[v][w];
		}

	}

	protected static class DijkstrasSP {
		private IGraph G;
		private int v;
		private boolean[] seen;
		private EdgeWeightProvider weights;
		private PriorityQueue<EdgeKey> pq = new PriorityQueue<EdgeKey>();
		private int[] cost;
		private boolean[] offLimits;

		public DijkstrasSP( IGraph G, int v, EdgeWeightProvider weights, boolean[] offLimits ) {
			this.G = G;
			this.v = v;
			this.weights = weights;
			this.offLimits = offLimits;

			cost = new int[ G.V() ];
			Arrays.fill( cost, -1 );
			seen = new boolean[ G.V() ];
			sssp();
		}

		public int getCost( int w ) {
			return cost[w];
		}

		private void sssp() {
			seen = new boolean[ G.V() ];
			cost[v] = 0;
			seen[v] = true;
			int ns = 1;
			adjustHorizonVerts( v );
			int cur = v;

			while ( ns != G.V() ) {
				EdgeKey next = next();

				if ( next == null ) {
					break;
				}

				seen[next.head] = true;
				cost[next.head] = cost[next.tail] + weights.getWeight( next.tail, next.head );
				cur = next.head;
				adjustHorizonVerts( cur );
				++ns;
			}
		}

		private EdgeKey next() {
			while ( !pq.isEmpty() ) {
				EdgeKey next = pq.remove();

				if ( !seen[next.head] ) {
					return next;
				}
			}

			return null;
		}

		private void adjustHorizonVerts( int v ) {
			Iterator<Integer> vitty = G.adj( v );

			while ( vitty.hasNext() ) {
				int w = vitty.next();

				if ( offLimits[w] ) {
					continue;
				}

				if ( !seen[w] ) {
					pq.add( new EdgeKey( w, v, cost[v] + weights.getWeight( v, w ) ) );
				}
			}
		}

		private class EdgeKey implements Comparable<EdgeKey> {
			private int head;
			private int tail;
			private int min;

			public EdgeKey( int head, int tail, int min ) {
				this.head = head;
				this.tail = tail;
				this.min = min;
			}

			@Override
			public int compareTo( EdgeKey o ) {
				return min - o.min;
			}
		}
	}

	protected static interface IGraph {

		public int V();

		public Iterator<Integer> adj( int v );

		public void addEdge( int v, int w );

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Bag[] verts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			verts = new Bag[ V ];
			this.type = type;
		}

		@Override
		public int V() {
			return verts.length;
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Iterator<Integer> adj( int v ) {
			return verts[v] != null ? verts[v].iterator() : Collections.emptyIterator();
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
			if ( verts[v] == null ) {
				verts[v] = new Bag<Integer>();
			}

			verts[v].add( w );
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
