package com.oplus.systemui.notification.headsup.windowframe;

import android.util.Log;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HeadsUpCOUItouchMotionAnimator$touchMotionAnimator$2$1$2 implements OnAnimationEndListener {
    public /* synthetic */ HeadsUpCOUItouchMotionAnimator this$0;

    @Override // com.coui.appcompat.animation.touchanimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIIComposeMotionUnit cOUIIComposeMotionUnit, boolean z, float f, float f2) {
        HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            float baseTranslationY = headsUpCOUItouchMotionAnimator.getBaseTranslationY();
            float f3 = headsUpCOUItouchMotionAnimator.touchMotionTranslationY;
            float f4 = headsUpCOUItouchMotionAnimator.touchMotionScaleX;
            float f5 = headsUpCOUItouchMotionAnimator.touchMotionScaleY;
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("animEnd: canceled=", z, " value=", f, " velocity=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f2, " baseY=", baseTranslationY, " deltas=(0.0,");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, ") scales=(", f4, ",");
            sbM.append(f5);
            sbM.append(")");
            Log.d("SystemUi--Notification", "HeadsUpCOUIMotion-->".concat(sbM.toString()));
        }
        headsUpCOUItouchMotionAnimator.resetDeltasAndScalesToIdentity();
        if (headsUpCOUItouchMotionAnimator.ignoredTouchMotionCallbackEnabledInternal) {
            return;
        }
        headsUpCOUItouchMotionAnimator.applyCurrentViewTransform();
    }
}
