package com.kempf.algo.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * @author anacharsis 
 * born on - Feb 12, 2015
 */

public class Vertex {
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
