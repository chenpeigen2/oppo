package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda27 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ int f$4;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda27(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = (BouncerOverlayContentViewModel) this.f$0;
                float f = this.f$1;
                boolean z = this.f$2;
                Modifier modifier = (Modifier) this.f$3;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                BouncerContentKt.m5497InputAreaDzVHIIc(bouncerOverlayContentViewModel, f, z, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                boolean z2 = this.f$2;
                List list = (List) this.f$0;
                float f2 = this.f$1;
                Function0 function0 = (Function0) this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                BouncerContentKt.m5499UserSwitcherDropdownMenu6a0pyJM(z2, list, f2, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
