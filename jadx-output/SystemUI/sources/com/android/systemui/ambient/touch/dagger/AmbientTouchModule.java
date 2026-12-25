package com.android.systemui.ambient.touch.dagger;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.ambient.touch.TouchHandler;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AmbientTouchModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String INPUT_SESSION_NAME = "INPUT_SESSION_NAME";
    public static final String PILFER_ON_GESTURE_CONSUME = "PILFER_ON_GESTURE_CONSUME";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String INPUT_SESSION_NAME = "INPUT_SESSION_NAME";
        public static final String PILFER_ON_GESTURE_CONSUME = "PILFER_ON_GESTURE_CONSUME";

        public final Set<TouchHandler> providesDreamTouchHandlers(Set<TouchHandler> set) {
            return set;
        }

        public final Lifecycle providesLifecycle(LifecycleOwner lifecycleOwner) {
            return lifecycleOwner.getLifecycle();
        }

        public final CoroutineScope providesLifecycleScope(Lifecycle lifecycle) {
            return LifecycleKt.getCoroutineScope(lifecycle);
        }
    }

    static Lifecycle providesLifecycle(LifecycleOwner lifecycleOwner) {
        return Companion.providesLifecycle(lifecycleOwner);
    }

    static CoroutineScope providesLifecycleScope(Lifecycle lifecycle) {
        return Companion.providesLifecycleScope(lifecycle);
    }
}
