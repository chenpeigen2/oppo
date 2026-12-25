package com.android.systemui.user.domain.interactor;

import com.android.systemui.qs.user.UserSwitchDialogController$DialogShower;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UserSwitcherInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ UserSwitcherInteractor f$0;
    public /* synthetic */ UserSwitchDialogController$DialogShower f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.selectUser(((Integer) obj).intValue(), this.f$1);
        return Unit.INSTANCE;
    }
}
