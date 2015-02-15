package com.kempf.uva117;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

class Main {
	private static final String DEADEND = "deadend";

	void solve() throws IOException {
		String input;
		List<String> graphDescription = new ArrayList<String>();

		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();

			if ( DEADEND.equals( input ) ) {
				processGraph( graphDescription );
				graphDescription.clear();
			} else {
				graphDescription.add( input );
			}
		}
	}

	private void processGraph( List<String> graphDesc ) {
		SymbolTable table = loadTable( graphDesc );
		Graph graph = new Graph( table.getNumberOfSymbols() );
		loadGraph( graphDesc, graph, table );

		List<Integer> oddDegreeVerts = new ArrayList<Integer>();
		for ( int vertId = 0; vertId < graph.getVertexCount(); ++vertId ) {
			if ( graph.getVertex( vertId ).hasOddDegree() ) {
				oddDegreeVerts.add( vertId );
			}
		}

		int edgeSum = sumAllEdgeWeights( graph );
		if ( oddDegreeVerts.size() == 2 ) {
			edgeSum += getShortestBetweenOddVerts( graph, oddDegreeVerts.get( 0 ), oddDegreeVerts.get( 1 ) );
		}

		System.out.println( edgeSum );
	}

	private int getShortestBetweenOddVerts( Graph graph, int startertex, int endVertex ) {
		return new DijkstrasShortestPath( graph, startertex ).getShortestPath( endVertex );
	}

	private int sumAllEdgeWeights( Graph graph ) {
		int cost = 0;

		for ( Edge edge : graph.getAllEdges() ) {
			cost += edge.getWeight();
		}

		return cost / 2;
	}

	private void loadGraph( List<String> graphDesc, Graph graph, SymbolTable table ) {
		for ( String street : graphDesc ) {
			int intersectionOne = table.getIdForSymbol( street.substring( 0, 1 ) );
			int intersectionTwo = table.getIdForSymbol( street.substring( street.length() - 1, street.length() ) );
			int weight = street.length();

			graph.addEdge( new Edge( intersectionOne, intersectionTwo, weight ) );
			graph.addEdge( new Edge( intersectionTwo, intersectionOne, weight ) );
		}
	}

	private SymbolTable loadTable( List<String> graph ) {
		SymbolTable symbolTable = new SymbolTable();

		for ( String street : graph ) {
			String intersectionOne = street.substring( 0, 1 );
			symbolTable.getIdForSymbol( intersectionOne );

			String intersectionTwo = street.substring( street.length() - 1, street.length() );
			symbolTable.getIdForSymbol( intersectionTwo );
		}

		return symbolTable;
	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int[] getSortedIdArray() {
			int[] nodes = new int[ nameToId.size() ];
			int idx = 0;

			for ( int id : nameToId.values() ) {
				nodes[idx++] = id;
			}

			Arrays.sort( nodes );
			return nodes;
		}

		public int getNumberOfSymbols() {
			return nameToId.size();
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

		public boolean hasOddDegree() {
			return getOutgoingEdgeCount() % 2 == 1 && getIncomingEdgeCount() % 2 == 1;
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
