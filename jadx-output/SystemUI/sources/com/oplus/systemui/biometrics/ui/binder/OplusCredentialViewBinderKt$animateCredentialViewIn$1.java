package com.oplus.systemui.biometrics.ui.binder;

import android.view.View;
import com.android.app.animation.Interpolators;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCredentialViewBinderKt$animateCredentialViewIn$1 implements Runnable {
    public /* synthetic */ View $this_animateCredentialViewIn;

    @Override // java.lang.Runnable
    public final void run() {
        this.$this_animateCredentialViewIn.animate().translationY(0.0f).setDuration(150L).alpha(1.0f).setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN).withLayer().start();
    }
}
