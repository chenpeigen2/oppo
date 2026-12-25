package com.oplus.systemui.keyguard.ui.viewmodel;

import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdMaskViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusBackgroundMaskViewModel";
    private final Flow backgroundMaskAlpha;
    private final OplusKgdMaskInteractor oplusKgdMaskInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKgdMaskViewModel(OplusKgdMaskInteractor oplusKgdMaskInteractor) {
        this.oplusKgdMaskInteractor = oplusKgdMaskInteractor;
        this.backgroundMaskAlpha = oplusKgdMaskInteractor.getBackgroundAlpha();
    }

    public final Flow getBackgroundMaskAlpha() {
        return this.backgroundMaskAlpha;
    }

    public final void init() {
        this.oplusKgdMaskInteractor.init();
    }
}
