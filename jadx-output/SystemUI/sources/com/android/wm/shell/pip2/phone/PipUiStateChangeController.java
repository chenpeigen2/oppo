package com.android.wm.shell.pip2.phone;

import android.app.ActivityTaskManager;
import android.app.PictureInPictureUiState;
import android.os.Bundle;
import android.os.RemoteException;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipUiStateChangeController implements PipTransitionState.PipTransitionStateChangedListener {
    private Consumer<PictureInPictureUiState> mPictureInPictureUiStateConsumer;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private final PipTransitionState mPipTransitionState;

    public PipUiStateChangeController(PipTransitionState pipTransitionState, PipDisplayLayoutState pipDisplayLayoutState) {
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        PipUiStateChangeController$$ExternalSyntheticLambda0 pipUiStateChangeController$$ExternalSyntheticLambda0 = new PipUiStateChangeController$$ExternalSyntheticLambda0();
        pipUiStateChangeController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPictureInPictureUiStateConsumer = pipUiStateChangeController$$ExternalSyntheticLambda0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(PictureInPictureUiState pictureInPictureUiState) {
        try {
            ActivityTaskManager.getService().onPictureInPictureUiStateChanged(pictureInPictureUiState, this.mPipDisplayLayoutState.getDisplayId());
        } catch (RemoteException | IllegalStateException unused) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3683790773216265302L, 0L, null);
            }
        }
    }

    private void onIsTransitioningToPipUiStateChange(boolean z) {
        Consumer<PictureInPictureUiState> consumer = this.mPictureInPictureUiStateConsumer;
        if (consumer != null) {
            consumer.accept(new PictureInPictureUiState.Builder().setTransitioningToPip(z).build());
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            onIsTransitioningToPipUiStateChange(true);
            return;
        }
        if (i2 == 3 && !this.mPipTransitionState.isInSwipePipToHomeTransition()) {
            onIsTransitioningToPipUiStateChange(true);
        } else if (i2 == 4) {
            onIsTransitioningToPipUiStateChange(false);
        }
    }

    @VisibleForTesting
    public void setPictureInPictureUiStateConsumer(Consumer<PictureInPictureUiState> consumer) {
        this.mPictureInPictureUiStateConsumer = consumer;
    }
}
