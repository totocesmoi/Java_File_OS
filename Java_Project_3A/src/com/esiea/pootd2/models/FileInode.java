package com.esiea.pootd2.models;

public class FileInode extends Inode {
    private int size;

    public FileInode(String name, int size) {
        super(name);
        this.size = size;
    }

    public FileInode(String name) {
        super(name);
    }

    @Override
    public int getSize() {
        return size;
    }
}
