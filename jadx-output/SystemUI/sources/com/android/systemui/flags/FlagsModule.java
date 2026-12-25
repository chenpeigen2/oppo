package com.android.systemui.flags;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FlagsModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final long provideRestartDelaySec() {
            return 30L;
        }
    }

    public static final long provideRestartDelaySec() {
        return Companion.provideRestartDelaySec();
    }
}
