package com.kempf.uva186;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		SymbolTable symbols = new SymbolTable();
		Map<RouteInfoKey, RouteInfo> keyToInfo = new HashMap<RouteInfoKey, RouteInfo>();
		boolean loadingRoutes = true;
		Graph graph = null;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input, "," );

			if ( !data.hasMoreTokens() ) {
				loadingRoutes = false;
				graph = buildGraph( symbols, keyToInfo );
				continue;
			}

			if ( loadingRoutes ) {
				int idOne = symbols.getIdForSymbol( data.nextToken() );
				int idTwo = symbols.getIdForSymbol( data.nextToken() );
				RouteInfo routeInfo = new RouteInfo( data.nextToken(), Integer.parseInt( data.nextToken() ) );
				RouteInfoKey oneToTwoKey = new RouteInfoKey( idOne, idTwo );
				RouteInfoKey twoToOneKey = new RouteInfoKey( idTwo, idOne );

				if ( keyToInfo.containsKey( oneToTwoKey ) ) {
					RouteInfo previousInfo = keyToInfo.get( oneToTwoKey );

					if ( routeInfo.getDist() < previousInfo.getDist() ) {
						keyToInfo.put( oneToTwoKey, routeInfo );
						keyToInfo.put( twoToOneKey, routeInfo );
					}
				} else {
					keyToInfo.put( oneToTwoKey, routeInfo );
					keyToInfo.put( twoToOneKey, routeInfo );
				}
			} else {
				int startVert = symbols.getIdForSymbol( data.nextToken() );
				int endVert = symbols.getIdForSymbol( data.nextToken() );
				DijkstrasShortestPath dijkstra = new DijkstrasShortestPath( graph, startVert );

				System.out.println();
				System.out.println();
				int totalDist = dijkstra.getShortestPath( endVert );
				printDirections( dijkstra.getPath( endVert ), symbols, keyToInfo, totalDist );
			}
		}
	}

	private void printDirections( List<Integer> path, SymbolTable symbols, Map<RouteInfoKey, RouteInfo> keyToInfo, int totalDist ) {
		System.out.println( String.format( "%-20s %-20s %-10s %-5s", "From", "To", "Route", "Miles" ) );
		System.out.println( "-------------------- -------------------- ---------- -----" );

		for ( int i = 0; i < path.size() - 1; ++i ) {
			int start = path.get( i );
			int end = path.get( i + 1 );

			RouteInfo info = keyToInfo.get( new RouteInfoKey( start, end ) );
			System.out.println( String.format( "%-20s %-20s %-10s %5d", symbols.getSymbolForId( start ), symbols.getSymbolForId( end ),
					info.getRouteName(), info.getDist() ) );
		}

		System.out.println( String.format( "%58s", "-----" ) );
		System.out.println( String.format( "%20s %20s %-10s %5d", "", "", "Total", totalDist ) );
	}

	private Graph buildGraph( SymbolTable symbols, Map<RouteInfoKey, RouteInfo> keyToInfo ) {
		Graph graph = new Graph( symbols.getNumberOfSymbols() );

		for ( RouteInfoKey routeKey : keyToInfo.keySet() ) {
			RouteInfo routeInfo = keyToInfo.get( routeKey );
			graph.addEdge( new Edge( routeKey.idOne, routeKey.idTwo, routeInfo.dist ) );
		}

		return graph;
	}

	private static class RouteInfoKey {
		private int idOne;
		private int idTwo;

		public RouteInfoKey( int idOne, int idTwo ) {
			this.idOne = idOne;
			this.idTwo = idTwo;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + idOne;
			result = prime * result + idTwo;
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
			RouteInfoKey other = (RouteInfoKey) obj;
			if ( idOne != other.idOne )
				return false;
			if ( idTwo != other.idTwo )
				return false;
			return true;
		}

	}

	private static class RouteInfo {
		private final String routeName;
		private final int dist;

		public RouteInfo( String routeName, int dist ) {
			this.routeName = routeName;
			this.dist = dist;
		}

		public String getRouteName() {
			return routeName;
		}

		public int getDist() {
			return dist;
		}

	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int getNumberOfSymbols() {
			return nameToId.size();
		}

		public int[] getSortedIdArray() {
			int[] nodes = new int[ nameToId.size() ];
			int idx = 0;

			for ( int id : nameToId.values() ) {
				nodes[idx++] = id;
			}

			Arrays.sort( nodes );
			return nodes;
		}

		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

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

	protected static class DijkstrasShortestPath {
		private Graph graph;
		private int[] shortestDistToVert;
		private int[] paths;
		private int startVertex;

		public DijkstrasShortestPath( Graph graph, int startVertex ) {
			this.graph = graph;
			this.startVertex = startVertex;
			shortestDistToVert = new int[ graph.getVertexCount() ];
			paths = new int[ graph.getVertexCount() ];

			calcShortest( startVertex );
		}

		public List<Integer> getPath( int endVertex ) {
			List<Integer> path = new ArrayList<Integer>();
			int currentVertex = endVertex;
			path.add( endVertex );

			while ( currentVertex != startVertex ) {
				currentVertex = paths[currentVertex];
				path.add( currentVertex );
			}

			Collections.reverse( path );
			return path;
		}

		public int getShortestPath( int endVertex ) {
			return shortestDistToVert[endVertex];
		}

		private void calcShortest( int startVertex ) {
			Set<Integer> seen = new HashSet<Integer>();
			PriorityQueue<Edge> edgesAcrossExploredHorizon = new PriorityQueue<Edge>( graph.getEdgeCount(), new DijkstraNextArcComparator() );
			seen.add( startVertex );
			edgesAcrossExploredHorizon.addAll( graph.getOutgoingEdges( startVertex ) );
			cleanHorizonEdgeSet( edgesAcrossExploredHorizon, seen );

			while ( seen.size() != graph.getVertexCount() ) {
				Edge nextEdge = edgesAcrossExploredHorizon.remove();
				shortestDistToVert[nextEdge.getEndVertex()] = evaluateDijkstraGreedyCriterion( nextEdge );
				paths[nextEdge.getEndVertex()] = nextEdge.getStartVertex();

				edgesAcrossExploredHorizon.addAll( graph.getOutgoingEdges( nextEdge.getEndVertex() ) );
				seen.add( nextEdge.getEndVertex() );
				cleanHorizonEdgeSet( edgesAcrossExploredHorizon, seen );
			}
		}

		private void cleanHorizonEdgeSet( PriorityQueue<Edge> edgesAcrossExploredHorizon, Set<Integer> seenVertices ) {
			Set<Edge> removalSet = new HashSet<Edge>();

			for ( Edge current : edgesAcrossExploredHorizon ) {
				if ( seenVertices.contains( current.getStartVertex() ) && seenVertices.contains( current.getEndVertex() ) ) {
					removalSet.add( current );
				}
			}

			edgesAcrossExploredHorizon.removeAll( removalSet );
		}

		private int evaluateDijkstraGreedyCriterion( Edge edge ) {
			return shortestDistToVert[edge.getStartVertex()] + edge.getWeight();
		}

		private class DijkstraNextArcComparator implements Comparator<Edge> {

			@Override
			public int compare( Edge one, Edge two ) {
				return evaluateDijkstraGreedyCriterion( one ) - evaluateDijkstraGreedyCriterion( two );
			}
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

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
