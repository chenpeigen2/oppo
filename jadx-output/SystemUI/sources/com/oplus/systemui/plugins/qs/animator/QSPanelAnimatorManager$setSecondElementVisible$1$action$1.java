package com.oplus.systemui.plugins.qs.animator;

import android.view.View;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSPanelAnimatorManager$setSecondElementVisible$1$action$1 implements Runnable {
    public /* synthetic */ IQSExpandOrCollapseAnimation $component;
    public /* synthetic */ QSElementAnimator $elementAnimator;
    public /* synthetic */ View $it;
    public /* synthetic */ int $nodeIndex;
    public /* synthetic */ float $responseAlpha;
    public /* synthetic */ int $subIndex;
    public /* synthetic */ boolean $visible;
    public /* synthetic */ boolean $withAnimation;

    @Override // java.lang.Runnable
    public final void run() {
        QSElementAnimator qSElementAnimator = this.$elementAnimator;
        boolean z = this.$visible;
        boolean z2 = this.$withAnimation;
        float f = this.$responseAlpha;
        IQSExpandOrCollapseAnimation iQSExpandOrCollapseAnimation = this.$component;
        View view = this.$it;
        int i = this.$subIndex;
        int i2 = this.$nodeIndex;
        QSPanelAnimatorManager$$ExternalSyntheticLambda7 qSPanelAnimatorManager$$ExternalSyntheticLambda7 = new QSPanelAnimatorManager$$ExternalSyntheticLambda7(2);
        qSPanelAnimatorManager$$ExternalSyntheticLambda7.f$0 = iQSExpandOrCollapseAnimation;
        qSPanelAnimatorManager$$ExternalSyntheticLambda7.f$1 = view;
        qSPanelAnimatorManager$$ExternalSyntheticLambda7.f$2 = i;
        qSPanelAnimatorManager$$ExternalSyntheticLambda7.f$3 = i2;
        VarHandle.storeStoreFence();
        qSElementAnimator.alphaTo(z, z2, f, 0.0f, qSPanelAnimatorManager$$ExternalSyntheticLambda7);
    }
}
