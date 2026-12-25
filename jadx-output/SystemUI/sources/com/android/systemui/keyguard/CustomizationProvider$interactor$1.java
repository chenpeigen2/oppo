package com.android.systemui.keyguard;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomizationProvider$interactor$1 implements Lazy {
    public static final CustomizationProvider$interactor$1 INSTANCE = new CustomizationProvider$interactor$1();

    @Override // dagger.Lazy
    public final OplusKeyguardQuickAffordanceInteractorEx get() {
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).createOplusKeyguardQuickAffordanceInteractor();
    }
}
