package com.oplus.systemui.statusbar.shared.lifecycle;

import com.android.systemui.statusbar.core.StatusBarInitializer;
import dagger.Lazy;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusStatusBarViewLifecycleListenerModule {
    public static final OplusStatusBarViewLifecycleListenerModule INSTANCE = new OplusStatusBarViewLifecycleListenerModule();

    public final Set<StatusBarInitializer.StatusBarViewLifecycleListener> repositoryAsLifecycleListener(Lazy lazy) {
        return SetsKt__SetsJVMKt.setOf(lazy.get());
    }
}
