package com.android.systemui.user.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.MotionEvent;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AddUserDialogDelegate implements SystemUIDialog.Delegate {
    public static final Companion Companion = new Companion();
    public static final String EPHEMERAL = "show_ephemeral_message";
    public static final String KEYGUARD = "is_keyguard_showing";
    private final BroadcastSender broadcastSender;
    private final SystemUIDialog.Factory dialogFactory;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final FalsingManager falsingManager;
    public final boolean isKeyguardShowing;
    private final AddUserDialogDelegate$onClickListener$1 onClickListener;
    public final boolean showEphemeralMessage;
    private final UserHandle userHandle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AddUserDialogDelegate create(UserHandle userHandle, boolean z, boolean z2);
    }

    public AddUserDialogDelegate(Context context, UserHandle userHandle, boolean z, boolean z2, FalsingManager falsingManager, BroadcastSender broadcastSender, DialogTransitionAnimator dialogTransitionAnimator, SystemUIDialog.Factory factory) {
        this.userHandle = userHandle;
        this.isKeyguardShowing = z;
        this.showEphemeralMessage = z2;
        this.falsingManager = falsingManager;
        this.broadcastSender = broadcastSender;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.dialogFactory = factory;
        AddUserDialogDelegate$onClickListener$1 addUserDialogDelegate$onClickListener$1 = new AddUserDialogDelegate$onClickListener$1();
        addUserDialogDelegate$onClickListener$1.this$0 = this;
        addUserDialogDelegate$onClickListener$1.$context = context;
        VarHandle.storeStoreFence();
        this.onClickListener = addUserDialogDelegate$onClickListener$1;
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
        SystemUIDialog.Factory factory = this.dialogFactory;
        SystemUIDialog systemUIDialogCreate = factory.create(factory.mContext, this);
        systemUIDialogCreate.setTitle(R.string.user_add_user_title);
        systemUIDialogCreate.setMessage(systemUIDialogCreate.getContext().getString(R.string.user_add_user_message_short) + (this.showEphemeralMessage ? systemUIDialogCreate.getContext().getString(R.string.user_add_user_message_guest_remove) : ""));
        systemUIDialogCreate.setButton(-3, systemUIDialogCreate.getContext().getString(android.R.string.cancel), this.onClickListener);
        systemUIDialogCreate.setButton(-1, systemUIDialogCreate.getContext().getString(android.R.string.ok), this.onClickListener);
        SystemUIDialog.setWindowOnTop(systemUIDialogCreate, this.isKeyguardShowing);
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
