package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.InitScope;
import com.android.systemui.kairos.internal.NoScope;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EventsKt$defer$$inlined$deferInline$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_defer$inlined;

    public /* synthetic */ EventsKt$defer$$inlined$deferInline$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (EventsImpl) EventsKt.getInit((Events) ((Lazy) this.$this_defer$inlined).getValue()).connect((InitScope) obj);
            case 1:
                return (EventsImpl) EventsKt.getInit((Events) ((DeferredValue) this.$this_defer$inlined).getUnwrapped$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().getValue()).connect((InitScope) obj);
            default:
                return (EventsImpl) EventsKt.getInit((Events) ((Function1) this.$this_defer$inlined).invoke(NoScope.INSTANCE)).connect((InitScope) obj);
        }
    }
}
