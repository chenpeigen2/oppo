package com.android.systemui.communal.ui.compose;

import android.util.SizeF;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda67 implements Function2 {
    public /* synthetic */ BaseCommunalViewModel f$0;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ SizeF f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ WidgetConfigurator f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ ContentListState f$7;
    public /* synthetic */ CommunalAppWidgetSection f$8;
    public /* synthetic */ ResizeableItemFrameViewModel f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BaseCommunalViewModel baseCommunalViewModel = this.f$0;
        CommunalContentModel.WidgetContent.Widget widget = this.f$1;
        SizeF sizeF = this.f$2;
        boolean z = this.f$3;
        WidgetConfigurator widgetConfigurator = this.f$4;
        Modifier modifier = this.f$5;
        int i = this.f$6;
        ContentListState contentListState = this.f$7;
        CommunalAppWidgetSection communalAppWidgetSection = this.f$8;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$9;
        boolean z2 = this.f$10;
        int i2 = this.f$11;
        int i3 = this.f$12;
        ((Integer) obj2).getClass();
        CommunalHubKt.WidgetContent(baseCommunalViewModel, widget, sizeF, z, widgetConfigurator, modifier, i, contentListState, communalAppWidgetSection, resizeableItemFrameViewModel, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }
}
