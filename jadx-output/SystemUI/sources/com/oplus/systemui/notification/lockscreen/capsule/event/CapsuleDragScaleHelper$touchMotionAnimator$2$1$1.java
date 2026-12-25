package com.oplus.systemui.notification.lockscreen.capsule.event;

import android.util.Log;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleDragScaleHelper$touchMotionAnimator$2$1$1 implements OnAnimationEndListener {
    public static final CapsuleDragScaleHelper$touchMotionAnimator$2$1$1 INSTANCE = new CapsuleDragScaleHelper$touchMotionAnimator$2$1$1();

    @Override // com.coui.appcompat.animation.touchanimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIIComposeMotionUnit cOUIIComposeMotionUnit, boolean z, float f, float f2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleDragScaleHelper-->".concat("OnAnimationEnd: canceled:" + z + ", value:" + f));
        }
    }
}
