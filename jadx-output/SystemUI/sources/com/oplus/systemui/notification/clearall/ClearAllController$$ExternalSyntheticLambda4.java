package com.oplus.systemui.notification.clearall;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.oplus.systemui.shade.AnimationType;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ClearAllController$$ExternalSyntheticLambda4 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClearAllController f$0;
    public /* synthetic */ OplusClearAllButton f$1;

    public /* synthetic */ ClearAllController$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ClearAllController clearAllController = this.f$0;
                OplusClearAllButton oplusClearAllButton = this.f$1;
                float fFloatValue = ((Float) obj3).floatValue();
                clearAllController.playingAnimation = false;
                String strName = ((AnimationType) obj2).name();
                float f = clearAllController.targetAlpha;
                float alpha = oplusClearAllButton.getAlpha();
                float scaleX = oplusClearAllButton.getScaleX();
                StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("clearAllShow onAnimationEnd: ", strName, " ", fFloatValue, " targetAlpha:");
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, " _view.alpha：", alpha, "_view.scaleX：");
                sbM.append(scaleX);
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "ClearAllController", sbM.toString(), null, 8);
                return Unit.INSTANCE;
            default:
                return ClearAllController.$r8$lambda$VqtnCZFAaAnWrQWogdOOZMnxgEw(this.f$1, this.f$0, (AnimationType) obj2, ((Float) obj3).floatValue());
        }
    }
}
