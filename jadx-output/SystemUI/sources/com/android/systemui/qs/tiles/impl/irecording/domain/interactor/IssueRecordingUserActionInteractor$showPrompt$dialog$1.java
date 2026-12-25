package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import android.app.PendingIntent;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingUserActionInteractor$showPrompt$dialog$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IssueRecordingUserActionInteractor this$0;

    public /* synthetic */ IssueRecordingUserActionInteractor$showPrompt$dialog$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws PendingIntent.CanceledException {
        switch (this.$r8$classId) {
            case 0:
                IssueRecordingUserActionInteractor.access$startIssueRecordingService(this.this$0);
                this.this$0.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
                ((PanelInteractorImpl) this.this$0.panelInteractor).collapsePanels();
                break;
            case 1:
                IssueRecordingUserActionInteractor.access$sendStartIntent(this.this$0);
                break;
            default:
                this.this$0.sendStopIntent();
                break;
        }
    }
}
