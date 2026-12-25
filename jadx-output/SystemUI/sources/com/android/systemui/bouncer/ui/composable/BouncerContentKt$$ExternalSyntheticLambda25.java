package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda25 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ Function3 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda25(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = (BouncerOverlayContentViewModel) this.f$0;
                Function3 function3 = this.f$1;
                Function3 function32 = this.f$2;
                boolean z = this.f$3;
                Modifier modifier = this.f$4;
                int i = this.f$5;
                ((Integer) obj2).getClass();
                BouncerContentKt.FoldAware(bouncerOverlayContentViewModel, function3, function32, z, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ContentScope contentScope = (ContentScope) this.f$0;
                Function3 function33 = this.f$1;
                Function3 function34 = this.f$2;
                boolean z2 = this.f$3;
                Modifier modifier2 = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).getClass();
                BouncerContentKt.FoldableScene(contentScope, function33, function34, z2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
