package com.oplus.systemui.volume.view;

import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusVolumeDialogView$showOrHideAnimation$1$3$1$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $row;
    public /* synthetic */ boolean $toShow;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((OplusVolumeRow) this.$row).setTouchable(this.$toShow);
                break;
            default:
                if (!this.$toShow) {
                    OplusVolumeDialogView oplusVolumeDialogView = (OplusVolumeDialogView) this.$row;
                    oplusVolumeDialogView.endGfxSceneIfActive(oplusVolumeDialogView.getNewContext(), HierarchySnapshot.CHANGED_INSETS);
                    break;
                }
                break;
        }
    }
}
