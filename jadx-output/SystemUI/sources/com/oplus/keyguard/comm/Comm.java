package com.oplus.keyguard.comm;

import android.os.Bundle;
import java.util.function.BiFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface Comm extends BiFunction {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class CommDelegate {
        private final BiFunction<String, Bundle, Bundle> stub;

        public CommDelegate(BiFunction<String, Bundle, Bundle> biFunction) {
            this.stub = biFunction;
        }

        public final Bundle call(String str, Bundle bundle) {
            return this.stub.apply(str, bundle);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CommDelegate get(Object obj) {
            if (obj instanceof BiFunction) {
                return new CommDelegate((BiFunction) obj);
            }
            return null;
        }
    }
}
