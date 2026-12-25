package com.android.systemui.accessibility.data.repository;

import android.os.Handler;
import android.view.accessibility.AccessibilityManager;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityRepositoryModule {
    public static final AccessibilityRepositoryModule INSTANCE = new AccessibilityRepositoryModule();

    public final AccessibilityRepository provideRepo(AccessibilityManager accessibilityManager, Executor executor, Handler handler, CoroutineScope coroutineScope) {
        return AccessibilityRepository.Companion.invoke(accessibilityManager, executor, handler, coroutineScope);
    }
}
