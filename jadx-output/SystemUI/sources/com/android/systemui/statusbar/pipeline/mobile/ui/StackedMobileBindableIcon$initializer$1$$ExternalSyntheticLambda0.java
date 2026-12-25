package com.android.systemui.statusbar.pipeline.mobile.ui;

import com.android.systemui.statusbar.OplusStatusBarDependencyEx;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import dagger.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SingleBindableStatusBarComposeIconView f$0;
    public /* synthetic */ Lazy f$1;
    public /* synthetic */ Lazy f$2;
    public /* synthetic */ StackedMobileIconViewModelImpl.Factory f$3;
    public /* synthetic */ StackedMobileIconViewModelKairos.Factory f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.f$0;
        Lazy lazy = this.f$1;
        Lazy lazy2 = this.f$2;
        StackedMobileIconViewModelImpl.Factory factory = this.f$3;
        StackedMobileIconViewModelKairos.Factory factory2 = this.f$4;
        OplusStatusBarDependencyEx oplusStatusBarDependencyEx = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx();
        return StackedMobileIconBinder.INSTANCE.bind(singleBindableStatusBarComposeIconView, lazy, lazy2, factory, factory2, oplusStatusBarDependencyEx.getOplusStackedMobileIconViewModelFactory(), oplusStatusBarDependencyEx.getOplusStackedMobileIconLayoutStrategyFactory());
    }
}
