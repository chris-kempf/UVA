package com.kempf.uva164;

import java.io.IOException;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		//		System.out.println( levenshteinDistance( "abcde".toCharArray(), "bcgfe".toCharArray() ) );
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

		// source prefixes can be transformed into empty string by
		// dropping all characters
		for ( int i = 1; i < dist.length; ++i ) {
			dist[i][0] = i;
		}

		// target prefixes can be reached from empty source prefix
		// by inserting every character
		for ( int j = 1; j < dist[0].length; ++j ) {
			dist[0][j] = j;
		}

		for ( int j = 1; j <= n; ++j ) {
			for ( int i = 1; i <= m; ++i ) {
				if ( s[i - 1] == t[j - 1] ) {
					dist[i][j] = dist[i - 1][j - 1];
				} else {
					dist[i][j] = Math.min( dist[i - 1][j] + 1, Math.min( dist[i][j - 1] + 1, dist[i - 1][j - 1] + 1 ) );
				}
			}
		}

		debug( dist, s, t );
		print( getInstructions( s, t, dist ) );
		return dist[m][n];
	}

	private void print( Stack<Instruction> ops ) {
		StringBuffer buffer = new StringBuffer( 80 );

		while ( !ops.isEmpty() ) {
			buffer.append( ops.pop().getInstruction() );
		}

		System.out.println( buffer.toString() );
	}

	private Stack<Instruction> getInstructions( char[] s, char[] t, int[][] dist ) {
		Stack<Instruction> codes = new Stack<Instruction>();
		int m = s.length;
		int n = t.length;

		codes.push( new Instruction( '\0', EditAction.Terminate, 0 ) );
		int currentDist = dist[m][n];

		while ( currentDist > 0 ) {
			int deleteDist = dist[m - 1][n];
			int insertDist = dist[m][n - 1];
			int subDist = dist[m - 1][n - 1];

			int nextMinDist = Math.min( deleteDist, Math.min( insertDist, subDist ) );
			boolean addOpCode = true;
			if ( nextMinDist == currentDist ) {
				addOpCode = false;
			}

			if ( deleteDist == nextMinDist ) {
				if ( addOpCode ) {
					codes.push( new Instruction( s[m - 1], EditAction.Delete, n + 1) );
				}
				--m;
			} else if ( insertDist == nextMinDist ) {
				if ( addOpCode ) {
					codes.push( new Instruction( t[n - 1], EditAction.Insert, n ) );
				}
				--n;
			} else {
				if ( addOpCode ) {
					codes.push( new Instruction( t[n - 1], EditAction.Change, n ) );
				}
				--m;
				--n;
			}

			currentDist = nextMinDist;
		}
		return codes;
	}

	private void debug( int[][] dist, char[] s, char[] t ) {
		System.out.print( "    " );
		for ( int i = 0; i < t.length; ++i ) {
			System.out.print( t[i] + " " );
		}
		System.out.println();

		for ( int i = 0; i < dist.length; ++i ) {
			if ( i > 0 ) {
				System.out.print( s[i - 1] + " " );
			} else {
				System.out.print( "  " );
			}

			for ( int j = 0; j < dist[0].length; ++j ) {
				System.out.print( dist[i][j] + " " );
			}

			System.out.println();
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
		Delete( "D" ), Change( "C" ), Insert( "I" ), Terminate( "E" );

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
