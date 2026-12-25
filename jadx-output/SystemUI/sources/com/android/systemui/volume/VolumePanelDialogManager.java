package com.android.systemui.volume;

import android.content.Context;
import android.view.View;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.VolumePanelDialogDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VolumePanelDialogManager {
    public static final Companion Companion = new Companion();
    private static SystemUIDialog dialog;
    private final Context context;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final VolumePanelDialogDelegate.Factory volumPanelDialogDelegateFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SystemUIDialog getDialog() {
            return VolumePanelDialogManager.dialog;
        }

        public final void setDialog(SystemUIDialog systemUIDialog) {
            VolumePanelDialogManager.dialog = systemUIDialog;
        }
    }

    public VolumePanelDialogManager(Context context, DialogTransitionAnimator dialogTransitionAnimator, VolumePanelDialogDelegate.Factory factory) {
        this.context = context;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.volumPanelDialogDelegateFactory = factory;
    }

    public final void create(boolean z, View view) {
        SystemUIDialog systemUIDialog = dialog;
        if (systemUIDialog == null || !systemUIDialog.isShowing()) {
            LocalBluetoothManager localBluetoothManager = LocalBluetoothManager.getInstance(this.context);
            SystemUIDialog systemUIDialogCreateDialog = this.volumPanelDialogDelegateFactory.create(localBluetoothManager != null ? localBluetoothManager.getProfileManager() : null, z).createDialog();
            dialog = systemUIDialogCreateDialog;
            if (view != null) {
                DialogTransitionAnimator.showFromView$default(this.dialogTransitionAnimator, systemUIDialogCreateDialog, view, null, 4);
            } else {
                systemUIDialogCreateDialog.show();
            }
        }
    }
}
