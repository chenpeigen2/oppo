package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.NoScope;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalKt$defer$$inlined$deferInline$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_defer$inlined;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (IncrementalImpl) ((Incremental) ((Lazy) this.$this_defer$inlined).getValue()).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect((InitScope) obj);
            case 1:
                return (IncrementalImpl) ((Incremental) ((DeferredValue) this.$this_defer$inlined).getUnwrapped$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().getValue()).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect((InitScope) obj);
            default:
                return (IncrementalImpl) ((Incremental) ((Function1) this.$this_defer$inlined).invoke(NoScope.INSTANCE)).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect((InitScope) obj);
        }
    }
}
