package com.kempf.uva112;

import java.io.IOException;
import java.util.Stack;

class Main {

	void solve() {
		String input;

		StringBuilder builder = new StringBuilder( 2048 );
		while ( ( input = Main.readln( 512 ) ) != null ) {
			builder.append( input );

			//			if ( input.trim().isEmpty() ) {
			//				break;
			//			}
		}

		process( builder.toString().toCharArray() );
	}

	private void process( char[] trees ) {
		int idx = 0;

		while ( idx < trees.length ) {
			NextIntResult nextTarget = nextInt( trees, idx );
			idx = nextTarget.index;
			int target = nextTarget.data;

			TreeTargetResult result = containsRootToLeafSum( trees, idx, target );
			if ( result.containsTargetSum ) {
				System.out.println( "yes" );
			} else {
				System.out.println( "no" );
			}

			idx = result.idx;
			while ( idx < trees.length && Character.isWhitespace( trees[idx] ) ) {
				++idx;
			}
		}

	}

	private TreeTargetResult containsRootToLeafSum( char[] trees, int idx, int target ) {
		int rollingSum = 0;
		Stack<Integer> tree = new Stack<Integer>();
		boolean foundTargetSum = false;
		boolean treeProcessed = false;
		ParseAction action = ParseAction.Unset;
		int leaves = 0;

		while ( idx < trees.length && !treeProcessed ) {
			if ( trees[idx] == '(' ) {
				action = ParseAction.OpenParen;
			} else if ( trees[idx] == ')' ) {
				if ( action == ParseAction.OpenParen ) {
					++leaves;
				} else if ( action == ParseAction.Digit || action == ParseAction.CloseParen ) {
					if ( leaves == 2 ) {
						if ( rollingSum == target ) {
							foundTargetSum = true;
						}
					}

					rollingSum -= tree.pop();
					leaves = 0;
				}

				action = ParseAction.CloseParen;
				if ( tree.isEmpty() ) {
					treeProcessed = true;
				}
			} else if ( trees[idx] == '-' || Character.isDigit( trees[idx] ) ) {
				NextIntResult nextResult = nextInt( trees, idx );
				action = ParseAction.Digit;
				rollingSum += nextResult.data;
				idx = nextResult.index - 1;
				tree.push( nextResult.data );
				leaves = 0;
			}

			++idx;
		}

		return new TreeTargetResult( foundTargetSum, idx );
	}

	protected NextIntResult nextInt( char[] string, int idx ) {
		String res = "";

		if ( string[idx] == '-' ) {
			res = "-";
			++idx;
		}

		while ( Character.isDigit( string[idx] ) ) {
			res += string[idx];
			++idx;
		}

		return new NextIntResult( Integer.parseInt( res ), idx );
	}

	private static enum ParseAction {
		OpenParen, CloseParen, Digit, Unset
	}

	private static class TreeTargetResult {
		private boolean containsTargetSum;
		private int idx;

		public TreeTargetResult( boolean containsTargetSum, int idx ) {
			this.containsTargetSum = containsTargetSum;
			this.idx = idx;
		}

	}

	private static class NextIntResult {
		private int data;
		private int index;

		public NextIntResult( int data, int index ) {
			this.data = data;
			this.index = index;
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
