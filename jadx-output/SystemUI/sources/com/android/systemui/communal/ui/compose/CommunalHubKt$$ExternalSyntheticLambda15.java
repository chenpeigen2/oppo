package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda15 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.f$0;
                Function2 function2 = (Function2) this.f$1;
                int i = this.f$2;
                ((Integer) obj2).intValue();
                CommunalHubKt.AccessibilityContainer(baseCommunalViewModel, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                LazyGridState lazyGridState = (LazyGridState) this.f$1;
                BaseCommunalViewModel baseCommunalViewModel2 = (BaseCommunalViewModel) this.f$0;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                CommunalHubKt.ObserveScrollEffect(lazyGridState, baseCommunalViewModel2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                Modifier modifier = (Modifier) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                int i3 = this.f$2;
                ((Integer) obj2).intValue();
                CommunalHubKt.AnimatedWidgetPlaceholder(modifier, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
