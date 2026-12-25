package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.bouncer.ui.viewmodel.ActionButtonAppearance;
import com.android.systemui.common.shared.model.Icon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ Icon f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ ActionButtonAppearance f$7;
    public /* synthetic */ Function0 f$8;
    public /* synthetic */ long f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Icon icon = this.f$0;
        boolean z = this.f$1;
        Function0 function0 = this.f$2;
        String str = this.f$3;
        Function0 function02 = this.f$4;
        Function0 function03 = this.f$5;
        String str2 = this.f$6;
        ActionButtonAppearance actionButtonAppearance = this.f$7;
        Function0 function04 = this.f$8;
        long j = this.f$9;
        int i = this.f$10;
        int i2 = this.f$11;
        ((Integer) obj2).intValue();
        PinBouncerKt.m5505ActionButton6RhP_wg(icon, z, function0, str, function02, function03, str2, actionButtonAppearance, function04, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
