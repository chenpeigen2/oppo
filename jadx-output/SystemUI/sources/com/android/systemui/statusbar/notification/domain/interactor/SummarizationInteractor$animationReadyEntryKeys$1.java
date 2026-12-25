package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.statusbar.notification.data.repository.AnimationState;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SummarizationInteractor$animationReadyEntryKeys$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SummarizationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummarizationInteractor$animationReadyEntryKeys$1(SummarizationInteractor summarizationInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = summarizationInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        SummarizationInteractor$animationReadyEntryKeys$1 summarizationInteractor$animationReadyEntryKeys$1 = new SummarizationInteractor$animationReadyEntryKeys$1(this.this$0, (Continuation) obj3);
        summarizationInteractor$animationReadyEntryKeys$1.L$0 = (List) obj;
        summarizationInteractor$animationReadyEntryKeys$1.Z$0 = zBooleanValue;
        return summarizationInteractor$animationReadyEntryKeys$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        SummarizationInteractor summarizationInteractor = this.this$0;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String key = ((ActiveNotificationModel) it.next()).getKey();
            if (summarizationInteractor.getRepository().getAnimationHistory().get(key) != AnimationState.NEEDS_ANIMATION) {
                key = null;
            }
            if (key != null) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }
}
