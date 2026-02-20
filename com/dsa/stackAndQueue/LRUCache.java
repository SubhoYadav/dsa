package com.dsa.stackAndQueue;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
  private static class DLLNode {
    DLLNode () {
      this.key = -1;
      this.val = -1;
      this.prev = null;
      this.next = null;
    }

    DLLNode (int _key, int _val) {
      this.key = _key;
      this.val = _val;
      this.prev = null;
      this.next = null;
    }

    int key;
    int val;
    DLLNode prev;
    DLLNode next;
  }


  private static class DLL {
    DLL () {
      this.head = new DLLNode();
      this.tail = new DLLNode();

      head.next = tail;
      tail.prev = head;
    }

    DLLNode head;
    DLLNode tail;

    public void addFront(DLLNode node) {
        DLLNode headsNext = head.next;
        head.next = node;
        node.prev = head;

        headsNext.prev = node;
        node.next = headsNext;
    }

    public void removeNode(DLLNode node) {
      DLLNode nodesPrev = node.prev;
      DLLNode nodesNext = node.next;

      nodesPrev.next = nodesNext;
      nodesNext.prev = nodesPrev;

      node.next = null;
      node.prev = null;
    }

    public DLLNode removeEnd() {
      DLLNode removedNode = tail.prev;
      removedNode.prev.next = tail;
      tail.prev = removedNode.prev;

      removedNode.prev = null;
      removedNode.next = null;
      
      return removedNode;
    }
  }

  public LRUCache(int capacity) {
    this.nodeMap = new HashMap<>();
    this.dll = new DLL();
    this.cacheSize = capacity;
  }

  Map<Integer, DLLNode> nodeMap;
  DLL dll;
  int cacheSize;

  public int get(int key) {
    if (this.nodeMap.containsKey(key)) {
      DLLNode node = nodeMap.get(key);
      int val = node.val;

      this.dll.removeNode(node);
      this.dll.addFront(node);

      return val;
    }

    return -1;
  }
    
  public void put(int key, int value) {
    if (this.nodeMap.containsKey(key)) {
      DLLNode node = this.nodeMap.get(key);
      this.dll.removeNode(node);
      this.dll.addFront(node);

      node.val = value;
    }
    else if (this.nodeMap.size() < this.cacheSize) {
      DLLNode newNode = new DLLNode(key, value);
      this.dll.addFront(newNode);

      this.nodeMap.put(key, newNode);
    }
    else {
      DLLNode removedNode = this.dll.removeEnd();
      this.nodeMap.remove(removedNode.key);

      DLLNode newNode = new DLLNode(key, value);
      this.nodeMap.put(key, newNode);

      this.dll.addFront(newNode);
    }
  }
}
