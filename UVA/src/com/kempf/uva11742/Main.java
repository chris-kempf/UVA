package com.kempf.uva11742;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Map<Integer, Integer> peepMap = new HashMap<Integer, Integer>();

		while ( true ) {
			int count = 0;
			int n = reader.nextInt();
			int m = reader.nextInt();

			if ( n == 0 && m == 0 ) {
				break;
			}

			ConstraintManager man = new ConstraintManager();
			for ( int i = 0; i < m; ++i ) {
				man.add( new Constraint( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			int[] peeps = getPermArray( n );
			if ( man.passes( peeps, peepMap ) ) {
				++count;
			}

			PermutationGenerator perms = new DijkstrasPermutationGenerator( peeps );
			while ( perms.hasNextPermutation() ) {
				if ( man.passes( perms.nextPermutation().permIndices, peepMap ) ) {
					++count;
				}
			}

			System.out.println( count );
		}
	}

	private int[] getPermArray( int n ) {
		int[] ps = new int[ n ];

		for ( int i = 0; i < n; ++i ) {
			ps[i] = i;
		}

		return ps;
	}

	public static class ConstraintManager {
		private List<Constraint> cons = new ArrayList<Constraint>();

		public void add( Constraint con ) {
			cons.add( con );
		}

		public boolean passes( int[] ps, Map<Integer, Integer> peepToIdx ) {
			buildMap( ps, peepToIdx );

			for ( Constraint con : cons ) {
				if ( !con.passes( peepToIdx ) ) {
					return false;
				}
			}

			return true;
		}

		private void buildMap( int[] ps, Map<Integer, Integer> peepToIdx ) {
			peepToIdx.clear();

			for ( int i = 0; i < ps.length; ++i ) {
				peepToIdx.put( ps[i], i );
			}
		}

	}

	private static class Constraint {
		private int a;
		private int b;
		private int minDist;

		public Constraint( int a, int b, int minDist ) {
			this.a = a;
			this.b = b;
			this.minDist = minDist;
		}

		private boolean passes( Map<Integer, Integer> peepToIdx ) {
			if ( minDist > 0 ) {
				return Math.abs( peepToIdx.get( a ) - peepToIdx.get( b ) ) <= minDist;
			} else {
				return Math.abs( peepToIdx.get( a ) - peepToIdx.get( b ) ) >= Math.abs( minDist );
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
