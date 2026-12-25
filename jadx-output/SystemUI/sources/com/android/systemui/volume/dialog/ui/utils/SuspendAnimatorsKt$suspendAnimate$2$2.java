package com.android.systemui.volume.dialog.ui.utils;

import android.view.ViewPropertyAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SuspendAnimatorsKt$suspendAnimate$2$2 implements Function1 {
    public /* synthetic */ ViewPropertyAnimator $this_suspendAnimate;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$this_suspendAnimate.cancel();
        return Unit.INSTANCE;
    }
}
