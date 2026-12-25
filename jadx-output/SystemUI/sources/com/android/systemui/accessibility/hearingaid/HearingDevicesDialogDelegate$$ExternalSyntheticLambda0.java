package com.android.systemui.accessibility.hearingaid;

import android.content.Intent;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ HearingDevicesDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SystemUIDialog systemUIDialog;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog2 = this.f$1;
        hearingDevicesDialogDelegate.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_PAIR, hearingDevicesDialogDelegate.mLaunchSourceId);
        Intent intent = new Intent("android.settings.HEARING_DEVICES_PAIRING_SETTINGS").setPackage(hearingDevicesDialogDelegate.mQSSettingsPackageRepository.getSettingsPackageName());
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = hearingDevicesDialogDelegate.mDialogTransitionAnimator.createActivityTransitionController(systemUIDialog2);
        if (controllerCreateActivityTransitionController == null && (systemUIDialog = hearingDevicesDialogDelegate.mDialog) != null) {
            systemUIDialog.dismiss();
        }
        hearingDevicesDialogDelegate.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0, controllerCreateActivityTransitionController);
    }
}
