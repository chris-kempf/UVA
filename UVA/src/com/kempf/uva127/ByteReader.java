package com.kempf.uva127;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/**
 * @author anacharsis 
 * born on - Feb 11, 2015
 */

public class ByteReader {
	private static final int DEFAULT_SIZE = 65536;

	private ReadableByteChannel in;
	private ByteBuffer buffer;
	private byte[] bytes;

	public ByteReader() {
		this( DEFAULT_SIZE );
	}

	public ByteReader( int size ) {
		in = Channels.newChannel( System.in );
		buffer = ByteBuffer.allocateDirect( DEFAULT_SIZE );
		buffer.flip();
		bytes = new byte[ DEFAULT_SIZE ];
	}

	private int fillBuffer() throws IOException {
		buffer.clear();
		int bytesRead = in.read( buffer );
		buffer.flip();
		return bytesRead;
	}

	public String readLine() throws IOException {
		int idx = 0;
		int read = fillBuffer();

		if ( read == -1 ) {
			return null;
		}

		while ( buffer.hasRemaining() ) {
			byte next = buffer.get();

			if ( next != 10 && next != 13 ) {
				bytes[idx++] = next;
			}

			if ( next == 13 ) {
				return new String( bytes );
			}
		}

		return "";
	}

	public static void main( String[] args ) throws IOException {
		ByteReader reader = new ByteReader();
		String line = null;

		while ( ( line = reader.readLine() ) != null ) {
			if ( line.startsWith( "#" ) ) {
				break;
			}

			System.out.println( line );
		}
	}
}
