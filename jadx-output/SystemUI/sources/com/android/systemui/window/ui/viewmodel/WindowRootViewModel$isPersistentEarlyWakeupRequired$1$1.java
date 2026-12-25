package com.android.systemui.window.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class WindowRootViewModel$isPersistentEarlyWakeupRequired$1$1 extends SuspendLambda implements Function5 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        WindowRootViewModel$isPersistentEarlyWakeupRequired$1$1 windowRootViewModel$isPersistentEarlyWakeupRequired$1$1 = new WindowRootViewModel$isPersistentEarlyWakeupRequired$1$1(5, (Continuation) obj5);
        windowRootViewModel$isPersistentEarlyWakeupRequired$1$1.Z$0 = zBooleanValue;
        windowRootViewModel$isPersistentEarlyWakeupRequired$1$1.Z$1 = zBooleanValue2;
        windowRootViewModel$isPersistentEarlyWakeupRequired$1$1.Z$2 = zBooleanValue3;
        windowRootViewModel$isPersistentEarlyWakeupRequired$1$1.Z$3 = zBooleanValue4;
        return windowRootViewModel$isPersistentEarlyWakeupRequired$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(z || z2 || z3 || z4);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
