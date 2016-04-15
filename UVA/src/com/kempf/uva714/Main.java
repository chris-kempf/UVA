package com.kempf.uva714;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int books = reader.nextInt();
			int scribes = reader.nextInt();
			long[] sortable = new long[ books ];
			long[] lens = new long[ books ];
			long total = 0;
			long minPartition = 0;

			for ( int j = 0; j < lens.length; ++j ) {
				lens[j] = reader.nextInt();
				sortable[j] = lens[j];
				total += lens[j];

				if ( lens[j] > minPartition ) {
					minPartition = (int) lens[j];
				}
			}

			partition( lens, books, scribes, total, minPartition, maxPartition( sortable, scribes, books ) );
		}

		System.out.print( buffer );
	}

	private long maxPartition( long[] sortable, int scribes, int books ) {
		int maxBooks = books / scribes;
		if ( scribes % books != 0 ) {
			++maxBooks;
		}

		Arrays.sort( sortable );
		long maxPart = 0;
		for ( int i = books - 1; i >= books - maxBooks; --i ) {
			maxPart += sortable[i];
		}

		return maxPart;
	}

	private void partition( long[] lens, int books, int scribes, long total, long left, long right ) {
		while ( left < right ) {
			long mid = ( left + right ) / 2;
			Partition leftp = assign( left, lens, scribes );
			Partition midp = assign( mid, lens, scribes );
			Partition rightp = assign( right, lens, scribes );

			long leftw = leftp.wasted();
			long rightw = rightp.wasted();

			if ( !leftp.fit || leftw > rightw ) {
				left = mid;
			} else {
				right = mid;
			}
		}

		System.out.println( left );
	}

	private Partition assign( long part, long[] lens, int scribes ) {
		long[] parts = new long[ scribes ];
		long cur = 0;
		int sidx = scribes - 1;

		for ( int i = 0; i < lens.length; ++i ) {
			if ( cur + lens[i] > part && scribes > 1 ) {
				parts[sidx--] = cur;
				cur = lens[i];
				--scribes;
			} else {
				cur += lens[i];
			}
		}

		parts[sidx] = cur;
		if ( parts[sidx] > part ) {
			return new Partition( false, parts, part );
		}

		return new Partition( true, parts, part );
	}

	private static class Partition {
		private boolean fit;
		private long[] parts;
		private long part;

		public Partition( boolean fit, long[] parts, long part ) {
			this.fit = fit;
			this.parts = parts;
			this.part = part;
		}

		public long wasted() {
			int wasted = 0;

			for ( int i = 0; i < parts.length; ++i ) {
				wasted += part - parts[i];
			}

			return wasted;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
