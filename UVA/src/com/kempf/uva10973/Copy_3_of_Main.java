package com.kempf.uva10973;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Copy_3_of_Main {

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
		EdgeMan edge = new EdgeMan();
		List<Edge> removed = new ArrayList<Edge>();

		for ( int vertId = 0; vertId < G.verts; ++vertId ) {
			List<Edge> adjEdges = G.getAdjacentEdges( vertId );
			int numEdges = adjEdges.size();

			for ( int i = 0; i < numEdges; ++i ) {
				Edge iEdge = adjEdges.get( i );

				for ( int j = i + 1; j < numEdges; ++j ) {
					Edge jEdge = adjEdges.get( j );

					int otherIVert = iEdge.getOtherVertex( vertId );
					int otherJVert = jEdge.getOtherVertex( vertId );

					if ( otherIVert < vertId || otherJVert < vertId ) {
						continue;
					}
					Edge menagetrois = null;

					if ( ( menagetrois = G.areVertsAdjacent( otherIVert, otherJVert ) ) != null ) {
						triangles.add( new Triangle( iEdge, jEdge, menagetrois ) );
						edge.mark( iEdge.id );
						if ( !edge.canUse( iEdge.id ) ) {
							removed.add( iEdge );
						}

						edge.mark( jEdge.id );
						if ( !edge.canUse( jEdge.id ) ) {
							removed.add( jEdge );
						}

						edge.mark( menagetrois.id );
						if ( !edge.canUse( menagetrois.id ) ) {
							removed.add( menagetrois );
						}
					}
				}
			}

			for ( Edge e : removed ) {
				G.removeEdge( e );
			}

			removed.clear();
		}

		System.out.println( triangles.size() );
	}

	private static class EdgeMan {
		private Map<Integer, Integer> idToOcc = new HashMap<Integer, Integer>();

		public boolean canUse( int id ) {
			Integer count = idToOcc.get( id );
			return count != null ? count < 2 : true;
		}

		public void mark( int id ) {
			Integer count = idToOcc.get( id );

			if ( count == null ) {
				count = 0;
			}

			++count;
			idToOcc.put( id, count );
		}

	}

	private static class Triangle {

		private final int a;
		private final int b;
		private final int c;
		private int hashcode;

		public Triangle( Edge one, Edge two, Edge three ) {
			int[] ids = new int[] { one.id, two.id, three.id };
			Arrays.sort( ids );
			a = ids[0];
			b = ids[1];
			c = ids[2];

			hashcode = hash();
		}

		@Override
		public String toString() {
			return "Triangle [a=" + a + ", b=" + b + ", c=" + c + "]";
		}

		private int hash() {
			final int prime = 31;
			int result = 1;
			result = prime * result + a;
			result = prime * result + b;
			result = prime * result + c;
			return result;
		}

		@Override
		public int hashCode() {
			return hashcode;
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

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + id;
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
			if ( id != other.id )
				return false;
			return true;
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
				adjLists[i] = new LinkedList<Edge>();
			}
		}

		@SuppressWarnings("unchecked")
		public List<Edge> getAdjacentEdges( int vert ) {
			return (List<Edge>) adjLists[vert];
		}

		public void removeEdge( Edge edge ) {
			adjLists[edge.start].remove( edge );
			adjLists[edge.end].remove( edge );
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
		Copy_3_of_Main solver = new Copy_3_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
