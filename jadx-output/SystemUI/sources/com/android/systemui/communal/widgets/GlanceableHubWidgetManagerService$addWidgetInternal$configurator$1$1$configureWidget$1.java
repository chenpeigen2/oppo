package com.android.systemui.communal.widgets;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1(GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1, Continuation continuation) {
        super(continuation);
        this.this$0 = glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.configureWidget(0, this);
    }
}
