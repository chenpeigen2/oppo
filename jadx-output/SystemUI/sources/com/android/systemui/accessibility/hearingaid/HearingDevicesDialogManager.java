package com.android.systemui.accessibility.hearingaid;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.accessibility.hearingaid.HearingDevicesDialogDelegate;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class HearingDevicesDialogManager {
    public final Executor mBackgroundExecutor;
    public final HearingDevicesChecker mDevicesChecker;
    public SystemUIDialog mDialog;
    public final HearingDevicesDialogDelegate.Factory mDialogFactory;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final Executor mMainExecutor;

    public HearingDevicesDialogManager(DialogTransitionAnimator dialogTransitionAnimator, HearingDevicesDialogDelegate.Factory factory, HearingDevicesChecker hearingDevicesChecker, Executor executor, Executor executor2) {
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mDialogFactory = factory;
        this.mDevicesChecker = hearingDevicesChecker;
        this.mBackgroundExecutor = executor;
        this.mMainExecutor = executor2;
    }

    public final void showDialog(Expandable expandable, int i) {
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
            this.mDialog = null;
        }
        HearingDevicesDialogManager$$ExternalSyntheticLambda0 hearingDevicesDialogManager$$ExternalSyntheticLambda0 = new HearingDevicesDialogManager$$ExternalSyntheticLambda0();
        hearingDevicesDialogManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(hearingDevicesDialogManager$$ExternalSyntheticLambda0);
        HearingDevicesDialogManager$$ExternalSyntheticLambda1 hearingDevicesDialogManager$$ExternalSyntheticLambda1 = new HearingDevicesDialogManager$$ExternalSyntheticLambda1();
        hearingDevicesDialogManager$$ExternalSyntheticLambda1.f$0 = this;
        hearingDevicesDialogManager$$ExternalSyntheticLambda1.f$1 = future;
        hearingDevicesDialogManager$$ExternalSyntheticLambda1.f$2 = i;
        hearingDevicesDialogManager$$ExternalSyntheticLambda1.f$3 = expandable;
        VarHandle.storeStoreFence();
        future.delegate.addListener(this.mMainExecutor, hearingDevicesDialogManager$$ExternalSyntheticLambda1);
    }
}
