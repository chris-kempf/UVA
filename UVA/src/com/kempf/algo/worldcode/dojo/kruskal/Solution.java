package com.kempf.algo.worldcode.dojo.kruskal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V = reader.nextInt();
		int E = reader.nextInt();

		Map<Edge, Edge> es = new HashMap<Edge, Edge>();

		for ( int e = 0; e < E; ++e ) {
			Edge next = new Edge( reader.nextInt() - 1, reader.nextInt() - 1, reader.nextInt() );
			Edge existing = es.remove( next );

			if ( existing != null ) {
				if ( existing.weight < next.weight ) {
					next = existing;
				}
			}

			es.put( next, next );
		}

		reader.nextInt();
		System.out.println( mst( new ArrayList<Edge>( es.keySet() ), V ) );
	}

	private long mst( List<Edge> es, int V ) {
		Collections.sort( es, new EC() );
		UF uf = new UF( V );
		long mst = 0;
		int used = 0;

		for ( Edge e : es ) {
			if ( !uf.connected( e.v, e.w ) ) {
				uf.union( e.v, e.w );
				mst += e.weight;
				++used;
			}

			if ( used == V - 1 ) {
				break;
			}
		}

		return mst;
	}

	private static class EC implements Comparator<Edge> {

		@Override
		public int compare( Edge o1, Edge o2 ) {
			long d = o1.weight - o2.weight;

			if ( d != 0 ) {
				return (int) d;
			}

			return (int) ( o1.sumdigity() - o2.sumdigity() );
		}

	}

	private static class Edge {
		private int v;
		private int w;
		private long weight;

		public Edge( int v, int w, long weight ) {
			if ( w < v ) {
				this.v = w;
				this.w = v;
			} else {
				this.v = v;
				this.w = w;
			}

			this.weight = weight;
		}

		private long sumdigity() {
			return v + weight + w;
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
			Edge other = (Edge) obj;
			if ( v != other.v )
				return false;
			if ( w != other.w )
				return false;
			return true;
		}

	}

	public class UF {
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
