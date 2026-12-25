package com.oplus.systemui.plugins.qs.animator;

import com.facebook.rebound.SimpleSpringListener;
import com.facebook.rebound.Spring;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QsElementsChain$statusAndQuickEntranceSpringListener$1 extends SimpleSpringListener {
    public /* synthetic */ QsElementsChain this$0;

    @Override // com.facebook.rebound.SimpleSpringListener, com.facebook.rebound.SpringListener
    public final void onSpringUpdate(Spring spring) {
        QsElementsChain qsElementsChain = this.this$0;
        if (qsElementsChain.isRelease) {
            return;
        }
        float currentValue = (float) spring.getCurrentValue();
        if (AnimatorUtils.INSTANCE.getExtraFakeTranslationY() == 0.0f) {
            qsElementsChain.statusBarContainer.setTranslationY(currentValue);
            qsElementsChain.separateQsFakeLayout.setTranslationY(currentValue);
            ((IQSExpandOrCollapseAnimation) qsElementsChain.qsComponents.get(0)).setCusTranslationY(currentValue, 0, 0);
            ((IQSExpandOrCollapseAnimation) qsElementsChain.qsComponents.get(1)).setCusTranslationY(currentValue, 0, 0);
        }
        qsElementsChain.curTranslationYArray[0] = currentValue;
        qsElementsChain.lastTranslationYArray[0] = currentValue;
    }
}
