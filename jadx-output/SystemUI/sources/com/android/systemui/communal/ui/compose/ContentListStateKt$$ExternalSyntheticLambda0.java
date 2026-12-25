package com.android.systemui.communal.ui.compose;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ContentListStateKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ BaseCommunalViewModel f$0;
    public /* synthetic */ WidgetConfigurator f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BaseCommunalViewModel baseCommunalViewModel = this.f$0;
        WidgetConfigurator widgetConfigurator = this.f$1;
        Integer num = (Integer) obj3;
        num.intValue();
        baseCommunalViewModel.onAddWidget((ComponentName) obj, (UserHandle) obj2, num, widgetConfigurator);
        return Unit.INSTANCE;
    }
}
