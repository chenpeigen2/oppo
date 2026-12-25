package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ContentListStateKt {
    public static final ContentListState rememberContentListState(WidgetConfigurator widgetConfigurator, List<? extends CommunalContentModel> list, BaseCommunalViewModel baseCommunalViewModel, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1560096318, i, -1, "com.android.systemui.communal.ui.compose.rememberContentListState (ContentListState.kt:36)");
        }
        boolean zChanged = composer.changed(list);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            ContentListStateKt$$ExternalSyntheticLambda0 contentListStateKt$$ExternalSyntheticLambda0 = new ContentListStateKt$$ExternalSyntheticLambda0();
            contentListStateKt$$ExternalSyntheticLambda0.f$0 = baseCommunalViewModel;
            contentListStateKt$$ExternalSyntheticLambda0.f$1 = widgetConfigurator;
            VarHandle.storeStoreFence();
            ContentListState contentListState = new ContentListState(list, contentListStateKt$$ExternalSyntheticLambda0, new ContentListStateKt$rememberContentListState$1$2(4, baseCommunalViewModel, BaseCommunalViewModel.class, "onDeleteWidget", "onDeleteWidget(ILjava/lang/String;Landroid/content/ComponentName;I)V", 0), new ContentListStateKt$rememberContentListState$1$3(1, baseCommunalViewModel, BaseCommunalViewModel.class, "onReorderWidgets", "onReorderWidgets(Ljava/util/Map;)V", 0), new ContentListStateKt$rememberContentListState$1$4(5, baseCommunalViewModel, BaseCommunalViewModel.class, "onResizeWidget", "onResizeWidget(IILjava/util/Map;Landroid/content/ComponentName;I)V", 0));
            composer.updateRememberedValue(contentListState);
            objRememberedValue = contentListState;
        }
        ContentListState contentListState2 = (ContentListState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return contentListState2;
    }
}
