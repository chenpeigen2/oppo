package com.android.compose.animation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Expandable f$0;
    public /* synthetic */ ExpandableController f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ MutableInteractionSource f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ Function3 f$8;
    public /* synthetic */ int f$9;

    public /* synthetic */ ExpandableKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Expandable expandable = this.f$0;
                ExpandableControllerImpl expandableControllerImpl = (ExpandableControllerImpl) this.f$1;
                Modifier modifier = this.f$2;
                Function1 function1 = this.f$3;
                String str = this.f$4;
                MutableInteractionSource mutableInteractionSource = this.f$5;
                boolean z = this.f$6;
                boolean z2 = this.f$7;
                Function3 function3 = this.f$8;
                int i = this.f$9;
                int i2 = this.f$10;
                ((Integer) obj2).getClass();
                ExpandableKt.Expandable(expandable, expandableControllerImpl, modifier, function1, str, mutableInteractionSource, z, z2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Expandable expandable2 = this.f$0;
                ExpandableController expandableController = this.f$1;
                Modifier modifier2 = this.f$2;
                Function1 function12 = this.f$3;
                String str2 = this.f$4;
                MutableInteractionSource mutableInteractionSource2 = this.f$5;
                boolean z3 = this.f$6;
                boolean z4 = this.f$7;
                Function3 function32 = this.f$8;
                int i3 = this.f$9;
                int i4 = this.f$10;
                ((Integer) obj2).intValue();
                ExpandableKt.Expandable(expandable2, expandableController, modifier2, function12, str2, mutableInteractionSource2, z3, z4, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
