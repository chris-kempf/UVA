package com.kempf.uva10131;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		List<Elephant> els = new ArrayList<Elephant>();
		int idx = 1;
		while ( ( input = Main.readln() ) != null ) {
			if ( "#".equals( input ) ) {
				break;
			}

			data = new StringTokenizer( input );
			els.add( new Elephant( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ), idx++ ) );
		}

		Collections.sort( els );
		stampede( els );
	}

	private void stampede( List<Elephant> els ) {
		int[] prev = new int[ els.size() ];
		int[] lis = new int[ els.size() ];
		int max = 1;
		lis[0] = 1;
		int maxEndIdx = 0;

		for ( int i = 1; i < els.size(); ++i ) {
			int prevIdx = i;
			int maxLISEndingHere = 0;
			int elSmarts = els.get( i ).iq;
			int elWeight = els.get( i ).w;

			for ( int j = i - 1; j >= 0; --j ) {
				if ( elWeight != els.get( j ).w && els.get( j ).iq > elSmarts && lis[j] > maxLISEndingHere ) {
					maxLISEndingHere = lis[j];
					prevIdx = j;
				}
			}

			++maxLISEndingHere;
			lis[i] = maxLISEndingHere;
			prev[i] = prevIdx;

			if ( maxLISEndingHere > max ) {
				max = maxLISEndingHere;
				maxEndIdx = i;
			}
		}

		System.out.println( max );
		printElephantIdx( els, prev, maxEndIdx, max );
	}

	private void printElephantIdx( List<Elephant> elephants, int[] prevs, int startIdx, int max ) {
		Stack<Integer> seq = new Stack<Integer>();
		int idx = startIdx;

		for ( int i = 0; i < max; ++i ) {
			int num = elephants.get( idx ).idx;
			seq.push( num );
			idx = prevs[idx];
		}

		while ( !seq.isEmpty() ) {
			System.out.println( seq.pop() );
		}
	}

	private static class Elephant implements Comparable<Elephant> {
		private int w;
		private int iq;
		private int idx;

		public Elephant( int w, int iq, int idx ) {
			this.w = w;
			this.iq = iq;
			this.idx = idx;
		}

		@Override
		public int compareTo( Elephant o ) {
			int dif = w - o.w;

			if ( dif != 0 ) {
				return dif;
			}

			return o.iq - iq;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	private static int nextInt() throws IOException {
		int A = 0, x;
		boolean parsingNum = false;

		while ( true ) {
			x = br.read();

			if ( x >= 48 && x <= 57 ) {
				parsingNum = true;
				A *= 10;
				A += ( x - 48 );
			} else if ( parsingNum ) {
				return A;
			}
		}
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
