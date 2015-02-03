package com.kempf.uva122;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		int[] tree = new int[ 256 ];
		boolean validTree = true;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

			while ( data.hasMoreElements() ) {
				String token = data.nextToken();

				if ( "()".equals( token ) ) {
					printTree( tree, validTree );
					validTree = true;
					tree = new int[ 256 ];
				} else {
					Node node = new Node( token );

					if ( tree[node.idx] == 0 ) {
						tree[node.idx] = node.value;
					} else {
						validTree = false;
					}
				}
			}
		}
	}

	private void printTree( int[] tree, boolean validNodeAssignments ) {
		if ( !validNodeAssignments || !isValid( tree ) ) {
			System.out.println( "not complete" );
			return;
		}

		int limit = tree.length;
		for ( int i = 0; i < limit; ++i ) {
			if ( tree[i] > 0 ) {
				System.out.print( tree[i] );

				if ( i < limit - 1 ) {
					System.out.print( " " );
				}
			}
		}

		System.out.println();
	}

	private boolean isValid( int[] tree ) {
		for ( int i = 1; i < tree.length; ++i ) {
			if ( tree[i] != 0 ) {
				int parent = ( i - 1 ) / 2;

				if ( tree[parent] == 0 ) {
					return false;
				}
			}
		}

		return true;
	}

	private static class Node {
		private int idx;
		private int value;

		public Node( String node ) {
			init( node );
		}

		private void init( String node ) {
			node = node.substring( 1, node.length() - 1 );
			String[] nodeChunks = node.split( "," );
			value = Integer.parseInt( nodeChunks[0] );
			idx = 0;

			if ( nodeChunks.length == 2 ) {
				for ( char dir : nodeChunks[1].toCharArray() ) {
					if ( dir == 'L' ) {
						idx = idx * 2 + 1;
					} else {
						idx = idx * 2 + 2;
					}
				}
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
