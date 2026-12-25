package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StatusBarContentInsetsViewModel$contentArea$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StatusBarContentInsetsViewModel f$0;
    public /* synthetic */ StatusBarContentInsetsViewModel$contentArea$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StatusBarContentInsetsViewModel statusBarContentInsetsViewModel = this.f$0;
        StatusBarContentInsetsViewModel$contentArea$1$listener$1 statusBarContentInsetsViewModel$contentArea$1$listener$1 = this.f$1;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) statusBarContentInsetsViewModel.statusBarContentInsetsProvider;
        statusBarContentInsetsProviderImpl.getClass();
        statusBarContentInsetsProviderImpl.removeCallback((StatusBarContentInsetsChangedListener) statusBarContentInsetsViewModel$contentArea$1$listener$1);
        return Unit.INSTANCE;
    }
}
