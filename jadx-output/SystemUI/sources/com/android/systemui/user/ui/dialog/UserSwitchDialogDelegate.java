package com.android.systemui.user.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.PseudoGridView;
import com.android.systemui.qs.tiles.UserDetailView;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserSwitchDialogDelegate implements SystemUIDialog.Delegate {
    public static final Companion Companion = new Companion();
    private static final Intent USER_SETTINGS_INTENT = new Intent("android.settings.USER_SETTINGS");
    private static final String USER_SWITCH_DIALOG_CONTEXT = "context";
    private final ActivityStarter activityStarter;
    private final UserDetailView.Adapter adapter;
    private final Context context;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final FalsingManager falsingManager;
    private final SystemUIDialog.Factory systemUIDialogFactory;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        UserSwitchDialogDelegate create(Context context);
    }

    public UserSwitchDialogDelegate(UserDetailView.Adapter adapter, UiEventLogger uiEventLogger, FalsingManager falsingManager, ActivityStarter activityStarter, DialogTransitionAnimator dialogTransitionAnimator, SystemUIDialog.Factory factory, Context context) {
        this.adapter = adapter;
        this.uiEventLogger = uiEventLogger;
        this.falsingManager = falsingManager;
        this.activityStarter = activityStarter;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.systemUIDialogFactory = factory;
        this.context = context;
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
        SystemUIDialog systemUIDialogCreate = this.systemUIDialogFactory.create(this.context, this);
        systemUIDialogCreate.setShowForAllUsers(true);
        systemUIDialogCreate.setCanceledOnTouchOutside(true);
        systemUIDialogCreate.setTitle(R.string.qs_user_switch_dialog_title);
        UserSwitchDialogDelegate$createDialog$1$1 userSwitchDialogDelegate$createDialog$1$1 = new UserSwitchDialogDelegate$createDialog$1$1();
        userSwitchDialogDelegate$createDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setPositiveButton(R.string.quick_settings_done, userSwitchDialogDelegate$createDialog$1$1);
        UserSwitchDialogDelegate$createDialog$1$2 userSwitchDialogDelegate$createDialog$1$2 = new UserSwitchDialogDelegate$createDialog$1$2();
        userSwitchDialogDelegate$createDialog$1$2.this$0 = this;
        userSwitchDialogDelegate$createDialog$1$2.$this_with = systemUIDialogCreate;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setNeutralButton(R.string.quick_settings_more_user_settings, userSwitchDialogDelegate$createDialog$1$2, false);
        View viewInflate = LayoutInflater.from(systemUIDialogCreate.getContext()).inflate(R.layout.qs_user_dialog_content, (ViewGroup) null);
        systemUIDialogCreate.setView(viewInflate);
        UserDetailView.Adapter adapter = this.adapter;
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.grid);
        adapter.getClass();
        PseudoGridView.ViewGroupAdapterBridge viewGroupAdapterBridge = new PseudoGridView.ViewGroupAdapterBridge();
        viewGroupAdapterBridge.mViewGroup = new WeakReference(viewGroup);
        viewGroupAdapterBridge.mAdapter = adapter;
        viewGroupAdapterBridge.mReleased = false;
        adapter.registerDataSetObserver(viewGroupAdapterBridge);
        viewGroupAdapterBridge.refresh();
        VarHandle.storeStoreFence();
        this.adapter.mDialogShower = new DialogShowerImpl(systemUIDialogCreate, this.dialogTransitionAnimator);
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
