package com.oplus.systemui.notification.row;

import android.view.KeyEvent;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowItemAnimatorDismiss$startBlurChange$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ View $deleteView;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationMenuRowItemAnimatorDismiss this$0;

    public /* synthetic */ NotificationMenuRowItemAnimatorDismiss$startBlurChange$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                KeyEvent.Callback callback = this.$deleteView;
                IOplusMenuRowItemView iOplusMenuRowItemView = callback instanceof IOplusMenuRowItemView ? (IOplusMenuRowItemView) callback : null;
                if (iOplusMenuRowItemView != null) {
                    iOplusMenuRowItemView.updateBlurRatio(15.0f);
                }
                View view = this.$deleteView;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("侧滑动效管理-", Bundler$$ExternalSyntheticOutline0.m("child ", NotificationMenuRowLog.simpleNameAndHash(view), " 更新blurRatio 完成"), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                }
                this.this$0.dismissAnimMap.remove("startBlurChange");
                break;
            default:
                this.$deleteView.setAlpha(0.0f);
                View view2 = this.$deleteView;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("侧滑动效管理-", Bundler$$ExternalSyntheticOutline0.m("child ", NotificationMenuRowLog.simpleNameAndHash(view2), " 更新Alpha 完成"), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                }
                this.this$0.dismissAnimMap.remove("startAlphaChange");
                break;
        }
    }
}
