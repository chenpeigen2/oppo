package com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview;

import android.util.Log;
import android.widget.FrameLayout;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.notification.lockscreen.config.CapsuleDebug;
import com.oplus.systemui.notification.lockscreen.effect.CapsuleAnimUtilsKt;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationCardView;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CapsuleItemPhysicalAnimator extends CapsuleItemBaseAnimator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "CapsuleItemAnimator";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CapsuleItemPhysicalAnimator(NotificationCapsuleContainer notificationCapsuleContainer, Function0 function0) {
        super(notificationCapsuleContainer, function0);
    }

    public static COUISpringAnimation createIconBounceAnimation(CapsuleNotificationCardView capsuleNotificationCardView, int i, Spring spring, float f) {
        FrameLayout iconTouchArea = capsuleNotificationCardView.getIconTouchArea();
        if (iconTouchArea.getWidth() == 0 || capsuleNotificationCardView.getWidth() == 0) {
            return null;
        }
        iconTouchArea.getLocationInWindow(new int[2]);
        capsuleNotificationCardView.getLocationInWindow(new int[2]);
        float width = ((capsuleNotificationCardView.getWidth() / 2.0f) + r3[0]) - ((iconTouchArea.getWidth() / 2.0f) + r2[0]);
        COUIDynamicAnimation.AnonymousClass1 anonymousClass1 = COUIDynamicAnimation.TRANSLATION_X;
        if (i == 1) {
            COUISpringAnimation cOUISpringAnimationViewAnim = CapsuleAnimUtilsKt.viewAnim(spring, iconTouchArea, anonymousClass1, 0.0f, width, 0.1f);
            cOUISpringAnimationViewAnim.setStartVelocity(f);
            return cOUISpringAnimationViewAnim;
        }
        if (i != 2) {
            return null;
        }
        iconTouchArea.setTranslationX(width);
        COUISpringAnimation cOUISpringAnimationViewAnim2 = CapsuleAnimUtilsKt.viewAnim(spring, iconTouchArea, anonymousClass1, width, 0.0f, 0.1f);
        cOUISpringAnimationViewAnim2.setStartVelocity(f);
        return cOUISpringAnimationViewAnim2;
    }

    public static void logUpdater(CapsuleItemView capsuleItemView, String str) {
        if (CapsuleDebug.INSTANCE.getLogSwitchItemViewUpdate() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleItemAnimator-->".concat("PhysicalAnimUpdater(" + capsuleItemView + "): " + str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    @Override // com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview.CapsuleItemBaseAnimator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startAnimationImpl(com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView r27, com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 1557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview.CapsuleItemPhysicalAnimator.startAnimationImpl(com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView, com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView, boolean):void");
    }
}
