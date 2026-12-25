package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState;
import com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel;
import com.android.systemui.log.core.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PowerMenuViewModel$visibleActions$3 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PowerMenuViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerMenuViewModel$visibleActions$3(PowerMenuViewModel powerMenuViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = powerMenuViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PowerMenuViewModel$visibleActions$3 powerMenuViewModel$visibleActions$3 = new PowerMenuViewModel$visibleActions$3(this.this$0, continuation);
        powerMenuViewModel$visibleActions$3.L$0 = obj;
        return powerMenuViewModel$visibleActions$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PowerMenuViewModel$visibleActions$3) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Logger logger = this.this$0.logger;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((GlobalActionUiState.Visible) it.next()).getKey());
        }
        List list3 = this.this$0.actions;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((GlobalActionViewModel) it2.next()).getKey());
        }
        Logger.d$default(logger, "Visible actions: " + arrayList + " Available actions " + arrayList2, null, 2, null);
        return Unit.INSTANCE;
    }
}
