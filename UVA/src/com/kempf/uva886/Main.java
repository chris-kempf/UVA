package com.kempf.uva886;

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

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Directory dir = new Directory();
		String line;
		StringBuilder buffer = new StringBuilder( 16384 );

		boolean loadDir = true;
		while ( ( line = reader.readln() ) != null ) {
			if ( line.equals( "xyz" ) ) {
				break;
			}

			if ( loadDir ) {
				DirectoryEntry entry = DirectoryEntry.parse( line );

				if ( entry.equals( DirectoryEntry.NULL ) ) {
					loadDir = false;
					dir.ringOperator( line, buffer );
				} else {
					dir.addEntry( entry );
				}
			} else {
				dir.ringOperator( line, buffer );
			}
		}

		System.out.print( buffer );
	}

	private static class Directory {
		@SuppressWarnings("rawtypes")
		private List[] entries = new List[ 10 ];
		private Set<String> allExts = new HashSet<String>();

		public Directory() {
			for ( int i = 0; i < entries.length; ++i ) {
				entries[i] = new ArrayList<DirectoryEntry>();
			}
		}

		@SuppressWarnings("unchecked")
		public void ringOperator( String ext, StringBuilder buffer ) {
			if ( allExts.contains( ext ) ) {
				buffer.append( ext ).append( '\n' );
			} else {
				List<DirectoryEntry> entryBucket = entries[ext.charAt( 0 ) - '0'];
				boolean foundOne = false;

				for ( DirectoryEntry entry : entryBucket ) {
					if ( entry.bucket.startsWith( ext ) ) {
						if ( foundOne ) {
							buffer.append( ' ' );
						}

						buffer.append( entry.ext );
						foundOne = true;
					}
				}

				if ( !foundOne ) {
					buffer.append( 0 );
				}

				buffer.append( '\n' );
			}
		}

		@SuppressWarnings("unchecked")
		public void addEntry( DirectoryEntry entry ) {
			entries[entry.bucketId].add( entry );
			allExts.add( entry.ext );
		}
	}

	private static class DirectoryEntry {
		private static DirectoryEntry NULL = new DirectoryEntry( null, null, null );
		private static char[] pad = "22233344455566677778889999".toCharArray();

		public static DirectoryEntry parse( String entry ) {
			String[] tokes = entry.split( " " );

			if ( tokes.length != 3 ) {
				return NULL;
			}

			return new DirectoryEntry( tokes[0], tokes[1], tokes[2] );
		}

		private String first;
		private String last;
		private String ext;
		private String bucket;
		private int bucketId;

		public DirectoryEntry( String first, String last, String ext ) {
			this.first = first;
			this.last = last;
			this.ext = ext;

			if ( first != null ) {
				buildBucket();
			}
		}

		private void buildBucket() {
			StringBuilder buffer = new StringBuilder( 64 );
			char[] flast = ( first.charAt( 0 ) + last ).toUpperCase().toCharArray();

			for ( char ch : flast ) {
				buffer.append( pad[ch - 'A'] );
			}

			bucket = buffer.toString();
			bucketId = bucket.charAt( 0 ) - '0';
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
