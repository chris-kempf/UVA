package com.kempf.uva732;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
	private static final int BUFFER_SZ = (int) Math.pow( 2, 15 );
	//	private static final int BUFFER_SZ = 16;
	private static final int BUFFER_P = BUFFER_SZ - 1000;
	private StringBuilder buffer = new StringBuilder( 32 );

	void solve() throws IOException {
		String input;
		Stack<Character> anagramStack = new Stack<Character>();
		List<String> anagrams = new ArrayList<String>();
		StringBuilder buffer = new StringBuilder( BUFFER_SZ );

		while ( ( input = Main.readln() ) != null ) {
			char[] source = input.trim().toLowerCase().toCharArray();
			char[] target = Main.readln().trim().toLowerCase().toCharArray();

			if ( obviouslyImpossible( source, target ) ) {
				continue;
			}

			int[] permIndices = getPermIndices( source.length );

			boolean firstIsAnagram = true;
			for ( int i = 0; i < source.length; ++i ) {
				if ( source[i] != target[target.length - i - 1] ) {
					firstIsAnagram = false;
				}
			}

			anagrams.clear();
			if ( firstIsAnagram ) {
				anagrams.add( buildStackOps( permIndices ) );
			}

			DijkstrasPermutationGenerator gen = new DijkstrasPermutationGenerator( permIndices );

			while ( gen.hasNextPermutation() ) {
				Permutation perm = gen.nextPermutation();
				if ( perm.permIndices[0] == 1 ) {
					break;
				}

				if ( !possible( perm.permIndices ) ) {
					continue;
				}

				anagramStack.clear();
				int sIdx = 0;
				int tIdx = 0;

				boolean goodPal = true;
				for ( int pIdx = 0; pIdx < perm.permIndices.length; ++pIdx ) {
					if ( perm.permIndices[pIdx] == 0 ) {
						anagramStack.push( source[sIdx++] );
					} else {
						if ( anagramStack.isEmpty() || anagramStack.pop() != target[tIdx++] ) {
							goodPal = false;
							break;
						}
					}
				}

				if ( goodPal ) {
					anagrams.add( buildStackOps( perm.permIndices ) );
				}
			}

			Collections.sort( anagrams );
			buffer.append( '[' ).append( '\n' );
			for ( int i = 0, len = anagrams.size(); i < len; ++i ) {
				buffer.append( anagrams.get( i ) ).append( '\n' );
			}
			buffer.append( ']' ).append( '\n' );

			if ( buffer.length() > BUFFER_P ) {
				System.out.print( buffer );
				buffer.setLength( 0 );
			}
		}

		if ( buffer.length() > 0 ) {
			System.out.println( buffer );
		}
	}

	private boolean obviouslyImpossible( char[] src, char[] tgt ) {
		if ( src.length != tgt.length ) {
			return true;
		}

		int[] srcCount = new int[ 26 ];
		int[] tgtCount = new int[ 26 ];

		for ( int i = 0; i < src.length; ++i ) {
			++srcCount[src[i] - 'a'];
			++tgtCount[tgt[i] - 'a'];
		}

		return !Arrays.equals( srcCount, tgtCount );
	}

	private boolean possible( int[] perm ) {
		int total = 0;

		for ( int i = 0; i < perm.length; ++i ) {
			total += perm[0] == 0 ? 1 : -1;

			if ( total < 0 ) {
				return false;
			}
		}

		return true;
	}

	private String buildStackOps( int[] permIndices ) {
		buffer.setLength( 0 );

		for ( int i = 0; i < permIndices.length; ++i ) {
			buffer.append( permIndices[i] == 0 ? 'i' : 'o' ).append( ' ' );
		}

		return buffer.toString().trim();
	}

	private int[] getPermIndices( int N ) {
		int[] pi = new int[ N * 2 ];

		for ( int i = 0; i < N * 2; ++i ) {
			if ( i < N ) {
				pi[i] = 0;
			} else {
				pi[i] = 1;
			}
		}

		return pi;
	}

	private static class DijkstrasPermutationGenerator {
		private int[] indices;
		private int i;
		private int j;
		private Permutation perm;

		public DijkstrasPermutationGenerator( int[] indices ) {
			this.indices = indices;
			perm = new Permutation( indices );
		}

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

		public Permutation nextPermutation() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}

			return perm;
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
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

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
