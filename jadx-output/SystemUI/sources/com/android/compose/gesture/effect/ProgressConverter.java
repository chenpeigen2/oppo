package com.android.compose.gesture.effect;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ProgressConverter {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE;
        private static final ProgressConverter Default;

        static {
            Companion companion = new Companion();
            $$INSTANCE = companion;
            Default = companion.tanh(0.2f, 3.0f);
        }

        public final ProgressConverter getDefault() {
            return Default;
        }

        public final ProgressConverter linear(float f) {
            ProgressConverter$Companion$linear$1 progressConverter$Companion$linear$1 = new ProgressConverter$Companion$linear$1();
            progressConverter$Companion$linear$1.$factor = f;
            VarHandle.storeStoreFence();
            return progressConverter$Companion$linear$1;
        }

        public final ProgressConverter tanh(float f, float f2) {
            ProgressConverter$Companion$tanh$1 progressConverter$Companion$tanh$1 = new ProgressConverter$Companion$tanh$1();
            progressConverter$Companion$tanh$1.$maxProgress = f;
            progressConverter$Companion$tanh$1.$tilt = f2;
            VarHandle.storeStoreFence();
            return progressConverter$Companion$tanh$1;
        }
    }

    float convert(float f);
}
