package com.kempf.uva173;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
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

			processInput( input );
		}
	}

	private void processInput( String desc ) {
		String[] network = desc.split( "\\." );
		List<Edge> edges = new ArrayList<Edge>();
		SymbolTable symbols = new SymbolTable();

		for ( String vertDef : network[0].split( ";" ) ) {
			String[] vertAndOuties = vertDef.split( ":" );
			int vertId = symbols.getIdForSymbol( vertAndOuties[0] );

			if ( vertAndOuties.length == 2 ) {
				for ( char exit : vertAndOuties[1].toCharArray() ) {
					int outVert = symbols.getIdForSymbol( exit + "" );
					edges.add( new Edge( vertId, outVert, 1 ) );
					edges.add( new Edge( outVert, vertId, 1 ) );
				}
			}
		}

		StringTokenizer tokens = new StringTokenizer( network[1] );
		String paskillNode = tokens.nextToken();
		String lisperNode = tokens.nextToken();
		symbols.getIdForSymbol( paskillNode );
		symbols.getIdForSymbol( lisperNode );

		Graph graph = new Graph( symbols.getSymbolCount() );
		for ( Edge edge : edges ) {
			graph.addEdge( edge );
		}

		goToWar( graph, symbols, paskillNode, lisperNode );
	}

	private void goToWar( Graph graph, SymbolTable table, String paskillNode, String lisperNode ) {
		NodeClaim[] claims = loadNodeResults( table.getSymbolCount() );
		KillerRobotMover robotMover = new KillerRobotMover( graph, table );
		int paskillNodeId = table.getIdForSymbol( paskillNode );
		int lisperNodeId = table.getIdForSymbol( lisperNode );
		claims[paskillNodeId] = NodeClaim.Paskill;
		claims[lisperNodeId] = NodeClaim.Lisper;
		List<String> results = new ArrayList<String>();

		while ( true ) {
			if ( lisperNodeId == paskillNodeId ) {
				System.out.println( "Both annihilated in node " + table.getSymbolForId( lisperNodeId ) );
				break;
			}

			int nextPaskillNodeId = robotMover.getNextVertexForBot( KillerBot.Paskill, claims, paskillNodeId );
			int nextLisperNodeId = robotMover.getNextVertexForBot( KillerBot.Lisper, claims, lisperNodeId );

			if ( nextPaskillNodeId == KillerRobotMover.NO_MOVE ) {
				results.add( getTrappedMessage( KillerBot.Paskill.botName, paskillNodeId, table ) );
			}

			if ( nextLisperNodeId == KillerRobotMover.NO_MOVE ) {
				results.add( getTrappedMessage( KillerBot.Lisper.botName, lisperNodeId, table ) );
			}

			if ( nextLisperNodeId == paskillNodeId && nextPaskillNodeId == KillerRobotMover.NO_MOVE ) {
				results.add( "Both annihilated in node " + table.getSymbolForId( paskillNodeId ) );
			} else if ( nextPaskillNodeId == lisperNodeId && nextLisperNodeId == KillerRobotMover.NO_MOVE ) {
				results.add( "Both annihilated in node " + table.getSymbolForId( lisperNodeId ) );
			} else if ( nextLisperNodeId != KillerRobotMover.NO_MOVE && claims[nextLisperNodeId] == NodeClaim.Paskill ) {
				results.add( "Lisper destroyed in node " + table.getSymbolForId( nextLisperNodeId ) );
			}

			if ( !results.isEmpty() ) {
				printResults( results );
				break;
			}

			claims[nextPaskillNodeId] = NodeClaim.Paskill;
			claims[nextLisperNodeId] = NodeClaim.Lisper;
			paskillNodeId = nextPaskillNodeId;
			lisperNodeId = nextLisperNodeId;
		}
	}

	private void printResults( List<String> results ) {
		StringBuilder buffer = new StringBuilder( 256 );

		for ( int i = 0; i < results.size(); ++i ) {
			if ( i > 0 ) {
				buffer.append( ' ' );
			}

			buffer.append( results.get( i ) );
		}

		System.out.println( buffer.toString() );
	}

	private String getTrappedMessage( String robot, int trapVert, SymbolTable table ) {
		return robot + " trapped in node " + table.getSymbolForId( trapVert );
	}

	private NodeClaim[] loadNodeResults( int nodeCount ) {
		NodeClaim[] results = new NodeClaim[ nodeCount ];

		for ( int idx = 0; idx < nodeCount; ++idx ) {
			results[idx] = NodeClaim.Unvisted;
		}

		return results;
	}

	private static enum NodeClaim {
		Lisper, Paskill, Unvisted
	}

	private static enum KillerBot {
		Lisper( "Lisper" ), Paskill( "Paskill" );

		private String botName;

		private KillerBot( String botName ) {
			this.botName = botName;
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static class KillerRobotMover {
		public static final int NO_MOVE = -1;
		private int[][] sortedNodesReachableFrom;
		private SymbolTable table;

		public KillerRobotMover( Graph graph, SymbolTable table ) {
			this.table = table;

			init( graph );
		}

		public int getNextVertexForBot( KillerBot bot, NodeClaim[] moves, int currentLocation ) {
			int[] possibleMoves = sortedNodesReachableFrom[currentLocation];
			int startIdx = getIdxToStartSearchFrom( bot, possibleMoves, currentLocation );

			if ( startIdx == NO_MOVE ) {
				return NO_MOVE;
			}

			int len = possibleMoves.length;
			if ( bot == KillerBot.Paskill ) {
				int endIdx = startIdx + len;

				for ( int idx = startIdx; idx < endIdx; ++idx ) {
					int nextVertToExploreId = possibleMoves[idx % len];

					if ( moves[nextVertToExploreId] == NodeClaim.Unvisted ) {
						return nextVertToExploreId;
					}
				}
			} else {
				int endIdx = startIdx;
				startIdx += len;

				for ( int idx = startIdx; idx > endIdx; --idx ) {
					int nextVertToExploreId = possibleMoves[idx % len];

					if ( moves[nextVertToExploreId] == NodeClaim.Unvisted || moves[nextVertToExploreId] == NodeClaim.Paskill ) {
						return nextVertToExploreId;
					}
				}
			}

			return NO_MOVE;
		}

		private int getIdxToStartSearchFrom( KillerBot bot, int[] possibleMoves, int currentVertId ) {
			String currentVertName = table.getSymbolForId( currentVertId );

			if ( bot == KillerBot.Lisper ) {
				for ( int vertId = possibleMoves.length - 1; vertId >= 0; --vertId ) {
					String candidateVertName = table.getSymbolForId( possibleMoves[vertId] );

					if ( candidateVertName.compareTo( currentVertName ) < 0 ) {
						return vertId;
					}
				}

				return possibleMoves.length - 1;
			} else {
				for ( int vertId = 0; vertId < possibleMoves.length; ++vertId ) {
					String candidateVertName = table.getSymbolForId( possibleMoves[vertId] );

					if ( candidateVertName.compareTo( currentVertName ) > 0 ) {
						return vertId;
					}
				}

				return possibleMoves.length > 0 ? 0 : NO_MOVE;
			}
		}

		private void init( Graph graph ) {
			sortedNodesReachableFrom = new int[ table.getSymbolCount() ][];
			List<String> outgoingVertNames = new ArrayList<String>( 32 );

			for ( int vertexId = 0; vertexId < sortedNodesReachableFrom.length; ++vertexId ) {
				outgoingVertNames.clear();
				List<Edge> outgoingEdges = graph.getEdgeListForVertex( vertexId );

				for ( Edge outgoingEdge : outgoingEdges ) {
					outgoingVertNames.add( table.getSymbolForId( outgoingEdge.endVertex ) );
				}

				Collections.sort( outgoingVertNames );
				sortedNodesReachableFrom[vertexId] = new int[ outgoingVertNames.size() ];
				for ( int outgoingArcEndVertIdx = 0; outgoingArcEndVertIdx < sortedNodesReachableFrom[vertexId].length; ++outgoingArcEndVertIdx ) {
					sortedNodesReachableFrom[vertexId][outgoingArcEndVertIdx] = table.getIdForSymbol( outgoingVertNames.get( outgoingArcEndVertIdx ) );
				}
			}
		}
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
