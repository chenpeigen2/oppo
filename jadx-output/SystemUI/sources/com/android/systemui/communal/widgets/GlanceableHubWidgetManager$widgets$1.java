package com.android.systemui.communal.widgets;

import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class GlanceableHubWidgetManager$widgets$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GlanceableHubWidgetManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlanceableHubWidgetManager$widgets$1(GlanceableHubWidgetManager glanceableHubWidgetManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glanceableHubWidgetManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        GlanceableHubWidgetManager$widgets$1 glanceableHubWidgetManager$widgets$1 = new GlanceableHubWidgetManager$widgets$1(this.this$0, continuation);
        glanceableHubWidgetManager$widgets$1.L$0 = obj;
        return glanceableHubWidgetManager$widgets$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlanceableHubWidgetManager$widgets$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener.Stub stub = new IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener.Stub() { // from class: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$widgets$1$callback$1
                @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener
                public void onWidgetsUpdated(List<? extends CommunalWidgetContentModel> list) {
                    ProducerScope producerScope2 = producerScope;
                    if (list == null) {
                        list = CollectionsKt__CollectionsKt.emptyList();
                    }
                    producerScope2.mo11133trySendJP2dKIU(list);
                }
            };
            GlanceableHubWidgetManager glanceableHubWidgetManager = this.this$0;
            GlanceableHubWidgetManager$$ExternalSyntheticLambda0 glanceableHubWidgetManager$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda0(1);
            glanceableHubWidgetManager$$ExternalSyntheticLambda0.f$0 = stub;
            VarHandle.storeStoreFence();
            glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda0);
            GlanceableHubWidgetManager glanceableHubWidgetManager2 = this.this$0;
            GlanceableHubWidgetManager$$ExternalSyntheticLambda2 glanceableHubWidgetManager$$ExternalSyntheticLambda2 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda2(i2);
            glanceableHubWidgetManager$$ExternalSyntheticLambda2.f$1 = glanceableHubWidgetManager2;
            glanceableHubWidgetManager$$ExternalSyntheticLambda2.f$0 = stub;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(stub);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, glanceableHubWidgetManager$$ExternalSyntheticLambda2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
