package com.android.systemui.statusbar.systemstatusicons.data.repository;

import com.android.systemui.statusbar.systemstatusicons.data.repository.ExternalSystemStatusIconRepository;
import com.android.systemui.statusbar.systemstatusicons.shared.model.ExternalIconModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class ExternalSystemStatusIconRepository$icons$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ExternalSystemStatusIconRepository$icons$2 externalSystemStatusIconRepository$icons$2 = new ExternalSystemStatusIconRepository$icons$2(3, (Continuation) obj3);
        externalSystemStatusIconRepository$icons$2.L$0 = (List) obj;
        externalSystemStatusIconRepository$icons$2.L$1 = (ExternalSystemStatusIconRepository.IconEvent) obj2;
        return externalSystemStatusIconRepository$icons$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        ExternalSystemStatusIconRepository.IconEvent iconEvent = (ExternalSystemStatusIconRepository.IconEvent) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!(iconEvent instanceof ExternalSystemStatusIconRepository.IconEvent.AddIcon)) {
            if (!(iconEvent instanceof ExternalSystemStatusIconRepository.IconEvent.RemoveIcon)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!Intrinsics.areEqual(((ExternalIconModel) obj2).getSlotName(), ((ExternalSystemStatusIconRepository.IconEvent.RemoveIcon) iconEvent).getSlotName())) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
        ExternalSystemStatusIconRepository.IconEvent.AddIcon addIcon = (ExternalSystemStatusIconRepository.IconEvent.AddIcon) iconEvent;
        ExternalIconModel externalIconModel = new ExternalIconModel(addIcon.getSlotName(), addIcon.getIcon());
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(((ExternalIconModel) it.next()).getSlotName(), externalIconModel.getSlotName())) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return CollectionsKt___CollectionsKt.plus((Collection<? extends ExternalIconModel>) list, externalIconModel);
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.set(i, externalIconModel);
        return mutableList;
    }
}
