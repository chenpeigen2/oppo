package com.oplus.systemui.qs.detail.binder;

import android.widget.TextView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSDetailHeaderBinder$collectTitleState$2 implements FlowCollector {
    public /* synthetic */ TextView $headerTitle;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        this.$headerTitle.setTextColor(((Number) obj).intValue());
        return Unit.INSTANCE;
    }
}
