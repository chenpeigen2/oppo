package com.android.systemui.accessibility.hearingaid;

import android.content.Intent;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ HearingDevicesDialogDelegate f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ View f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strFlattenToString;
        SystemUIDialog systemUIDialog;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        Intent intent = this.f$1;
        View view2 = this.f$2;
        DialogTransitionAnimator dialogTransitionAnimator = hearingDevicesDialogDelegate.mDialogTransitionAnimator;
        if (intent.getComponent() != null) {
            strFlattenToString = intent.getComponent().flattenToString();
        } else {
            strFlattenToString = intent.getPackage() + "/" + intent.getAction();
        }
        hearingDevicesDialogDelegate.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_RELATED_TOOL_CLICK, hearingDevicesDialogDelegate.mLaunchSourceId, strFlattenToString);
        dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(view2);
        if (controllerCreateActivityTransitionController == null && (systemUIDialog = hearingDevicesDialogDelegate.mDialog) != null) {
            systemUIDialog.dismiss();
        }
        hearingDevicesDialogDelegate.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0, controllerCreateActivityTransitionController);
    }
}
