package com.android.systemui.kairos;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class Events {
    public static final Companion Companion = new Companion();
    private static final Events empty = EmptyEvents.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Events getEmpty() {
            return Events.empty;
        }
    }
}
