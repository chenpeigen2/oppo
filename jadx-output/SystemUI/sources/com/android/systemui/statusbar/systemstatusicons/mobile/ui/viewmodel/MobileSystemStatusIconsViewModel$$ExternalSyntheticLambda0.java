package com.android.systemui.statusbar.systemstatusicons.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileSystemStatusIconsViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((StackedMobileIconViewModel.Factory) obj).create();
            default:
                return ((MobileIconsState.Factory) obj).create();
        }
    }
}
