package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsStateKairos$mobileSubViewModels$2$1$1 implements MobileIconState.Factory {
    public /* synthetic */ MobileIconViewModelKairos $iconVm;
    public int subscriptionId;
    public /* synthetic */ MobileIconsStateKairos this$0;

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState.Factory
    public final MobileIconState create() {
        return new MobileIconStateKairos(this.$iconVm, this.this$0.kairosNetwork);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState.Factory
    public int getSubscriptionId() {
        return this.subscriptionId;
    }
}
