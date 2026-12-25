package com.oplus.systemui.separate;

import android.view.ViewGroup;
import com.android.systemui.panelanimation.PanelAnimationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSimpleQSFakeController$panelTranslationYChangeListener$1 implements PanelAnimationEx.PanelTranslationYChangeListener {
    public /* synthetic */ OplusSimpleQSFakeController this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.PanelTranslationYChangeListener
    public final void onTranslationYChanged() {
        ViewGroup viewGroup;
        OplusSimpleQSFakeController oplusSimpleQSFakeController = this.this$0;
        if (OplusSimpleQSFakeController.access$isShadeLockState(oplusSimpleQSFakeController)) {
            ViewGroup viewGroup2 = oplusSimpleQSFakeController.oplusQSFakeContainer;
            if (viewGroup2 != null) {
                viewGroup2.setTranslationY(0.0f);
                return;
            }
            return;
        }
        if (oplusSimpleQSFakeController.isNotSupportSeamlessTransfer() || (viewGroup = oplusSimpleQSFakeController.oplusQSFakeContainer) == null) {
            return;
        }
        viewGroup.setTranslationY(oplusSimpleQSFakeController.panelAnimationEx.getTranslationYValue().getTranslationYValue());
    }
}
