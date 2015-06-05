package com.kempf.uva947;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		StringTokenizer data;
		MastermindMan master = new MastermindMan();
		int cases = Integer.parseInt( CopyOfMain.readln().trim() );

		for ( int i = 0; i < cases; ++i ) {
			data = new StringTokenizer( CopyOfMain.readln() );

			Code code = new Code( data.nextToken() );
			Match match = new Match( data.nextToken().charAt( 0 ) - '0', data.nextToken().charAt( 0 ) - '0' );
			process( master, code, match );
		}
	}

	private void process( MastermindMan master, Code code, Match match ) {
		int matches = 0;
		Set<Integer> used = new HashSet<Integer>();

		for ( Solution solution : master.getSolutionSet( code.len() ) ) {
			used.clear();

			Match next = new Match( strongMatches( solution.sol, code.code, used ), weakMatches( solution.sol, code.code, used ) );
			if ( next.equals( match ) ) {
				++matches;
			}
		}

		System.out.println( matches );
	}

	private int weakMatches( int[] ns, int[] gs, Set<Integer> is ) {
		Set<Integer> js = new HashSet<Integer>( is );
		int ws = 0;

		for ( int i = 0; i < ns.length; ++i ) {
			if ( is.contains( i ) ) {
				continue;
			}

			for ( int j = 0; j < ns.length; ++j ) {
				if ( js.contains( j ) ) {
					continue;
				}

				if ( ns[i] == gs[j] ) {
					++ws;
					is.add( i );
					js.add( j );
					break;
				}
			}
		}

		return ws;
	}

	private int strongMatches( int[] ns, int[] gs, Set<Integer> is ) {
		int ms = 0;

		for ( int i = 0; i < ns.length; ++i ) {
			if ( ns[i] == gs[i] ) {
				++ms;
				is.add( i );
			}
		}

		return ms;
	}

	private static class Match {
		private int stong;
		private int weak;

		public Match( int stong, int weak ) {
			this.stong = stong;
			this.weak = weak;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + stong;
			result = prime * result + weak;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj ) {
				return true;
			}
			if ( obj == null ) {
				return false;
			}
			if ( getClass() != obj.getClass() ) {
				return false;
			}
			Match other = (Match) obj;
			if ( stong != other.stong ) {
				return false;
			}
			if ( weak != other.weak ) {
				return false;
			}
			return true;
		}

	}

	private static class MastermindMan {
		@SuppressWarnings("rawtypes")
		private Set[] posForLen = new Set[ 6 ];

		public MastermindMan() {
			for ( int i = 2; i < 6; ++i ) {
				posForLen[i] = new HashSet<Solution>();
			}

			init();
		}

		@SuppressWarnings("unchecked")
		public Set<Solution> getSolutionSet( int balls ) {
			return posForLen[balls];
		}

		private void init() {
			int[] ps = new int[ 9 ];
			for ( int i = 1; i <= 9; ++i ) {
				ps[i - 1] = i;
			}

			processPerm( ps );
			DijkstrasPermutationGenerator perm = new DijkstrasPermutationGenerator( ps );
			while ( perm.hasNextPermutation() ) {
				processPerm( perm.nextPermutation().permIndices );
			}
		}

		@SuppressWarnings("unchecked")
		private void processPerm( int[] p ) {
			int two[] = new int[ 2 ];
			System.arraycopy( p, 0, two, 0, 2 );
			posForLen[2].add( new Solution( two ) );

			int[] three = new int[ 3 ];
			System.arraycopy( p, 0, three, 0, 3 );
			posForLen[3].add( new Solution( three ) );

			int[] four = new int[ 4 ];
			System.arraycopy( p, 0, four, 0, 4 );
			posForLen[4].add( new Solution( four ) );

			int[] five = new int[ 5 ];
			System.arraycopy( p, 0, five, 0, 5 );
			posForLen[5].add( new Solution( five ) );
		}
	}

	private static class Code {
		private int[] code;

		public Code( String code ) {
			this.code = new int[ code.length() ];

			for ( int i = 0; i < code.length(); ++i ) {
				this.code[i] = code.charAt( i ) - '0';
			}
		}

		public int len() {
			return code.length;
		}

	}

	private static class Solution {
		private int[] sol;

		public Solution( int[] sol ) {
			this.sol = sol;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( sol );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj ) {
				return true;
			}
			if ( obj == null ) {
				return false;
			}
			if ( getClass() != obj.getClass() ) {
				return false;
			}
			Solution other = (Solution) obj;
			if ( !Arrays.equals( sol, other.sol ) ) {
				return false;
			}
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

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		CopyOfMain myWork = new CopyOfMain();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
