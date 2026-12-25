package com.android.systemui.statusbar.notification;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SourceType {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final SourceType from(String str) {
            SourceType$Companion$from$1 sourceType$Companion$from$1 = new SourceType$Companion$from$1();
            sourceType$Companion$from$1.$name = str;
            VarHandle.storeStoreFence();
            return sourceType$Companion$from$1;
        }
    }

    static SourceType from(String str) {
        return Companion.from(str);
    }
}
