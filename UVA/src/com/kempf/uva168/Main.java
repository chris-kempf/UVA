package com.kempf.uva168;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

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
		long k = Long.parseLong( tokens.nextToken() );
		int exploredSinceLastCandle = 0;
		List<String> candleVerts = new ArrayList<String>();
		boolean[] candles = new boolean[ symbols.getSymbolCount() ];
		List<String> cycles = new ArrayList<String>();
		long curK = k;
		boolean processingCycle = false;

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

			if ( !processingCycle && k > 26 ) {
				int tIdx = cycles.indexOf( theseus );

				if ( tIdx != -1 ) {
					int cycleLen = cycles.size() - tIdx;
					curK = ( k - cycles.size() ) % cycleLen;
					if ( curK == 0 ) {
						curK = cycleLen;
					}

					exploredSinceLastCandle = 0;
					processingCycle = true;
				} else {
					cycles.add( theseus );
				}
			}

			if ( !moved ) {
				candleVerts.add( theseus );
				printCandleVerts( candleVerts );
				return;
			}

			++exploredSinceLastCandle;
			if ( exploredSinceLastCandle == curK ) {
				candles[minotaurVert] = true;
				exploredSinceLastCandle = 0;
				candleVerts.add( theseus );
				cycles.clear();
				curK = k;
				processingCycle = false;
			}
		}
	}

	private void printCandleVerts( List<String> candleVerts ) {
		int lim = candleVerts.size();
		StringBuilder buffer = new StringBuilder( 256 );

		for ( int i = 0; i < lim; ++i ) {
			if ( i == lim - 1 ) {
				buffer.append( '/' ).append( candleVerts.get( i ) );
			} else {
				buffer.append( candleVerts.get( i ) ).append( ' ' );
			}
		}

		System.out.println( buffer.toString() );
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private String[] idToName = new String[ 26 ];
		private int nextId;

		public int getSymbolCount() {
			return nameToId.size();
		}

		public String getSymbolForId( int id ) {
			return idToName[id];
		}

		public int getIdForSymbol( String symbol ) {
			Integer id = nameToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				nameToId.put( symbol, id );
				idToName[id] = symbol;
				++nextId;
			}

			return id;
		}
	}

	protected static class Graph {
		private Vertex[] vertices;
		private ArrayList<Edge>[] vertexIdToOutgoingEdges;

		@SuppressWarnings("unchecked")
		public Graph( int numVertices ) {
			vertices = new Vertex[ numVertices ];
			vertexIdToOutgoingEdges = new ArrayList[ numVertices ];

			for ( int i = 0; i < numVertices; ++i ) {
				vertices[i] = new Vertex( i );
				vertexIdToOutgoingEdges[i] = new ArrayList<Edge>();
			}
		}

		public int getVertexCount() {
			return vertices.length;
		}

		public Vertex getVertex( int vertexId ) {
			return vertices[vertexId];
		}

		public List<Edge> getOutgoingEdges( int vertexId ) {
			return getEdgeListForVertex( vertexId );
		}

		public void addEdge( Edge edge ) {
			getEdgeListForVertex( edge.getStartVertex() ).add( edge );
		}

		private List<Edge> getEdgeListForVertex( int vertexId ) {
			return vertexIdToOutgoingEdges[vertexId];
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
