package com.android.systemui.security;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SecurityViewInteractor {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SecurityViewInteractor EMPTY = new SecurityViewInteractor$Companion$EMPTY$1();

        public final SecurityViewInteractor getEMPTY() {
            return EMPTY;
        }
    }

    default void showSecurityDialog() {
    }
}
