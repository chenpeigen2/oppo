package com.oplus.systemui.volume.view;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.volume.VolumeListAdapter;
import com.oplus.systemui.volume.anim.PanelTransitionSession;
import com.oplus.systemui.volume.anim.VolumeItemAnimator;
import com.oplus.systemui.volume.utils.OplusVolumeFrameRateUtilKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeDialogView$showOrHideAnimation$1$3$2$1 implements Runnable {
    public /* synthetic */ Object $it;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusVolumeDialogView this$0;

    public /* synthetic */ OplusVolumeDialogView$showOrHideAnimation$1$3$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
                oplusVolumeDialogView.mIsRowParentAnimRunning = true;
                oplusVolumeDialogView.getVolumeInteractor().mIsMultiRowShowing = true;
                OplusVolumeFrameRateUtilKt.startFrameRateElevate((ViewGroup) this.$it, 20501);
                break;
            default:
                if (this.this$0.panelTransitionSession.getPhase() == PanelTransitionSession.Phase.EXPANDING) {
                    RecyclerView.ItemAnimator itemAnimator = ((RecyclerView) this.$it).getItemAnimator();
                    VolumeItemAnimator volumeItemAnimator = itemAnimator instanceof VolumeItemAnimator ? (VolumeItemAnimator) itemAnimator : null;
                    if (volumeItemAnimator != null && volumeItemAnimator.isPanelExpandRunning()) {
                        this.this$0.watchPanelExpandCompletion();
                        break;
                    } else if (volumeItemAnimator != null && volumeItemAnimator.hasPanelExpandStarted()) {
                        this.this$0.panelTransitionSession.markExpandCompleted();
                        VolumeListAdapter volumeListAdapter = this.this$0.getVolumeListAdapter();
                        if (volumeListAdapter != null && volumeListAdapter.pendingMediaRefresh) {
                            volumeListAdapter.pendingMediaRefresh = false;
                            volumeListAdapter.switchToDataSourcePanel(true);
                            break;
                        }
                    } else {
                        this.this$0.watchPanelExpandCompletion();
                        break;
                    }
                }
                break;
        }
    }
}
