package com.android.systemui.animation;

import android.view.ViewGroup;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TransitionAnimator$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TransitionAnimator f$0;
    public /* synthetic */ ViewGroup f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TransitionAnimator.Companion companion = TransitionAnimator.Companion;
        return Boolean.valueOf(this.f$0.isExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(this.f$1, (TransitionAnimator.State) obj));
    }
}
