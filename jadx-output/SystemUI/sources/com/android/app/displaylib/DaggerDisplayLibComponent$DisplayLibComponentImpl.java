package com.android.app.displaylib;

import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DaggerDisplayLibComponent$DisplayLibComponentImpl implements DisplayLibComponent {
    public InstanceFactory backgroundCoroutineDispatcherProvider;
    public InstanceFactory bgApplicationScopeProvider;
    public InstanceFactory bgHandlerProvider;
    public InstanceFactory contentResolverProvider;
    public InstanceFactory displayManagerProvider;
    public DoubleCheck displayRepositoryImplProvider;
    public DoubleCheck displaysWithDecorationsRepositoryCompatProvider;
    public DoubleCheck displaysWithDecorationsRepositoryImplProvider;
    public InstanceFactory windowManagerProvider;

    @Override // com.android.app.displaylib.DisplayLibComponent
    public DisplayRepository getDisplayRepository() {
        return (DisplayRepository) this.displayRepositoryImplProvider.get();
    }

    @Override // com.android.app.displaylib.DisplayLibComponent
    public DisplaysWithDecorationsRepository getDisplaysWithDecorationsRepository() {
        return (DisplaysWithDecorationsRepository) this.displaysWithDecorationsRepositoryImplProvider.get();
    }

    @Override // com.android.app.displaylib.DisplayLibComponent
    public DisplaysWithDecorationsRepositoryCompat getDisplaysWithDecorationsRepositoryCompat() {
        return (DisplaysWithDecorationsRepositoryCompat) this.displaysWithDecorationsRepositoryCompatProvider.get();
    }
}
