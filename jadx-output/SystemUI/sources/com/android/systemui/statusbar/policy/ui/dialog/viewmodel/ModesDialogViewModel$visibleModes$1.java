package com.android.systemui.statusbar.policy.ui.dialog.viewmodel;

import com.android.settingslib.notification.modes.ZenMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class ModesDialogViewModel$visibleModes$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ModesDialogViewModel$visibleModes$1 modesDialogViewModel$visibleModes$1 = new ModesDialogViewModel$visibleModes$1(3, (Continuation) obj3);
        modesDialogViewModel$visibleModes$1.L$0 = (List) obj;
        modesDialogViewModel$visibleModes$1.L$1 = (List) obj2;
        return modesDialogViewModel$visibleModes$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        List list2 = (List) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((ZenMode) it.next()).getId());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            ZenMode zenMode = (ZenMode) obj2;
            if (!set.contains(zenMode.getId())) {
                if (zenMode.mRule.isEnabled()) {
                    if (zenMode.isActive() || zenMode.mRule.isManualInvocationAllowed()) {
                    }
                } else if (zenMode.mRule.isEnabled() || zenMode.getStatus() != ZenMode.Status.DISABLED_BY_OTHER) {
                }
            }
            arrayList2.add(obj2);
        }
        return arrayList2;
    }
}
