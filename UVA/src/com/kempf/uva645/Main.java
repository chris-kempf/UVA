package com.kempf.uva645;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseId = 1;
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( true ) {
			Explorer exp = new Explorer( reader );

			if ( exp.doneProcessing ) {
				break;
			}

			if ( caseId > 1 ) {
				buffer.append( '\n' );
			}
			
			buffer.append( "DATA SET " ).append( caseId++ ).append( ":\n" );
			exp.printDirectoryStructure( buffer );
		}

		System.out.print( buffer );
	}

	private static class Explorer {
		private Dir root = new Dir( "ROOT" );
		private boolean doneProcessing;

		public Explorer( InputReader reader ) throws IOException {
			populate( reader );
		}

		public void printDirectoryStructure( StringBuilder buffer ) {
			dirPrinter( root, buffer, 0 );
		}

		private void dirPrinter( Dir cur, StringBuilder buffer, int depth ) {
			cur.appendDirectoryResident( buffer, cur.name, depth );

			if ( cur.hasSubDirectories() ) {
				for ( Dir sub : cur.subdirectories ) {
					dirPrinter( sub, buffer, depth + 1 );
				}
			}

			cur.appendFiles( buffer, depth );
		}

		private void populate( InputReader reader ) throws IOException {
			Dir pwd = root;

			while ( true ) {
				String nextDirResident = reader.readln().trim();

				if ( "#".equals( nextDirResident ) ) {
					doneProcessing = true;
					break;
				}

				if ( "*".equals( nextDirResident ) ) {
					break;
				}

				switch ( nextDirResident.charAt( 0 ) ) {
					case 'f' :
						pwd.addFile( nextDirResident );
						break;
					case 'd' :
						pwd = pwd.addDir( nextDirResident );
						break;
					case ']' :
						pwd = pwd.parent;
						break;
				}
			}
		}
	}

	private static class Dir {
		private static final String DEPTH_PREF = "|     ";
		private String name;
		private Dir parent;
		private List<String> files = new ArrayList<String>();
		private List<Dir> subdirectories = new ArrayList<Dir>();

		public Dir( String name ) {
			this.name = name;
		}

		public boolean hasSubDirectories() {
			return !subdirectories.isEmpty();
		}

		public void addFile( String filename ) {
			files.add( filename );
		}

		public void appendFiles( StringBuilder buffer, int depth ) {
			Collections.sort( files );

			for ( String file : files ) {
				appendDirectoryResident( buffer, file, depth );
			}
		}

		public void appendDirectoryResident( StringBuilder buffer, String file, int depth ) {
			for ( int i = 0; i < depth; ++i ) {
				buffer.append( DEPTH_PREF );
			}

			buffer.append( file ).append( '\n' );
		}

		public Dir addDir( String dirName ) {
			Dir child = new Dir( dirName );
			child.parent = this;
			subdirectories.add( child );
			return child;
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
