package com.oplus.pantaconnect.sdk.extensions;

import com.oplus.pantaconnect.sdk.extensions.internal.RealTopic;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface Topic {
    public static final Companion Companion = Companion.$$INSTANCE;

    static Topic create(String str) {
        return Companion.create(str);
    }

    String getName();

    int getTag();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final Topic create(String str) {
            return new RealTopic(str, 0);
        }

        public final Topic create(String str, int i) {
            return new RealTopic(str, i);
        }
    }

    static Topic create(String str, int i) {
        return Companion.create(str, i);
    }
}
