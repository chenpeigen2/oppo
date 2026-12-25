package com.oplus.systemui.volume.view;

import android.view.Window;
import com.oplus.systemui.volume.VolumeListAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeDialogView$startHideAnimWhenExpanded$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OplusVolumeDialogView$startHideAnimWhenExpanded$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        switch (this.$r8$classId) {
            case 0:
                VolumeListAdapter volumeListAdapter = ((OplusVolumeDialogView) this.this$0).getVolumeListAdapter();
                if (volumeListAdapter != null) {
                    VolumeListAdapter.Companion companion = VolumeListAdapter.Companion;
                    volumeListAdapter.clearPanel(null);
                    break;
                }
                break;
            case 1:
                if (((OplusVolumeDialogView) this.this$0).isSliderShowing()) {
                    OplusVolumeDialogView.access$refreshVolumeBlurLight((OplusVolumeDialogView) this.this$0);
                    break;
                }
                break;
            case 2:
                if (((OplusVolumeDialogView) this.this$0).isSliderShowing()) {
                    OplusVolumeDialogView.access$refreshVolumeSpotLight((OplusVolumeDialogView) this.this$0);
                    break;
                }
                break;
            case 3:
                if (((OplusVolumeDialogView) this.this$0).getVolumeInteractor().mExpanded && (window = ((OplusVolumeDialogView) this.this$0).mWindow) != null) {
                    window.addFlags(131072);
                    window.clearFlags(8);
                    break;
                }
                break;
            default:
                ((Runnable) this.this$0).run();
                break;
        }
    }
}
