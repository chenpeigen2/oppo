package com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview;

import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class WidthAnimController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "WidthAnimController";
    private UpdateData curUpdateData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public WidthAnimController() {
        CapsuleConfig capsuleConfig = CapsuleConfig.INSTANCE;
        this.curUpdateData = new UpdateData(capsuleConfig.getItemWidth(), capsuleConfig.getItemHeight(), 0.0f, 0.0f, Float.MIN_VALUE, true);
    }

    public final void cancelAnim(COUISpringAnimation cOUISpringAnimation) {
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
    }

    public final UpdateData getCurUpdateData() {
        return this.curUpdateData;
    }

    public final void initEarTransX(float f) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("initEarTransX:", f, "WidthAnimController-->", "SystemUi--Notification");
        }
        this.curUpdateData.setEarTransX(f);
    }

    public final void setCurUpdateData(UpdateData updateData) {
        this.curUpdateData = updateData;
    }

    public abstract void startAnim(ItemAnimatorFinished itemAnimatorFinished, boolean z);

    public final void stopAnim(COUISpringAnimation cOUISpringAnimation) {
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning && cOUISpringAnimation.canSkipToEnd()) {
            cOUISpringAnimation.skipToEnd();
        }
    }
}
