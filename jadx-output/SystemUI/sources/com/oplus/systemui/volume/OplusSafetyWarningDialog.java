package com.oplus.systemui.volume;

import android.content.DialogInterface;
import android.media.AudioManager;
import android.view.KeyEvent;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.Dependency;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.oplus.systemui.volume.repository.SafetyWarningRepository;
import com.oplus.systemui.volume.repository.SafetyWarningRepository$showSafetyWarningH$2$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusSafetyWarningDialog implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
    public AlertDialog alertDialog;
    public AnonymousClass3 keyListener;
    public AudioManager mAudioManager;
    public AnonymousClass1 mReceiver;
    public AnonymousClass2 showListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.OplusSafetyWarningDialog$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogInterface.OnShowListener {
        public /* synthetic */ SafetyWarningRepository$showSafetyWarningH$2$1 this$0;

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            System.currentTimeMillis();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.OplusSafetyWarningDialog$3, reason: invalid class name */
    public final class AnonymousClass3 implements DialogInterface.OnKeyListener {
        public /* synthetic */ SafetyWarningRepository$showSafetyWarningH$2$1 this$0;

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            int action = keyEvent.getAction();
            if (action == 0) {
                return this.this$0.alertDialog.onKeyDown(i, keyEvent);
            }
            if (action == 1) {
                return this.this$0.alertDialog.onKeyUp(i, keyEvent);
            }
            return false;
        }
    }

    public AlertDialog getSafetyWarningDialog() {
        return this.alertDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.mAudioManager.disableSafeMediaVolume();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).unregisterReceiver(this.mReceiver);
        this.alertDialog = null;
        SafetyWarningRepository$showSafetyWarningH$2$1 safetyWarningRepository$showSafetyWarningH$2$1 = (SafetyWarningRepository$showSafetyWarningH$2$1) this;
        Object safetyWarningLock = safetyWarningRepository$showSafetyWarningH$2$1.this$0.getSafetyWarningLock();
        SafetyWarningRepository safetyWarningRepository = safetyWarningRepository$showSafetyWarningH$2$1.this$0;
        synchronized (safetyWarningLock) {
            safetyWarningRepository.setSafetyWarning(null);
        }
        safetyWarningRepository$showSafetyWarningH$2$1.this$0.volumeInteractor.recheckH(null);
    }
}
