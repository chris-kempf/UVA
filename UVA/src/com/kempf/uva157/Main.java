package com.kempf.uva157;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

class Main {

	void solve() throws IOException {
		String stationEndPoints;
		SymbolTable symbols = new SymbolTable();
		List<RouteInformation> routes = new ArrayList<RouteInformation>();

		int numRoutes = Integer.parseInt( Main.readln().trim() );
		for ( int i = 0; i < numRoutes; ++i ) {
			routes.add( new RouteInformation( Main.readln().trim(), symbols ) );
		}

		Graph graph = createGraph( routes, symbols );
		while ( ( stationEndPoints = Main.readln() ) != null ) {
			stationEndPoints = stationEndPoints.trim();

			if ( stationEndPoints.startsWith( "#" ) ) {
				break;
			}

			findShortestRoute( graph, stationEndPoints.substring( 0, 2 ), stationEndPoints.substring( 2, 4 ), symbols );
		}
	}

	private void findShortestRoute( Graph graph, String start, String end, SymbolTable symbols ) {
		int startVert = symbols.getIdForSymbol( start );
		int endVert = symbols.getIdForSymbol( end );
		DijkstrasShortestPath dijkstra = new DijkstrasShortestPath( graph, startVert );

		printRoute( dijkstra.getShortestPathCost( endVert ), dijkstra.getPath( endVert ), symbols );
	}

	private void printRoute( int totalDist, List<Integer> path, SymbolTable symbols ) {
		System.out.print( String.format( "%3d: ", totalDist ) );
		String currentRoute = symbols.getSymbolForId( path.get( 0 ) ).charAt( 0 ) + "";

		for ( int i = 0; i < path.size(); ++i ) {
			int vertId = path.get( i );

			if ( i == 0 ) {
				System.out.print( symbols.getSymbolForId( vertId ) );
			} else {
				String nextLeg = symbols.getSymbolForId( vertId );
				String routeNameOfLeg = nextLeg.charAt( 0 ) + "";

				if ( routeNameOfLeg.equals( currentRoute ) ) {
					System.out.print( nextLeg.charAt( 1 ) );
				} else {
					currentRoute = routeNameOfLeg;
					System.out.print( "=" + nextLeg );
				}
			}
		}

		System.out.println();
	}

	private Graph createGraph( List<RouteInformation> routes, SymbolTable symbols ) {
		Graph graph = new Graph( symbols.getSymbolCount() );
		Set<String> allStationDescriptors = new HashSet<String>();

		for ( RouteInformation info : routes ) {
			if ( info.route.size() == 1 ) {
				processStation( graph, info.route.get( 0 ), symbols );
			} else {
				for ( int idx = 0; idx < info.route.size() - 1; ++idx ) {
					String firstLeg = info.route.get( idx );
					String secondLeg = info.route.get( idx + 1 );

					if ( isStation( firstLeg ) && isStation( secondLeg ) ) {
						processStation( graph, firstLeg + "=" + secondLeg, symbols );
						allStationDescriptors.add( firstLeg );
						allStationDescriptors.add( secondLeg );
					} else if ( isStation( firstLeg ) ) {
						processStation( graph, firstLeg, info.routeName, secondLeg, symbols );
						allStationDescriptors.add( firstLeg );
					} else if ( isStation( secondLeg ) ) {
						processStation( graph, secondLeg, info.routeName, firstLeg, symbols );
						allStationDescriptors.add( secondLeg );
					} else {
						addEdge( graph, symbols.getIdForSymbol( firstLeg ), symbols.getIdForSymbol( secondLeg ), 1 );
					}
				}
			}
		}

		addStationTransitiveClosures( graph, allStationDescriptors, symbols );
		return graph;
	}

	private void addStationTransitiveClosures( Graph graph, Set<String> allStations, SymbolTable symbols ) {
		List<String> stations = new ArrayList<String>( allStations );
		int numStationDescriptors = stations.size();

		for ( int i = 0; i < numStationDescriptors; ++i ) {
			String stationOne = stations.get( i );
			String[] stationOneChunks = stationOne.split( "=" );

			for ( int j = i + 1; j < numStationDescriptors; ++j ) {
				String stationTwo = stations.get( j );

				for ( int k = 0; k < stationOneChunks.length; ++k ) {
					if ( stationTwo.contains( stationOneChunks[k] ) ) {
						processStation( graph, stationOne + "=" + stationTwo, symbols );
						break;
					}
				}
			}
		}
	}

