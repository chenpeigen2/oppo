package com.android.systemui.communal.widgets;

import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CommunalAppWidgetHostStartable$onStartInForegroundUser$6 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommunalAppWidgetHostStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAppWidgetHostStartable$onStartInForegroundUser$6(CommunalAppWidgetHostStartable communalAppWidgetHostStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalAppWidgetHostStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalAppWidgetHostStartable$onStartInForegroundUser$6 communalAppWidgetHostStartable$onStartInForegroundUser$6 = new CommunalAppWidgetHostStartable$onStartInForegroundUser$6(this.this$0, continuation);
        communalAppWidgetHostStartable$onStartInForegroundUser$6.L$0 = obj;
        return communalAppWidgetHostStartable$onStartInForegroundUser$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalAppWidgetHostStartable$onStartInForegroundUser$6) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair = (Pair) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        List list = (List) pair.component2();
        if (zBooleanValue) {
            CommunalAppWidgetHostStartable.access$removeNotLockscreenWidgets(this.this$0, list);
            CommunalAppWidgetHostStartable.access$validateWidgetsAndDeleteOrphaned(this.this$0, list);
        }
        return Unit.INSTANCE;
    }
}
