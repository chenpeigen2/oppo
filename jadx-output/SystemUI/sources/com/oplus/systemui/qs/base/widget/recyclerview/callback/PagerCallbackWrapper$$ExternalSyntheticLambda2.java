package com.oplus.systemui.qs.base.widget.recyclerview.callback;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PagerCallbackWrapper$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((PagerCallback) obj).onPageScrolled(this.f$0, this.f$1, this.f$2);
        return Unit.INSTANCE;
    }
}
