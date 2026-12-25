package com.android.systemui.statusbar.chips.sharetoapp.ui.view;

import android.app.ActivityManager;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.view.OplusEndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EndShareScreenToAppDialogDelegate implements SystemUIDialog.OplusDelegate {
    private final Context context;
    private final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    private final OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper;
    private final ProjectionChipModel.Projecting state;
    private final Function1 stopAction;

    public EndShareScreenToAppDialogDelegate(EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper, Context context, Function1 function1, ProjectionChipModel.Projecting projecting) {
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.oplusEndMediaProjectionDialogHelper = oplusEndMediaProjectionDialogHelper;
        this.context = context;
        this.stopAction = function1;
        this.state = projecting;
    }

    private final String getMessage() {
        boolean z = this.state.getProjectionState() instanceof MediaProjectionState.Projecting.SingleTask;
        EndMediaProjectionDialogHelper endMediaProjectionDialogHelper = this.endMediaProjectionDialogHelper;
        if (z) {
            CharSequence appName = endMediaProjectionDialogHelper.getAppName(this.state.getProjectionState());
            Context context = this.context;
            if (appName != null) {
                String string = context.getString(R.string.share_to_app_stop_dialog_message_single_app_specific, appName);
                string.getClass();
                return string;
            }
            String string2 = context.getString(R.string.share_to_app_stop_dialog_message_single_app_generic);
            string2.getClass();
            return string2;
        }
        CharSequence appName2 = endMediaProjectionDialogHelper.getAppName(this.state.getProjectionState().getHostPackage());
        Context context2 = this.context;
        if (appName2 != null) {
            String string3 = context2.getString(R.string.share_to_app_stop_dialog_message_entire_screen_with_host_app, appName2);
            string3.getClass();
            return string3;
        }
        String string4 = context2.getString(R.string.share_to_app_stop_dialog_message_entire_screen);
        string4.getClass();
        return string4;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.OplusDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void beforeCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        View decorView;
        Intent intent;
        ComponentName component;
        systemUIDialog.setIcon(ShareToAppChipViewModel.Companion.getSHARE_TO_APP_ICON());
        systemUIDialog.setTitle(R.string.share_to_app_stop_dialog_title);
        systemUIDialog.setMessage(getMessage());
        String hostPackage = null;
        systemUIDialog.setNegativeButton(R.string.close_dialog_button, null, true);
        boolean z = this.state.getProjectionState() instanceof MediaProjectionState.Projecting.SingleTask;
        ProjectionChipModel.Projecting projecting = this.state;
        if (z) {
            ActivityManager.RunningTaskInfo task = ((MediaProjectionState.Projecting.SingleTask) projecting.getProjectionState()).getTask();
            if (task != null && (intent = task.baseIntent) != null && (component = intent.getComponent()) != null) {
                hostPackage = component.getPackageName();
            }
        } else {
            hostPackage = projecting.getProjectionState().getHostPackage();
        }
        systemUIDialog.setPositiveButton(R.string.share_to_app_stop_dialog_button, this.oplusEndMediaProjectionDialogHelper.wrapStopAction(this.stopAction, hostPackage));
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
        Intent intent;
        ComponentName component;
        cOUIAlertDialogBuilder.setTitle(R.string.share_to_app_stop_dialog_title);
        cOUIAlertDialogBuilder.setMessage((CharSequence) getMessage());
        String hostPackage = null;
        cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.close_dialog_button, (DialogInterface.OnClickListener) null);
        boolean z = this.state.getProjectionState() instanceof MediaProjectionState.Projecting.SingleTask;
        ProjectionChipModel.Projecting projecting = this.state;
        if (z) {
            ActivityManager.RunningTaskInfo task = ((MediaProjectionState.Projecting.SingleTask) projecting.getProjectionState()).getTask();
            if (task != null && (intent = task.baseIntent) != null && (component = intent.getComponent()) != null) {
                hostPackage = component.getPackageName();
            }
        } else {
            hostPackage = projecting.getProjectionState().getHostPackage();
        }
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.share_to_app_stop_dialog_button, this.oplusEndMediaProjectionDialogHelper.wrapStopAction(this.stopAction, hostPackage));
    }
}
