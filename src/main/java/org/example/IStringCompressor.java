package org.example;

public interface IStringCompressor {
    String InRLE(String text) throws IllegalArgumentException;
    String FromRLE(String rle) throws IllegalArgumentException;
}