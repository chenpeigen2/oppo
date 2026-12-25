package com.oplus.ocs.icdf;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum e {
    BEST_EFFORT(0),
    /* JADX INFO: Fake field, exist only in values array */
    BACKGROUND(32),
    /* JADX INFO: Fake field, exist only in values array */
    SPARE(64),
    /* JADX INFO: Fake field, exist only in values array */
    EXCELLENT_EFFORT(96),
    /* JADX INFO: Fake field, exist only in values array */
    CONTROLLED_LOAD(128),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO(160),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIO(184),
    /* JADX INFO: Fake field, exist only in values array */
    VOICE(192),
    /* JADX INFO: Fake field, exist only in values array */
    NETWORK_CONTROL(224);

    private final int a;

    e(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }
}
