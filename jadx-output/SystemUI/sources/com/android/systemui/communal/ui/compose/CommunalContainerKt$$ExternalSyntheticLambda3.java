package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColors;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ CommunalBackgroundType f$1;
    public /* synthetic */ CommunalColors f$2;
    public /* synthetic */ CommunalContent f$3;
    public /* synthetic */ AmbientStatusBarSection f$4;
    public /* synthetic */ CommunalViewModel f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        CommunalBackgroundType communalBackgroundType = this.f$1;
        CommunalColors communalColors = this.f$2;
        CommunalContent communalContent = this.f$3;
        AmbientStatusBarSection ambientStatusBarSection = this.f$4;
        CommunalViewModel communalViewModel = this.f$5;
        Modifier modifier = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        CommunalContainerKt.CommunalScene(contentScope, communalBackgroundType, communalColors, communalContent, ambientStatusBarSection, communalViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
