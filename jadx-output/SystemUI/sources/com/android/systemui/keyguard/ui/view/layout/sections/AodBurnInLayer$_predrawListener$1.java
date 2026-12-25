package com.android.systemui.keyguard.ui.view.layout.sections;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AodBurnInLayer$_predrawListener$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ AodBurnInLayer this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        AodBurnInLayer aodBurnInLayer = this.this$0;
        super/*androidx.constraintlayout.helper.widget.Layer*/.setScaleX(aodBurnInLayer._scaleX);
        AodBurnInLayer aodBurnInLayer2 = this.this$0;
        super/*androidx.constraintlayout.helper.widget.Layer*/.setScaleY(aodBurnInLayer2._scaleY);
        AodBurnInLayer aodBurnInLayer3 = this.this$0;
        super/*androidx.constraintlayout.helper.widget.Layer*/.setTranslationX(aodBurnInLayer3._translationX);
        AodBurnInLayer aodBurnInLayer4 = this.this$0;
        super/*androidx.constraintlayout.helper.widget.Layer*/.setTranslationY(aodBurnInLayer4._translationY);
        return true;
    }
}
