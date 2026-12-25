package com.oplus.systemui.separate;

import android.view.ViewGroup;
import com.android.systemui.panelanimation.PanelAnimationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSimpleQSManagerImpl$panelTranslationYChangeListener$1 implements PanelAnimationEx.PanelTranslationYChangeListener {
    public /* synthetic */ OplusSimpleQSManagerImpl this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.PanelTranslationYChangeListener
    public final void onTranslationYChanged() {
        OplusSimpleQSManagerImpl oplusSimpleQSManagerImpl = this.this$0;
        if (OplusSimpleQSManagerImpl.access$isShadeLockState(oplusSimpleQSManagerImpl)) {
            ViewGroup viewGroup = oplusSimpleQSManagerImpl.simpleQSContainer;
            if (viewGroup != null) {
                viewGroup.setTranslationY(0.0f);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = oplusSimpleQSManagerImpl.simpleQSContainer;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(oplusSimpleQSManagerImpl.panelAnimationEx.getTranslationYValue().getTranslationYValue());
        }
    }
}
