package com.android.systemui.statusbar.systemstatusicons.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemStatusIconsLegacyKt$$ExternalSyntheticLambda2 implements Function6 {
    public /* synthetic */ TintedIconManager f$0;

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        TintedIconManager tintedIconManager = this.f$0;
        StatusBarIconController statusBarIconController = (StatusBarIconController) obj;
        StatusIconContainer statusIconContainer = (StatusIconContainer) obj2;
        Function1 function1 = (Function1) obj3;
        Modifier modifier = (Modifier) obj4;
        Composer composer = (Composer) obj5;
        int iIntValue = ((Integer) obj6).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(680564835, iIntValue, -1, "com.android.systemui.statusbar.systemstatusicons.ui.compose.movableSystemStatusIconsLegacyAndroidView.<anonymous> (SystemStatusIconsLegacy.kt:139)");
        }
        int i = iIntValue & 14;
        int i2 = iIntValue << 3;
        SystemStatusIconsLegacyKt.SystemStatusIconsLegacyAndroidView(statusBarIconController, tintedIconManager, statusIconContainer, function1, modifier, composer, (i2 & 57344) | i | (i2 & 896) | (i2 & 7168));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
