package com.kempf.uva195;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		StringPermutationGenerator generator = new StringPermutationGenerator();

		while ( ( input = Main.readln( 5000 ) ) != null ) {
			data = new StringTokenizer( input );
			int numWords = Integer.parseInt( data.nextToken() );

			for ( int i = 0; i < numWords; ++i ) {
				input = Main.readln( 5000 );
				data = new StringTokenizer( input );

				permute( data.nextToken(), generator );
			}
		}
	}

	private void permute( String word, StringPermutationGenerator generator ) {
		List<String> words = generator.getPermutations( word );

		sortAndPrint( words );
	}

	private void sortAndPrint( List<String> words ) {
		Collections.sort( words );

		for ( String word : words ) {
			System.out.println( word );
		}
	}

	private static class Permutation {
		private final int[] permIndices;
		private DirectedInteger[] directed;

		public Permutation( int[] permIndices, DirectedInteger[] directed ) {
			this.permIndices = permIndices;
			this.directed = directed;
		}

		public int[] getPermIndices() {
			return permIndices;
		}

		@Override
		public String toString() {
			return "Permutation [permIndices=" + Arrays.toString( permIndices ) + ", directed=" + Arrays.toString( directed ) + "]";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( permIndices );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Permutation other = (Permutation) obj;
			if ( !Arrays.equals( permIndices, other.permIndices ) )
				return false;
			return true;
		}

	}

	private class StringPermutationGenerator {

		public List<String> getPermutations( String stringToPermute ) {
			List<String> perms = new ArrayList<String>();
			String initialPermutation = getStartingString( stringToPermute );
			perms.add( initialPermutation );

			StringPermuationHelper permHelper = new StringPermuationHelper( initialPermutation );
			JohnsonTrotterPermutationGenerator generator = new JohnsonTrotterPermutationGenerator( permHelper.getInitialPermIndexArray() );
			while ( generator.hasNextPermutation() ) {
				perms.add( permHelper.getPermutation( generator.nextPermutation() ) );
			}

			return perms;
		}

		private String getStartingString( String stringToPermute ) {
			char[] cs = stringToPermute.toCharArray();
			Arrays.sort( cs );
			return new String( cs );
		}

		private class StringPermuationHelper {
			private Map<Integer, Character> idxToChar = new HashMap<Integer, Character>();
			private Map<Character, Integer> charToIdx = new HashMap<Character, Integer>();
			private String startString;

			public StringPermuationHelper( String startString ) {
				this.startString = startString;

				init();
			}

			public int[] getInitialPermIndexArray() {
				int[] idx = new int[ startString.length() ];

				for ( int i = 0; i < idx.length; ++i ) {
					idx[i] = charToIdx.get( startString.charAt( i ) );
				}

				return idx;
			}

			public String getPermutation( Permutation permutation ) {
				StringBuilder buffer = new StringBuilder( 32 );

				for ( int idx : permutation.getPermIndices() ) {
					buffer.append( idxToChar.get( idx ) );
				}

				return buffer.toString();
			}

			private void init() {
				int nextIdx = 0;

				for ( char c : startString.toCharArray() ) {
					Integer idx = charToIdx.get( c );

					if ( idx == null ) {
						idx = nextIdx;
						++nextIdx;
						charToIdx.put( c, idx );
						idxToChar.put( idx, c );
					}
				}
			}
		}

	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

	}

	private static class JohnsonTrotterPermutationGenerator implements PermutationGenerator {
		private static final int UNSET = -1;
		private int[] startingIndices;
		private DirectedInteger[] directedIndices;

		public JohnsonTrotterPermutationGenerator( int[] startingIndices ) {
			this.startingIndices = startingIndices;
		}

		@Override
		public boolean hasNextPermutation() {
			if ( directedIndices == null ) {
				init();
			}

			int indexOfLargestMobile = getIndexOfLargestMobile();
			if ( indexOfLargestMobile == UNSET ) {
				return false;
			}

			return true;
		}

		@Override
		public Permutation nextPermutation() {
			int indexOfLargestMobile = getIndexOfLargestMobile();
			int reverseIndexesLargerThan = directedIndices[indexOfLargestMobile].getIdx();
			int idxToSwap = directedIndices[indexOfLargestMobile].getDirection() == DirectedInteger.Direction.Left ? indexOfLargestMobile - 1
					: indexOfLargestMobile + 1;

			DirectedInteger temp = directedIndices[indexOfLargestMobile];
			directedIndices[indexOfLargestMobile] = directedIndices[idxToSwap];
			directedIndices[idxToSwap] = temp;

			for ( DirectedInteger integer : directedIndices ) {
				if ( integer.getIdx() > reverseIndexesLargerThan ) {
					integer.flipDirection();
				}
			}

			return createNextPermutation();
		}

		private Permutation createNextPermutation() {
			int[] permutation = new int[ directedIndices.length ];

			for ( int i = 0; i < directedIndices.length; ++i ) {
				permutation[i] = directedIndices[i].getIdx();
			}

			return new Permutation( permutation, directedIndices );
		}

		private int getIndexOfLargestMobile() {
			DirectedInteger biggestDirected = null;
			int idx = -1;

			for ( int i = 0; i < directedIndices.length; ++i ) {
				DirectedInteger currentDirected = directedIndices[i];

				if ( currentDirected.getDirection() == DirectedInteger.Direction.Left && ( i - 1 ) >= 0 ) {
					if ( currentDirected.getIdx() > directedIndices[i - 1].getIdx() ) {
						if ( biggestDirected == null || currentDirected.getIdx() > biggestDirected.getIdx() ) {
							biggestDirected = currentDirected;
							idx = i;
						}
					}
				} else if ( currentDirected.getDirection() == DirectedInteger.Direction.Right && i + 1 < directedIndices.length ) {
					if ( currentDirected.getIdx() > directedIndices[i + 1].getIdx() ) {
						if ( biggestDirected == null || currentDirected.getIdx() > biggestDirected.getIdx() ) {
							biggestDirected = currentDirected;
							idx = i;
						}
					}
				}
			}

			return idx;
		}

		private void init() {
			directedIndices = new DirectedInteger[ startingIndices.length ];

			for ( int i = 0; i < directedIndices.length; ++i ) {
				directedIndices[i] = new DirectedInteger( startingIndices[i], DirectedInteger.Direction.Left );
			}
		}

	}

	private static class DirectedInteger {
		public static enum Direction {
			Left, Right
		}

		private final int idx;
		private Direction direction;

		public DirectedInteger( int idx, Direction direction ) {
			this.idx = idx;
			this.direction = direction;
		}

		public int getIdx() {
			return idx;
		}

		public Direction getDirection() {
			return direction;
		}

		public void flipDirection() {
			if ( direction == Direction.Left ) {
				direction = Direction.Right;
			} else {
				direction = Direction.Left;
			}
		}

		@Override
		public String toString() {
			return "[" + ( direction == Direction.Left ? "<" : ">" ) + idx + "]";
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
