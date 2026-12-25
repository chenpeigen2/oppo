package com.android.systemui.communal.widgets;

import android.os.RemoteException;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class GlanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener $listener;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GlanceableHubWidgetManagerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener, GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, Continuation continuation) {
        super(2, continuation);
        this.$listener = iGlanceableHubWidgetsListener;
        this.this$0 = glanceableHubWidgetManagerService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        GlanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1 glanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1 = new GlanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1(this.$listener, this.this$0, continuation);
        glanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1.L$0 = obj;
        return glanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<CommunalWidgetContentModel> list = (List) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            this.$listener.onWidgetsUpdated(list);
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(2);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }
}
