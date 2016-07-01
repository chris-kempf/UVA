package com.kempf.algo.worldcode.weekofcode21.thurs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution4 {
	private static long[] masks;

	static {
		masks = new long[ 40 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = 1 << i;
		}
	}

	private Graph G;
	private int V;
	private int[] cs;
	private int[] compMembers;
	private int[] compMaxes;
	private int[] ways;
	private int comps;
	private int max;
	private Set<Long> victimSets = new HashSet<Long>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		V = reader.nextInt();
		int E = reader.nextInt();
		cs = new int[ V ];

		for ( int v = 0; v < V; ++v ) {
			cs[v] = reader.nextInt();
		}

		compMembers = new int[ V ];
		G = new Graph( V );
		for ( int e = 0; e < E; ++e ) {
			G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
		}

		splitIntoComponents();
		robSuperHeros();
	}

	private void splitIntoComponents() {
		boolean[] seen = new boolean[ V ];
		int comp = 0;

		for ( int v = 0; v < V; ++v ) {
			if ( !seen[v] ) {
				dfsComp( v, comp++, seen );
			}
		}

		comps = comp;
		compMaxes = new int[ comps ];
		ways = new int[ comps ];
	}

	private void dfsComp( int v, int cid, boolean[] seen ) {
		seen[v] = true;

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfsComp( w, cid, seen );
			}
		}

		compMembers[v] = cid;
	}

	private void robSuperHeros() {
		for ( int comp = 0; comp < comps; ++comp ) {
			Set<Integer> vs = new HashSet<Integer>();

			for ( int v = 0; v < V; ++v ) {
				if ( compMembers[v] == comp ) {
					vs.add( v );
				}
			}

			max = 0;
			victimSets.clear();
			rob( new HashSet<Integer>(), vs );
			compMaxes[comp] = max;
			ways[comp] = victimSets.size();
		}

		int total = compMaxes[0];
		int pos = ways[0];

		for ( int c = 1; c < comps; ++c ) {
			total += compMaxes[c];
			pos *= ways[c];
		}

		System.out.println( total + " " + pos );
	}

	private void rob( Set<Integer> robbed, Set<Integer> prospects ) {
		if ( !robbed.isEmpty() ) {
			countLoot( robbed );
		}

		for ( int v : prospects ) {
			boolean canRob = true;
			for ( int w : G.adj( v ) ) {
				if ( robbed.contains( w ) ) {
					canRob = false;
					break;
				}
			}

			if ( canRob ) {
				Set<Integer> newProspects = new HashSet<Integer>( prospects );
				newProspects.remove( v );
				newProspects.removeAll( G.adj( v ) );

				Set<Integer> newRobbed = new HashSet<Integer>( robbed );
				newRobbed.add( v );
				rob( newRobbed, newProspects );
			}
		}
	}

	private void countLoot( Set<Integer> robbed ) {
		int loot = 0;
		for ( int v : robbed ) {
			loot += cs[v];
		}

		if ( loot > max ) {
			victimSets.clear();
			max = loot;
			victimSets.add( vic( robbed ) );
		} else if ( loot == max ) {
			victimSets.add( vic( robbed ) );
		}
	}

	private long vic( Set<Integer> victims ) {
		long set = 0;

		for ( int v : victims ) {
			set |= masks[v];
		}

		return set;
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
		new Solution4().solve();
	}

}
