package com.android.systemui.screenrecord;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager;
import com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screenrecord.data.repository.ScreenRecordingStartStopRepository;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordPermissionDialogDelegate extends BaseMediaProjectionPermissionDialogDelegate {
    private final ActivityStarter activityStarter;
    private final ScreenRecordUxController controller;
    private final DisplayManager displayManager;
    public final int hostUid;
    private final UserHandle hostUserHandle;
    private final MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    private final Runnable onStartRecordingClicked;
    private final ScreenRecordingStartStopRepository screenRecordingStartStopRepository;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;
    private final SystemUIDialog.Factory systemUIDialogFactory;
    public final int theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ScreenRecordPermissionDialogDelegate create(ScreenRecordUxController screenRecordUxController, UserHandle userHandle, int i, Runnable runnable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionDialogDelegate$onCreate$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ SystemUIDialog $dialog;
        public /* synthetic */ ScreenRecordPermissionDialogDelegate this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ScreenRecordPermissionContentManager screenRecordPermissionContentManager = (ScreenRecordPermissionContentManager) this.this$0.getContentManager();
            if (screenRecordPermissionContentManager != null) {
                screenRecordPermissionContentManager.startButtonOnClicked();
            }
            this.$dialog.dismiss();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionDialogDelegate$onCreate$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ SystemUIDialog $dialog;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$dialog.dismiss();
        }
    }

    public ScreenRecordPermissionDialogDelegate(UserHandle userHandle, int i, ScreenRecordUxController screenRecordUxController, ActivityStarter activityStarter, Runnable runnable, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, SystemUIDialog.Factory factory, int i2, int i3, Context context, DisplayManager displayManager, ScreenRecordingStartStopRepository screenRecordingStartStopRepository, ShadeDialogContextInteractor shadeDialogContextInteractor) {
        super(context, ScreenRecordPermissionContentManager.Companion.createOptionList(displayManager), null, i, mediaProjectionMetricsLogger, Integer.valueOf(R.drawable.ic_screenrecord), Integer.valueOf(R.color.screenrecord_icon_color), i2, factory);
        this.hostUserHandle = userHandle;
        this.hostUid = i;
        this.controller = screenRecordUxController;
        this.activityStarter = activityStarter;
        this.onStartRecordingClicked = runnable;
        this.mediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.systemUIDialogFactory = factory;
        this.theme = i3;
        this.displayManager = displayManager;
        this.screenRecordingStartStopRepository = screenRecordingStartStopRepository;
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate
    public BaseMediaProjectionPermissionContentManager createContentManager() {
        return new ScreenRecordPermissionContentManager(this.hostUserHandle, this.hostUid, this.mediaProjectionMetricsLogger, getDefaultSelectedMode(), this.displayManager, this.controller, this.activityStarter, this.onStartRecordingClicked, this.screenRecordingStartStopRepository);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        return this.systemUIDialogFactory.create(this, this.shadeDialogContextInteractor.getContext(), this.theme, true, true);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        super.onCreate(systemUIDialog, bundle);
        setDialogTitle(R.string.screenrecord_permission_dialog_title);
        systemUIDialog.setTitle(R.string.screenrecord_title);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        setStartButtonOnClickListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        setCancelButtonOnClickListener(anonymousClass2);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScreenRecordPermissionDialogDelegate(UserHandle userHandle, int i, ScreenRecordUxController screenRecordUxController, ActivityStarter activityStarter, Runnable runnable, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, SystemUIDialog.Factory factory, Context context, DisplayManager displayManager, ScreenRecordingStartStopRepository screenRecordingStartStopRepository, ShadeDialogContextInteractor shadeDialogContextInteractor) {
        this(userHandle, i, screenRecordUxController, activityStarter, runnable, mediaProjectionMetricsLogger, factory, 0, R.style.Theme_SystemUI_Dialog, context, displayManager, screenRecordingStartStopRepository, shadeDialogContextInteractor);
        int i2 = SystemUIDialog.$r8$clinit;
    }
}
