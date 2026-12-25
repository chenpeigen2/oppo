package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda22 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = (Function0) this.f$0;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                FooterActionsKt.IconButton(modifier, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                Function0 function02 = (Function0) this.f$0;
                Modifier modifier2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                FooterActionsKt.IconButton(modifier2, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                FooterActionsButtonViewModel footerActionsButtonViewModel = (FooterActionsButtonViewModel) this.f$0;
                Modifier modifier3 = this.f$2;
                int i3 = this.f$3;
                ((Integer) obj2).getClass();
                FooterActionsKt.IconButton(footerActionsButtonViewModel, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
