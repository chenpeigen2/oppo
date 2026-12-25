package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda13 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.RegionLayout f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LockscreenUpperRegionElementProvider.RegionLayout regionLayout = this.f$0;
        switch (i) {
            case 0:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout = (LockscreenUpperRegionElementProvider.WideLayout) regionLayout;
                if (!Intrinsics.areEqual(wideLayout.getViewModel().getShadeMode(), ShadeMode.Dual.INSTANCE)) {
                    if (!wideLayout.getViewModel().isMediaVisible()) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            default:
                LockscreenUpperRegionElementProvider.NarrowLayout narrowLayout = (LockscreenUpperRegionElementProvider.NarrowLayout) regionLayout;
                if (!narrowLayout.getViewModel().isNotificationStackActive()) {
                    if (!narrowLayout.getViewModel().isMediaVisible()) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
        }
        return new LockscreenUpperRegionViewModel.Decision(ClockSize.LARGE, "Default Case");
    }
}
