package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.widget.FrameLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    /* synthetic */ int I$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1 notificationIconContainerViewBinder$bindIcons$3$layoutParams$1 = new NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1(4, (Continuation) obj4);
        notificationIconContainerViewBinder$bindIcons$3$layoutParams$1.I$0 = iIntValue;
        notificationIconContainerViewBinder$bindIcons$3$layoutParams$1.I$1 = iIntValue2;
        notificationIconContainerViewBinder$bindIcons$3$layoutParams$1.I$2 = iIntValue3;
        return notificationIconContainerViewBinder$bindIcons$3$layoutParams$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        int i2 = this.I$1;
        int i3 = this.I$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new FrameLayout.LayoutParams((i2 * 2) + i, i3);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
