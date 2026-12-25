package com.android.mechanics;

import com.android.mechanics.spec.SegmentData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ObservableComputations$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ ObservableComputations f$1;
    public /* synthetic */ Ref$ObjectRef f$2;
    public /* synthetic */ Ref$FloatRef f$3;
    public /* synthetic */ Ref$ObjectRef f$4;
    public /* synthetic */ Ref$FloatRef f$5;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        ObservableComputations observableComputations = this.f$1;
        return Boolean.valueOf((((Boolean) function0.invoke()).booleanValue() && Intrinsics.areEqual(observableComputations.getSpec(), ((SegmentData) this.f$2.element).getSpec()) && observableComputations.getCurrentInput() == this.f$3.element && observableComputations.getCurrentDirection() == this.f$4.element && observableComputations.getCurrentGestureDragOffset() == this.f$5.element) ? false : true);
    }
}
