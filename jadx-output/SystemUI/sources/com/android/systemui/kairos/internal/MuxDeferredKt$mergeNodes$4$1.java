package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.These;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MuxDeferredKt$mergeNodes$4$1 implements Function3 {
    public static final MuxDeferredKt$mergeNodes$4$1 INSTANCE = new MuxDeferredKt$mergeNodes$4$1(0);
    public static final MuxDeferredKt$mergeNodes$4$1 INSTANCE$1 = new MuxDeferredKt$mergeNodes$4$1(1);
    public static final MuxDeferredKt$mergeNodes$4$1 INSTANCE$2 = new MuxDeferredKt$mergeNodes$4$1(2);
    public static final MuxDeferredKt$mergeNodes$4$1 INSTANCE$3 = new MuxDeferredKt$mergeNodes$4$1(3);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MuxDeferredKt$mergeNodes$4$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ((Number) obj3).intValue();
                return These.Companion.first(obj2);
            case 1:
                ((Number) obj3).intValue();
                return These.Companion.second(obj2);
            case 2:
                return ((PullNode) obj2).getPushEvent(((Number) obj3).intValue(), (EvalScope) obj);
            default:
                ((Number) obj3).intValue();
                return new SingletonMapK((EventsImpl) obj2);
        }
    }
}
