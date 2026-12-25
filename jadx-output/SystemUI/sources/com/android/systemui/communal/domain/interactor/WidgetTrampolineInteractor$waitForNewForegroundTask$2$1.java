package com.android.systemui.communal.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WidgetTrampolineInteractor$waitForNewForegroundTask$2$1 implements Function1 {
    public /* synthetic */ WidgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1 $listener;
    public /* synthetic */ WidgetTrampolineInteractor this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.this$0.taskStackChangeListeners.unregisterTaskStackListener(this.$listener);
        return Unit.INSTANCE;
    }
}
