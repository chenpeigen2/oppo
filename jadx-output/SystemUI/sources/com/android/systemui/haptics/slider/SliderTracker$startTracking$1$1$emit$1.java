package com.android.systemui.haptics.slider;

import com.android.systemui.haptics.slider.SliderTracker;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SliderTracker$startTracking$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SliderTracker.AnonymousClass1.C01921 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderTracker$startTracking$1$1$emit$1(SliderTracker.AnonymousClass1.C01921 c01921, Continuation continuation) {
        super(continuation);
        this.this$0 = c01921;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((SliderEvent) null, (Continuation) this);
    }
}
