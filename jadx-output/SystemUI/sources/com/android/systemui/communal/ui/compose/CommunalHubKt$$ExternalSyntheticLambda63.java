package com.android.systemui.communal.ui.compose;

import android.util.SizeF;
import android.widget.RemoteViews;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda63 implements Function2 {
    public /* synthetic */ CommunalContentModel f$0;
    public /* synthetic */ BaseCommunalViewModel f$1;
    public /* synthetic */ ResizeableItemFrameViewModel f$10;
    public /* synthetic */ ContentScope f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ Function0 f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$16;
    public /* synthetic */ SizeF f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ WidgetConfigurator f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ ContentListState f$7;
    public /* synthetic */ RemoteViews.InteractionHandler f$8;
    public /* synthetic */ CommunalAppWidgetSection f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CommunalContentModel communalContentModel = this.f$0;
        BaseCommunalViewModel baseCommunalViewModel = this.f$1;
        SizeF sizeF = this.f$2;
        boolean z = this.f$3;
        Modifier modifier = this.f$4;
        WidgetConfigurator widgetConfigurator = this.f$5;
        int i = this.f$6;
        ContentListState contentListState = this.f$7;
        RemoteViews.InteractionHandler interactionHandler = this.f$8;
        CommunalAppWidgetSection communalAppWidgetSection = this.f$9;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$10;
        ContentScope contentScope = this.f$11;
        boolean z2 = this.f$12;
        Function0 function0 = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$16;
        ((Integer) obj2).getClass();
        CommunalHubKt.CommunalContent(communalContentModel, baseCommunalViewModel, sizeF, z, modifier, widgetConfigurator, i, contentListState, interactionHandler, communalAppWidgetSection, resizeableItemFrameViewModel, contentScope, z2, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
