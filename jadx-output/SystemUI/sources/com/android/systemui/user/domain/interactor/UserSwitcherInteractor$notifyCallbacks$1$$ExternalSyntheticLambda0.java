package com.android.systemui.user.domain.interactor;

import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class UserSwitcherInteractor$notifyCallbacks$1$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((UserSwitcherInteractor.UserCallback) obj).isEvictable());
    }
}
