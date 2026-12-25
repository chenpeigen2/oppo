package com.oplus.systemui.statusbar.notification.power;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LowBatteryUiController {
    public static volatile LowBatteryUiController sInstance;
    public LowBatteryDialog mLowBatteryDialogOnMainDisplay;
    public LowBatteryDialog mLowBatteryDialogOnSecondDisplay;

    public static LowBatteryUiController getInstance() {
        if (sInstance == null) {
            synchronized (LowBatteryUiController.class) {
                try {
                    if (sInstance == null) {
                        LowBatteryUiController lowBatteryUiController = new LowBatteryUiController();
                        lowBatteryUiController.mLowBatteryDialogOnMainDisplay = null;
                        lowBatteryUiController.mLowBatteryDialogOnSecondDisplay = null;
                        sInstance = lowBatteryUiController;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void dismissAll() {
        LowBatteryDialog lowBatteryDialog = this.mLowBatteryDialogOnMainDisplay;
        if (lowBatteryDialog != null && lowBatteryDialog.isShowing()) {
            this.mLowBatteryDialogOnMainDisplay.dismiss();
        }
        this.mLowBatteryDialogOnMainDisplay = null;
        dismissBatteryWarningOnSecondDisplay();
    }

    public final void dismissBatteryWarningOnSecondDisplay() {
        LowBatteryDialog lowBatteryDialog = this.mLowBatteryDialogOnSecondDisplay;
        if (lowBatteryDialog != null && lowBatteryDialog.isShowing()) {
            this.mLowBatteryDialogOnSecondDisplay.dismiss();
        }
        this.mLowBatteryDialogOnSecondDisplay = null;
    }
}
