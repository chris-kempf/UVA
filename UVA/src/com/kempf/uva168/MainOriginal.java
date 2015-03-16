package com.kempf.uva168;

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

class MainOriginal {

	void solve() throws IOException {
		String input;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			input = input.trim();

			if ( input.startsWith( "#" ) ) {
				break;
			}

			processLabrynth( input );
		}
	}

	private void processLabrynth( String desc ) {
		String[] mazeAndStarts = desc.split( "\\." );
		List<Edge> edges = new ArrayList<Edge>();
		SymbolTable symbols = new SymbolTable();

		for ( String vertDef : mazeAndStarts[0].split( ";" ) ) {
			String[] vertAndOuties = vertDef.split( ":" );
			int vertId = symbols.getIdForSymbol( vertAndOuties[0] );

			if ( vertAndOuties.length == 2 ) {
				for ( char exit : vertAndOuties[1].toCharArray() ) {
					int outVert = symbols.getIdForSymbol( exit + "" );
					edges.add( new Edge( vertId, outVert, 1 ) );
				}
			}
		}

		Graph graph = new Graph( symbols.getSymbolCount() );
		for ( Edge edge : edges ) {
			graph.addEdge( edge );
		}

		trapMinotaur( graph, mazeAndStarts[1], symbols );
	}

	private void trapMinotaur( Graph graph, String startInfo, SymbolTable symbols ) {
		StringTokenizer tokens = new StringTokenizer( startInfo );
		String minotaur = tokens.nextToken();
		String theseus = tokens.nextToken();
		int k = Integer.parseInt( tokens.nextToken() );
		int exploredSinceLastCandle = 0;
		List<String> candleVerts = new ArrayList<String>();
		Set<String> cycle = new HashSet<String>();
		boolean[] candles = new boolean[ symbols.getSymbolCount() ];
		int curK = k;
		boolean processingCycle = false;
		int lastMinotaurVert = -1;
		int lastTheseusVert = -1;

		while ( true ) {
			int minotaurVert = symbols.getIdForSymbol( minotaur );
			int theseusVert = symbols.getIdForSymbol( theseus );

			boolean moved = false;
			for ( Edge out : graph.getOutgoingEdges( minotaurVert ) ) {
				if ( out.endVertex != theseusVert && !candles[out.endVertex] ) {
					moved = true;
					minotaur = symbols.getSymbolForId( out.endVertex );
					break;
				}
			}

			theseus = symbols.getSymbolForId( minotaurVert );

			if ( !processingCycle && cycle.contains( theseus ) && k > 26 ) {
				curK = k % cycle.size();
				cycle.clear();
				exploredSinceLastCandle = 0;
				processingCycle = true;
			} else if ( !processingCycle ) {
				cycle.add( theseus );
			}

			if ( theseus.equals( minotaur ) && !candleVerts.contains( theseus ) ) {
				candleVerts.add( theseus );
				printCandleVerts( candleVerts );
				return;
			}

			++exploredSinceLastCandle;
			if ( curK == 0 && k != curK ) {
				candles[lastMinotaurVert] = true;
				candleVerts.add( symbols.getSymbolForId( lastTheseusVert ) );
				curK = k;
				cycle.clear();
				processingCycle = false;
			} else if ( exploredSinceLastCandle == curK ) {
				candles[minotaurVert] = true;
				exploredSinceLastCandle = 0;
				candleVerts.add( theseus );
				curK = k;
				cycle.clear();
				processingCycle = false;
			}

			lastMinotaurVert = minotaurVert;
			lastTheseusVert = theseusVert;
			if ( !moved ) {
				printCandleVerts( candleVerts );
				return;
			}
		}
	}

	private void printCandleVerts( List<String> candleVerts ) {
		int lim = candleVerts.size();

		for ( int i = 0; i < lim; ++i ) {
			if ( i == lim - 1 ) {
				System.out.println( "/" + candleVerts.get( i ) );
			} else {
				System.out.print( candleVerts.get( i ) + " " );
			}
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = MainOriginal.readln();

		while ( input.trim().isEmpty() ) {
			input = MainOriginal.readln();
		}

		return input;
	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int getSymbolCount() {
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

			calcShortestPaths( startVertex );
		}

		public int getShortestPathLength( int endVertex ) {
			return shortestToVert[endVertex];
		}

		private void calcShortestPaths( int startVertex ) {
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
		MainOriginal myWork = new MainOriginal();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
