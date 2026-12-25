package com.android.systemui.statusbar.systemstatusicons.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemStatusIconsLegacyKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ StatusBarIconController f$0;
    public /* synthetic */ StatusIconContainer f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ Modifier f$11;
    public /* synthetic */ Function6 f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ TintedIconManager f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StatusBarIconController statusBarIconController = this.f$0;
        StatusIconContainer statusIconContainer = this.f$1;
        TintedIconManager tintedIconManager = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        boolean z3 = this.f$7;
        boolean z4 = this.f$8;
        boolean z5 = this.f$9;
        boolean z6 = this.f$10;
        Modifier modifier = this.f$11;
        Function6 function6 = this.f$12;
        int i3 = this.f$13;
        int i4 = this.f$14;
        int i5 = this.f$15;
        ((Integer) obj2).intValue();
        SystemStatusIconsLegacyKt.SystemStatusIconsLegacy(statusBarIconController, statusIconContainer, tintedIconManager, z, z2, i, i2, z3, z4, z5, z6, modifier, function6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }
}
