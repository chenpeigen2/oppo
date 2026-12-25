package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusHomeStatusBarViewModelImpl$seedlingChipVisibility$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        OplusHomeStatusBarViewModelImpl$seedlingChipVisibility$2 oplusHomeStatusBarViewModelImpl$seedlingChipVisibility$2 = new OplusHomeStatusBarViewModelImpl$seedlingChipVisibility$2(3, (Continuation) obj3);
        oplusHomeStatusBarViewModelImpl$seedlingChipVisibility$2.L$0 = (MultipleOngoingActivityChipsModel) obj;
        oplusHomeStatusBarViewModelImpl$seedlingChipVisibility$2.Z$0 = zBooleanValue;
        return oplusHomeStatusBarViewModelImpl$seedlingChipVisibility$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel = (MultipleOngoingActivityChipsModel) this.L$0;
        boolean z2 = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List<OngoingActivityChipModel.Active> active = multipleOngoingActivityChipsModel.getActive();
        if (!(active instanceof Collection) || !active.isEmpty()) {
            Iterator<T> it = active.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((OngoingActivityChipModel.Active) it.next()).isHidden) {
                    z = z2;
                }
            }
        }
        return TuplesKt.to(Boxing.boxBoolean(z), Boxing.boxBoolean(z2));
    }
}
