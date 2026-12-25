package com.android.systemui.statusbar.pipeline.mobile.ui;

import android.content.Context;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StackedMobileBindableIcon$initializer$1 implements ModernStatusBarViewCreator {
    public /* synthetic */ StackedMobileIconViewModelKairos.Factory $kairosViewModelFactory;
    public /* synthetic */ Lazy $mobileIconsViewModel;
    public /* synthetic */ Lazy $mobileIconsViewModelKairos;
    public /* synthetic */ StackedMobileIconViewModelImpl.Factory $viewModelFactory;
    public /* synthetic */ StackedMobileBindableIcon this$0;

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator
    public final ModernStatusBarView createAndBind(Context context) {
        SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconViewCreateView = SingleBindableStatusBarComposeIconView.Companion.createView(context);
        StackedMobileBindableIcon stackedMobileBindableIcon = this.this$0;
        Lazy lazy = this.$mobileIconsViewModel;
        Lazy lazy2 = this.$mobileIconsViewModelKairos;
        StackedMobileIconViewModelImpl.Factory factory = this.$viewModelFactory;
        StackedMobileIconViewModelKairos.Factory factory2 = this.$kairosViewModelFactory;
        String slot = stackedMobileBindableIcon.getSlot();
        StackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0 stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0 = new StackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0();
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$0 = singleBindableStatusBarComposeIconViewCreateView;
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$1 = lazy;
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$2 = lazy2;
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$3 = factory;
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$4 = factory2;
        VarHandle.storeStoreFence();
        singleBindableStatusBarComposeIconViewCreateView.initView(slot, stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0);
        return singleBindableStatusBarComposeIconViewCreateView;
    }
}
