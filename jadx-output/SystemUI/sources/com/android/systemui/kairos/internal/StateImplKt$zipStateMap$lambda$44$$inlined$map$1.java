package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.FastIterable;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateImplKt$zipStateMap$lambda$44$$inlined$map$1 implements FastIterable {
    public /* synthetic */ FastIterable $this_map;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.StateImplKt$zipStateMap$lambda$44$$inlined$map$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function2 {
        public /* synthetic */ Function2 $yield;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            this.$yield.invoke(obj, ((StateImpl) obj2).getChanges());
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.kairos.internal.store.FastIterable
    public final void forEach(Function2 function2) {
        FastIterable fastIterable = this.$this_map;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$yield = function2;
        VarHandle.storeStoreFence();
        fastIterable.forEach(anonymousClass1);
    }
}
