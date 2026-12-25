package com.android.systemui.statusbar.systemstatusicons.ui.compose;

import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemStatusIconsLegacyKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ StatusBarIconController f$0;
    public /* synthetic */ TintedIconManager f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((StatusBarIconControllerImpl) this.f$0).removeIconGroup(this.f$1);
        return Unit.INSTANCE;
    }
}
