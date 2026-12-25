package com.oplus.systemui.keyguard.wallpaper.pictorial;

import java.util.LinkedHashSet;
import java.util.LinkedList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ExposedWallpapersQueue {
    public final int maxSize = 20;
    private final LinkedList<String> queue = new LinkedList<>();
    private final LinkedHashSet<String> elementSet = new LinkedHashSet<>(21);

    public final synchronized boolean add(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    if (this.elementSet.contains(str)) {
                        return false;
                    }
                    if (this.queue.size() >= this.maxSize) {
                        this.elementSet.remove(this.queue.removeFirst());
                    }
                    this.queue.addLast(str);
                    this.elementSet.add(str);
                    return true;
                }
            } finally {
            }
        }
        return false;
    }

    public final synchronized boolean contains(String str) {
        return this.elementSet.contains(str);
    }

    public final synchronized String get(int i) {
        return this.queue.get(i);
    }

    public synchronized String toString() {
        return this.queue.toString();
    }
}
