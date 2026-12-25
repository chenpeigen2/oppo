package com.android.systemui.communal.ui.view.layout.sections;

import com.android.systemui.R;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel;
import com.android.systemui.communal.widgets.CommunalAppWidgetHostView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalAppWidgetSection$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalAppWidgetViewModel f$0;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget f$1;

    public /* synthetic */ CommunalAppWidgetSection$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                CommunalAppWidgetViewModel communalAppWidgetViewModel = this.f$0;
                CommunalContentModel.WidgetContent.Widget widget = this.f$1;
                String str = CommunalAppWidgetSection.TAG;
                communalAppWidgetViewModel.removeListener(widget.getAppWidgetId());
                ((CommunalAppWidgetHostView) obj).setTag(R.id.communal_widget_listener_tag, null);
                break;
            default:
                CommunalAppWidgetViewModel communalAppWidgetViewModel2 = this.f$0;
                CommunalContentModel.WidgetContent.Widget widget2 = this.f$1;
                String str2 = CommunalAppWidgetSection.TAG;
                communalAppWidgetViewModel2.removeListener(widget2.getAppWidgetId());
                break;
        }
        return Unit.INSTANCE;
    }
}
