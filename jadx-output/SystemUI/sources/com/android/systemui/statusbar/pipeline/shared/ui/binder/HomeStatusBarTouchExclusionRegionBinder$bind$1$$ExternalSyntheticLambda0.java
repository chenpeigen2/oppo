package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HomeStatusBarTouchExclusionRegionBinder$bind$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PhoneStatusBarView f$0;
    public /* synthetic */ AppHandlesViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HomeStatusBarTouchExclusionRegionBinder.access$updateTouchableRegion(HomeStatusBarTouchExclusionRegionBinder.INSTANCE, this.f$0, this.f$1.getTouchableExclusionRegion());
        return Unit.INSTANCE;
    }
}
