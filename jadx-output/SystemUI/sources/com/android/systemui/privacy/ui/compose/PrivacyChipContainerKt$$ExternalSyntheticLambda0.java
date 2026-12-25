package com.android.systemui.privacy.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.animation.Expandable;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PrivacyChipContainerKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Set f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Expandable f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    public /* synthetic */ PrivacyChipContainerKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Set set = this.f$0;
                boolean z = this.f$1;
                Modifier modifier = this.f$2;
                boolean z2 = this.f$3;
                Expandable expandable = this.f$4;
                int i = this.f$5;
                int i2 = this.f$6;
                ((Integer) obj2).getClass();
                PrivacyChipContainerKt.PrivacyChipContainer(set, z, modifier, z2, expandable, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Set set2 = this.f$0;
                boolean z3 = this.f$1;
                Modifier modifier2 = this.f$2;
                boolean z4 = this.f$3;
                Expandable expandable2 = this.f$4;
                int i3 = this.f$5;
                int i4 = this.f$6;
                ((Integer) obj2).intValue();
                PrivacyChipContainerKt.PrivacyChipContainer(set2, z3, modifier2, z4, expandable2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
