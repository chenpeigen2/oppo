package com.oplus.systemui.keyguard.data.quickaffordance.utils;

import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchManager;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAffordanceStatusSync$launcherSwitchObserver$1 implements OplusAppSwitchManager.OnAppSwitchObserver {
    public /* synthetic */ OplusAffordanceStatusSync this$0;

    public final void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        KgdLogUtil.i("OplusAffordanceStatusSync", "onActivityEnter , oplusAppEnterInfo : " + oplusAppEnterInfo);
        this.this$0.quickAccessWalletController.updateWalletPreference();
        this.this$0.quickAccessWalletController.queryWalletCards(this.this$0.mWalletCardRetriever, 1);
        ControlsListingController controlsListingControllerOrElse = this.this$0.controlsComponent.getControlsListingController().orElse(null);
        if (controlsListingControllerOrElse != null) {
            ((ControlsListingControllerImpl) controlsListingControllerOrElse).addCallback(this.this$0.mCallback);
        }
    }

    public final void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
        KgdLogUtil.i("OplusAffordanceStatusSync", "onActivityExit , oplusAppExitInfo : " + oplusAppExitInfo);
        ControlsListingController controlsListingControllerOrElse = this.this$0.controlsComponent.getControlsListingController().orElse(null);
        if (controlsListingControllerOrElse != null) {
            ((ControlsListingControllerImpl) controlsListingControllerOrElse).removeCallback(this.this$0.mCallback);
        }
    }

    public final void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
    }

    public final void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
    }
}
