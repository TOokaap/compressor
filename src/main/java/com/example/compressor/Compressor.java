package com.example.compressor;

public interface Compressor {
    
    byte[] compress(byte[] data);
    byte[] decompress(byte[] data);
}

