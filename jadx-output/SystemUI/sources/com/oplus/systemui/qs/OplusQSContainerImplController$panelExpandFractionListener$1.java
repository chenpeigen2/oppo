package com.oplus.systemui.qs;

import android.view.ViewGroup;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSContainerImplController$panelExpandFractionListener$1 implements PanelAnimationEx.ExpandedFractionChangeListener {
    public /* synthetic */ OplusQSContainerImplController this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onFractionChanged(float f) {
        TemporarilyInfoManager.Companion companion = TemporarilyInfoManager.Companion;
        ViewGroup qsRootView = companion.getInstance().getQsRootView();
        OplusQSContainerImplController oplusQSContainerImplController = this.this$0;
        if (Intrinsics.areEqual(qsRootView, oplusQSContainerImplController.mView)) {
            companion.getInstance().setStarted(1.0f == oplusQSContainerImplController.mPanelAnimationEx.getPanelExpandFraction().getRawFraction());
        }
    }
}
