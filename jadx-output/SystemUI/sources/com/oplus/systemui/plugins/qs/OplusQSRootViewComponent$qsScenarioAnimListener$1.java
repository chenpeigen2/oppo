package com.oplus.systemui.plugins.qs;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;
import com.oplusos.systemui.common.scenario.QSScenarioAnimListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSRootViewComponent$qsScenarioAnimListener$1 implements QSScenarioAnimListener {
    public /* synthetic */ OplusQSRootViewComponent this$0;

    @Override // com.oplusos.systemui.common.scenario.QSScenarioAnimListener
    public final void onAnimatorEnd(float f) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSRootViewComponent", ListPopupWindow$$ExternalSyntheticOutline0.m(f, "value:", " disallow:false"), null, 8);
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
        ((OplusQSRootView) oplusQSRootViewComponent.mView).requestDisallowInterceptTouchEvent(false);
        oplusQSRootViewComponent.setScenarioTouch(false);
    }

    @Override // com.oplusos.systemui.common.scenario.QSScenarioAnimListener
    public final void onAnimatorStart(float f) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSRootViewComponent", ListPopupWindow$$ExternalSyntheticOutline0.m(f, "value:", " disallow:true"), null, 8);
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
        ((OplusQSRootView) oplusQSRootViewComponent.mView).requestDisallowInterceptTouchEvent(true);
        oplusQSRootViewComponent.setScenarioTouch(true);
    }

    @Override // com.oplusos.systemui.common.scenario.QSScenarioAnimListener
    public final void onAnimatorUpdate(float f, float f2, boolean z) {
    }
}
