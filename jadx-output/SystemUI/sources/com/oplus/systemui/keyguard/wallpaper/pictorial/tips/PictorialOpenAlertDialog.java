package com.oplus.systemui.keyguard.wallpaper.pictorial.tips;

import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PictorialOpenAlertDialog {
    public static final Companion Companion = new Companion();
    private static final String KEY_PICTORIAL_AUTO_PLAY_ALERT_DIALOG = "KEY_PICTORIAL_AUTO_PLAY_ALERT_DIALOG";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void tryShow(Context context, ConfigurationController configurationController) {
        MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
        if (companion.getSystemIntValue(context, KEY_PICTORIAL_AUTO_PLAY_ALERT_DIALOG, 0, -2) == 0) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
            if (keyguardUpdateMonitor != null ? keyguardUpdateMonitor.mDeviceProvisioned : false) {
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(context), R.style.COUIAlertDialog_BottomWarning);
                cOUIAlertDialogBuilder.setTitle((CharSequence) context.getString(R.string.kgd_pictorial_application_open_alert));
                cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) PictorialOpenAlertDialog$show$1.INSTANCE);
                AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
                PictorialOpenAlertDialog$show$configurationCallback$1 pictorialOpenAlertDialog$show$configurationCallback$1 = new PictorialOpenAlertDialog$show$configurationCallback$1();
                pictorialOpenAlertDialog$show$configurationCallback$1.$dialog = alertDialogCreate;
                VarHandle.storeStoreFence();
                configurationController.addCallback(pictorialOpenAlertDialog$show$configurationCallback$1);
                PictorialOpenAlertDialog$show$2 pictorialOpenAlertDialog$show$2 = new PictorialOpenAlertDialog$show$2();
                pictorialOpenAlertDialog$show$2.$configurationController = configurationController;
                pictorialOpenAlertDialog$show$2.$configurationCallback = pictorialOpenAlertDialog$show$configurationCallback$1;
                VarHandle.storeStoreFence();
                alertDialogCreate.setOnDismissListener(pictorialOpenAlertDialog$show$2);
                Window window = alertDialogCreate.getWindow();
                if (window != null) {
                    window.setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
                }
                alertDialogCreate.setCancelable(false);
                alertDialogCreate.show();
                cOUIAlertDialogBuilder.updateViewAfterShown();
                companion.setSystemIntValue(context, KEY_PICTORIAL_AUTO_PLAY_ALERT_DIALOG, 1, -2);
            }
        }
    }
}
