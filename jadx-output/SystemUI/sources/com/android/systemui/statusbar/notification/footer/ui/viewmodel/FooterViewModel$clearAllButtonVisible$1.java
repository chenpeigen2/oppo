package com.android.systemui.statusbar.notification.footer.ui.viewmodel;

import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class FooterViewModel$clearAllButtonVisible$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        FooterViewModel$clearAllButtonVisible$1 footerViewModel$clearAllButtonVisible$1 = new FooterViewModel$clearAllButtonVisible$1(3, (Continuation) obj3);
        footerViewModel$clearAllButtonVisible$1.Z$0 = zBooleanValue;
        footerViewModel$clearAllButtonVisible$1.Z$1 = zBooleanValue2;
        return footerViewModel$clearAllButtonVisible$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "FooterViewModel", "clearAllButtonVisible hasFilteredOutSeenNotifications: " + z2 + ", hasClearableNotifications: " + z, null, 8);
        boolean z3 = false;
        if (!z2 && z) {
            z3 = true;
        }
        return Boxing.boxBoolean(z3);
    }
}
