package com.kempf.uva912;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

class Main2 {

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 16384 );
		InputReader reader = new InputReader( System.in );
		int N;
		boolean processedOne = false;

		while ( ( N = reader.nextInt() ) != -1 ) {
			if ( processedOne ) {
				buffer.append( '\n' );
			}

			DNA a = readDNA( reader, N );
			DNA b = readDNA( reader, N );

			MutationManager mutator = new MutationManager();

			if ( mutator.canSub( a, b, N ) ) {
				buffer.append( "YES\n" );

				for ( int key : mutator.mutIdToSub.keySet() ) {
					buffer.append( key ).append( ' ' ).append( mutator.mutIdToSub.get( key ) ).append( '\n' );
				}
			} else {
				buffer.append( "NO\n" );
			}

			processedOne = true;
		}

		System.out.print( buffer );
	}

	private DNA readDNA( InputReader reader, int N ) throws IOException {
		DNA dna = new DNA( N );

		for ( int i = 0; i < N; ++i ) {
			dna.add( new DNAElement( reader ) );
		}

		return dna;
	}

	private static class MutationManager {
		private Map<Integer, Character> mutIdToSub = new TreeMap<Integer, Character>();

		public void addMutation( int id, char sub ) {
			mutIdToSub.put( id, sub );
		}

		public boolean canSub( DNA a, DNA b, int N ) {
			for ( int i = 0; i < N; ++i ) {
				if ( a.dna[i].mustSub( b.dna[i] ) ) {
					sub( i, a, b );
					i = -1;
				} else if ( !a.dna[i].validSubs( b.dna[i] ) ) {
					return false;
				}
			}

			return true;
		}

		private boolean sub( int idx, DNA a, DNA b ) {
			if ( a.dna[idx].isAllele() ) {
				return subWithAAsAllele( idx, a, b );
			} else {
				return subWithAAsAllele( idx, b, a );
			}
		}

		private boolean subWithAAsAllele( int idx, DNA a, DNA b ) {
			char targ = a.dna[idx].allele;
			int mutation = b.dna[idx].mutation;

			if ( mutationMapped( mutation ) ) {
				return false;
			}

			addMutation( mutation, targ );
			mutate( a, mutation, targ );
			mutate( b, mutation, targ );
			return true;
		}

		private void mutate( DNA dna, int mutation, char targ ) {
			for ( int i = 0; i < dna.idx; ++i ) {
				if ( dna.dna[i].isMutation() && dna.dna[i].mutation == mutation ) {
					dna.dna[i].mutation = -1;
					dna.dna[i].allele = targ;
				}
			}
		}

		private boolean mutationMapped( int id ) {
			return mutIdToSub.containsKey( id );
		}

		private char getMutation( int id ) {
			return mutIdToSub.get( id );
		}
	}

	private static class DNA {
		private DNAElement[] dna;
		private int idx;

		public DNA( int len ) {
			dna = new DNAElement[ len ];
		}

		public void add( DNAElement element ) {
			dna[idx++] = element;
		}

	}

	private static class DNAElement {
		private char allele;
		private int mutation = -1;

		public DNAElement( InputReader reader ) throws IOException {
			String comp = reader.next();

			if ( Character.isDigit( comp.charAt( 0 ) ) ) {
				mutation = Integer.parseInt( comp );
			} else {
				allele = comp.charAt( 0 );
			}
		}

		public boolean isAllele() {
			return allele != 0;
		}

		public boolean isMutation() {
			return mutation != -1;
		}

		public boolean mustSub( DNAElement other ) {
			return isMutation() && other.isAllele() || isAllele() && other.isMutation();
		}

		public boolean validSubs( DNAElement other ) {
			if ( isAllele() && other.isAllele() ) {
				return allele == other.allele;
			}

			return isMutation() && other.isMutation();
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) {
		Main2 solver = new Main2();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
