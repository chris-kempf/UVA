package com.kempf.uva164;

import java.io.IOException;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );

			char[] s = data.nextToken().toCharArray();
			char[] t = data.nextToken().toCharArray();
			levenshteinDistance( s, t );
		}
	}

	private int levenshteinDistance( char[] s, char[] t ) {
		int m = s.length;
		int n = t.length;
		// for all i and j, d[i,j] will hold the Levenshtein distance between
		// the first i characters of s and the first j characters of t;
		// note that d has (m+1)*(n+1) values

		int[][] dist = new int[ m + 1 ][ n + 1 ];
		Transition[][] allTransitions = new Transition[ m + 1 ][ n + 1 ];
		allTransitions[0][0] = new Transition( EditAction.Start, -1, -1 );

		// source prefixes can be transformed into empty string by
		// dropping all characters
		for ( int i = 1; i < dist.length; ++i ) {
			dist[i][0] = i;
			allTransitions[i][0] = new Transition( EditAction.Delete, i - 1, 0 );
		}

		// target prefixes can be reached from empty source prefix
		// by inserting every character
		for ( int j = 1; j < dist[0].length; ++j ) {
			dist[0][j] = j;
			allTransitions[0][j] = new Transition( EditAction.Insert, 0, j - 1 );
		}

		for ( int j = 1; j <= n; ++j ) {
			for ( int i = 1; i <= m; ++i ) {
				if ( s[i - 1] == t[j - 1] ) {
					dist[i][j] = dist[i - 1][j - 1];
					allTransitions[i][j] = new Transition( EditAction.NoOp, i - 1, j - 1 );
				} else {
					int deleteCost = dist[i - 1][j] + 1;
					int insertCost = dist[i][j - 1] + 1;
					int replaceCost = dist[i - 1][j - 1] + 1;

					int min = Math.min( deleteCost, Math.min( insertCost, replaceCost ) );
					dist[i][j] = min;

					if ( min == insertCost ) {
						allTransitions[i][j] = new Transition( EditAction.Insert, i, j - 1 );
					} else if ( min == deleteCost ) {
						allTransitions[i][j] = new Transition( EditAction.Delete, i - 1, j );
					} else {
						allTransitions[i][j] = new Transition( EditAction.Change, i - 1, j - 1 );
					}
				}
			}
		}

		print( getInstructions( s, t, dist, allTransitions ) );
		return dist[m][n];
	}

	private void print( Stack<Instruction> ops ) {
		StringBuffer buffer = new StringBuffer( 80 );

		while ( !ops.isEmpty() ) {
			buffer.append( ops.pop().getInstruction() );
		}

		System.out.println( buffer.toString() );
	}

	private Stack<Instruction> getInstructions( char[] s, char[] t, int[][] dist, Transition[][] allTransitions ) {
		Stack<Instruction> codes = new Stack<Instruction>();
		int m = s.length;
		int n = t.length;

		codes.push( new Instruction( '\0', EditAction.Terminate, 0 ) );
		Transition currentTransition = allTransitions[m][n];

		while ( !currentTransition.inStartTransition() ) {
			if ( currentTransition.action == EditAction.Insert ) {
				codes.push( new Instruction( t[n - 1], EditAction.Insert, n ) );
				--n;
			} else if ( currentTransition.action == EditAction.Delete ) {
				codes.push( new Instruction( s[m - 1], EditAction.Delete, n + 1 ) );
				--m;
			} else if ( currentTransition.action == EditAction.Change ) {
				codes.push( new Instruction( t[n - 1], EditAction.Change, n ) );
				--n;
				--m;
			} else {
				--n;
				--m;
			}

			currentTransition = allTransitions[currentTransition.previousRow][currentTransition.previousColumn];
		}

		return codes;
	}

	private static class Transition {
		private EditAction action;
		private int previousRow;
		private int previousColumn;

		public Transition( EditAction action, int previousRow, int previousColumn ) {
			this.action = action;
			this.previousRow = previousRow;
			this.previousColumn = previousColumn;
		}

		public boolean inStartTransition() {
			return action == EditAction.Start;
		}

	}

	private static class Instruction {
		private char impactedChar;
		private EditAction action;
		private int index;

		public Instruction( char impactedChar, EditAction action, int index ) {
			this.impactedChar = impactedChar;
			this.action = action;
			this.index = index;
		}

		private String getInstruction() {
			StringBuffer buffer = new StringBuffer( 4 );
			buffer.append( action.getOpCode() );

			if ( action == EditAction.Terminate ) {
				return buffer.toString();
			}

			buffer.append( impactedChar );

			if ( index < 10 ) {
				buffer.append( '0' );
			}

			buffer.append( index );
			return buffer.toString();
		}
	}

	private static enum EditAction {
		Delete( "D" ), Change( "C" ), Insert( "I" ), Terminate( "E" ), NoOp( "N" ), Start( "S" );

		private String opCode;

		public String getOpCode() {
			return opCode;
		}

		private EditAction( String opCode ) {
			this.opCode = opCode;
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
