package com.oplus.systemui.volume.view;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.volume.utils.VolumeAnimUtil;
import com.oplus.systemui.volume.utils.VolumePropertyAnimationUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeDialogView$showOrHideAnimation$1$3 implements Runnable {
    public /* synthetic */ int $index;
    public /* synthetic */ boolean $isRight;
    public /* synthetic */ int $lastAnimatedRowIndex;
    public /* synthetic */ int $reason;
    public /* synthetic */ Long $sideEnterGeneration;
    public /* synthetic */ boolean $toShow;
    public /* synthetic */ float $translationX;
    public /* synthetic */ ArrayList $visChild;
    public /* synthetic */ int $visChildCount;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup mVerticalRowIconParent;
        int i = 0;
        while (true) {
            if (i >= this.$visChildCount) {
                return;
            }
            boolean z = this.$toShow;
            long j = ((!(z && this.$isRight) && (z || this.$isRight)) ? (r3 - 1) - i : i) * 12;
            OplusVolumeRow oplusVolumeRow = (OplusVolumeRow) this.$visChild.get(i);
            View view = oplusVolumeRow.getView();
            if (view != null) {
                OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
                boolean z2 = this.$toShow;
                float f = this.$translationX;
                int i2 = this.$reason;
                int i3 = this.$lastAnimatedRowIndex;
                Long l = this.$sideEnterGeneration;
                oplusVolumeDialogView.volumeBgBlurRuntime.bindRow(oplusVolumeRow);
                VolumePropertyAnimationUtil.setPivotYBottom(view);
                long j2 = z2 ? VolumeAnimUtil.DURATION_MULT_ROWS_SHOW : VolumeAnimUtil.DURATION_ROW_HIDE;
                OplusVolumeDialogView$showOrHideAnimation$1$3$1$1 oplusVolumeDialogView$showOrHideAnimation$1$3$1$1 = new OplusVolumeDialogView$showOrHideAnimation$1$3$1$1(0);
                oplusVolumeDialogView$showOrHideAnimation$1$3$1$1.$row = oplusVolumeRow;
                oplusVolumeDialogView$showOrHideAnimation$1$3$1$1.$toShow = z2;
                VarHandle.storeStoreFence();
                OplusVolumeDialogView$showOrHideAnimation$1$3$1$2 oplusVolumeDialogView$showOrHideAnimation$1$3$1$2 = new OplusVolumeDialogView$showOrHideAnimation$1$3$1$2();
                oplusVolumeDialogView$showOrHideAnimation$1$3$1$2.$row = oplusVolumeRow;
                oplusVolumeDialogView$showOrHideAnimation$1$3$1$2.$toShow = z2;
                oplusVolumeDialogView$showOrHideAnimation$1$3$1$2.$i = i;
                oplusVolumeDialogView$showOrHideAnimation$1$3$1$2.$lastAnimatedRowIndex = i3;
                oplusVolumeDialogView$showOrHideAnimation$1$3$1$2.this$0 = oplusVolumeDialogView;
                oplusVolumeDialogView$showOrHideAnimation$1$3$1$2.$sideEnterGeneration = l;
                VarHandle.storeStoreFence();
                oplusVolumeDialogView.doShowOrHideAnimate(view, j2, j, f, z2, i2, oplusVolumeDialogView$showOrHideAnimation$1$3$1$1, oplusVolumeDialogView$showOrHideAnimation$1$3$1$2, true);
            }
            if (i == this.$index && (mVerticalRowIconParent = this.this$0.getMVerticalRowIconParent()) != null) {
                OplusVolumeDialogView oplusVolumeDialogView2 = this.this$0;
                boolean z3 = this.$toShow;
                float f2 = this.$translationX;
                int i4 = this.$reason;
                VolumePropertyAnimationUtil.setPivotYTop(mVerticalRowIconParent);
                long j3 = z3 ? VolumeAnimUtil.DURATION_MULT_ROWS_SHOW : VolumeAnimUtil.DURATION_ROW_HIDE;
                OplusVolumeDialogView$showOrHideAnimation$1$3$2$1 oplusVolumeDialogView$showOrHideAnimation$1$3$2$1 = new OplusVolumeDialogView$showOrHideAnimation$1$3$2$1(0);
                oplusVolumeDialogView$showOrHideAnimation$1$3$2$1.this$0 = oplusVolumeDialogView2;
                oplusVolumeDialogView$showOrHideAnimation$1$3$2$1.$it = mVerticalRowIconParent;
                VarHandle.storeStoreFence();
                OplusVolumeDialogView$showOrHideAnimation$1$3$2$2 oplusVolumeDialogView$showOrHideAnimation$1$3$2$2 = new OplusVolumeDialogView$showOrHideAnimation$1$3$2$2();
                oplusVolumeDialogView$showOrHideAnimation$1$3$2$2.$toShow = z3;
                oplusVolumeDialogView$showOrHideAnimation$1$3$2$2.this$0 = oplusVolumeDialogView2;
                oplusVolumeDialogView$showOrHideAnimation$1$3$2$2.$it = mVerticalRowIconParent;
                VarHandle.storeStoreFence();
                oplusVolumeDialogView2.doShowOrHideAnimate(mVerticalRowIconParent, j3, j, f2, z3, i4, oplusVolumeDialogView$showOrHideAnimation$1$3$2$1, oplusVolumeDialogView$showOrHideAnimation$1$3$2$2, false);
            }
            i++;
        }
    }
}
