package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InternetTileViewModel$special$$inlined$flatMapLatest$4 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ InternetTileViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileViewModel$special$$inlined$flatMapLatest$4(InternetTileViewModel internetTileViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = internetTileViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InternetTileViewModel$special$$inlined$flatMapLatest$4 internetTileViewModel$special$$inlined$flatMapLatest$4 = new InternetTileViewModel$special$$inlined$flatMapLatest$4(this.this$0, (Continuation) obj3);
        internetTileViewModel$special$$inlined$flatMapLatest$4.L$0 = (FlowCollector) obj;
        internetTileViewModel$special$$inlined$flatMapLatest$4.L$1 = obj2;
        return internetTileViewModel$special$$inlined$flatMapLatest$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        Text resource;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Text text = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Icon.Resource resource2 = (Icon.Resource) obj2;
            if (resource2 == null) {
                flowFlowOf = this.this$0.notConnectedFlow;
            } else {
                ContentDescription contentDescription = resource2.getContentDescription();
                if (contentDescription != null) {
                    InternetTileViewModel.Companion.getClass();
                    if (contentDescription instanceof ContentDescription.Loaded) {
                        resource = new Text.Loaded(((ContentDescription.Loaded) contentDescription).getDescription());
                    } else {
                        if (!(contentDescription instanceof ContentDescription.Resource)) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                        resource = new Text.Resource(((ContentDescription.Resource) contentDescription).getRes());
                    }
                    text = resource;
                }
                flowFlowOf = FlowKt.flowOf(new InternetTileModel.Active(null, text, resource2.getResId(), null, null, contentDescription, 9));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
