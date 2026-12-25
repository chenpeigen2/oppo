package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                Modifier modifier = this.f$1;
                boolean z = this.f$2;
                Function3 function3 = this.f$3;
                int i = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).getClass();
                TooltipKt.Tooltip(str, modifier, z, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                String str2 = this.f$0;
                Modifier modifier2 = this.f$1;
                boolean z2 = this.f$2;
                Function3 function32 = this.f$3;
                int i3 = this.f$4;
                int i4 = this.f$5;
                ((Integer) obj2).intValue();
                TooltipKt.Tooltip(str2, modifier2, z2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
