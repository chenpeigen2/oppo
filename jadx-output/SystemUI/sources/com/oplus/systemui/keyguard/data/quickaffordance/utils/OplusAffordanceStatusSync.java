package com.oplus.systemui.keyguard.data.quickaffordance.utils;

import android.content.Context;
import android.provider.Settings;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.util.Log;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.oplus.app.OplusAppSwitchManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAffordanceStatusSync {
    public static final Companion Companion = new Companion();
    private static final String OPLUS_HOME_CONTROLLER_ENABLE_STATE = "oplus_home_controller_enable_state";
    private static final String OPLUS_WALLET_ENABLE_STATE = "oplus_wallet_enable_state";
    private static final String TAG = "OplusAffordanceStatusSync";
    private final Context context;
    private final ControlsComponent controlsComponent;
    public boolean hasPanels;
    private final OplusAppSwitchManager.OnAppSwitchObserver launcherSwitchObserver;
    private final ControlsListingController.ControlsListingCallback mCallback;
    public boolean mHasCard;
    private final QuickAccessWalletClient.OnWalletCardsRetrievedCallback mWalletCardRetriever;
    private final QuickAccessWalletController quickAccessWalletController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusAffordanceStatusSync(Context context, QuickAccessWalletController quickAccessWalletController, ControlsComponent controlsComponent) {
        this.context = context;
        this.quickAccessWalletController = quickAccessWalletController;
        this.controlsComponent = controlsComponent;
        OplusAffordanceStatusSync$mWalletCardRetriever$1 oplusAffordanceStatusSync$mWalletCardRetriever$1 = new OplusAffordanceStatusSync$mWalletCardRetriever$1();
        oplusAffordanceStatusSync$mWalletCardRetriever$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWalletCardRetriever = oplusAffordanceStatusSync$mWalletCardRetriever$1;
        OplusAffordanceStatusSync$mCallback$1 oplusAffordanceStatusSync$mCallback$1 = new OplusAffordanceStatusSync$mCallback$1();
        oplusAffordanceStatusSync$mCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = oplusAffordanceStatusSync$mCallback$1;
        OplusAffordanceStatusSync$launcherSwitchObserver$1 oplusAffordanceStatusSync$launcherSwitchObserver$1 = new OplusAffordanceStatusSync$launcherSwitchObserver$1();
        oplusAffordanceStatusSync$launcherSwitchObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.launcherSwitchObserver = oplusAffordanceStatusSync$launcherSwitchObserver$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static final void access$updateHomeControl(OplusAffordanceStatusSync oplusAffordanceStatusSync) {
        ControlsComponent controlsComponent = oplusAffordanceStatusSync.controlsComponent;
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        if (controlsComponent.getVisibility() != ControlsComponent.Visibility.AVAILABLE) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusAffordanceStatusSync-->shouldEnableHomeControl controlsComponent is not visibility, return false");
            }
        } else if (controlsComponent.featureEnabled) {
            if (controlsComponent.getControlsListingController().get().getCurrentServices().isEmpty()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusAffordanceStatusSync-->shouldEnableHomeControl mControlServices is not available, return false");
                }
            } else if (((Boolean) controlsComponent.getControlsController().map(OplusAffordanceStatusSync$shouldEnableHomeControl$1$hasFavorites$1.INSTANCE).orElse(Boolean.FALSE)).booleanValue() || oplusAffordanceStatusSync.hasPanels) {
                r3 = 1;
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusAffordanceStatusSync-->shouldEnableHomeControl has not favorites or has not panels, return false");
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusAffordanceStatusSync-->shouldEnableHomeControl mControlServices is not enabled, return false");
        }
        Settings.System.putInt(oplusAffordanceStatusSync.context.getContentResolver(), OPLUS_HOME_CONTROLLER_ENABLE_STATE, r3);
        KgdLogUtil.i(TAG, "updateHomeControl enable " + ((boolean) r3));
    }

    public static final void access$updateWallet(OplusAffordanceStatusSync oplusAffordanceStatusSync) {
        QuickAccessWalletController quickAccessWalletController = oplusAffordanceStatusSync.quickAccessWalletController;
        if (quickAccessWalletController != null) {
            OlockStateUtil$$ExternalSyntheticOutline0.m("updateWallet isWalletEnabled ", " HasCard ", TAG, quickAccessWalletController.mWalletEnabled, oplusAffordanceStatusSync.mHasCard);
            QuickAccessWalletController quickAccessWalletController2 = oplusAffordanceStatusSync.quickAccessWalletController;
            Settings.System.putInt(oplusAffordanceStatusSync.context.getContentResolver(), OPLUS_WALLET_ENABLE_STATE, (quickAccessWalletController2 != null && quickAccessWalletController2.mWalletEnabled && oplusAffordanceStatusSync.mHasCard) ? 1 : 0);
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final void init() {
        KgdLogUtil.i(TAG, "init quickAccessWalletController " + this.quickAccessWalletController + " controlsComponent " + this.controlsComponent);
        AppSwitchManager.INSTANCE.registerSwitchObserver(this.context, this.launcherSwitchObserver);
    }
}
