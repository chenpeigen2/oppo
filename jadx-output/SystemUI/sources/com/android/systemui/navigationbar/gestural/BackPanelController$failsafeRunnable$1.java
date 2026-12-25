package com.android.systemui.navigationbar.gestural;

import com.android.systemui.navigationbar.gestural.BackPanelController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BackPanelController$failsafeRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BackPanelController this$0;

    public /* synthetic */ BackPanelController$failsafeRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.updateArrowState(BackPanelController.GestureState.GONE, true);
                break;
            case 1:
                this.this$0.updateRestingArrowDimens();
                BackPanel backPanel = (BackPanel) this.this$0.mView;
                if (!backPanel.addAnimationEndListener(backPanel.getBackgroundAlpha(), this.this$0.onEndSetGoneStateListener)) {
                    this.this$0.scheduleFailsafe();
                    break;
                }
                break;
            case 2:
                this.this$0.updateArrowState(BackPanelController.GestureState.COMMITTED, false);
                break;
            case 3:
                this.this$0.cancelFailsafe();
                this.this$0.updateArrowState(BackPanelController.GestureState.GONE, false);
                break;
            case 4:
                this.this$0.updateArrowState(BackPanelController.GestureState.FLUNG, false);
                break;
            case 5:
                this.this$0.updateArrowState(BackPanelController.GestureState.COMMITTED, false);
                break;
            default:
                ((BackPanel) this.this$0.mView).popScale(2.0f);
                break;
        }
    }
}
