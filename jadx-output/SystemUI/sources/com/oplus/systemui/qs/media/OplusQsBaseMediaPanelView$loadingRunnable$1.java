package com.oplus.systemui.qs.media;

import android.os.Handler;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.coui.appcompat.COUIMaterialStateManager;
import com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQsBaseMediaPanelView$loadingRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsBaseMediaPanelView this$0;

    public /* synthetic */ OplusQsBaseMediaPanelView$loadingRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusNotificationLogger.logMediaPanel("OplusQsBaseMediaPanelView", "loading animation start");
                OplusQsPlayPauseButton playOrPauseBtn = this.this$0.getPlayOrPauseBtn();
                if (playOrPauseBtn != null) {
                    playOrPauseBtn.setVisibility(4);
                }
                OplusDotProgressBar oplusDotProgressBar = this.this$0.dotLoading;
                if (oplusDotProgressBar != null) {
                    oplusDotProgressBar.setVisibility(0);
                }
                OplusDotProgressBar oplusDotProgressBar2 = this.this$0.dotLoading;
                if (oplusDotProgressBar2 != null) {
                    oplusDotProgressBar2.startAnimation();
                    break;
                }
                break;
            case 1:
                OplusNotificationLogger.logMediaPanel("OplusQsBaseMediaPanelView", "cancelSuppressSelectPlayingOnes suppressPkg=" + this.this$0.supressPackageName);
                this.this$0.clearSuppressSelectPlayingOnes();
                break;
            case 2:
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView = this.this$0;
                COUIMaterialStateManager.INSTANCE.getClass();
                oplusQsBaseMediaPanelView.enableStrokeLight = COUIMaterialStateManager.MATERIAL_STROKE_ENABLE;
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView2 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("assign from availability listener, value=", "OplusQsBaseMediaPanelView-->", "SystemUi--QuickSettings", oplusQsBaseMediaPanelView2.enableStrokeLight);
                }
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView3 = this.this$0;
                oplusQsBaseMediaPanelView3.refreshMultiLightEffect("spotLightEffectAvailable =" + oplusQsBaseMediaPanelView3.enableStrokeLight, false);
                this.this$0.onSpotLightEnableChanged();
                break;
            case 3:
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView4 = this.this$0;
                OplusQsBaseMediaPanelView.Companion companion = OplusQsBaseMediaPanelView.Companion;
                oplusQsBaseMediaPanelView4.bindOrResetMediaData("onFinishInflate", false);
                OplusQsMediaItemViewCache.INSTANCE.initContext(this.this$0.getContext());
                break;
            case 4:
                this.this$0.queryHistoryMediaData();
                Handler handler = this.this$0.handler;
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView5 = this.this$0;
                OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$1 = new OplusQsBaseMediaPanelView$loadingRunnable$1(3);
                oplusQsBaseMediaPanelView$loadingRunnable$1.this$0 = oplusQsBaseMediaPanelView5;
                VarHandle.storeStoreFence();
                handler.post(oplusQsBaseMediaPanelView$loadingRunnable$1);
                break;
            case 5:
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView6 = this.this$0;
                OplusQsBaseMediaPanelView.Companion companion2 = OplusQsBaseMediaPanelView.Companion;
                oplusQsBaseMediaPanelView6.bindOrResetMediaData("onMediaPlayerRemoveByPackage", false);
                break;
            case 6:
                this.this$0.queryHistoryMediaData();
                Handler handler2 = this.this$0.handler;
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView7 = this.this$0;
                OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$12 = new OplusQsBaseMediaPanelView$loadingRunnable$1(5);
                oplusQsBaseMediaPanelView$loadingRunnable$12.this$0 = oplusQsBaseMediaPanelView7;
                VarHandle.storeStoreFence();
                handler2.post(oplusQsBaseMediaPanelView$loadingRunnable$12);
                break;
            case 7:
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView8 = this.this$0;
                OplusQsBaseMediaPanelView.Companion companion3 = OplusQsBaseMediaPanelView.Companion;
                oplusQsBaseMediaPanelView8.resetCoverImg();
                break;
            case 8:
                OplusNotificationLogger.logMediaPanel("OplusQsBaseMediaPanelView", "loading animation stop");
                OplusQsPlayPauseButton playOrPauseBtn2 = this.this$0.getPlayOrPauseBtn();
                if (playOrPauseBtn2 != null) {
                    playOrPauseBtn2.setVisibility(0);
                }
                OplusDotProgressBar oplusDotProgressBar3 = this.this$0.dotLoading;
                if (oplusDotProgressBar3 != null) {
                    oplusDotProgressBar3.stopAnimation();
                }
                OplusDotProgressBar oplusDotProgressBar4 = this.this$0.dotLoading;
                if (oplusDotProgressBar4 != null) {
                    oplusDotProgressBar4.setVisibility(8);
                    break;
                }
                break;
            case 9:
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView9 = this.this$0;
                OplusQsBaseMediaPanelView.Companion companion4 = OplusQsBaseMediaPanelView.Companion;
                oplusQsBaseMediaPanelView9.bindOrResetMediaData("unBindMediaData", false);
                break;
            default:
                this.this$0.queryHistoryMediaData();
                Handler handler3 = this.this$0.handler;
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView10 = this.this$0;
                OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$13 = new OplusQsBaseMediaPanelView$loadingRunnable$1(9);
                oplusQsBaseMediaPanelView$loadingRunnable$13.this$0 = oplusQsBaseMediaPanelView10;
                VarHandle.storeStoreFence();
                handler3.post(oplusQsBaseMediaPanelView$loadingRunnable$13);
                break;
        }
    }
}
