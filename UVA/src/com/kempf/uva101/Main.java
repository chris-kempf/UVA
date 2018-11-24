package com.kempf.uva101;

/**
 * @author anacharsis 
 * born on - Jan 16, 2015
 */

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		BlockWorld world = new BlockWorld( Integer.parseInt( Main.readln( 255 ).trim() ) );
		StringTokenizer move;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			move = new StringTokenizer( input );
			Instruction instruction = Instruction.valueOf( move.nextToken() );

			if ( instruction == Instruction.quit ) {
				break;
			}

			int a = Integer.parseInt( move.nextToken() );
			StackType stackType = StackType.valueOf( move.nextToken() );
			int b = Integer.parseInt( move.nextToken() );

			world.execute( new BlockMove( instruction, a, stackType, b ) );
		}

		world.printState();
	}

	private static enum Instruction {
		move, pile, quit
	}

	private static enum StackType {
		onto, over
	}

	private static class BlockMove {
		private Instruction instruction;
		private int blockA;
		private StackType stackType;
		private int blockB;

		public BlockMove( Instruction instruction, int blockA, StackType stackType, int blockB ) {
			this.instruction = instruction;
			this.blockA = blockA;
			this.stackType = stackType;
			this.blockB = blockB;
		}

	}

	private static class BlockWorld {
		@SuppressWarnings("rawtypes")
		private Stack[] world;
		private Map<Integer, Integer> blockIdToStackItResidesIn = new HashMap<Integer, Integer>();

		@SuppressWarnings("unchecked")
		public BlockWorld( int blocks ) {
			world = new Stack[ blocks ];

			for ( int i = 0; i < blocks; ++i ) {
				world[i] = new Stack<Integer>();
				world[i].push( i );
				blockIdToStackItResidesIn.put( i, i );
			}
		}

		@SuppressWarnings("unchecked")
		public void printState() {
			for ( int i = 0; i < world.length; ++i ) {
				System.out.print( i + ":" );

				Stack<Integer> stack = world[i];
				for ( int j = 0; j < stack.size(); ++j ) {
					System.out.print( " " );
					System.out.print( stack.get( j ) );
				}

				System.out.println( "" );
			}
		}

		@SuppressWarnings("unchecked")
		public void execute( BlockMove move ) {
			int aStackIdx = blockIdToStackItResidesIn.get( move.blockA );
			Stack<Integer> aStack = world[aStackIdx];
			int bStackIdx = blockIdToStackItResidesIn.get( move.blockB );
			Stack<Integer> bStack = world[bStackIdx];

			if ( aStackIdx == bStackIdx ) {
				return;
			}

			if ( move.instruction == Instruction.move ) {
				returnAboveToHome( aStack, move.blockA );

				if ( move.stackType == StackType.onto ) {
					returnAboveToHome( bStack, move.blockB );
					bStack.add( move.blockB );
				}

				bStack.add( move.blockA );
				blockIdToStackItResidesIn.put( move.blockA, bStackIdx );
			} else if ( move.instruction == Instruction.pile ) {
				Stack<Integer> asToMove = returnAboveToHome( aStack, move.blockA );

				if ( move.stackType == StackType.onto ) {
					returnAboveToHome( bStack, move.blockB );
					bStack.add( move.blockB );
				}

				while ( !asToMove.isEmpty() ) {
					int cur = asToMove.pop();
					bStack.add( cur );

					if ( cur != move.blockA ) {
						world[cur].pop(); //remove block from home
					}

					blockIdToStackItResidesIn.put( cur, bStackIdx );
				}
			}
		}

		@SuppressWarnings("unchecked")
		private Stack<Integer> returnAboveToHome( Stack<Integer> stack, int target ) {
			int cur = -1;
			Stack<Integer> restacked = new Stack<Integer>();

			do {
				cur = stack.pop();
				restacked.push( cur );

				if ( cur == target ) {
					break;
				} else {
					world[cur].push( cur );
					blockIdToStackItResidesIn.put( cur, cur );
				}
			} while ( cur != target );

			return restacked;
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
			return ( null ); // eof
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
