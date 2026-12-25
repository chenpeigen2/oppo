package com.android.systemui.accessibility.data.repository;

import android.os.Handler;
import android.view.accessibility.AccessibilityManager;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AccessibilityRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final AccessibilityRepository invoke(AccessibilityManager accessibilityManager, Executor executor, Handler handler, CoroutineScope coroutineScope) {
            return new AccessibilityRepositoryImpl(accessibilityManager, executor, handler, coroutineScope);
        }
    }

    Flow isEnabled();

    StateFlow isEnabledFiltered();

    Flow isTouchExplorationEnabled();
}
