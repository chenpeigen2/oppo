package com.android.systemui.user.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExitGuestDialogDelegate implements SystemUIDialog.Delegate {
    public static final Companion Companion = new Companion();
    private static final String EXIT_GUEST_CONTEXT = "context";
    private static final String EXIT_GUEST_USER_LISTENER = "on_exit_guest_user_listener";
    private static final String GUEST_EPHEMERAL = "is_guest_ephemeral";
    private static final String GUEST_USER_ID = "guest_user_id";
    private static final String KEYGUARD_SHOWING = "is_keyguard_showing";
    private static final String TARGET_ID = "target_id";
    private final Context context;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final FalsingManager falsingManager;
    public final int guestUserId;
    public final boolean isGuestEphemeral;
    public final boolean isKeyguardShowing;
    private final ExitGuestDialogDelegate$onClickListener$1 onClickListener;
    private final OnExitGuestUserListener onExitGuestUserListener;
    private final SystemUIDialog.Factory systemUIDialogFactory;
    public final int targetUserId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ExitGuestDialogDelegate create(Context context, int i, boolean z, int i2, boolean z2, OnExitGuestUserListener onExitGuestUserListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnExitGuestUserListener {
    }

    public ExitGuestDialogDelegate(FalsingManager falsingManager, DialogTransitionAnimator dialogTransitionAnimator, SystemUIDialog.Factory factory, Context context, int i, boolean z, int i2, boolean z2, OnExitGuestUserListener onExitGuestUserListener) {
        this.falsingManager = falsingManager;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.systemUIDialogFactory = factory;
        this.context = context;
        this.guestUserId = i;
        this.isGuestEphemeral = z;
        this.targetUserId = i2;
        this.isKeyguardShowing = z2;
        this.onExitGuestUserListener = onExitGuestUserListener;
        ExitGuestDialogDelegate$onClickListener$1 exitGuestDialogDelegate$onClickListener$1 = new ExitGuestDialogDelegate$onClickListener$1();
        exitGuestDialogDelegate$onClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onClickListener = exitGuestDialogDelegate$onClickListener$1;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        SystemUIDialog systemUIDialogCreate = this.systemUIDialogFactory.create(this.context);
        if (this.isGuestEphemeral) {
            systemUIDialogCreate.setTitle(systemUIDialogCreate.getContext().getString(R.string.guest_exit_dialog_title));
            systemUIDialogCreate.setMessage(systemUIDialogCreate.getContext().getString(R.string.guest_exit_dialog_message));
            systemUIDialogCreate.setButton(-3, systemUIDialogCreate.getContext().getString(android.R.string.cancel), this.onClickListener);
            systemUIDialogCreate.setButton(-1, systemUIDialogCreate.getContext().getString(R.string.guest_exit_dialog_button), this.onClickListener);
        } else {
            systemUIDialogCreate.setTitle(systemUIDialogCreate.getContext().getString(R.string.guest_exit_dialog_title_non_ephemeral));
            systemUIDialogCreate.setMessage(systemUIDialogCreate.getContext().getString(R.string.guest_exit_dialog_message_non_ephemeral));
            systemUIDialogCreate.setButton(-3, systemUIDialogCreate.getContext().getString(android.R.string.cancel), this.onClickListener);
            systemUIDialogCreate.setButton(-2, systemUIDialogCreate.getContext().getString(R.string.guest_exit_clear_data_button), this.onClickListener);
            systemUIDialogCreate.setButton(-1, systemUIDialogCreate.getContext().getString(R.string.guest_exit_save_data_button), this.onClickListener);
        }
        SystemUIDialog.setWindowOnTop(systemUIDialogCreate, this.isKeyguardShowing);
        systemUIDialogCreate.setCanceledOnTouchOutside(false);
        return systemUIDialogCreate;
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
