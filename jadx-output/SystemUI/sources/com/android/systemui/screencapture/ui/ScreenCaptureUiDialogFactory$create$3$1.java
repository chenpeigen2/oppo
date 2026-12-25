package com.android.systemui.screencapture.ui;

import androidx.compose.animation.core.TransitionState;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiDialogViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureUiDialogFactory$create$3$1 implements Runnable {
    public /* synthetic */ ScreenCaptureUiDialogViewModel $dialogViewModel;
    public /* synthetic */ ComponentSystemUIDialog $this_apply;

    @Override // java.lang.Runnable
    public final void run() {
        TransitionState visibleTransitionState = this.$dialogViewModel.getVisibleTransitionState();
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(visibleTransitionState.getCurrentState(), bool) || !Intrinsics.areEqual(visibleTransitionState.getTargetState(), bool)) {
            this.$dialogViewModel.dismiss();
            return;
        }
        ComponentSystemUIDialog componentSystemUIDialog = this.$this_apply;
        componentSystemUIDialog.setDismissOverride(null);
        componentSystemUIDialog.dismissWithoutAnimation();
    }
}
