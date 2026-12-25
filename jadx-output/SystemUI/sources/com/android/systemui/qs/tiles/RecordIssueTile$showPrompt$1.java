package com.android.systemui.qs.tiles;

import android.app.PendingIntent;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordIssueTile$showPrompt$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecordIssueTile this$0;

    public /* synthetic */ RecordIssueTile$showPrompt$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws PendingIntent.CanceledException {
        switch (this.$r8$classId) {
            case 0:
                if (!this.this$0.traceurConnection.getOnBound().isEmpty()) {
                    this.this$0.traceurConnection.doBind();
                }
                this.this$0.irsConnection.doBind();
                break;
            case 1:
                this.this$0.irsConnection.doUnBind();
                break;
            case 2:
                this.this$0.refreshState(null);
                break;
            case 3:
                RecordIssueTile.access$startIssueRecordingService(this.this$0);
                this.this$0.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
                ((PanelInteractorImpl) this.this$0.panelInteractor).collapsePanels();
                break;
            case 4:
                RecordIssueTile.access$sendStartIssueRecordingServiceIntent(this.this$0);
                break;
            default:
                this.this$0.sendStopIssueRecordingServiceIntent();
                break;
        }
    }
}
