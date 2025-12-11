package com.esiea.pootd2.models;

import java.util.List;
import java.util.ArrayList;

public class FolderInode extends Inode {
    private List<Inode> inodes = new ArrayList<>();

    public FolderInode(String name) {
        super(name);
    }

    public void addInode(Inode inode) {
        inodes.add(inode);
        inode.parent = this;
    }

    public List<Inode> getInodes() {
        return inodes;
    }

    @Override
    public int getSize() {
        int total = 0;
        for (Inode inode : inodes) {
            total += inode.getSize();
        }
        return total;
    }
}
