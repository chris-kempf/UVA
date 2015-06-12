package com.kempf.uva10973;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int V = reader.nextInt();
			int E = reader.nextInt();

			Graph G = new Graph( V );

			for ( int j = 0; j < E; ++j ) {
				Edge edge = new Edge( reader.nextInt() - 1, reader.nextInt() - 1, j );
				G.addEdge( edge );
			}

			triangles( G );
		}
	}

	private void triangles( Graph G ) {
		Set<Triangle> triangles = new HashSet<Triangle>();
		Set<Integer> edgesUsedOnce = new HashSet<Integer>();
		Set<Integer> edgesUsedTwice = new HashSet<Integer>();

		for ( int vertId = 0; vertId < G.verts; ++vertId ) {
			List<Edge> adjEdges = G.getAdjacentEdges( vertId );
			int numEdges = adjEdges.size();

			for ( int i = 0; i < numEdges; ++i ) {
				Edge iEdge = adjEdges.get( i );

				if ( edgesUsedTwice.contains( iEdge.id ) ) {
					continue;
				}

				for ( int j = i + 1; j < numEdges; ++j ) {
					Edge jEdge = adjEdges.get( j );

					if ( !edgesUsedTwice.contains( jEdge.id ) ) {
						int otherIVert = iEdge.getOtherVertex( vertId );
						int otherJVert = jEdge.getOtherVertex( vertId );

						Edge menagetrois = null;

						if ( ( menagetrois = G.areVertsAdjacent( otherIVert, otherJVert ) ) != null ) {
							//							if ( !edgesUsedTwice.contains( menagetrois.id ) ) {
							Triangle t = new Triangle( iEdge, jEdge, menagetrois );
							triangles.add( t );
//							maintainEdgeSets( iEdge, edgesUsedOnce, edgesUsedTwice );
//							maintainEdgeSets( jEdge, edgesUsedOnce, edgesUsedTwice );
//							maintainEdgeSets( menagetrois, edgesUsedOnce, edgesUsedTwice );
							//							}
						}
					}
				}
			}
		}

		System.out.println( triangles.size() );
	}

	private void maintainEdgeSets( Edge edge, Set<Integer> edgesUsedOnce, Set<Integer> edgesUsedTwice ) {
		if ( edgesUsedOnce.contains( edge.id ) ) {
			edgesUsedTwice.add( edge.id );
		} else {
			edgesUsedOnce.add( edge.id );
		}
	}

	private static class Triangle {
		private static Set<Integer> verts = new HashSet<Integer>();
		private static List<Integer> vList = new ArrayList<Integer>();

		private int a;
		private int b;
		private int c;

		public Triangle( Edge one, Edge two, Edge three ) {
			verts.clear();
			verts.add( one.start );
			verts.add( one.end );
			verts.add( two.start );
			verts.add( two.end );
			verts.add( three.start );
			verts.add( three.end );

			vList.clear();
			vList.addAll( verts );
			Collections.sort( vList );

			a = vList.get( 0 );
			b = vList.get( 1 );
			c = vList.get( 2 );
		}

		@Override
		public String toString() {
			return "Triangle [a=" + a + ", b=" + b + ", c=" + c + "]";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + a;
			result = prime * result + b;
			result = prime * result + c;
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
			Triangle other = (Triangle) obj;
			if ( a != other.a )
				return false;
			if ( b != other.b )
				return false;
			if ( c != other.c )
				return false;
			return true;
		}

	}

	private static class Edge {
		private int id;
		private int start;
		private int end;

		public Edge( int start, int end, int id ) {
			this.start = start;
			this.end = end;
			this.id = id;
		}

		public int getOtherVertex( int a ) {
			if ( start == a ) {
				return end;
			} else {
				return start;
			}
		}
	}

	private static class Graph {
		@SuppressWarnings("rawtypes")
		private List[] adjLists;
		private int verts;

		public Graph( int verts ) {
			this.verts = verts;
			adjLists = new List[ verts ];

			for ( int i = 0; i < verts; ++i ) {
				adjLists[i] = new ArrayList<Edge>();
			}
		}

		@SuppressWarnings("unchecked")
		public List<Edge> getAdjacentEdges( int vert ) {
			return (List<Edge>) adjLists[vert];
		}

		public Edge areVertsAdjacent( int i, int j ) {
			for ( Edge edge : getAdjacentEdges( i ) ) {
				if ( edge.getOtherVertex( i ) == j ) {
					return edge;
				}
			}

			return null;
		}

		@SuppressWarnings("unchecked")
		public void addEdge( Edge edge ) {
			adjLists[edge.start].add( edge );
			adjLists[edge.end].add( edge );
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public InputReader( InputStream stream ) {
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
