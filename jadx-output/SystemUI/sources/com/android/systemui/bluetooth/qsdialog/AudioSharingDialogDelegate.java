package com.android.systemui.bluetooth.qsdialog;

import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingDialogDelegate implements SystemUIDialog.Delegate {
    private final CachedBluetoothDevice cachedBluetoothDevice;
    private final CoroutineScope coroutineScope;
    private final SystemUIDialog.Factory sysuiDialogFactory;
    private final UiEventLogger uiEventLogger;
    private final AudioSharingDialogViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AudioSharingDialogDelegate create(CachedBluetoothDevice cachedBluetoothDevice);
    }

    public AudioSharingDialogDelegate(CachedBluetoothDevice cachedBluetoothDevice, CoroutineScope coroutineScope, AudioSharingDialogViewModel.Factory factory, SystemUIDialog.Factory factory2, UiEventLogger uiEventLogger) {
        this.cachedBluetoothDevice = cachedBluetoothDevice;
        this.coroutineScope = coroutineScope;
        this.viewModelFactory = factory;
        this.sysuiDialogFactory = factory2;
        this.uiEventLogger = uiEventLogger;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void beforeCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        View viewInflate = systemUIDialog.getLayoutInflater().inflate(R.layout.audio_sharing_dialog, (ViewGroup) null);
        systemUIDialog.setView(viewInflate);
        TextView textView = (TextView) viewInflate.requireViewById(R.id.subtitle);
        TextView textView2 = (TextView) viewInflate.requireViewById(R.id.share_audio_button);
        Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AudioSharingDialogDelegate$beforeCreate$1$job$1(this, systemUIDialog, textView, (Button) viewInflate.requireViewById(R.id.switch_active_button), textView2, null), 7);
        AudioSharingDialogDelegate$beforeCreate$1$1 audioSharingDialogDelegate$beforeCreate$1$1 = new AudioSharingDialogDelegate$beforeCreate$1$1();
        audioSharingDialogDelegate$beforeCreate$1$1.$job = jobLaunchTraced$default;
        VarHandle.storeStoreFence();
        SystemUIDialog.registerDismissListener(systemUIDialog, audioSharingDialogDelegate$beforeCreate$1$1);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.sysuiDialogFactory;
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
