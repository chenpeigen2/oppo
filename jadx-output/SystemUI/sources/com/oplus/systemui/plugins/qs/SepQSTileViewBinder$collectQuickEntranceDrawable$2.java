package com.oplus.systemui.plugins.qs;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SepQSTileViewBinder$collectQuickEntranceDrawable$2 implements FlowCollector {
    public /* synthetic */ List $nodes;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Iterator it = this.$nodes.iterator();
        while (it.hasNext()) {
            ((IQsComponent) it.next()).updateQuickEntranceDrawable();
        }
        return Unit.INSTANCE;
    }
}
