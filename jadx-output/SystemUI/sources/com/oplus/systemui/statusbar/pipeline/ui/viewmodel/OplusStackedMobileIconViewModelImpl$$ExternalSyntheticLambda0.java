package com.oplus.systemui.statusbar.pipeline.ui.viewmodel;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusStackedMobileIconViewModelImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusStackedMobileIconViewModelImpl f$0;

    public /* synthetic */ OplusStackedMobileIconViewModelImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean activityInVisible;
        int i = this.$r8$classId;
        OplusStackedMobileIconViewModelImpl oplusStackedMobileIconViewModelImpl = this.f$0;
        switch (i) {
            case 0:
                activityInVisible = oplusStackedMobileIconViewModelImpl.stackedMobileIconViewModel.getActivityInVisible();
                break;
            default:
                activityInVisible = oplusStackedMobileIconViewModelImpl.stackedMobileIconViewModel.getActivityOutVisible();
                break;
        }
        return Boolean.valueOf(activityInVisible);
    }
}