	private void processStation( Graph graph, String station, String routeName, String otherLeg, SymbolTable symbols ) {
		String stationOnRoute = getStationOnCurrentRoute( routeName, station );
		addEdge( graph, symbols.getIdForSymbol( stationOnRoute ), symbols.getIdForSymbol( otherLeg ), 1 );

		processStation( graph, station, symbols );
	}

	private void processStation( Graph graph, String station, SymbolTable symbols ) {
		String[] stations = station.split( "=" );

		for ( int stationOneIdx = 0; stationOneIdx < stations.length; ++stationOneIdx ) {
			for ( int stationTwoIdx = stationOneIdx + 1; stationTwoIdx < stations.length; ++stationTwoIdx ) {
				addEdge( graph, symbols.getIdForSymbol( stations[stationOneIdx] ), symbols.getIdForSymbol( stations[stationTwoIdx] ), 3 );
			}
		}
	}

	private void addEdge( Graph graph, int vertIdOne, int vertIdTwo, int weight ) {
		graph.addEdge( new Edge( vertIdOne, vertIdTwo, weight ) );
		graph.addEdge( new Edge( vertIdTwo, vertIdOne, weight ) );
	}

	private String getStationOnCurrentRoute( String route, String station ) {
		for ( String stationName : station.split( "=" ) ) {
			if ( stationName.charAt( 0 ) == route.charAt( 0 ) ) {
				return stationName;
			}
		}

		return "";
	}

	private boolean isStation( String name ) {
		return name.contains( "=" );
	}

	private static class RouteInformation {
		private List<String> route = new ArrayList<String>();
		private String routeName;

		public RouteInformation( String desc, SymbolTable symbols ) {
			init( desc, symbols );
		}

		private void init( String desc, SymbolTable symbols ) {
			routeName = desc.charAt( 0 ) + "";
			int idx = 2;

			while ( idx < desc.length() ) {
				char lookAhead = 0;
				char current = desc.charAt( idx );

				if ( idx < desc.length() - 1 ) {
					lookAhead = desc.charAt( idx + 1 );
				}

				String nextLeg = routeName + current;
				int idxCopy = idx;
				if ( lookAhead == '=' ) {
					idx += 4;
					while ( idx < desc.length() - 1 && desc.charAt( idx ) == '=' ) {
						idx += 3;
					}

					String nextStation = desc.substring( idxCopy + 1, idx );
					String stationName = nextLeg + nextStation;

					route.add( stationName );
					symbols.getIdForSymbol( nextLeg );

					for ( String station : stationName.split( "=" ) ) {
						symbols.getIdForSymbol( station );
					}
				} else {
					route.add( nextLeg );
					symbols.getIdForSymbol( nextLeg );
					++idx;
				}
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
		private int[] paths;
		private int startVertex;

		public DijkstrasShortestPath( Graph graph, int startVertex ) {
			this.graph = graph;
			this.startVertex = startVertex;
			shortestToVert = new int[ graph.getVertexCount() ];
			paths = new int[ graph.getVertexCount() ];

			calcShortest( startVertex );
		}

		public int getShortestPathCost( int endVertex ) {
			return shortestToVert[endVertex];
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

		private void calcShortest( int startVertex ) {
			Set<Integer> seen = new HashSet<Integer>();
			PriorityQueue<Edge> edgesAcrossExploredHorizon = new PriorityQueue<Edge>( graph.getEdgeCount(), new DijkstraNextArcComparator() );
			seen.add( startVertex );
			edgesAcrossExploredHorizon.addAll( graph.getOutgoingEdges( startVertex ) );
			cleanHorizonEdgeSet( edgesAcrossExploredHorizon, seen );

			while ( seen.size() != graph.getVertexCount() ) {
				Edge nextEdge = edgesAcrossExploredHorizon.remove();
				shortestToVert[nextEdge.getEndVertex()] = evaluateDijkstraGreedyCriterion( nextEdge );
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
