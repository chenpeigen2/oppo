package com.android.systemui.communal.ui.view.layout.sections;

import android.util.SizeF;
import com.android.systemui.R;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel;
import com.android.systemui.communal.widgets.CommunalAppWidgetHostView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalAppWidgetSection$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ CommunalAppWidgetSection.WidgetAccessibilityDelegate f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget f$2;
    public /* synthetic */ CommunalAppWidgetViewModel f$3;
    public /* synthetic */ SizeF f$4;
    public /* synthetic */ boolean f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CommunalAppWidgetSection.WidgetAccessibilityDelegate widgetAccessibilityDelegate = this.f$0;
        boolean z = this.f$1;
        CommunalContentModel.WidgetContent.Widget widget = this.f$2;
        CommunalAppWidgetViewModel communalAppWidgetViewModel = this.f$3;
        SizeF sizeF = this.f$4;
        boolean z2 = this.f$5;
        CommunalAppWidgetHostView communalAppWidgetHostView = (CommunalAppWidgetHostView) obj;
        String str = CommunalAppWidgetSection.TAG;
        communalAppWidgetHostView.setAccessibilityDelegate(widgetAccessibilityDelegate);
        communalAppWidgetHostView.setImportantForAccessibility(z ? 0 : 4);
        communalAppWidgetHostView.setAppWidget(widget.getAppWidgetId(), widget.getProviderInfo());
        Object tag = communalAppWidgetHostView.getTag(R.id.communal_widget_listener_tag);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int appWidgetId = widget.getAppWidgetId();
        if (num == null || num.intValue() != appWidgetId) {
            communalAppWidgetViewModel.setListener(widget.getAppWidgetId(), communalAppWidgetHostView);
            communalAppWidgetHostView.setTag(R.id.communal_widget_listener_tag, Integer.valueOf(widget.getAppWidgetId()));
        }
        communalAppWidgetViewModel.updateSize(sizeF, communalAppWidgetHostView);
        if (z2) {
            communalAppWidgetHostView.startVisibilityTracking();
        } else {
            communalAppWidgetHostView.stopVisibilityTracking();
        }
        return Unit.INSTANCE;
    }
}
