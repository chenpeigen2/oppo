package com.android.systemui.accessibility.hearingaid;

import android.content.DialogInterface;
import android.content.Intent;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda2 implements DialogInterface.OnClickListener {
    public /* synthetic */ HearingDevicesDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        SystemUIDialog systemUIDialog;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog2 = this.f$1;
        hearingDevicesDialogDelegate.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_SETTINGS_CLICK, hearingDevicesDialogDelegate.mLaunchSourceId);
        Intent intent = new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS").putExtra("android.intent.extra.COMPONENT_NAME", AccessibilityShortcutController.ACCESSIBILITY_HEARING_AIDS_COMPONENT_NAME.flattenToString()).setPackage(hearingDevicesDialogDelegate.mQSSettingsPackageRepository.getSettingsPackageName());
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = hearingDevicesDialogDelegate.mDialogTransitionAnimator.createActivityTransitionController(systemUIDialog2);
        if (controllerCreateActivityTransitionController == null && (systemUIDialog = hearingDevicesDialogDelegate.mDialog) != null) {
            systemUIDialog.dismiss();
        }
        hearingDevicesDialogDelegate.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0, controllerCreateActivityTransitionController);
    }
}
