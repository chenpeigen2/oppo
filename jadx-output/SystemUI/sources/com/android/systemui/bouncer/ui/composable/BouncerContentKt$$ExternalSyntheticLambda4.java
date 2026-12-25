package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = (ContentScope) this.f$0;
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = (BouncerOverlayContentViewModel) this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                BouncerContentKt.BelowUserSwitcherLayout(contentScope, bouncerOverlayContentViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                ContentScope contentScope2 = (ContentScope) this.f$0;
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel2 = (BouncerOverlayContentViewModel) this.f$1;
                Modifier modifier2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                BouncerContentKt.StandardLayout(contentScope2, bouncerOverlayContentViewModel2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            case 2:
                ContentScope contentScope3 = (ContentScope) this.f$0;
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel3 = (BouncerOverlayContentViewModel) this.f$1;
                Modifier modifier3 = this.f$2;
                int i3 = this.f$3;
                ((Integer) obj2).getClass();
                BouncerContentKt.BesideUserSwitcherLayout(contentScope3, bouncerOverlayContentViewModel3, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
            case 3:
                ContentScope contentScope4 = (ContentScope) this.f$0;
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel4 = (BouncerOverlayContentViewModel) this.f$1;
                Modifier modifier4 = this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).getClass();
                BouncerContentKt.SplitLayout(contentScope4, bouncerOverlayContentViewModel4, modifier4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
            case 4:
                ContentScope contentScope5 = (ContentScope) this.f$0;
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel5 = (BouncerOverlayContentViewModel) this.f$1;
                Modifier modifier5 = this.f$2;
                int i5 = this.f$3;
                ((Integer) obj2).getClass();
                BouncerContentKt.OutputArea(contentScope5, bouncerOverlayContentViewModel5, modifier5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
                break;
            default:
                Function0 function0 = (Function0) this.f$0;
                Modifier modifier6 = this.f$2;
                Function3 function3 = (Function3) this.f$1;
                int i6 = this.f$3;
                ((Integer) obj2).getClass();
                BouncerContentKt.BouncerOutlinedButton(function0, modifier6, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i6 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
