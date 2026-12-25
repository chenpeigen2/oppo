package com.android.systemui.statusbar.chips.screenrecord.ui.view;

import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
import com.android.systemui.statusbar.chips.ui.view.OplusEndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EndScreenRecordingDialogDelegate implements SystemUIDialog.OplusDelegate {
    private final Context context;
    private final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    private final OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper;
    private final ActivityManager.RunningTaskInfo recordedTask;
    private final Function1 stopAction;

    public EndScreenRecordingDialogDelegate(EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper, Context context, Function1 function1, ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.oplusEndMediaProjectionDialogHelper = oplusEndMediaProjectionDialogHelper;
        this.context = context;
        this.stopAction = function1;
        this.recordedTask = runningTaskInfo;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void beforeCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        View decorView;
        CharSequence appName = this.endMediaProjectionDialogHelper.getAppName(this.recordedTask);
        Context context = this.context;
        String string = appName != null ? context.getString(R.string.screenrecord_stop_dialog_message_specific_app, appName) : context.getString(R.string.screenrecord_stop_dialog_message);
        string.getClass();
        systemUIDialog.setIcon(ScreenRecordChipViewModel.Companion.getICON());
        systemUIDialog.setTitle(R.string.screenrecord_stop_dialog_title);
        systemUIDialog.setMessage(string);
        systemUIDialog.setNegativeButton(R.string.close_dialog_button, null, true);
        systemUIDialog.setPositiveButton(R.string.screenrecord_stop_dialog_button, this.oplusEndMediaProjectionDialogHelper.wrapStopAction(this.stopAction, null));
        Window window = systemUIDialog.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setAccessibilityDataSensitive(1);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        return this.endMediaProjectionDialogHelper.createDialog(this.context, this);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate
    public AlertDialog createOplusDialog(Runnable runnable) {
        return this.oplusEndMediaProjectionDialogHelper.createDialog(this, this.context, runnable);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
        super.onCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
        super.onStop(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate
    public void beforeCreate(COUIAlertDialogBuilder cOUIAlertDialogBuilder) {
        String string;
        CharSequence appName = this.endMediaProjectionDialogHelper.getAppName(this.recordedTask);
        Context context = this.context;
        if (appName != null) {
            string = context.getString(R.string.screenrecord_stop_dialog_message_specific_app, appName);
        } else {
            string = context.getString(R.string.screenrecord_stop_dialog_message);
        }
        string.getClass();
        cOUIAlertDialogBuilder.setIcon(ScreenRecordChipViewModel.Companion.getICON());
        cOUIAlertDialogBuilder.setTitle(R.string.screenrecord_stop_dialog_title);
        cOUIAlertDialogBuilder.setMessage((CharSequence) string);
        cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.close_dialog_button, (DialogInterface.OnClickListener) null);
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.screenrecord_stop_dialog_button, this.oplusEndMediaProjectionDialogHelper.wrapStopAction(this.stopAction, null));
    }
}
