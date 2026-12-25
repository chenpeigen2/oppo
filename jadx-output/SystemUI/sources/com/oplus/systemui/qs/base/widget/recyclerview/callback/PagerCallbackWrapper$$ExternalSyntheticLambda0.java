package com.oplus.systemui.qs.base.widget.recyclerview.callback;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PagerCallbackWrapper$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        PagerCallback pagerCallback = (PagerCallback) obj;
        switch (i) {
            case 0:
                pagerCallback.onPageSizeChanged(i2);
                break;
            case 1:
                pagerCallback.onPageSelected(i2);
                break;
            default:
                pagerCallback.onPageScrollStateChanged(i2);
                break;
        }
        return Unit.INSTANCE;
    }
}
