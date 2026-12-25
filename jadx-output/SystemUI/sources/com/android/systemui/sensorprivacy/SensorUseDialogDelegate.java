package com.android.systemui.sensorprivacy;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.android.internal.widget.DialogTitle;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.oplus.transition.OplusAnimationController;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SensorUseDialogDelegate implements SystemUIDialog.Delegate {
    private final DialogInterface.OnClickListener clickListener;
    private final SystemUIDialog.Factory dialogFactory;
    private final DialogInterface.OnDismissListener dismissListener;
    private final LayoutInflater layoutInflater;
    public final int sensor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SensorUseDialogDelegate create(int i, DialogInterface.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener);
    }

    public SensorUseDialogDelegate(LayoutInflater layoutInflater, SystemUIDialog.Factory factory, int i, DialogInterface.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
        this.layoutInflater = layoutInflater;
        this.dialogFactory = factory;
        this.sensor = i;
        this.clickListener = onClickListener;
        this.dismissListener = onDismissListener;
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
        Window window = systemUIDialogCreate.getWindow();
        window.getClass();
        window.addFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        Window window2 = systemUIDialogCreate.getWindow();
        window2.getClass();
        window2.addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        View viewInflate = this.layoutInflater.inflate(R.layout.sensor_use_started_title, (ViewGroup) null);
        DialogTitle dialogTitleRequireViewById = viewInflate.requireViewById(R.id.sensor_use_started_title_message);
        int i = this.sensor;
        dialogTitleRequireViewById.setText(i != 1 ? i != 2 ? i != Integer.MAX_VALUE ? 0 : R.string.sensor_privacy_start_use_mic_camera_dialog_title : R.string.sensor_privacy_start_use_camera_dialog_title : R.string.sensor_privacy_start_use_mic_dialog_title);
        ((ImageView) viewInflate.requireViewById(R.id.sensor_use_microphone_icon)).setVisibility((i == 1 || i == Integer.MAX_VALUE) ? 0 : 8);
        ((ImageView) viewInflate.requireViewById(R.id.sensor_use_camera_icon)).setVisibility((i == 2 || i == Integer.MAX_VALUE) ? 0 : 8);
        systemUIDialogCreate.setCustomTitle(viewInflate);
        systemUIDialogCreate.setMessage(Html.fromHtml(systemUIDialogCreate.getContext().getString(i != 1 ? i != 2 ? i != Integer.MAX_VALUE ? 0 : R.string.sensor_privacy_start_use_mic_camera_dialog_content : R.string.sensor_privacy_start_use_camera_dialog_content : R.string.sensor_privacy_start_use_mic_dialog_content), 0));
        systemUIDialogCreate.setButton(-1, systemUIDialogCreate.getContext().getString(17042049), this.clickListener);
        systemUIDialogCreate.setButton(-2, systemUIDialogCreate.getContext().getString(android.R.string.cancel), this.clickListener);
        systemUIDialogCreate.setOnDismissListener(this.dismissListener);
        systemUIDialogCreate.setCancelable(false);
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

    public final DialogInterface.OnClickListener getClickListener() {
        return this.clickListener;
    }

    public final DialogInterface.OnDismissListener getDismissListener() {
        return this.dismissListener;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    public final int getSensor() {
        return this.sensor;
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
