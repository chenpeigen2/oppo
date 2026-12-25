package com.android.systemui.accessibility.hearingaid;

import android.app.Dialog;
import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import java.util.concurrent.ExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ HearingDevicesDialogManager f$0;
    public /* synthetic */ CallbackToFutureAdapter.SafeFuture f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Expandable f$3;

    @Override // java.lang.Runnable
    public final void run() {
        DialogTransitionAnimator.Controller controllerDialogTransitionController;
        HearingDevicesDialogManager hearingDevicesDialogManager = this.f$0;
        CallbackToFutureAdapter.SafeFuture safeFuture = this.f$1;
        int i = this.f$2;
        Expandable expandable = this.f$3;
        try {
            hearingDevicesDialogManager.mDialog = hearingDevicesDialogManager.mDialogFactory.create(!((Boolean) safeFuture.get()).booleanValue(), i).createDialog();
            if (expandable == null || (controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "hearing_devices_tile"))) == null) {
                hearingDevicesDialogManager.mDialog.show();
            } else {
                TransitionAnimator.Companion.getClass();
                hearingDevicesDialogManager.mDialogTransitionAnimator.show((Dialog) hearingDevicesDialogManager.mDialog, controllerDialogTransitionController, true);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("HearingDevicesDialogManager", "Exception occurs while running pairedHearingDeviceCheckTask", e);
        }
    }
}
