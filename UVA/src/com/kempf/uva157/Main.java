package com.kempf.uva157;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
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
		SymbolTable symbols = new SymbolTable();
		List<RouteInformation> routes = new ArrayList<RouteInformation>();

		int numRoutes = Integer.parseInt( Main.readln().trim() );
		for ( int i = 0; i < numRoutes; ++i ) {
			routes.add( new RouteInformation( Main.readln().trim(), symbols ) );
		}

		Graph graph = createGraph( routes, symbols );
		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();

			if ( input.startsWith( "#" ) ) {
				break;
			}

			findShortestRoute( graph, "", "" );
		}
	}

	private void findShortestRoute( Graph graph, String start, String end ) {

	}

	private Graph createGraph( List<RouteInformation> routes, SymbolTable symbols ) {

		return null;
	}

	private static class RouteInformation {
		private List<String> route = new ArrayList<String>();

		public RouteInformation( String desc, SymbolTable symbols ) {
			init( desc, symbols );
		}

		public List<String> getRoute() {
			return route;
		}

		private void init( String desc, SymbolTable symbols ) {
			String routeName = desc.charAt( 0 ) + "";
			int idx = 2;

			while ( idx < desc.length() ) {
				char lookAhead = 0;
				char current = desc.charAt( idx );

				if ( idx < desc.length() - 1 ) {
					lookAhead = desc.charAt( idx + 1 );
				}

				String nextLeg = routeName + current;
				if ( lookAhead == '=' ) {
					String nextStation = desc.substring( idx + 2, idx + 4 );
					idx += 3;

					String stationName = nextLeg + '/' + nextStation;
					if ( nextStation.compareTo( nextLeg ) < 0 ) {
						stationName = nextStation + '/' + nextLeg;
					}

					nextLeg = stationName;
				}

				route.add( nextLeg );
				symbols.getIdForSymbol( nextLeg );

				++idx;
			}
		}
	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int getSymbolCount() {
			return idToName.size();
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
		private int[] shortestToVert;

		public DijkstrasShortestPath( Graph graph, int startVertex ) {
			this.graph = graph;
			shortestToVert = new int[ graph.getVertexCount() ];

			calcShortest( startVertex );
		}

		public int getShortestPath( int endVertex ) {
			return shortestToVert[endVertex];
		}

		private void calcShortest( int startVertex ) {
			Set<Integer> seen = new HashSet<Integer>();
			PriorityQueue<Edge> edgesAcrossExploredHorizon = new PriorityQueue<Edge>( graph.getEdgeCount(), new DijkstraNextArcComparator() );
			seen.add( startVertex );
			edgesAcrossExploredHorizon.addAll( graph.getOutgoingEdges( startVertex ) );
			cleanHorizonEdgeSet( edgesAcrossExploredHorizon, seen );

			while ( seen.size() != graph.getVertexCount() ) {
				Edge nextEdge = edgesAcrossExploredHorizon.remove();
				shortestToVert[nextEdge.getEndVertex()] = evaluateDijkstraGreedyCriterion( nextEdge );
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
			return shortestToVert[edge.getStartVertex()] + edge.getWeight();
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
