package com.kempf.algo.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * @author a140368 
 * born on - Feb 12, 2015
 */

public class Vertex {
	private int id;
	private String name;
	private List<Integer> idsOfIncidentVertices = new ArrayList<Integer>();

	public Vertex( int id, String name ) {
		this.id = id;
		this.name = name;
	}

	public void addIncidentVertexId( int vertexId ) {
		idsOfIncidentVertices.add( vertexId );
	}

}
