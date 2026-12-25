package com.android.systemui.unfold;

import com.android.systemui.unfold.progress.MainThreadUnfoldTransitionProgressProvider;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldSharedInternalModule$unfoldTransitionProgressProvider$mainThreadProvider$1 implements Function {
    public /* synthetic */ MainThreadUnfoldTransitionProgressProvider.Factory $mainThreadUnfoldTransitionProgressProviderFactory;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        UnfoldTransitionProgressProvider unfoldTransitionProgressProvider = (UnfoldTransitionProgressProvider) obj;
        MainThreadUnfoldTransitionProgressProvider.Factory factory = this.$mainThreadUnfoldTransitionProgressProviderFactory;
        unfoldTransitionProgressProvider.getClass();
        return factory.create(unfoldTransitionProgressProvider);
    }
}
