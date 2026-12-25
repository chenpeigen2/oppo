package org.ahocorasick.trie;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TrieConfig {
    public boolean allowOverlaps;
    public boolean caseInsensitive;
    public boolean onlyWholeWords;
    public boolean onlyWholeWordsWhiteSpaceSeparated;
    public boolean stopOnHit;

    public void setAllowOverlaps(boolean z) {
        this.allowOverlaps = z;
    }

    public void setCaseInsensitive(boolean z) {
        this.caseInsensitive = z;
    }

    public void setOnlyWholeWords(boolean z) {
        this.onlyWholeWords = z;
    }

    public void setOnlyWholeWordsWhiteSpaceSeparated(boolean z) {
        this.onlyWholeWordsWhiteSpaceSeparated = z;
    }

    public void setStopOnHit(boolean z) {
        this.stopOnHit = z;
    }
}
