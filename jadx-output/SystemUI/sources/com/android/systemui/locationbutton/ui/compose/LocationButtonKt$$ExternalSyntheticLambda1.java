package com.android.systemui.locationbutton.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.locationbutton.ui.viewmodel.LocationButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationButtonKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LocationButtonViewModel.Factory f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ LocationButtonKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LocationButtonViewModel.Factory factory = this.f$0;
                int i = this.f$1;
                Function0 function0 = this.f$2;
                Modifier modifier = this.f$3;
                int i2 = this.f$4;
                int i3 = this.f$5;
                ((Integer) obj2).intValue();
                LocationButtonKt.LocationButton(factory, i, function0, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                break;
            default:
                LocationButtonViewModel.Factory factory2 = this.f$0;
                int i4 = this.f$1;
                Function0 function02 = this.f$2;
                Modifier modifier2 = this.f$3;
                int i5 = this.f$4;
                int i6 = this.f$5;
                ((Integer) obj2).intValue();
                LocationButtonKt.LocationButton(factory2, i4, function02, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
