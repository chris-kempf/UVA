package com.kempf.algo.worldcode.weekofcode21.thurs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution3 {
	private static long[] masks;

	static {
		masks = new long[ 40 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = 1 << i;
		}
	}

	private Color[] colors;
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

		colors = new Color[ V ];
		G = new Graph( V );
		for ( int e = 0; e < E; ++e ) {
			G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
		}

		robSuperHeros();
	}

	private void robSuperHeros() {
		Set<Long> colorings = new HashSet<Long>();
		int max = 0;

		for ( int sv = 0; sv < V; ++sv ) {
			for ( Color color : new Color[] { Color.White, Color.Black } ) {
				Arrays.fill( colors, Color.Unset );

				bfs( sv, color );
				for ( int v = 0; v < V; ++v ) {
					if ( colors[v] == Color.Unset ) {
						bfs( v, color );
					}
				}

				int whiteLoot = lootCount( Color.White );
				if ( whiteLoot > max ) {
					colorings.clear();
					max = whiteLoot;
					colorings.add( getColoring( Color.White ) );
				} else if ( whiteLoot == max ) {
					colorings.add( getColoring( Color.White ) );
				}

				int blackLoot = lootCount( Color.Black );
				if ( blackLoot > max ) {
					colorings.clear();
					max = blackLoot;
					colorings.add( getColoring( Color.Black ) );
				} else if ( blackLoot == max ) {
					colorings.add( getColoring( Color.Black ) );
				}
			}
		}

		System.out.println( max + " " + colorings.size() );
	}

	private long getColoring( Color c ) {
		long verts = 0;

		for ( int v = 0; v < V; ++v ) {
			if ( colors[v] == c ) {
				verts |= masks[v];
			}
		}

		return verts;
	}

	private int lootCount( Color c ) {
		int loot = 0;

		for ( int v = 0; v < V; ++v ) {
			if ( colors[v] == c ) {
				loot += cs[v];
			}
		}

		return loot;
	}

	private void bfs( int s, Color hero ) {
		Queue<Integer> q = new LinkedList<Integer>();
		q.add( s );
		colors[s] = hero;

		while ( !q.isEmpty() ) {
			int v = q.remove();
			Color cur = colors[v];
			Color next = Color.other( cur );

			for ( int adj : G.adj( v ) ) {
				if ( colors[adj] == Color.Unset ) {
					colors[adj] = next;
					q.add( adj );
				}
			}
		}
	}

	private static enum Color {
		White, Black, Unset;

		public static Color other( Color c ) {
			switch ( c ) {
				case White :
					return Black;
				default:
					return White;
			}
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
		new Solution3().solve();
	}

}
