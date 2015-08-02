package com.kempf.uva10475;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	private static int[] masks;

	static {
		masks = new int[ 17 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int n = reader.nextInt();
		String[] topics = new String[ 16 ];
		Prohibited[] pro = new Prohibited[ 120 ];
		StringBuilder buffer = new StringBuilder( 16384 );

		for ( int id = 1; id <= n; ++id ) {
			buffer.append( "Set " ).append( id ).append( ":\n" );
			int t = reader.nextInt();
			int p = reader.nextInt();
			int s = reader.nextInt();

			Map<String, Integer> idxMap = new HashMap<String, Integer>();
			for ( int j = 0; j < t; ++j ) {
				topics[j] = reader.next().toUpperCase();
				idxMap.put( topics[j], j );
			}

			for ( int j = 0; j < p; ++j ) {
				String a = reader.next().toUpperCase();
				String b = reader.next().toUpperCase();
				pro[j] = new Prohibited( idxMap.get( a ), idxMap.get( b ) );
			}

			talk( topics, t, pro, p, s, id, buffer );
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void talk( String[] topics, int t, Prohibited[] pros, int p, int s, int caseId, StringBuilder buffer ) {
		KempfBitSet bits = new KempfBitSet( 16 );
		Set<Speech> sps = new HashSet<Speech>();

		for ( int state = 1; state <= masks[t]; ++state ) {
			bits.clear();

			for ( int j = 0; j < t; ++j ) {
				if ( ( masks[j] & state ) == masks[j] ) {
					bits.setBit( j );
					if ( bits.setBits > s ) {
						break;
					}
				}
			}

			if ( bits.setBits == s ) {
				boolean pos = true;

				for ( int i = 0; i < p; ++i ) {
					if ( pros[i].impossible( bits ) ) {
						pos = false;
						break;
					}
				}

				if ( pos ) {
					int idx = 0;
					String[] sp = new String[ s ];

					for ( int i = 0; i < t; ++i ) {
						if ( bits.isBitSet( i ) ) {
							sp[idx++] = topics[i];
						}
					}

					sps.add( new Speech( sp ) );
				}
			}
		}

		appendOutput( sps, buffer );
	}

	private void appendOutput( Set<Speech> sp, StringBuilder buffer ) {
		List<Speech> spl = new ArrayList<Speech>( sp );
		Collections.sort( spl );

		for ( Speech sps : spl ) {
			sps.append( buffer );
		}
	}

	private static class Prohibited {
		private int idxa;
		private int idxb;

		public Prohibited( int idxa, int idxb ) {
			this.idxa = idxa;
			this.idxb = idxb;
		}

		public boolean impossible( KempfBitSet bits ) {
			return bits.isBitSet( idxa ) && bits.isBitSet( idxb );
		}

	}

	private static class Speech implements Comparable<Speech> {
		private static final Comparator<String> comp = new StringComp();
		private String[] topics;
		private int len;

		public Speech( String[] t ) {
			topics = t;
			Arrays.sort( topics, comp );

			for ( String s : t ) {
				len += s.length();
			}
		}

		public void append( StringBuilder buffer ) {
			for ( int i = 0; i < topics.length; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( topics[i] );
			}

			buffer.append( '\n' );
		}

		@Override
		public int compareTo( Speech o ) {
			for ( int i = 0; i < topics.length; ++i ) {
				int dif = o.topics[i].length() - topics[i].length();

				if ( dif != 0 ) {
					return dif;
				}

				int fComp = topics[i].compareTo( o.topics[i] );

				if ( fComp != 0 ) {
					return fComp;
				}
			}

			return 0;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( topics );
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
			Speech other = (Speech) obj;
			if ( !Arrays.equals( topics, other.topics ) )
				return false;
			return true;
		}

	}

	private static class StringComp implements Comparator<String> {

		@Override
		public int compare( String o1, String o2 ) {
			int dif = o2.length() - o1.length();

			if ( dif != 0 ) {
				return dif;
			}

			return o1.compareTo( o2 );
		}

	}

	private static class KempfBitSet {
		private static long[] bitOffsets;

		static {
			bitOffsets = new long[ 64 ];
			long offset = 1;

			for ( int i = 0; i < 64; ++i ) {
				bitOffsets[i] = offset;
				offset <<= 1;
			}
		}

		private int capacity;
		private long[] bits;
		private int setBits;

		public KempfBitSet( int numBits ) {
			bits = new long[ getNumLongsNeeded( numBits ) ];
			capacity = bits.length * 64;
		}

		public void clear() {
			for ( int i = 0; i < bits.length; ++i ) {
				bits[i] = 0;
			}

			setBits = 0;
		}

		public int getCapacity() {
			return capacity;
		}

		public boolean isBitSet( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;

			return ( bits[idx] & bitOffsets[offset] ) == bitOffsets[offset];
		}

		public void setBit( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;
			bits[idx] |= bitOffsets[offset];
			++setBits;
		}

		private int getNumLongsNeeded( int numBits ) {
			int bits = numBits / 64;

			if ( numBits % 64 != 0 ) {
				++bits;
			}

			return bits;
		}

	}

	class InputReader {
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
