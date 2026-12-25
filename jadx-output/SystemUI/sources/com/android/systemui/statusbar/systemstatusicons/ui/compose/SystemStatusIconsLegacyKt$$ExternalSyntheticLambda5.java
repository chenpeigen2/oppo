package com.android.systemui.statusbar.systemstatusicons.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemStatusIconsLegacyKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ StatusBarIconController f$0;
    public /* synthetic */ TintedIconManager f$1;
    public /* synthetic */ StatusIconContainer f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StatusBarIconController statusBarIconController = this.f$0;
        TintedIconManager tintedIconManager = this.f$1;
        StatusIconContainer statusIconContainer = this.f$2;
        Function1 function1 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        SystemStatusIconsLegacyKt.SystemStatusIconsLegacyAndroidView(statusBarIconController, tintedIconManager, statusIconContainer, function1, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
