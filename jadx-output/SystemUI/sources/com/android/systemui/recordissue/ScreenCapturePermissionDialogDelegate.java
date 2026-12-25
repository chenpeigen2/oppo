package com.android.systemui.recordissue;

import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCapturePermissionDialogDelegate implements SystemUIDialog.Delegate {
    private final SystemUIDialog.Factory dialogFactory;
    private final IssueRecordingState state;

    public ScreenCapturePermissionDialogDelegate(SystemUIDialog.Factory factory, IssueRecordingState issueRecordingState) {
        this.dialogFactory = factory;
        this.state = issueRecordingState;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void beforeCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        systemUIDialog.setIcon(R.drawable.ic_screenrecord);
        systemUIDialog.setTitle(R.string.screenrecord_permission_dialog_title);
        systemUIDialog.setMessage(R.string.screenrecord_permission_dialog_warning_entire_screen);
        ScreenCapturePermissionDialogDelegate$beforeCreate$1$1 screenCapturePermissionDialogDelegate$beforeCreate$1$1 = new ScreenCapturePermissionDialogDelegate$beforeCreate$1$1();
        screenCapturePermissionDialogDelegate$beforeCreate$1$1.$this_apply = systemUIDialog;
        VarHandle.storeStoreFence();
        systemUIDialog.setNegativeButton(R.string.slice_permission_deny, screenCapturePermissionDialogDelegate$beforeCreate$1$1, true);
        ScreenCapturePermissionDialogDelegate$beforeCreate$1$2 screenCapturePermissionDialogDelegate$beforeCreate$1$2 = new ScreenCapturePermissionDialogDelegate$beforeCreate$1$2();
        screenCapturePermissionDialogDelegate$beforeCreate$1$2.this$0 = this;
        screenCapturePermissionDialogDelegate$beforeCreate$1$2.$this_apply = systemUIDialog;
        VarHandle.storeStoreFence();
        systemUIDialog.setPositiveButton(R.string.slice_permission_allow, screenCapturePermissionDialogDelegate$beforeCreate$1$2);
        Window window = systemUIDialog.getWindow();
        if (window != null) {
            window.addPrivateFlags(16);
        }
        Window window2 = systemUIDialog.getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.dialogFactory;
        return factory.create(factory.mContext, this);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
        super.onCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
        super.onStop(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }
}
