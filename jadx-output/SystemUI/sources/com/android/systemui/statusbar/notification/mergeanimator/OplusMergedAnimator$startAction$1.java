package com.android.systemui.statusbar.notification.mergeanimator;

import android.util.Log;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimatorKt;
import com.android.systemui.statusbar.notification.mergeanimator.OplusMergedAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusMergedAnimator$startAction$1 implements Runnable {
    public /* synthetic */ OplusMergedAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() throws NoSuchFieldException {
        OplusMergedAnimator.Companion companion = OplusMergedAnimator.Companion;
        if (companion.getDEBUG()) {
            OplusMergedAnimator oplusMergedAnimator = this.this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusMergedAnimator-->".concat(oplusMergedAnimator + " started,  curr=" + ReflectionUtils.getValue(COUIDynamicAnimation.class, oplusMergedAnimator.getAnimation(), "mValue") + ",  final=" + oplusMergedAnimator.getAnimation().getSpring().getFinalPosition() + ", vel=" + ReflectionUtils.getValue(COUIDynamicAnimation.class, oplusMergedAnimator.getAnimation(), "mVelocity")));
            }
        }
        OplusMergedAnimator oplusMergedAnimator2 = this.this$0;
        if (oplusMergedAnimator2.currProgress == oplusMergedAnimator2.getEndValue()) {
            OplusMergedAnimator oplusMergedAnimator3 = this.this$0;
            oplusMergedAnimator3.startValue = 1.0f == oplusMergedAnimator3.getEndValue() ? 0.0f : 1.0f;
            OplusMergedAnimator oplusMergedAnimator4 = this.this$0;
            oplusMergedAnimator4.currProgress = oplusMergedAnimator4.startValue;
            oplusMergedAnimator4.getAnimation().setStartValue(this.this$0.startValue);
            if (companion.getDEBUG()) {
                OplusMergedAnimator oplusMergedAnimator5 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusMergedAnimator-->".concat(oplusMergedAnimator5 + " started, currProgress==endValue=" + oplusMergedAnimator5.getEndValue()));
                }
            }
        }
        this.this$0.getAnimation().start();
        this.this$0.getAnimation().doAnimationFrame(OplusPhysicsPropertyAnimatorKt.getFrameTime());
    }
}
