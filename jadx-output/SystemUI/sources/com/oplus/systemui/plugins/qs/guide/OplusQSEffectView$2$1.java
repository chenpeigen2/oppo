package com.oplus.systemui.plugins.qs.guide;

import android.util.Log;
import android.widget.TextView;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.effects.lingguang.LingguangManager;
import com.oplus.systemui.plugins.qs.guide.OplusQSEffectView;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView;
import com.oplus.systemui.plugins.qs.util.QSThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSEffectView$2$1 implements LingguangManager.PositionsListener {
    public /* synthetic */ OplusQSEffectView this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.guide.OplusQSEffectView$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ float $newFraction;
        public /* synthetic */ int $newPhase;
        public /* synthetic */ float $positionY;
        public /* synthetic */ OplusQSEffectView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusQSEffectView.PositionListener positionListener;
            OplusQSEffectView oplusQSEffectView = this.this$0;
            if (oplusQSEffectView.bendPositionY == 0.0f && (positionListener = oplusQSEffectView.positionListener) != null) {
                int i = this.$newPhase;
                float f = this.$positionY;
                OplusQsGuideSpiritualView$initAnimator$1$2 oplusQsGuideSpiritualView$initAnimator$1$2 = (OplusQsGuideSpiritualView$initAnimator$1$2) positionListener;
                OplusQSEffectView oplusQSEffectView2 = oplusQsGuideSpiritualView$initAnimator$1$2.$effectView;
                oplusQSEffectView2.setTranslationY(-f);
                OplusQsGuideSpiritualView.AnimationType animationType = oplusQsGuideSpiritualView$initAnimator$1$2.$type;
                OplusQsGuideSpiritualView oplusQsGuideSpiritualView = oplusQsGuideSpiritualView$initAnimator$1$2.this$0;
                OplusQsGuideSpiritualView.Companion companion = OplusQsGuideSpiritualView.Companion;
                TextView textView = oplusQsGuideSpiritualView.textView(animationType);
                Integer numValueOf = textView != null ? Integer.valueOf(textView.getHeight()) : null;
                LogUtil.i$default(LogUtil.TAG_QS, "OplusQsGuideSpiritualView", "onBendPositionStart " + animationType + ": (" + i + "--" + f + "), " + numValueOf + ", " + oplusQsGuideSpiritualView.textOffset + " ," + oplusQSEffectView2.getTranslationY(), null, 8);
            }
            OplusQSEffectView oplusQSEffectView3 = this.this$0;
            oplusQSEffectView3.bendPositionY = this.$positionY;
            OplusQSEffectView.PositionListener positionListener2 = oplusQSEffectView3.positionListener;
            if (positionListener2 != null) {
                int i2 = this.$newPhase;
                float f2 = this.$newFraction;
                float f3 = this.$positionY;
                OplusQsGuideSpiritualView$initAnimator$1$2 oplusQsGuideSpiritualView$initAnimator$1$22 = (OplusQsGuideSpiritualView$initAnimator$1$2) positionListener2;
                OplusQsGuideSpiritualView.AnimationType animationType2 = oplusQsGuideSpiritualView$initAnimator$1$22.$type;
                OplusQsGuideSpiritualView oplusQsGuideSpiritualView2 = oplusQsGuideSpiritualView$initAnimator$1$22.this$0;
                float f4 = oplusQsGuideSpiritualView2.textOffset + f3;
                OplusQSEffectView oplusQSEffectView4 = oplusQsGuideSpiritualView$initAnimator$1$22.$effectView;
                float translationY = oplusQSEffectView4.getTranslationY() + f4;
                if (i2 == 0) {
                    TextView textView2 = oplusQsGuideSpiritualView2.textView(animationType2);
                    if (textView2 != null) {
                        textView2.setY(translationY);
                    }
                    float fCoerceIn = RangesKt___RangesKt.coerceIn(oplusQsGuideSpiritualView2.floatEvaluator.evaluate(oplusQsGuideSpiritualView2.alphaInterpolator.getInterpolation(f2 * 1.0f), (Number) Float.valueOf(0.0f), (Number) Float.valueOf(1.0f)).floatValue(), 0.0f, 1.0f);
                    TextView textView3 = oplusQsGuideSpiritualView2.textView(animationType2);
                    if (textView3 != null) {
                        textView3.setAlpha(RangesKt___RangesKt.coerceIn(fCoerceIn, 0.0f, 1.0f));
                    }
                } else if (i2 == 1) {
                    float fFloatValue = oplusQsGuideSpiritualView2.floatEvaluator.evaluate(oplusQsGuideSpiritualView2.moveInterpolator.getInterpolation(f2), (Number) Float.valueOf(0.0f), (Number) Float.valueOf(30.0f)).floatValue();
                    TextView textView4 = oplusQsGuideSpiritualView2.textView(animationType2);
                    if (textView4 != null) {
                        textView4.setY(fFloatValue + translationY);
                    }
                    float f5 = 1.0f - (1.5f * f2);
                    TextView textView5 = oplusQsGuideSpiritualView2.textView(animationType2);
                    if (textView5 != null) {
                        textView5.setAlpha(RangesKt___RangesKt.coerceIn(f5, 0.0f, 1.0f));
                    }
                }
                OplusQsGuideSpiritualView.Companion.getClass();
                if (OplusQsGuideSpiritualView.isDebug && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    int height = oplusQSEffectView4.getHeight();
                    float f6 = oplusQsGuideSpiritualView2.textOffset;
                    float translationY2 = oplusQSEffectView4.getTranslationY();
                    TextView textView6 = oplusQsGuideSpiritualView2.textView(animationType2);
                    Float fValueOf = textView6 != null ? Float.valueOf(textView6.getAlpha()) : null;
                    StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(f2, i2, "onBendPositionUpdate :(", " | ", " | ");
                    sbM.append(f3);
                    sbM.append("),type=");
                    sbM.append(animationType2);
                    sbM.append(", height=");
                    IconProvider$$ExternalSyntheticOutline0.m(f3, height, ", newY=(", " + ", sbM);
                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f6, " + ", translationY2, " = ");
                    sbM.append(translationY);
                    sbM.append(" ); (alpha=");
                    sbM.append(fValueOf);
                    sbM.append(")");
                    Log.d("SystemUi--QuickSettings", "OplusQsGuideSpiritualView-->".concat(sbM.toString()));
                }
            }
        }
    }

    @Override // com.effects.lingguang.LingguangManager.PositionsListener
    public final void positionsUpdated(float[] fArr) {
        OplusQSEffectView oplusQSEffectView = this.this$0;
        if (fArr.length == 4) {
            float f = ((1.0f - fArr[0]) - fArr[1]) + fArr[2] + fArr[3];
            float height = oplusQSEffectView.getHeight() * f;
            int animPhase = oplusQSEffectView.getAnimPhase();
            float fraction = oplusQSEffectView.getFraction();
            if (height > 0.0f) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = oplusQSEffectView;
                anonymousClass1.$newPhase = animPhase;
                anonymousClass1.$positionY = height;
                anonymousClass1.$newFraction = fraction;
                VarHandle.storeStoreFence();
                QSThreadUtil.runOnUiThread(anonymousClass1);
                return;
            }
            OplusQSEffectView.Companion.getClass();
            if (OplusQSEffectView.isDebug && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                float f2 = fArr[0];
                float f3 = fArr[1];
                float f4 = fArr[2];
                float f5 = fArr[3];
                int height2 = oplusQSEffectView.getHeight();
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("onBendPositionUpdate, heightRate=(", f, " = 1 - ", f2, " - ");
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, " + ", f4, " + ");
                ChildHelper$$ExternalSyntheticOutline0.m(f5, animPhase, "), newPhase=", " ,newFraction=", sbM);
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, fraction, " , positionY=", height, "), ");
                MobileInputLogger$$ExternalSyntheticOutline0.m(height2, "OplusQSEffectView-->", "SystemUi--QuickSettings", sbM);
            }
        }
    }
}
