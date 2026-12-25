package com.android.systemui.user.data.repository;

import android.graphics.drawable.Drawable;
import com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class UserSwitcherRepositoryImpl$userSwitcherStatus$1$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        UserSwitcherRepositoryImpl$userSwitcherStatus$1$1 userSwitcherRepositoryImpl$userSwitcherStatus$1$1 = new UserSwitcherRepositoryImpl$userSwitcherStatus$1$1(3, (Continuation) obj3);
        userSwitcherRepositoryImpl$userSwitcherStatus$1$1.L$0 = (String) obj;
        userSwitcherRepositoryImpl$userSwitcherStatus$1$1.L$1 = (Pair) obj2;
        return userSwitcherRepositoryImpl$userSwitcherStatus$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        Pair pair = (Pair) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new UserSwitcherStatusModel.Enabled(str, (Drawable) pair.component1(), ((Boolean) pair.component2()).booleanValue());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
