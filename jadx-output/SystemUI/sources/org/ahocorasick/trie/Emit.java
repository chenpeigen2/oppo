package org.ahocorasick.trie;

import org.ahocorasick.interval.Interval;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Emit extends Interval {
    public String keyword;

    public String getKeyword() {
        return this.keyword;
    }

    @Override // org.ahocorasick.interval.Interval
    public final String toString() {
        return super.toString() + "=" + this.keyword;
    }
}
