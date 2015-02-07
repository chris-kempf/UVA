package com.kempf.uva146;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		StringPermutationGenerator generator = new StringPermutationGenerator();

		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );
			if ( data.hasMoreTokens() ) {
				String word = data.nextToken();
				String nextId = generator.nextPermutation( word );

				if ( nextId == null ) {
					System.out.println( "No Successor" );
				} else {
					System.out.println( nextId );
				}
			}
		}
	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

	}

	private static class StringPermutationGenerator {

		public String nextPermutation( String stringToPermute ) {
			StringPermuationHelper permHelper = new StringPermuationHelper( stringToPermute );
			PermutationGenerator generator = new DijkstrasPermutationGenerator( permHelper.getInitialPermIndexArray() );

			if ( generator.hasNextPermutation() ) {
				return permHelper.getPermutation( generator.nextPermutation() );
			}

			return null;
		}

		private static class StringPermuationHelper {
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
				int nextIdx = countUniqueChars( startString ) - 1;

				for ( char c : inReverseSorted( startString ) ) {
					Integer idx = charToIdx.get( c );

					if ( idx == null ) {
						idx = nextIdx;
						--nextIdx;
						charToIdx.put( c, idx );
						idxToChar.put( idx, c );
					}
				}
			}

			private int countUniqueChars( String string ) {
				Set<Character> chars = new HashSet<Character>();

				for ( char c : string.toCharArray() ) {
					chars.add( c );
				}

				return chars.size();
			}

			private char[] inReverseSorted( String word ) {
				char[] cs = word.toCharArray();
				Arrays.sort( cs );
				int N = cs.length;

				for ( int i = 0; i < N / 2; ++i ) {
					char temp = cs[i];
					int idxOfCharToSwap = N - i - 1;
					cs[i] = cs[idxOfCharToSwap];
					cs[idxOfCharToSwap] = temp;
				}

				return cs;
			}

		}

	}

	private static class Permutation {
		private final int[] permIndices;

		public Permutation( int[] permIndices ) {
			this.permIndices = permIndices;
		}

		public int[] getPermIndices() {
			return permIndices;
		}

		@Override
		public String toString() {
			return "Permutation [permIndices=" + Arrays.toString( permIndices ) + "]";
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

	private static class DijkstrasPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;

		public DijkstrasPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasNextPermutation() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public Permutation nextPermutation() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}

			return new Permutation( indices );
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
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
