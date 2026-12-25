package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2 extends SuspendLambda implements Function5 {
    final /* synthetic */ Function1 $calculateHeight;
    /* synthetic */ float F$0;
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2(Function1 function1, Continuation continuation) {
        super(5, continuation);
        this.$calculateHeight = function1;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ((Number) obj4).longValue();
        SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2 sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2 = new SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2(this.$calculateHeight, (Continuation) obj5);
        sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2.I$0 = iIntValue;
        sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2.F$0 = fFloatValue;
        sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2.Z$0 = zBooleanValue;
        return sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        float f = this.F$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!z || i == -1) {
            return null;
        }
        return Boxing.boxFloat(((Number) this.$calculateHeight.invoke(Boxing.boxInt(i))).floatValue() + f);
    }
}
