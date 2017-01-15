package com.kempf.uva10462;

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

public class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private long best;
	private long secondBest;
	private int V;
	private int E;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		List<Edge> es = new ArrayList<Edge>();

		for ( int t = 0; t < T; ++t ) {
			V = reader.nextInt();
			E = reader.nextInt();
			es.clear();

			for ( int e = 0; e < E; ++e ) {
				es.add( new Edge( reader.nextInt() - 1, reader.nextInt() - 1, reader.nextInt() ) );
			}

			Collections.sort( es );
			best = Integer.MAX_VALUE;
			secondBest = Integer.MAX_VALUE;
			mst( es );

			if ( E == 0 ) {
				best = 1;
			}

			buffer.append( "Case #" ).append( t + 1 ).append( " : " );
			if ( best == Integer.MAX_VALUE ) {
				buffer.append( "No way\n" );
			} else if ( secondBest == Integer.MAX_VALUE ) {
				buffer.append( "No second way\n" );
			} else {
				buffer.append( secondBest ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void mst( List<Edge> es ) {
		UF uf = new UF( V );
		long mstCost = 0;
		int edges = 0;
		int idx = 0;
		Set<Edge> mst = new HashSet<Edge>();
		List<Long> seconds = new ArrayList<Long>();

		while ( edges < V - 1 && idx < E ) {
			Edge next = es.get( idx++ );

			if ( !uf.connected( next.u, next.v ) ) {
				mstCost += next.weight;
				mst.add( next );

				if ( edges == V - 2 && best != Integer.MAX_VALUE ) {
					seconds.add( mstCost );
					break;
				}

				if ( edges != V - 2 ) {
					uf.union( next.u, next.v );
					++edges;
				} else {
					best = mstCost;
					mstCost -= next.weight;
				}
			}
		}

		if ( !seconds.isEmpty() ) {
			for ( Edge e : es ) {
				if ( mst.contains( e ) ) {
                      
				}
			}
		}
	}

	private static class Edge implements Comparable<Edge> {
		private int u;
		private int v;
		private int weight;

		public Edge( int u, int v, int weight ) {
			this.u = u;
			this.v = v;

			if ( u > v ) {
				this.u = v;
				this.v = u;
			}

			this.weight = weight;
		}

		@Override
		public int compareTo( Edge o ) {
			return weight - o.weight;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + u;
			result = prime * result + v;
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
			if ( u != other.u )
				return false;
			if ( v != other.v )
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

	private static class SymbolTable {
		private Map<String, Integer> symbolToId = new HashMap<String, Integer>();
		private int nextId;

		public int getId( String symbol ) {
			Integer id = symbolToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				symbolToId.put( symbol, nextId++ );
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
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
