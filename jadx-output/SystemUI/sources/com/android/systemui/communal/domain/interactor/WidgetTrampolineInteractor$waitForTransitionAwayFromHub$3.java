package com.android.systemui.communal.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WidgetTrampolineInteractor$waitForTransitionAwayFromHub$3 implements FlowCollector {
    public static final WidgetTrampolineInteractor$waitForTransitionAwayFromHub$3 INSTANCE = new WidgetTrampolineInteractor$waitForTransitionAwayFromHub$3();

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }
}
