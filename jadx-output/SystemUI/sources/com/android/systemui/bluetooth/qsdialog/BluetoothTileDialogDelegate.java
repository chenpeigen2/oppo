package com.android.systemui.bluetooth.qsdialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothTileDialogDelegate implements SystemUIDialog.Delegate {
    private final BluetoothDetailsContentManager.Factory bluetoothDetailsContentManagerFactory;
    public final int cachedContentHeight;
    public BluetoothDetailsContentManager contentManager;
    private final Runnable dismissListener;
    private final BluetoothDetailsContentViewModel.UiProperties initialUiProperties;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final SystemUIDialog.Factory systemuiDialogFactory;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        BluetoothTileDialogDelegate create(BluetoothDetailsContentViewModel.UiProperties uiProperties, int i, Runnable runnable);
    }

    public BluetoothTileDialogDelegate(BluetoothDetailsContentViewModel.UiProperties uiProperties, int i, Runnable runnable, UiEventLogger uiEventLogger, SystemUIDialog.Factory factory, ShadeDialogContextInteractor shadeDialogContextInteractor, BluetoothDetailsContentManager.Factory factory2, ShadeModeInteractor shadeModeInteractor) {
        this.initialUiProperties = uiProperties;
        this.cachedContentHeight = i;
        this.dismissListener = runnable;
        this.uiEventLogger = uiEventLogger;
        this.systemuiDialogFactory = factory;
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
        this.bluetoothDetailsContentManagerFactory = factory2;
        this.shadeModeInteractor = shadeModeInteractor;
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
        this.shadeModeInteractor.isDualShade();
        return this.systemuiDialogFactory.create(this.shadeDialogContextInteractor.getContext(), this);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    public final BluetoothDetailsContentManager getContentManager() {
        BluetoothDetailsContentManager bluetoothDetailsContentManager = this.contentManager;
        if (bluetoothDetailsContentManager != null) {
            return bluetoothDetailsContentManager;
        }
        return null;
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
        SystemUIDialog.registerDismissListener(systemUIDialog, this.dismissListener);
        this.uiEventLogger.log(BluetoothTileDialogUiEvent.BLUETOOTH_TILE_DIALOG_SHOWN);
        Context context = systemUIDialog.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bluetooth_tile_dialog, (ViewGroup) null);
        viewInflate.setAccessibilityPaneTitle(context.getText(R.string.accessibility_desc_quick_settings));
        systemUIDialog.setContentView(viewInflate);
        BluetoothDetailsContentManager.Factory factory = this.bluetoothDetailsContentManagerFactory;
        BluetoothDetailsContentViewModel.UiProperties uiProperties = this.initialUiProperties;
        BluetoothTileDialogDelegate$$ExternalSyntheticLambda0 bluetoothTileDialogDelegate$$ExternalSyntheticLambda0 = new BluetoothTileDialogDelegate$$ExternalSyntheticLambda0();
        bluetoothTileDialogDelegate$$ExternalSyntheticLambda0.f$0 = systemUIDialog;
        VarHandle.storeStoreFence();
        setContentManager(factory.create(uiProperties, this.cachedContentHeight, true, bluetoothTileDialogDelegate$$ExternalSyntheticLambda0));
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onStart(SystemUIDialog systemUIDialog) {
        getContentManager().start();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onStop(SystemUIDialog systemUIDialog) {
        getContentManager().releaseView();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    public final void setContentManager(BluetoothDetailsContentManager bluetoothDetailsContentManager) {
        this.contentManager = bluetoothDetailsContentManager;
    }
}
