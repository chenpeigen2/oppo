package com.android.systemui.user.data.repository;

import com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class UserSwitcherRepositoryImpl$isEnabled$1$updateState$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UserSwitcherRepositoryImpl.AnonymousClass1.invokeSuspend$updateState(null, null, this);
    }
}
