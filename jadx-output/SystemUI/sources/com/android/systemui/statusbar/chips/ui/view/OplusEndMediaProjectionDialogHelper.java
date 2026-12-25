package com.android.systemui.statusbar.chips.ui.view;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusEndMediaProjectionDialogHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusEndMediaProjectionDialogHelper";
    private COUIAlertDialogBuilder alertDialogBuilder;
    private AlertDialog dialog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.ui.view.OplusEndMediaProjectionDialogHelper$wrapStopAction$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ String $packageName;
        public /* synthetic */ Function1 $stopAction;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            this.$stopAction.invoke(this.$packageName);
        }
    }

    public final AlertDialog createDialog(SystemUIDialog.OplusDelegate oplusDelegate, Context context, Runnable runnable) {
        View decorView;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(new ContextThemeWrapper(context, R.style.Theme_COUI_Main), R.style.COUIAlertDialog_Bottom);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.alertDialogBuilder;
        if (cOUIAlertDialogBuilder == null) {
            cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(contextThemeWrapper, R.style.COUIAlertDialog_Bottom);
        }
        this.alertDialogBuilder = cOUIAlertDialogBuilder;
        AlertDialog alertDialog = this.dialog;
        AlertDialog alertDialog2 = null;
        if (alertDialog != null && alertDialog.isShowing()) {
            return null;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = this.alertDialogBuilder;
        if (cOUIAlertDialogBuilder2 != null) {
            oplusDelegate.beforeCreate(cOUIAlertDialogBuilder2);
            AlertDialog alertDialogCreate = cOUIAlertDialogBuilder2.create();
            if (alertDialogCreate != null) {
                SystemUIDialog.applyFlags(alertDialogCreate, true);
                SystemUIDialog.registerDismissListener(alertDialogCreate, runnable);
                Window window = alertDialogCreate.getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    decorView.setAccessibilityDataSensitive(1);
                }
                alertDialog2 = alertDialogCreate;
            }
        }
        this.dialog = alertDialog2;
        return alertDialog2;
    }

    public final String getPackageName(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Intent intent;
        ComponentName component;
        String packageName;
        if (runningTaskInfo == null || (intent = runningTaskInfo.baseIntent) == null || (component = intent.getComponent()) == null || (packageName = component.getPackageName()) == null) {
            return null;
        }
        return packageName;
    }

    public final DialogInterface.OnClickListener wrapStopAction(Function1 function1, String str) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$stopAction = function1;
        anonymousClass1.$packageName = str;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final String getPackageName(MediaProjectionState.Projecting projecting) {
        return getPackageName(projecting instanceof MediaProjectionState.Projecting.SingleTask ? ((MediaProjectionState.Projecting.SingleTask) projecting).getTask() : null);
    }
}
