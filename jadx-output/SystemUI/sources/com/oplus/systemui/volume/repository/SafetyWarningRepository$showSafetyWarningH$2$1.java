package com.oplus.systemui.volume.repository;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.PowerManager;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.dialog.OplusDialogControllerEx;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplus.systemui.volume.OplusSafetyWarningDialog;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplus.systemui.volume.repository.SafetyWarningRepository;
import com.oplus.systemui.volume.repository.SafetyWarningRepository$showSafetyWarningH$2$1;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SafetyWarningRepository$showSafetyWarningH$2$1 extends OplusSafetyWarningDialog {
    public final /* synthetic */ SafetyWarningRepository this$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.content.BroadcastReceiver, com.oplus.systemui.volume.OplusSafetyWarningDialog$1] */
    public SafetyWarningRepository$showSafetyWarningH$2$1(SafetyWarningRepository safetyWarningRepository, Context context, AudioManager audioManager) {
        this.this$0 = safetyWarningRepository;
        ?? r7 = new BroadcastReceiver() { // from class: com.oplus.systemui.volume.OplusSafetyWarningDialog.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_VOLUME, "SafetyWarningDialogEx", "Received ACTION_CLOSE_SYSTEM_DIALOGS");
                    }
                    AlertDialog alertDialog = this.this$0.alertDialog;
                    if (alertDialog != null) {
                        alertDialog.cancel();
                    }
                    SafetyWarningRepository$showSafetyWarningH$2$1 safetyWarningRepository$showSafetyWarningH$2$1 = this.this$0;
                    Object safetyWarningLock = safetyWarningRepository$showSafetyWarningH$2$1.this$0.getSafetyWarningLock();
                    SafetyWarningRepository safetyWarningRepository2 = safetyWarningRepository$showSafetyWarningH$2$1.this$0;
                    synchronized (safetyWarningLock) {
                        safetyWarningRepository2.setSafetyWarning(null);
                    }
                    safetyWarningRepository$showSafetyWarningH$2$1.this$0.volumeInteractor.recheckH(null);
                }
            }
        };
        this.mReceiver = r7;
        OplusSafetyWarningDialog.AnonymousClass2 anonymousClass2 = new OplusSafetyWarningDialog.AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        OplusSafetyWarningDialog.AnonymousClass3 anonymousClass3 = new OplusSafetyWarningDialog.AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAudioManager = audioManager;
        FeatureOption.INSTANCE.getClass();
        boolean zIsVersionSellMode = FeatureOption.isVersionSellMode();
        this.alertDialog = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(context), R.style.COUIAlertDialog_Center).setTitle((CharSequence) context.getString(zIsVersionSellMode ? R.string.safety_volume_high_loudness_mode_title : R.string.safe_media_volume_hearing_reminder_title)).setMessage((CharSequence) context.getString(zIsVersionSellMode ? R.string.safety_volume_high_loudness_mode_content : R.string.safe_media_headphone_volume_is_high_warning_dragonfly)).setOnDismissListener(this).setOnKeyListener(anonymousClass3).create();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "SafetyWarningDialogEx", "SafetyWarningDialogEx create");
        }
        this.alertDialog.mAlert.setButton(-2, context.getString(R.string.safety_volume_confirm_yes_know), this, null);
        WindowManager.LayoutParams attributes = this.alertDialog.getWindow().getAttributes();
        attributes.flags |= 1024;
        attributes.privateFlags = 272;
        if (((OplusDialogControllerEx) DependencyEx.sDependency.getDependency(OplusDialogControllerEx.class)).dialogIsShowing()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "SafetyWarningDialogEx", "release FLAG_DIM_BEHIND");
            }
            attributes.flags &= -3;
        }
        this.alertDialog.getWindow().getAttributes().gravity = 80;
        this.alertDialog.setCancelable(true);
        this.alertDialog.setCanceledOnTouchOutside(true);
        this.alertDialog.setOnShowListener(anonymousClass2);
        this.alertDialog.getWindow().setType(2010);
        this.alertDialog.getWindow().setAttributes(attributes);
        ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).registerReceiver(r7, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
    }

    @Override // com.oplus.systemui.volume.OplusSafetyWarningDialog, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        PowerManager.WakeLock wakeLock = this.this$0.mSafetyVolumeWakeLock;
        if (wakeLock != null) {
            SafetyWarningRepository safetyWarningRepository = this.this$0;
            if (wakeLock.isHeld()) {
                wakeLock.release();
                safetyWarningRepository.mSafetyVolumeWakeLock = null;
            }
        }
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.this$0.volumeInteractor;
        int iComputeTimeoutH$1 = oplusVolumeDialogImpl.computeTimeoutH$1();
        OplusVolumeDialogImpl.H h = oplusVolumeDialogImpl.mHandler;
        h.sendMessageDelayed(h.obtainMessage(2, 3, 0), iComputeTimeoutH$1);
    }
}
