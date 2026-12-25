package com.android.systemui.statusbar.systemstatusicons.ui.compose;

import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemStatusIconsLegacyKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ StatusBarIconController f$0;
    public /* synthetic */ TintedIconManager f$1;
    public /* synthetic */ StatusIconContainer f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarIconController statusBarIconController = this.f$0;
        TintedIconManager tintedIconManager = this.f$1;
        StatusIconContainer statusIconContainer = this.f$2;
        ((StatusBarIconControllerImpl) statusBarIconController).addIconGroup(tintedIconManager);
        return statusIconContainer;
    }
}
