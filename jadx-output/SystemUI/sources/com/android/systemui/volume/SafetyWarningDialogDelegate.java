package com.android.systemui.volume;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.dialog.VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SafetyWarningDialogDelegate implements SystemUIDialog.Delegate, DialogInterface.OnKeyListener, DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
    public static final String TAG = Util.logTag(SafetyWarningDialogDelegate.class);
    public AudioManager mAudioManager;
    public Cleanup mCleanup;
    public Context mContext;
    public Set mDialogs;
    public boolean mDisableOnVolumeUp;
    public boolean mNewVolumeUp;
    public AnonymousClass1 mReceiver;
    public long mShowTime;
    public SystemUIDialog.Factory mSystemUIDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Cleanup {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SafetyWarningDialogDelegate create(Cleanup cleanup);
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
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.mSystemUIDialogFactory;
        SystemUIDialog systemUIDialogCreate = factory.create(factory.mContext, this);
        systemUIDialogCreate.getWindow().setType(2010);
        systemUIDialogCreate.setShowForAllUsers(true);
        systemUIDialogCreate.setMessage(this.mContext.getString(R.string.whichEditApplicationNamed));
        systemUIDialogCreate.setButton(-1, this.mContext.getString(R.string.yes), this);
        systemUIDialogCreate.setButton(-2, this.mContext.getString(R.string.no), (DialogInterface.OnClickListener) null);
        systemUIDialogCreate.setOnDismissListener(this);
        this.mDialogs.add(systemUIDialogCreate);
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

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.mAudioManager.disableSafeMediaVolume();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
        super.onCreate(dialog, bundle);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        try {
            this.mContext.unregisterReceiver(this.mReceiver);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 = (VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1) this.mCleanup;
        volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1.$onDismissed.invoke();
        CancellableContinuationImpl cancellableContinuationImpl = volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1.$continuation;
        if (cancellableContinuationImpl.isCompleted()) {
            return;
        }
        cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            if (this.mDisableOnVolumeUp && i == 24 && keyEvent.getRepeatCount() == 0) {
                this.mNewVolumeUp = true;
                return false;
            }
        } else if (keyEvent.getAction() == 1 && i == 24 && this.mNewVolumeUp && System.currentTimeMillis() - this.mShowTime > 1000) {
            if (D.BUG) {
                Log.d(TAG, "Confirmed warning via VOLUME_UP");
            }
            this.mAudioManager.disableSafeMediaVolume();
            dialogInterface.dismiss();
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStart(Dialog dialog) {
        this.mShowTime = System.currentTimeMillis();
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
