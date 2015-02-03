package com.kempf.uva122b;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		Node root = new Node();
		boolean validTree = true;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

			while ( data.hasMoreElements() ) {
				String token = data.nextToken();

				if ( "()".equals( token ) ) {
					printTree( root, validTree );
					validTree = true;
					root = new Node();
				} else {
					NodeDefinition nodeDef = new NodeDefinition( token );

					boolean validInsert = addNode( root, nodeDef );
					if ( !validInsert ) {
						validTree = false;
					}
				}
			}
		}
	}

	private boolean addNode( Node root, NodeDefinition nodeDef ) {
		Node current = root;

		for ( char pathElement : nodeDef.path.toCharArray() ) {
			if ( pathElement == 'L' ) {
				if ( current.left == null ) {
					current.left = new Node();
				}

				current = current.left;
			} else {
				if ( current.right == null ) {
					current.right = new Node();
				}

				current = current.right;
			}
		}

		if ( current.value != Node.UNSET ) {
			return false;
		}

		current.value = nodeDef.value;
		return true;
	}

	private void printTree( Node root, boolean validNodeAssignments ) {
		if ( !validNodeAssignments ) {
			System.out.println( "not complete" );
			return;
		}

		LevelTreeVisitor visitor = new LevelTreeVisitor();
		ValidTreeVisitor validityChecker = new ValidTreeVisitor();
		visitor.visit( validityChecker, root );

		if ( !validityChecker.valid ) {
			System.out.println( "not complete" );
			return;
		}

		LevelTreeStringBuilder levelBuilder = new LevelTreeStringBuilder();
		visitor.visit( levelBuilder, root );

		System.out.println( levelBuilder.getLevelString() );
	}

	private static class LevelTreeStringBuilder implements NodeProcessor {
		private List<Integer> levels = new ArrayList<Integer>();

		@Override
		public void processNode( Node node ) {
			levels.add( node.value );
		}

		public String getLevelString() {
			StringBuilder buffer = new StringBuilder( 1024 );

			for ( int idx = 0; idx < levels.size(); ++idx ) {
				buffer.append( levels.get( idx ) );

				if ( idx < levels.size() - 1 ) {
					buffer.append( " " );
				}
			}

			return buffer.toString();
		}

	}

	private static class ValidTreeVisitor implements NodeProcessor {
		private boolean valid = true;

		@Override
		public void processNode( Node node ) {
			if ( node.value == Node.UNSET ) {
				valid = false;
			}
		}

	}

	private static interface NodeProcessor {

		public void processNode( Node node );

	}

	private static class LevelTreeVisitor {

		public void visit( NodeProcessor processor, Node root ) {
			Queue<Node> queue = new LinkedList<Node>();
			processor.processNode( root );
			queue.add( root );

			while ( !queue.isEmpty() ) {
				Node current = queue.remove();

				if ( current.left != null ) {
					processor.processNode( current.left );
					queue.add( current.left );
				}

				if ( current.right != null ) {
					processor.processNode( current.right );
					queue.add( current.right );
				}
			}
		}

	}

	private static class Node {
		private static final int UNSET = -1;

		private int value = UNSET;
		private Node left;
		private Node right;

	}

	private static class NodeDefinition {
		private String path = "";
		private int value;

		public NodeDefinition( String node ) {
			init( node );
		}

		private void init( String node ) {
			node = node.substring( 1, node.length() - 1 );
			String[] nodeChunks = node.split( "," );
			value = Integer.parseInt( nodeChunks[0] );

			if ( nodeChunks.length == 2 ) {
				path = nodeChunks[1];
			}
		}
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
