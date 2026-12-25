package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = (ContentScope) this.f$0;
                ShadeHeaderViewModel shadeHeaderViewModel = (ShadeHeaderViewModel) this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                ShadeHeaderKt.ExpandedShadeHeader(contentScope, shadeHeaderViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                ContentScope contentScope2 = (ContentScope) this.f$0;
                ShadeHeaderViewModel shadeHeaderViewModel2 = (ShadeHeaderViewModel) this.f$1;
                Modifier modifier2 = this.f$2;
                int i3 = this.f$3;
                int i4 = this.f$4;
                ((Integer) obj2).intValue();
                ShadeHeaderKt.QuickSettingsOverlayPrivacyChip(contentScope2, shadeHeaderViewModel2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                int i5 = this.f$3;
                Modifier modifier3 = this.f$2;
                Function2 function2 = (Function2) this.f$0;
                Function2 function22 = (Function2) this.f$1;
                int i6 = this.f$4;
                ((Integer) obj2).getClass();
                ShadeHeaderKt.CutoutAwareShadeHeader(i5, modifier3, function2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i6 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
