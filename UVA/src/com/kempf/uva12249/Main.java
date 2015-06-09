package com.kempf.uva12249;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	private static int[] masks;

	static {
		masks = new int[ 6 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int numScenes = reader.nextInt();
			String[] scenes = new String[ numScenes ];

			for ( int k = 0; k < numScenes; ++k ) {
				scenes[k] = reader.next();
			}

			makeMovie( i, scenes, numScenes );
		}
	}

	private void makeMovie( int caseId, String[] scenes, int numScenes ) {
		int[] pidx = getPidx( numScenes );
		int shortestMovie = shortestMovie( pidx, scenes );

		PermutationGenerator permGen = new DijkstrasPermutationGenerator( pidx );
		while ( permGen.hasNextPermutation() ) {
			int curMovie = shortestMovie( permGen.nextPermutation().permIndices, scenes );

			if ( curMovie < shortestMovie ) {
				shortestMovie = curMovie;
			}
		}

		System.out.println( "Case " + caseId + ": " + shortestMovie );
	}

	private int shortestMovie( int[] perms, String[] scenes ) {
		String cur = scenes[perms[0]];

		for ( int i = 1; i < perms.length; ++i ) {
			String nextScene = scenes[perms[i]];

			if ( nextScene.endsWith( cur ) || nextScene.startsWith( cur ) ) {
				cur = nextScene;
				continue;
			}

			int curLen = cur.length();

			boolean someOverlap = false;
			for ( int k = Math.min( nextScene.length(), cur.length() ); k >= 1; --k ) {
				String endOfCur = cur.substring( curLen - k );

				if ( nextScene.startsWith( endOfCur ) ) {
					cur = cur + nextScene.substring( k  );
					someOverlap = true;
					break;
				}
			}

			if ( !someOverlap ) {
				cur += nextScene;
			}
		}

		return cur.length();
	}

	private int[] getPidx( int scenes ) {
		int[] pidx = new int[ scenes ];

		for ( int i = 0; i < scenes; ++i ) {
			pidx[i] = i;
		}

		return pidx;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
