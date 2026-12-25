package com.android.systemui.ambient.statusbar.ui;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda5 implements IndividualSensorPrivacyController.Callback {
    public /* synthetic */ AmbientStatusBarViewController f$0;

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) throws Resources.NotFoundException {
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) ambientStatusBarViewController.mSensorPrivacyController;
        boolean zIsSensorBlocked = individualSensorPrivacyControllerImpl.isSensorBlocked(1);
        ambientStatusBarViewController.showIcon(3, R.string.camera_blocked_dream_overlay_content_description, individualSensorPrivacyControllerImpl.isSensorBlocked(2));
        ambientStatusBarViewController.showIcon(4, R.string.microphone_blocked_dream_overlay_content_description, zIsSensorBlocked);
    }
}
