package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.PathSpec;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ PathSpec f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ float f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ Integer f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Modifier f$7;
    public /* synthetic */ String f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PathSpec pathSpec = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        List list = this.f$3;
        Integer num = this.f$4;
        boolean z = this.f$5;
        Function0 function0 = this.f$6;
        Modifier modifier = this.f$7;
        String str = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).intValue();
        UnifiedBatteryKt.BatteryCanvas(pathSpec, f, f2, list, num, z, function0, modifier, str, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
