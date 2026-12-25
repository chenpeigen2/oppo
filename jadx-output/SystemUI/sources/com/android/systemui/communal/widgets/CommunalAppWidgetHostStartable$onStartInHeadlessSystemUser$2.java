package com.android.systemui.communal.widgets;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ CommunalAppWidgetHostStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$2(CommunalAppWidgetHostStartable communalAppWidgetHostStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalAppWidgetHostStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$2 communalAppWidgetHostStartable$onStartInHeadlessSystemUser$2 = new CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$2(this.this$0, continuation);
        communalAppWidgetHostStartable$onStartInHeadlessSystemUser$2.Z$0 = ((Boolean) obj).booleanValue();
        return communalAppWidgetHostStartable$onStartInHeadlessSystemUser$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((CommunalAppWidgetHostStartable$onStartInHeadlessSystemUser$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CommunalAppWidgetHostStartable communalAppWidgetHostStartable = this.this$0;
        if (z) {
            communalAppWidgetHostStartable.getGlanceableHubWidgetManager().register();
        } else {
            communalAppWidgetHostStartable.getGlanceableHubWidgetManager().unregister();
        }
        return Unit.INSTANCE;
    }
}
