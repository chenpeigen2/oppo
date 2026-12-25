package com.oplus.systemui.keyguard.ui.interactor;

import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdMaskInteractor$onUiStateChangedRunnable$1 implements Runnable {
    public boolean anim;
    public OplusKgdMaskInteractor.MaskState curState;
    public String reason;
    public /* synthetic */ OplusKgdMaskInteractor this$0;

    public final boolean getAnim() {
        return this.anim;
    }

    public final OplusKgdMaskInteractor.MaskState getCurState() {
        return this.curState;
    }

    public final String getReason() {
        return this.reason;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.updateMaskStateInner(this.curState, this.reason, this.anim);
    }

    public final void setAnim(boolean z) {
        this.anim = z;
    }

    public final void setCurState(OplusKgdMaskInteractor.MaskState maskState) {
        this.curState = maskState;
    }

    public final void setReason(String str) {
        this.reason = str;
    }
}
