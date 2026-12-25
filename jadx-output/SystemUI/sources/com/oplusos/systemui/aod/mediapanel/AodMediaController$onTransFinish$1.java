package com.oplusos.systemui.aod.mediapanel;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import com.oplus.systemui.notification.mediapanel.widget.AodMediaPanelView;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaController$onTransFinish$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodMediaController this$0;

    public /* synthetic */ AodMediaController$onTransFinish$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AodMediaPanelView playerView;
        AodMediaPanelView playerView2;
        AodMediaPanelView playerView3;
        AodMediaControlPanel aodMediaControlPanel;
        AodMediaControlPanel aodMediaControlPanel2;
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug()) {
                    AodMediaControlPanel aodMediaControlPanel3 = this.this$0.player;
                    Integer numValueOf = null;
                    ViewParent parent = (aodMediaControlPanel3 == null || (playerView3 = aodMediaControlPanel3.getPlayerView()) == null) ? null : playerView3.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    ViewParent parent2 = viewGroup != null ? viewGroup.getParent() : null;
                    ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                    ViewParent parent3 = viewGroup2 != null ? viewGroup2.getParent() : null;
                    ViewGroup viewGroup3 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
                    ViewParent parent4 = viewGroup3 != null ? viewGroup3.getParent() : null;
                    ViewGroup viewGroup4 = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
                    ViewParent parent5 = viewGroup4 != null ? viewGroup4.getParent() : null;
                    ViewGroup viewGroup5 = parent5 instanceof ViewGroup ? (ViewGroup) parent5 : null;
                    Integer numValueOf2 = viewGroup5 != null ? Integer.valueOf(viewGroup5.getWidth()) : null;
                    Integer numValueOf3 = viewGroup5 != null ? Integer.valueOf(viewGroup5.getHeight()) : null;
                    Integer numValueOf4 = viewGroup4 != null ? Integer.valueOf(viewGroup4.getWidth()) : null;
                    Integer numValueOf5 = viewGroup4 != null ? Integer.valueOf(viewGroup4.getHeight()) : null;
                    Integer numValueOf6 = viewGroup3 != null ? Integer.valueOf(viewGroup3.getWidth()) : null;
                    Integer numValueOf7 = viewGroup3 != null ? Integer.valueOf(viewGroup3.getHeight()) : null;
                    Integer numValueOf8 = viewGroup2 != null ? Integer.valueOf(viewGroup2.getWidth()) : null;
                    Integer numValueOf9 = viewGroup2 != null ? Integer.valueOf(viewGroup2.getHeight()) : null;
                    Integer numValueOf10 = viewGroup != null ? Integer.valueOf(viewGroup.getWidth()) : null;
                    Integer numValueOf11 = viewGroup != null ? Integer.valueOf(viewGroup.getHeight()) : null;
                    AodMediaControlPanel aodMediaControlPanel4 = this.this$0.player;
                    Integer numValueOf12 = (aodMediaControlPanel4 == null || (playerView2 = aodMediaControlPanel4.getPlayerView()) == null) ? null : Integer.valueOf(playerView2.getWidth());
                    AodMediaControlPanel aodMediaControlPanel5 = this.this$0.player;
                    if (aodMediaControlPanel5 != null && (playerView = aodMediaControlPanel5.getPlayerView()) != null) {
                        numValueOf = Integer.valueOf(playerView.getHeight());
                    }
                    OplusNotificationLogger.logAodMediaPanel("AodMediaController", "onExpandedFinish rootContainer=(" + numValueOf2 + ", " + numValueOf3 + ") aodClockLayout=(" + numValueOf4 + ", " + numValueOf5 + ") aodRootLayout=(" + numValueOf6 + ", " + numValueOf7 + ") aodGroupLayout=(" + numValueOf8 + ", " + numValueOf9 + ") aodSceneMusicViewGroup=(" + numValueOf10 + "," + numValueOf11 + ") playerContent=(" + numValueOf12 + ", " + numValueOf + ")");
                    break;
                }
                break;
            case 1:
                OplusNotificationLogger.logAodMediaPanel("AodMediaController", "operateTimeoutAction");
                this.this$0.setMediaPanelExpandedState(0, "operateTimeoutAction");
                break;
            case 2:
                if (!TextUtils.isEmpty(this.this$0.handlingKey) && (aodMediaControlPanel = this.this$0.player) != null) {
                    AodMediaController aodMediaController = this.this$0;
                    int curState = aodMediaController.aodMediaViewStateController.getCurState();
                    aodMediaController.aodMediaViewStateController.getClass();
                    if (curState == 1) {
                        aodMediaController.aodMediaViewStateController.cancelTransTo();
                        aodMediaController.aodMediaViewStateController.setCurState(0);
                        aodMediaController.aodMediaViewStateController.transitionTo(aodMediaControlPanel, curState, 0);
                        AodMediaStatisticUtil.setAodMediaCardExpandTime(false, aodMediaController.context);
                        break;
                    }
                }
                break;
            case 3:
                this.this$0.setMediaPanelExpandedState(1, "requestAodExpandedFromClickAction", true);
                break;
            default:
                if (!TextUtils.isEmpty(this.this$0.handlingKey) && (aodMediaControlPanel2 = this.this$0.player) != null) {
                    AodMediaController aodMediaController2 = this.this$0;
                    int curState2 = aodMediaController2.aodMediaViewStateController.getCurState();
                    aodMediaController2.aodMediaViewStateController.getClass();
                    if (curState2 != 1) {
                        aodMediaController2.aodMediaViewStateController.cancelTransTo();
                        aodMediaController2.aodMediaViewStateController.setCurState(1);
                        aodMediaController2.aodMediaViewStateController.transitionTo(aodMediaControlPanel2, curState2, 1);
                        AodMediaStatisticUtil.setAodMediaCardExpandTime(true, aodMediaController2.context);
                        break;
                    }
                }
                break;
        }
    }
}
