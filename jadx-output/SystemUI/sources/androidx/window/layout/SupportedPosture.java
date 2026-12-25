package androidx.window.layout;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SupportedPosture {
    public static final Companion Companion = new Companion(0);
    public static final SupportedPosture TABLETOP;

    static {
        SupportedPosture supportedPosture = new SupportedPosture();
        VarHandle.storeStoreFence();
        TABLETOP = supportedPosture;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != SupportedPosture.class) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 0;
    }

    public String toString() {
        return equals(TABLETOP) ? "TABLETOP" : "UNKNOWN";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }
}
