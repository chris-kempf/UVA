package com.kempf.uva1502;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main6 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private int[] scores;
	private String[] words;
	private int[] score;
	private int bestScore;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ": " );

			int sz = reader.nextInt();
			scores = new int[ sz ];
			words = new String[ sz ];
			int V = 0;

			for ( int j = 0; j < sz; ++j ) {
				String word = reader.next().toLowerCase();
				int score = reader.nextInt();

				if ( score > 0 ) {
					words[V] = word;
					scores[V] = score;
					++V;
				}
			}

			find( V );
			buffer.append( bestScore ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void find( int V ) {
		G( V );
		bestScore = 0;
		score = new int[ V ];

		for ( int v = 0; v < V; ++v ) {
			if ( score[v] == 0 ) {
				score[v] = scores[v];
				dfs( v );
			}
		}
	}

	private void dfs( int v ) {
		int toHere = score[v];
		if ( toHere > bestScore ) {
			bestScore = toHere;
		}

		for ( int w : G.adj( v ) ) {
			int scoreUsingPath = toHere + scores[w];

			if ( scoreUsingPath > score[w] ) {
				score[w] = scoreUsingPath;

				if ( score[w] > bestScore ) {
					bestScore = score[w];
				}

				dfs( w );
			}
		}
	}

	private void G( int V ) {
		List<Integer> inverts = new ArrayList<Integer>();
		G = new Graph( V, Graph.GraphType.Directed );
		Trie trie = new Trie();

		for ( int v = 0; v < V; ++v ) {
			inverts.clear();
			trie.place( words[v], v, inverts );

			for ( int w : inverts ) {
				G.addEdge( w, v );
			}
		}
	}

	protected static class Trie {
		private RWayNode root = new RWayNode();

		public void place( String word, int vert, List<Integer> vs ) {
			place( root, word, vert, vs );
		}

		private void place( RWayNode root, String word, int vert, List<Integer> vs ) {
			char c = word.charAt( 0 );
			RWayNode next = root.get( c );
			vs.addAll( next.vertIds );

			if ( word.length() == 1 ) {
				next.vertIds.add( vert );
			} else {
				place( next, word.substring( 1 ), vert, vs );
			}
		}
	}

	private static class RWayNode {
		private Set<Integer> vertIds = new HashSet<Integer>();
		private RWayNode[] children = new RWayNode[ 26 ];

		public RWayNode get( char a ) {
			int idx = a - 'a';
			RWayNode node = children[idx];

			if ( node == null ) {
				node = new RWayNode();
				children[idx] = node;
			}

			return node;
		}
	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public Set<Integer> inVerts( int v );

		public void addEdge( int v, int w );

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Set[] outVerts;
		@SuppressWarnings( "rawtypes" )
		private Set[] inVerts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			outVerts = new Set[ V ];
			inVerts = new Set[ V ];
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
		public Set<Integer> inVerts( int v ) {
			if ( inVerts[v] == null ) {
				return Collections.emptySet();
			}

			return inVerts[v];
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

			if ( inVerts[w] == null ) {
				inVerts[w] = new HashSet<Integer>();
			}
			inVerts[w].add( v );
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) throws UnsupportedEncodingException {
			reader = new BufferedReader( new InputStreamReader( stream, "ISO-8859-1" ), 65536 );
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

			try {
				return Integer.parseInt( next );
			} catch ( Throwable t ) {
				return -1;
			}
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
		new Main6().solve();
	}

}
