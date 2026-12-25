package com.oplus.systemui.media;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.oplusos.systemui.common.receiver.IReceiverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ReceiverDialogListener implements IReceiverListener {
    private final Dialog mDialog;
    private final DialogTransitionAnimator mDialogLaunchAnimator;
    private final Runnable runnable;

    public ReceiverDialogListener(Dialog dialog, Runnable runnable, DialogTransitionAnimator dialogTransitionAnimator) {
        this.mDialog = dialog;
        this.runnable = runnable;
        this.mDialogLaunchAnimator = dialogTransitionAnimator;
    }

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public void onReceive(Context context, Intent intent) {
        this.mDialogLaunchAnimator.disableAllCurrentDialogsExitAnimations();
        this.mDialog.dismiss();
        this.runnable.run();
    }
}
