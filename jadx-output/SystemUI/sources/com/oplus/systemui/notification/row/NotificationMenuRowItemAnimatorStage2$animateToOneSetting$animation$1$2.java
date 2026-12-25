package com.oplus.systemui.notification.row;

import android.util.Log;
import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowItemAnimatorStage2$animateToOneSetting$animation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ View $child;
    public /* synthetic */ NotificationMenuRowItemAnimatorStage2 this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.this$0.animMap.remove(this.$child);
        Log.d("NotificationMenuRowItemAnimatorStage2", "animateToOneSetting: 动画结束 ");
    }
}
