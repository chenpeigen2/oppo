package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.shared.model.CommunalSceneDataSourceDelegator;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColors;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ CommunalViewModel f$1;
    public /* synthetic */ CommunalSceneDataSourceDelegator f$2;
    public /* synthetic */ CommunalColors f$3;
    public /* synthetic */ CommunalContent f$4;
    public /* synthetic */ AmbientStatusBarSection f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        CommunalViewModel communalViewModel = this.f$1;
        CommunalSceneDataSourceDelegator communalSceneDataSourceDelegator = this.f$2;
        CommunalColors communalColors = this.f$3;
        CommunalContent communalContent = this.f$4;
        AmbientStatusBarSection ambientStatusBarSection = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).intValue();
        CommunalContainerKt.CommunalContainer(modifier, communalViewModel, communalSceneDataSourceDelegator, communalColors, communalContent, ambientStatusBarSection, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
