package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.NoScope;
import com.android.systemui.kairos.internal.StateImpl;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TransactionalKt$defer$$inlined$deferInline$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_defer$inlined;

    public /* synthetic */ TransactionalKt$defer$$inlined$deferInline$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (StateImpl) ((Transactional) ((DeferredValue) this.$this_defer$inlined).getUnwrapped$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().getValue()).getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect((InitScope) obj);
            case 1:
                return (StateImpl) ((Transactional) ((Lazy) this.$this_defer$inlined).getValue()).getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect((InitScope) obj);
            default:
                return (StateImpl) ((Transactional) ((Function1) this.$this_defer$inlined).invoke(NoScope.INSTANCE)).getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect((InitScope) obj);
        }
    }
}
