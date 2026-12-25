package com.oplus.systemui.panelanimation;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPanelAnimationExImpl$PanelTranslationYValue$keyguardHAnimation$1$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPanelAnimationExImpl.PanelTranslationYValue this$0;

    public /* synthetic */ OplusPanelAnimationExImpl$PanelTranslationYValue$keyguardHAnimation$1$1(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                Function2 mblock = this.this$0.getMblock();
                if (mblock != null) {
                    mblock.invoke(Float.valueOf(f), (SpringAnimation) dynamicAnimation);
                    break;
                }
                break;
            default:
                this.this$0.setTranslationYValue(f);
                break;
        }
    }
}
