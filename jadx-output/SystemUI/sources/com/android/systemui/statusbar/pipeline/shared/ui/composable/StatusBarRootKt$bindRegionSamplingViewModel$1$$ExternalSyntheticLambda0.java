package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import com.android.systemui.R;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StatusBarRegionSamplingViewModel.Factory f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ PhoneStatusBarView f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StatusBarRegionSamplingViewModel.Factory factory = this.f$0;
        int i = this.f$1;
        PhoneStatusBarView phoneStatusBarView = this.f$2;
        return factory.create(i, phoneStatusBarView, phoneStatusBarView.requireViewById(R.id.status_bar_start_side_container), phoneStatusBarView.requireViewById(R.id.clock), phoneStatusBarView.requireViewById(R.id.status_bar_end_side_container), phoneStatusBarView.requireViewById(R.id.system_icons), new StatusBarRegionSamplingViewModel.DefaultRegionSamplingHelperFactory());
    }
}
