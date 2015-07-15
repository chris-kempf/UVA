package com.kempf.uva598;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	private PaperBoy boy = new PaperBoy();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		String paper;
		String[] paperNames = new String[ 12 ];
		int pidx = 0;

		for ( int i = 0; i < cases; ++i ) {
			boy.clear();
			if ( i > 0 ) {
				System.out.println();
			}

			RangeDef range = new RangeDef();

			String desc = reader.readln();
			String[] cs = desc.split( " " );
			if ( cs.length == 1 ) {
				if ( !"*".equals( desc ) ) {
					range.start = Integer.parseInt( cs[0] );
				}
			} else {
				range.start = Integer.parseInt( cs[0] );
				range.end = Integer.parseInt( cs[1] );
			}

			pidx = 0;
			while ( ( paper = reader.readln() ) != null ) {
				if ( paper.isEmpty() ) {
					break;
				}

				paperNames[pidx++] = paper;
			}

			Set<PaperBindle> seen = new HashSet<PaperBindle>();
			backtrack( paperNames, new ArrayList<String>(), range, pidx, seen );

			for ( int sz = 1; sz < 13; ++sz ) {
				if ( range.sizeIsInRange( sz ) && !boy.papers[sz].isEmpty() ) {
					System.out.println( "Size " + sz );

					for ( Object s : boy.papers[sz] ) {
						System.out.println( s );
					}

					System.out.println();
				}
			}
		}
	}

	private void backtrack( String[] names, List<String> inc, RangeDef range, int ps, Set<PaperBindle> seen ) {
		PaperBindle bindle = new PaperBindle( inc );

		if ( seen.contains( bindle ) ) {
			return;
		}

		if ( range.sizeIsInRange( inc.size() ) ) {
			boy.add( inc );
		}

		seen.add( bindle );
		for ( int i = 0; i < ps; ++i ) {
			String name = names[i];
			if ( !inc.contains( name ) ) {
				List<String> copy = new ArrayList<String>( inc );
				copy.add( name );
				backtrack( names, copy, range, ps, seen );
			}
		}
	}

	private static class PaperBindle {
		private Set<String> names;

		public PaperBindle( List<String> papers ) {
			names = new HashSet<String>( papers );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( names == null ) ? 0 : names.hashCode() );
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
			PaperBindle other = (PaperBindle) obj;
			if ( names == null ) {
				if ( other.names != null )
					return false;
			} else if ( !names.equals( other.names ) )
				return false;
			return true;
		}

	}

	private static class PaperBoy {
		private StringBuilder buffer = new StringBuilder( 1024 );
		@SuppressWarnings("rawtypes")
		private List[] papers = new List[ 13 ];

		public PaperBoy() {
			for ( int i = 0; i < 13; ++i ) {
				papers[i] = new ArrayList<String>();
			}
		}

		@SuppressWarnings("unchecked")
		public void add( List<String> inc ) {
			buffer.setLength( 0 );
			boolean appendedOne = false;

			for ( int i = 0; i < inc.size(); ++i ) {
				if ( appendedOne ) {
					buffer.append( ", " );
				}

				buffer.append( inc.get( i ) );
				appendedOne = true;
			}

			papers[inc.size()].add( buffer.toString() );
		}

		public void clear() {
			for ( int i = 0; i < 13; ++i ) {
				papers[i].clear();
			}
		}
	}

	private static class RangeDef {
		private static final int UNSET = -1;
		private int start = UNSET;
		private int end = UNSET;

		public boolean sizeIsInRange( int sz ) {
			if ( sz == 0 ) {
				return false;
			}

			if ( showAll() ) {
				return true;
			}

			if ( end != UNSET ) {
				return sz >= start && sz <= end;
			}

			if ( start == sz ) {
				return true;
			}

			return false;
		}

		public boolean showAll() {
			return start == UNSET && end == UNSET;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
