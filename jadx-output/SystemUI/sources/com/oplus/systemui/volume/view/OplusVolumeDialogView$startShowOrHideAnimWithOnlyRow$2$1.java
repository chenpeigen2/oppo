package com.oplus.systemui.volume.view;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.volume.utils.OplusVolumeFrameRateUtilKt;
import com.oplus.systemui.volume.utils.VolumeAnimUtil;
import com.oplus.systemui.volume.utils.VolumePropertyAnimationUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1 implements Runnable {
    public /* synthetic */ View $it;
    public /* synthetic */ int $reason;
    public /* synthetic */ OplusVolumeRow $row;
    public /* synthetic */ Long $sideEnterGeneration;
    public /* synthetic */ boolean $toShow;
    public /* synthetic */ float $translationX;
    public /* synthetic */ OplusVolumeDialogView this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ View $it;
        public /* synthetic */ OplusVolumeRow $row;
        public /* synthetic */ boolean $toShow;
        public /* synthetic */ OplusVolumeDialogView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mIsRowParentAnimRunning = true;
            this.$row.setTouchable(this.$toShow);
            OplusVolumeFrameRateUtilKt.startFrameRateElevate(this.$it, 20501);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ View $it;
        public /* synthetic */ OplusVolumeRow $row;
        public /* synthetic */ Long $sideEnterGeneration;
        public /* synthetic */ boolean $toShow;
        public /* synthetic */ OplusVolumeDialogView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mIsRowParentAnimRunning = false;
            this.$row.setTouchable(true);
            OplusVolumeFrameRateUtilKt.endFrameRateElevate(this.$it, 20501);
            if (this.$toShow) {
                this.this$0.notifySideEnterAnimationEnded(this.$sideEnterGeneration);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.volumeBgBlurRuntime.bindRow(this.$row);
        VolumePropertyAnimationUtil.setPivotYBottom(this.$it);
        OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
        View view = this.$it;
        boolean z = this.$toShow;
        long j = z ? VolumeAnimUtil.DURATION_ONE_ROW_SHOW : VolumeAnimUtil.DURATION_ROW_HIDE;
        float f = this.$translationX;
        int i = this.$reason;
        OplusVolumeRow oplusVolumeRow = this.$row;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = oplusVolumeDialogView;
        anonymousClass1.$row = oplusVolumeRow;
        anonymousClass1.$toShow = z;
        anonymousClass1.$it = view;
        VarHandle.storeStoreFence();
        Long l = this.$sideEnterGeneration;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = oplusVolumeDialogView;
        anonymousClass2.$row = oplusVolumeRow;
        anonymousClass2.$it = view;
        anonymousClass2.$toShow = z;
        anonymousClass2.$sideEnterGeneration = l;
        VarHandle.storeStoreFence();
        oplusVolumeDialogView.doShowOrHideAnimate(view, j, 0L, f, z, i, anonymousClass1, anonymousClass2, true);
        ViewGroup mVerticalRowIconParent = this.this$0.getMVerticalRowIconParent();
        if (mVerticalRowIconParent != null) {
            OplusVolumeDialogView oplusVolumeDialogView2 = this.this$0;
            boolean z2 = this.$toShow;
            float f2 = this.$translationX;
            int i2 = this.$reason;
            VolumePropertyAnimationUtil.setPivotYTop(mVerticalRowIconParent);
            long j2 = z2 ? VolumeAnimUtil.DURATION_ONE_ROW_SHOW : VolumeAnimUtil.DURATION_ROW_HIDE;
            OplusVolumeDialogView$showOrHideAnimation$1$3$1$1 oplusVolumeDialogView$showOrHideAnimation$1$3$1$1 = new OplusVolumeDialogView$showOrHideAnimation$1$3$1$1(1);
            oplusVolumeDialogView$showOrHideAnimation$1$3$1$1.$toShow = z2;
            oplusVolumeDialogView$showOrHideAnimation$1$3$1$1.$row = oplusVolumeDialogView2;
            VarHandle.storeStoreFence();
            oplusVolumeDialogView2.doShowOrHideAnimate(mVerticalRowIconParent, j2, 0L, f2, z2, i2, null, oplusVolumeDialogView$showOrHideAnimation$1$3$1$1, false);
        }
    }
}
