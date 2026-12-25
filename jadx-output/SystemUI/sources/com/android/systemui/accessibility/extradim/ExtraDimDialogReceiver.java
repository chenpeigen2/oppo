package com.android.systemui.accessibility.extradim;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ExtraDimDialogReceiver extends BroadcastReceiver {
    public static final String ACTION = "com.android.systemui.action.LAUNCH_REMOVE_EXTRA_DIM_DIALOG";
    public static final Companion Companion = new Companion();
    private final ExtraDimDialogManager extraDimDialogManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ExtraDimDialogReceiver(ExtraDimDialogManager extraDimDialogManager) {
        this.extraDimDialogManager = extraDimDialogManager;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context.getResources().getBoolean(R.bool.config_lowPowerStandbyEnabledByDefault) && ACTION.equals(intent.getAction())) {
            this.extraDimDialogManager.dismissKeyguardIfNeededAndShowDialog(null);
        }
    }
}
