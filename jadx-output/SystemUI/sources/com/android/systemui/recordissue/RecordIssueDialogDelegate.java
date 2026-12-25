package com.android.systemui.recordissue;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Switch;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.SessionCreationSource;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.recordissue.RecordIssueDialogDelegate$onCreate$1$2$1;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordIssueDialogDelegate implements SystemUIDialog.Delegate {
    private final Executor bgExecutor;
    private final Lazy devicePolicyResolver;
    private final SystemUIDialog.Factory factory;
    private final FeatureFlagsClassic flags;
    public Button issueTypeButton;
    private final Executor mainExecutor;
    private final MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    private final Runnable onStarted;
    private final ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate;
    public Switch screenRecordSwitch;
    private final IssueRecordingState state;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RecordIssueDialogDelegate create(Runnable runnable);
    }

    public RecordIssueDialogDelegate(SystemUIDialog.Factory factory, UserTracker userTracker, FeatureFlagsClassic featureFlagsClassic, Executor executor, Executor executor2, Lazy lazy, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate, IssueRecordingState issueRecordingState, Runnable runnable) {
        this.factory = factory;
        this.userTracker = userTracker;
        this.flags = featureFlagsClassic;
        this.bgExecutor = executor;
        this.mainExecutor = executor2;
        this.devicePolicyResolver = lazy;
        this.mediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.screenCaptureDisabledDialogDelegate = screenCaptureDisabledDialogDelegate;
        this.state = issueRecordingState;
        this.onStarted = runnable;
    }

    public static final void access$onIssueTypeClicked(RecordIssueDialogDelegate recordIssueDialogDelegate, Context context, RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1 anonymousClass1) {
        Button button = recordIssueDialogDelegate.issueTypeButton;
        if (button == null) {
            button = null;
        }
        PopupMenu popupMenu = new PopupMenu(context, button);
        RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1 = new RecordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1();
        recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1.this$0 = recordIssueDialogDelegate;
        recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1.$onIssueTypeSelected = anonymousClass1;
        VarHandle.storeStoreFence();
        for (Integer num : IssueRecordingState.Companion.getALL_ISSUE_TYPES().keySet()) {
            Menu menu = popupMenu.getMenu();
            num.getClass();
            MenuItem menuItemAdd = menu.add(num.intValue());
            menuItemAdd.setIcon(R.drawable.arrow_pointing_down);
            if (num.intValue() != recordIssueDialogDelegate.state.getIssueTypeRes()) {
                menuItemAdd.setIconTintList(ColorStateList.valueOf(0));
            } else {
                menuItemAdd.setContentDescription(context.getString(17042043) + " " + context.getString(num.intValue()));
            }
            menuItemAdd.setIntent(new Intent().putExtra("extra_issueTypeRes", num.intValue()));
            if (num.intValue() == R.string.custom) {
                RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1 recordIssueDialogDelegate$onIssueTypeClicked$1$1$1 = new RecordIssueDialogDelegate$onIssueTypeClicked$1$1$1();
                recordIssueDialogDelegate$onIssueTypeClicked$1$1$1.this$0 = recordIssueDialogDelegate;
                recordIssueDialogDelegate$onIssueTypeClicked$1$1$1.$onMenuItemClickListener = recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1;
                VarHandle.storeStoreFence();
                menuItemAdd.setOnMenuItemClickListener(recordIssueDialogDelegate$onIssueTypeClicked$1$1$1);
            }
        }
        popupMenu.setOnMenuItemClickListener(recordIssueDialogDelegate$onIssueTypeClicked$onMenuItemClickListener$1);
        popupMenu.setForceShowIcon(true);
        popupMenu.show();
    }

    public static final void access$onScreenRecordSwitchClicked(RecordIssueDialogDelegate recordIssueDialogDelegate) {
        if (((ScreenCaptureDevicePolicyResolver) recordIssueDialogDelegate.devicePolicyResolver.get()).isScreenCaptureCompletelyDisabled(UserHandle.of(recordIssueDialogDelegate.userTracker.getUserId()))) {
            Executor executor = recordIssueDialogDelegate.mainExecutor;
            RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1 anonymousClass1 = new RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1(1);
            anonymousClass1.this$0 = recordIssueDialogDelegate;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
            return;
        }
        recordIssueDialogDelegate.mediaProjectionMetricsLogger.notifyProjectionInitiated(recordIssueDialogDelegate.userTracker.getUserId(), SessionCreationSource.SYSTEM_UI_SCREEN_RECORDER);
        if (recordIssueDialogDelegate.state.getHasUserApprovedScreenRecording()) {
            return;
        }
        Executor executor2 = recordIssueDialogDelegate.mainExecutor;
        RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1 anonymousClass12 = new RecordIssueDialogDelegate$onCreate$1$2$1.AnonymousClass1(2);
        anonymousClass12.this$0 = recordIssueDialogDelegate;
        VarHandle.storeStoreFence();
        executor2.execute(anonymousClass12);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void beforeCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        systemUIDialog.setView(LayoutInflater.from(systemUIDialog.getContext()).inflate(R.layout.record_issue_dialog, (ViewGroup) null));
        systemUIDialog.setTitle(systemUIDialog.getContext().getString(R.string.qs_record_issue_label));
        systemUIDialog.setIcon(R.drawable.qs_record_issue_icon_off);
        systemUIDialog.setNegativeButton(R.string.cancel, RecordIssueDialogDelegate$beforeCreate$1$1.INSTANCE, true);
        RecordIssueDialogDelegate$beforeCreate$1$2 recordIssueDialogDelegate$beforeCreate$1$2 = new RecordIssueDialogDelegate$beforeCreate$1$2();
        recordIssueDialogDelegate$beforeCreate$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog.setPositiveButton(R.string.qs_record_issue_start, recordIssueDialogDelegate$beforeCreate$1$2);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.factory;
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
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        Window window = systemUIDialog.getWindow();
        if (window != null) {
            window.addPrivateFlags(16);
            window.setGravity(17);
        }
        Switch r5 = (Switch) systemUIDialog.requireViewById(R.id.screenrecord_switch);
        r5.setChecked(this.state.getRecordScreen());
        RecordIssueDialogDelegate$onCreate$1$2$1 recordIssueDialogDelegate$onCreate$1$2$1 = new RecordIssueDialogDelegate$onCreate$1$2$1(0);
        recordIssueDialogDelegate$onCreate$1$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        r5.setOnCheckedChangeListener(recordIssueDialogDelegate$onCreate$1$2$1);
        this.screenRecordSwitch = r5;
        Switch r52 = (Switch) systemUIDialog.requireViewById(R.id.bugreport_switch);
        r52.setChecked(this.state.getTakeBugreport());
        RecordIssueDialogDelegate$onCreate$1$2$1 recordIssueDialogDelegate$onCreate$1$2$12 = new RecordIssueDialogDelegate$onCreate$1$2$1(1);
        recordIssueDialogDelegate$onCreate$1$2$12.this$0 = this;
        VarHandle.storeStoreFence();
        r52.setOnCheckedChangeListener(recordIssueDialogDelegate$onCreate$1$2$12);
        Button button = (Button) systemUIDialog.requireViewById(R.id.issue_type_button);
        Button button2 = systemUIDialog.getButton(-1);
        if (this.state.getIssueTypeRes() != -1) {
            button.setText(this.state.getIssueTypeRes());
        } else {
            button2.setEnabled(false);
        }
        RecordIssueDialogDelegate$onCreate$1$4$1 recordIssueDialogDelegate$onCreate$1$4$1 = new RecordIssueDialogDelegate$onCreate$1$4$1();
        recordIssueDialogDelegate$onCreate$1$4$1.this$0 = this;
        recordIssueDialogDelegate$onCreate$1$4$1.$this_apply = button;
        recordIssueDialogDelegate$onCreate$1$4$1.$startButton = button2;
        VarHandle.storeStoreFence();
        button.setOnClickListener(recordIssueDialogDelegate$onCreate$1$4$1);
        this.issueTypeButton = button;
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
