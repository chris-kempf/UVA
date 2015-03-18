package com.kempf.uva125;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static final int UNSET = -1;

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		int streetsProcessed = 0;
		int numStreets = UNSET;
		int i = UNSET;
		int j = UNSET;
		int cityIdx = 0;
		List<Edge> edges = new ArrayList<Edge>();
		int highestVertName = UNSET;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				if ( numStreets == UNSET ) {
					numStreets = Integer.parseInt( data.nextToken() );
					streetsProcessed = 0;
				} else if ( numStreets == streetsProcessed ) {
					process( edges, highestVertName, cityIdx++ );
					numStreets = Integer.parseInt( data.nextToken() );
					streetsProcessed = 0;
					highestVertName = UNSET;
					i = UNSET;
					j = UNSET;
				} else if ( i == UNSET ) {
					i = Integer.parseInt( data.nextToken() );
				} else if ( j == UNSET ) {
					j = Integer.parseInt( data.nextToken() );

					if ( i > highestVertName || j > highestVertName ) {
						highestVertName = Math.max( i, j );
					}

					edges.add( new Edge( i, j, 1 ) );
					i = UNSET;
					j = UNSET;
					++streetsProcessed;
				}

				if ( numStreets == streetsProcessed ) {
					process( edges, highestVertName, cityIdx++ );
					i = UNSET;
					j = UNSET;
					streetsProcessed = 0;
					numStreets = UNSET;
					highestVertName = UNSET;
				}
			}
		}
	}

	private void process( List<Edge> edges, int highestVertName, int cityIdx ) {
		int[][] grid = getGridWithCyclesAlreadySet( edges, highestVertName );

		System.out.println( "matrix for city " + cityIdx );
		Graph graph = loadGraph( edges, highestVertName );
		int vertCount = graph.getVertexCount();

		for ( int i = 0; i < vertCount; ++i ) {

		}

		printGrid( grid );
	}

	private int[][] getGridWithCyclesAlreadySet( List<Edge> edges, int highestVertName ) {
		int[][] grid = new int[ highestVertName + 1 ][ highestVertName + 1 ];
		HugeDirectedGraph graph = HugeDirectedGraph.create( highestVertName + 1, edges );

		KosarajusSCC sccBuilder = new KosarajusSCC();
		for ( List<Integer> connectedComponent : sccBuilder.getSCCs( graph ) ) {
			if ( connectedComponent.size() > 1 ) {
				for ( int i = 0; i < connectedComponent.size(); ++i ) {
					int iVert = connectedComponent.get( i );

					for ( int j = 0; j < connectedComponent.size(); ++j ) {
						int jVert = connectedComponent.get( j );

						grid[iVert][jVert] = -1;
						grid[jVert][iVert] = -1;
					}
				}
			}
		}

		return grid;
	}

	private void printGrid( int[][] grid ) {
		int len = grid.length;

		for ( int i = 0; i < len; ++i ) {
			for ( int j = 0; j < len; ++j ) {
				System.out.print( grid[i][j] );

				if ( j < len - 1 ) {
					System.out.print( ' ' );
				}
			}

			System.out.println();
		}
	}

	private Graph loadGraph( List<Edge> edges, int highestVertName ) {
		Graph graph = new Graph( highestVertName + 1 );

		for ( Edge edge : edges ) {
			graph.addEdge( edge );
		}

		edges.clear();
		return graph;
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static class HugeDirectedGraph {
		private HugeDirectedGraphVertex[] vertices;

		public static HugeDirectedGraph create( int numVertices, List<Edge> edges ) {
			HugeDirectedGraph graph = new HugeDirectedGraph( numVertices );

			for ( Edge edge : edges ) {
				graph.addEdge( edge.startVertex + 1, edge.endVertex + 1 );
			}

			return graph;
		}

		public HugeDirectedGraph( int numVertices ) {
			vertices = new HugeDirectedGraphVertex[ numVertices + 1 ];

			for ( int i = 1; i < vertices.length; ++i ) {
				vertices[i] = new HugeDirectedGraphVertex();
			}
		}

		public int getVertexCount() {
			return vertices.length - 1;
		}

		public HugeDirectedGraphVertex getVertex( int vertexId ) {
			return vertices[vertexId];
		}

		public HugeDirectedGraph reverseEdges() {
			HugeDirectedGraph reversed = new HugeDirectedGraph( vertices.length - 1 );

			for ( int newHead = 1; newHead < vertices.length; ++newHead ) {
				HugeDirectedGraphVertex oldTail = vertices[newHead];

				if ( oldTail != null ) {
					for ( int j = 0, arcs = oldTail.getHeadVertexCount(); j < arcs; ++j ) {
						reversed.addEdge( oldTail.headVertices[j], newHead );
					}
				}
			}

			return reversed;
		}

		public void addEdge( int tailVertex, int headVertex ) {
			vertices[tailVertex].addHead( headVertex );
		}

	}

	public class KosarajusSCC {

		public Collection<List<Integer>> getSCCs( HugeDirectedGraph graph ) {
			HugeDirectedGraph reversed = graph.reverseEdges();

			DFSLoop finishingTimeLoop = new DFSLoop( reversed );
			finishingTimeLoop.runDFSLoop();

			DFSLoop componentLoop = new DFSLoop( graph, finishingTimeLoop.buildProcessingOrderMapFromFinishingTimes() );
			componentLoop.runDFSLoop();
			return componentLoop.getComponents();
		}

		private class DFSLoop {
			private HugeDirectedGraph graph;
			private Map<Integer, Integer> processingOrderToVertexId;
			private boolean[] visited;
			private int[] leaders;
			private int currentLeader;
			private int finishingTime;
			private int[] finishingTimes;

			public DFSLoop( HugeDirectedGraph graph ) {
				this( graph, null );
			}

			public DFSLoop( HugeDirectedGraph graph, Map<Integer, Integer> finishingTimeToVertex ) {
				this.graph = graph;

				if ( finishingTimeToVertex == null ) {
					processingOrderToVertexId = new HashMap<Integer, Integer>();

					for ( int i = 1; i <= graph.getVertexCount(); ++i ) {
						processingOrderToVertexId.put( i, i );
					}
				} else {
					this.processingOrderToVertexId = finishingTimeToVertex;
				}

				visited = new boolean[ graph.getVertexCount() + 1 ];
				leaders = new int[ graph.getVertexCount() + 1 ];
				finishingTimes = new int[ graph.getVertexCount() + 1 ];
			}

			public Map<Integer, Integer> buildProcessingOrderMapFromFinishingTimes() {
				Map<Integer, Integer> nextProcessingOrderToVertexId = new HashMap<Integer, Integer>();

				for ( int i = 1; i < finishingTimes.length; ++i ) {
					nextProcessingOrderToVertexId.put( finishingTimes[i], i );
				}

				return nextProcessingOrderToVertexId;
			}

			public Collection<List<Integer>> getComponents() {
				Map<Integer, List<Integer>> leaderToCount = new HashMap<Integer, List<Integer>>();

				for ( int i = 1; i < leaders.length; ++i ) {
					List<Integer> connectedComponents = leaderToCount.get( leaders[i] );

					if ( connectedComponents == null ) {
						connectedComponents = new ArrayList<Integer>();
						leaderToCount.put( leaders[i], connectedComponents );
					}

					connectedComponents.add( i - 1 );
					leaderToCount.put( leaders[i], connectedComponents );
				}

				return leaderToCount.values();
			}

			public void runDFSLoop() {
				for ( int vertIdx = graph.getVertexCount(); vertIdx > 0; --vertIdx ) {
					Integer actualVertId = processingOrderToVertexId.get( vertIdx );

					if ( !visited[actualVertId] ) {
						currentLeader = actualVertId;
						dfs( actualVertId );
					}
				}
			}

			private void dfs( int startVert ) {
				Stack<Integer> dfsStack = new Stack<Integer>();
				dfsStack.push( startVert );

				while ( !dfsStack.isEmpty() ) {
					int vertexId = dfsStack.peek();

					visited[vertexId] = true;
					leaders[vertexId] = currentLeader;

					boolean foundUnvisitedVertex = false;
					HugeDirectedGraphVertex vertex = graph.getVertex( vertexId );
					for ( int headVertIdx = 0, headVertCount = vertex.getHeadVertexCount(); headVertIdx < headVertCount; ++headVertIdx ) {
						int headVert = vertex.getHeadVertex( headVertIdx );

						if ( !visited[headVert] ) {
							foundUnvisitedVertex = true;
							dfsStack.push( headVert );
							break;
						}
					}

					if ( !foundUnvisitedVertex ) {
						dfsStack.pop();
						finishingTime++;
						finishingTimes[vertexId] = finishingTime;
					}
				}
			}
		}
	}

	protected static class HugeDirectedGraphVertex {
		private int arrayIdx;
		private int[] headVertices = new int[ 4 ];

		public void addHead( int vertexId ) {
			if ( arrayIdx == headVertices.length ) {
				int[] temp = new int[ headVertices.length * 2 ];
				System.arraycopy( headVertices, 0, temp, 0, arrayIdx );
				headVertices = temp;
			}

			headVertices[arrayIdx++] = vertexId;
		}

		public int getHeadVertexCount() {
			return arrayIdx;
		}

		public int getHeadVertex( int idx ) {
			return headVertices[idx];
		}
	}

	protected static class Graph {
		private Vertex[] vertices;
		private List<Edge> edges = new ArrayList<Edge>();
		private Map<Integer, List<Edge>> vertexIdToOutgoingEdges = new HashMap<Integer, List<Edge>>();

		public Graph( int numVertices ) {
			vertices = new Vertex[ numVertices ];

			for ( int i = 0; i < numVertices; ++i ) {
				vertices[i] = new Vertex( i );
			}
		}

		public int getVertexCount() {
			return vertices.length;
		}

		public Vertex getVertex( int vertexId ) {
			return vertices[vertexId];
		}

		public int getEdgeCount() {
			return edges.size();
		}

		public List<Edge> getAllEdges() {
			return new ArrayList<Edge>( edges );
		}

		public List<Edge> getOutgoingEdges( int vertexId ) {
			return getEdgeListForVertex( vertexId );
		}

		public void addEdge( Edge edge ) {
			vertices[edge.getStartVertex()].addOutgoingEdgeEndPoint( edge.getEndVertex() );
			vertices[edge.getEndVertex()].addIncomingEdgeStartPoint( edge.getStartVertex() );

			getEdgeListForVertex( edge.getStartVertex() ).add( edge );
			edges.add( edge );
		}

		private List<Edge> getEdgeListForVertex( int vertexId ) {
			List<Edge> edgeList = vertexIdToOutgoingEdges.get( vertexId );

			if ( edgeList == null ) {
				edgeList = new ArrayList<Edge>();
				vertexIdToOutgoingEdges.put( vertexId, edgeList );
			}

			return edgeList;
		}

	}

	protected static class Edge {
		private final int startVertex;
		private final int endVertex;
		private int weight;

		public Edge( int startVertex, int endVertex, int weight ) {
			this.startVertex = startVertex;
			this.endVertex = endVertex;
			this.weight = weight;
		}

		public int getStartVertex() {
			return startVertex;
		}

		public int getEndVertex() {
			return endVertex;
		}

		public int getWeight() {
			return weight;
		}

	}

	protected static class Vertex {
		private int id;
		private List<Integer> vertexIdsOfOutgoingEdgeEndPoint = new ArrayList<Integer>();
		private List<Integer> vertexIdsOfIncomingEdgeStartPoint = new ArrayList<Integer>();

		public Vertex( int id ) {
			this.id = id;
		}

		public int getId() {
			return id;
		}

		public int getDegree() {
			return getOutgoingEdgeCount() + getIncomingEdgeCount();
		}

		public void addOutgoingEdgeEndPoint( int vertexId ) {
			vertexIdsOfOutgoingEdgeEndPoint.add( vertexId );
		}

		public int getOutgoingEdgeCount() {
			return vertexIdsOfOutgoingEdgeEndPoint.size();
		}

		public void addIncomingEdgeStartPoint( int vertexId ) {
			vertexIdsOfIncomingEdgeStartPoint.add( vertexId );
		}

		public int getIncomingEdgeCount() {
			return vertexIdsOfIncomingEdgeStartPoint.size();
		}

		public boolean hasArcToVert( int endVert ) {
			return vertexIdsOfOutgoingEdgeEndPoint.contains( endVert );
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
