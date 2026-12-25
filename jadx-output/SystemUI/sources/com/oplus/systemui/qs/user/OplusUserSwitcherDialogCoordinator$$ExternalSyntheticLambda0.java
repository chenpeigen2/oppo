package com.oplus.systemui.qs.user;

import com.android.systemui.plugins.qs.DetailAdapter;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusUserSwitcherDialogCoordinator$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusUserSwitcherDialogCoordinator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusUserSwitcherDialogCoordinator oplusUserSwitcherDialogCoordinator = this.f$0;
        return oplusUserSwitcherDialogCoordinator.detailInteractorFactory.create((DetailAdapter) oplusUserSwitcherDialogCoordinator.userDetailAdapterProvider.get());
    }
}
