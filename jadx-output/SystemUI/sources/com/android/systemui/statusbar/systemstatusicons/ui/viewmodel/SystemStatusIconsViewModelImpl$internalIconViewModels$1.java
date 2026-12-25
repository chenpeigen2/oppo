package com.android.systemui.statusbar.systemstatusicons.ui.viewmodel;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SystemStatusIconsViewModelImpl$internalIconViewModels$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SystemStatusIconsViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemStatusIconsViewModelImpl$internalIconViewModels$1(SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = systemStatusIconsViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SystemStatusIconsViewModelImpl$internalIconViewModels$1 systemStatusIconsViewModelImpl$internalIconViewModels$1 = new SystemStatusIconsViewModelImpl$internalIconViewModels$1(this.this$0, (Continuation) obj3);
        systemStatusIconsViewModelImpl$internalIconViewModels$1.L$0 = (List) obj;
        systemStatusIconsViewModelImpl$internalIconViewModels$1.L$1 = (Set) obj2;
        return systemStatusIconsViewModelImpl$internalIconViewModels$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        Set set = (Set) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List listAccess$sortViewModelsBySlotNames = SystemStatusIconsViewModelImpl.access$sortViewModelsBySlotNames(this.this$0, CollectionsKt___CollectionsKt.toSet(list));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listAccess$sortViewModelsBySlotNames) {
            if (!set.contains(((SystemStatusIconViewModel) obj2).getSlotName())) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
