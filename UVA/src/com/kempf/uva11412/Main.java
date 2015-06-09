package com.kempf.uva11412;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int[] pidx = getIdx();
			Guess one = new Guess( reader );
			Guess two = new Guess( reader );
			boolean possible = checkGuess( pidx, one, two );
			PermutationGenerator permGen = new DijkstrasPermutationGenerator( pidx );

			while ( !possible && permGen.hasNextPermutation() ) {
				possible |= checkGuess( permGen.nextPermutation().permIndices, one, two );
			}

			System.out.println( possible ? "Possible" : "Cheat" );
		}
	}

	private boolean checkGuess( int[] holeIdx, Guess one, Guess two ) {
		return one.matches( holeIdx ) && two.matches( holeIdx );
	}

	private int[] getIdx() {
		int[] idx = new int[ 6 ];

		for ( int i = 0; i < idx.length; ++i ) {
			idx[i] = i;
		}

		return idx;
	}

	private static class Guess {
		private static Color[] colors = Color.values();

		private Color[] guesses = new Color[ 4 ];
		private int exact;
		private int rightColor;
		private Set<Integer> is = new HashSet<Integer>();
		private Set<Integer> js = new HashSet<Integer>();

		public Guess( InputReader reader ) {
			int idx = 0;

			for ( char ch : reader.next().toCharArray() ) {
				guesses[idx++] = Color.load( ch );
			}

			exact = reader.nextInt();
			rightColor = reader.nextInt();
		}

		public boolean matches( int[] holeIdx ) {
			int exacts = 0;
			int rightColors = 0;
			is.clear();

			for ( int i = 0; i < guesses.length; ++i ) {
				if ( guesses[i] == colors[holeIdx[i]] ) {
					++exacts;
					is.add( i );
				}
			}

			js.clear();
			for ( int i = 0; i < guesses.length; ++i ) {
				if ( is.contains( i ) ) {
					continue;
				}

				for ( int j = 0; j < guesses.length; ++j ) {
					if ( i != j && !js.contains( j ) ) {
						if ( guesses[i] == colors[holeIdx[j]] ) {
							++rightColors;
							is.add( i );
							js.add( j );
						}
					}
				}
			}

			return exact == exacts && rightColor == rightColors;
		}

	}

	private static enum Color {
		R,
		G,
		B,
		Y,
		O,
		V;

		public static Color load( char ch ) {
			switch ( ch ) {
				case 'R' :
					return R;
				case 'G' :
					return G;
				case 'B' :
					return B;
				case 'Y' :
					return Y;
				case 'O' :
					return O;
				default:
					return V;
			}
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

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
