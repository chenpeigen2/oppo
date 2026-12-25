package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumePanelButtonKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Icon f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Icon icon = this.f$1;
        boolean z = this.f$2;
        Function1 function1 = this.f$3;
        boolean z2 = this.f$4;
        Modifier modifier = this.f$5;
        boolean z3 = this.f$6;
        Function1 function12 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        VolumePanelButtonKt.VolumePanelButton(str, icon, z, function1, z2, modifier, z3, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
