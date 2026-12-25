package com.oplus.systemui.oplusstatusbar.sensorprivacy;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Html;
import android.util.Log;
import android.view.OplusBaseLayoutParamsAddon;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.systemui.navigationbar.gesture.subdisplay.ConfigurationOnSubDisplay;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSensorUseDialog {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSensorUseDialog";
    private final DialogInterface.OnClickListener clickListener;
    private final DialogInterface.OnDismissListener dismissListener;
    private final AlertDialog mDialog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.oplusstatusbar.sensorprivacy.OplusSensorUseDialog$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusSensorUseDialog this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.dismissListener.onDismiss(this.this$0.mDialog);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusSensorUseDialog(Context context, int i, DialogInterface.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
        this.clickListener = onClickListener;
        this.dismissListener = onDismissListener;
        COUIThemeOverlay.getInstance().applyThemeOverlays(context);
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(context, R.style.COUIAlertDialog_Center).create();
        this.mDialog = alertDialogCreate;
        SystemUIDialog.applyFlags(alertDialogCreate, true);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIDialog.registerDismissListener(alertDialogCreate, anonymousClass1);
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.addFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        }
        Window window2 = alertDialogCreate.getWindow();
        if (window2 != null) {
            window2.addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        }
        alertDialogCreate.setTitle(i != 1 ? i != 2 ? i != Integer.MAX_VALUE ? 0 : R.string.sensor_privacy_start_use_mic_camera_dialog_title : R.string.oplus_sensor_privacy_start_use_camera_dialog_title : R.string.sensor_privacy_start_use_mic_dialog_title);
        alertDialogCreate.setMessage(Html.fromHtml(context.getString(i != 1 ? i != 2 ? i != Integer.MAX_VALUE ? 0 : R.string.sensor_privacy_start_use_mic_camera_dialog_content : R.string.oplus_sensor_privacy_start_use_camera_dialog_content : R.string.sensor_privacy_start_use_mic_dialog_content), 0));
        alertDialogCreate.mAlert.setButton(-1, context.getString(R.string.oplus_sensor_privacy_start_use_dialog_turn_on_button), onClickListener, null);
        alertDialogCreate.mAlert.setButton(-2, context.getString(R.string.oplus_cancel), onClickListener, null);
        ConfigurationOnSubDisplay companion = ConfigurationOnSubDisplay.Companion.getInstance(context);
        int displayId = context.getDisplayId();
        companion.getClass();
        if (ConfigurationOnSubDisplay.isSubDisplayId(displayId)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "OplusSensorUseDialog-->setDialogAttributes for sub display");
            }
            setDialogAttributes(alertDialogCreate);
        }
        alertDialogCreate.setCancelable(false);
    }

    private final void setDialogAttributes(AlertDialog alertDialog) {
        WindowManager.LayoutParams attributes;
        Window window = alertDialog.getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        OplusBaseLayoutParamsAddon.setOplusFlags(attributes, 4);
        Window window2 = alertDialog.getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
    }

    public final AlertDialog getDialog() {
        return this.mDialog;
    }
}
