package com.android.systemui.qs.tiles;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiSource;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordTile$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenRecordTile f$0;

    public /* synthetic */ ScreenRecordTile$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScreenRecordTile screenRecordTile = this.f$0;
        switch (i) {
            case 0:
                ActivityStarter activityStarter = screenRecordTile.mActivityStarter;
                ScreenRecordTile$$ExternalSyntheticLambda0 screenRecordTile$$ExternalSyntheticLambda0 = new ScreenRecordTile$$ExternalSyntheticLambda0(2);
                screenRecordTile$$ExternalSyntheticLambda0.f$0 = screenRecordTile;
                VarHandle.storeStoreFence();
                activityStarter.executeRunnableDismissingKeyguard(screenRecordTile$$ExternalSyntheticLambda0, null, true, true, false);
                break;
            case 1:
                screenRecordTile.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
                ((PanelInteractorImpl) screenRecordTile.mPanelInteractor).collapsePanels();
                break;
            default:
                screenRecordTile.mScreenCaptureUiInteractor.show(new ScreenCaptureUiParameters.Record((ScreenCaptureUiParameters.Record.LargeScreenCaptureUiParameters) null), ScreenCaptureUiSource.QUICK_SETTINGS_TILE);
                break;
        }
    }
}
