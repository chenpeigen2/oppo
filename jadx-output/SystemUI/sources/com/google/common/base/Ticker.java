package com.google.common.base;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class Ticker {
    public static final AnonymousClass1 SYSTEM_TICKER = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.common.base.Ticker$1, reason: invalid class name */
    public final class AnonymousClass1 extends Ticker {
        @Override // com.google.common.base.Ticker
        public final long read() {
            return System.nanoTime();
        }
    }

    public abstract long read();
}
