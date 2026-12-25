package com.android.systemui.statusbar.policy.domain.interactor;

import android.app.NotificationManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class ZenModeInteractor$areNotificationsHiddenInShade$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ZenModeInteractor$areNotificationsHiddenInShade$1 zenModeInteractor$areNotificationsHiddenInShade$1 = new ZenModeInteractor$areNotificationsHiddenInShade$1(3, (Continuation) obj3);
        zenModeInteractor$areNotificationsHiddenInShade$1.Z$0 = zBooleanValue;
        zenModeInteractor$areNotificationsHiddenInShade$1.L$0 = (NotificationManager.Policy) obj2;
        return zenModeInteractor$areNotificationsHiddenInShade$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        NotificationManager.Policy policy = (NotificationManager.Policy) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z2 = false;
        if (z) {
            if (!(policy != null ? policy.showInNotificationList() : true)) {
                z2 = true;
            }
        }
        return Boxing.boxBoolean(z2);
    }
}
