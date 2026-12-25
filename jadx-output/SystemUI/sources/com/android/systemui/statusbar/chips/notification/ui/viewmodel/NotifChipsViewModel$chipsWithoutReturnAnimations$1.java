package com.android.systemui.statusbar.chips.notification.ui.viewmodel;

import com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel;
import com.android.systemui.statusbar.notification.domain.model.TopPinnedState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class NotifChipsViewModel$chipsWithoutReturnAnimations$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ NotifChipsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifChipsViewModel$chipsWithoutReturnAnimations$1(NotifChipsViewModel notifChipsViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = notifChipsViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotifChipsViewModel$chipsWithoutReturnAnimations$1 notifChipsViewModel$chipsWithoutReturnAnimations$1 = new NotifChipsViewModel$chipsWithoutReturnAnimations$1(this.this$0, (Continuation) obj3);
        notifChipsViewModel$chipsWithoutReturnAnimations$1.L$0 = (List) obj;
        notifChipsViewModel$chipsWithoutReturnAnimations$1.L$1 = (TopPinnedState) obj2;
        return notifChipsViewModel$chipsWithoutReturnAnimations$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        TopPinnedState topPinnedState = (TopPinnedState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List list2 = list;
        NotifChipsViewModel notifChipsViewModel = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(NotifChipsViewModel.toActivityChipModel$default(notifChipsViewModel, (NotifChipsViewModel.PrunedNotificationChipModel) it.next(), topPinnedState));
        }
        return arrayList;
    }
}
