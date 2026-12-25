package com.android.systemui.bouncer.ui.composable;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda40 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda40(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ColumnScope columnScope = (ColumnScope) this.f$0;
                float f = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                BouncerContentKt.m5496DynamicSpacerziNgDLE(columnScope, f, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = (BouncerOverlayContentViewModel) this.f$0;
                float f2 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                BouncerContentKt.m5498UserSwitcherDropdownziNgDLE(bouncerOverlayContentViewModel, f2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
