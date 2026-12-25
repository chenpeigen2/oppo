package com.android.systemui.communal.ui.compose;

import android.widget.RemoteViews;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$3$1;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.util.ResizeUtils;
import com.android.systemui.communal.util.WindowSizeUtils;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda53 implements Function2 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ CommunalAppWidgetSection f$10;
    public /* synthetic */ ContentScope f$11;
    public /* synthetic */ WidgetConfigurator f$12;
    public /* synthetic */ MutableState f$13;
    public /* synthetic */ State f$2;
    public /* synthetic */ WindowSizeUtils.WindowSizeCategory f$3;
    public /* synthetic */ BaseCommunalViewModel f$4;
    public /* synthetic */ LazyGridState f$5;
    public /* synthetic */ Ref$ObjectRef f$6;
    public /* synthetic */ PaddingValues f$7;
    public /* synthetic */ ContentListState f$8;
    public /* synthetic */ RemoteViews.InteractionHandler f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WidgetConfigurator widgetConfigurator;
        LazyGridScope lazyGridScope;
        List<CommunalContentModel> listResizeOngoingItems;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        MutableState mutableState = this.f$1;
        State state = this.f$2;
        WindowSizeUtils.WindowSizeCategory windowSizeCategory = this.f$3;
        BaseCommunalViewModel baseCommunalViewModel = this.f$4;
        LazyGridState lazyGridState = this.f$5;
        Ref$ObjectRef ref$ObjectRef2 = this.f$6;
        PaddingValues paddingValues = this.f$7;
        ContentListState contentListState = this.f$8;
        RemoteViews.InteractionHandler interactionHandler = this.f$9;
        CommunalAppWidgetSection communalAppWidgetSection = this.f$10;
        ContentScope contentScope = this.f$11;
        WidgetConfigurator widgetConfigurator2 = this.f$12;
        MutableState mutableState2 = this.f$13;
        LazyGridScope lazyGridScope2 = (LazyGridScope) obj;
        SizeInfo sizeInfo = (SizeInfo) obj2;
        mutableState.setValue(sizeInfo);
        T t = ref$ObjectRef.element;
        if (sizeInfo != null) {
            widgetConfigurator = widgetConfigurator2;
            lazyGridScope = lazyGridScope2;
            listResizeOngoingItems = ResizeUtils.INSTANCE.resizeOngoingItems((List) t, (int) (sizeInfo.m5662getGridSizeYbymL2g() & 4294967295L));
        } else {
            widgetConfigurator = widgetConfigurator2;
            lazyGridScope = lazyGridScope2;
            listResizeOngoingItems = (List) t;
        }
        CommunalHubKt$$ExternalSyntheticLambda59 communalHubKt$$ExternalSyntheticLambda59 = new CommunalHubKt$$ExternalSyntheticLambda59();
        CommunalHubKt$$ExternalSyntheticLambda30 communalHubKt$$ExternalSyntheticLambda30 = new CommunalHubKt$$ExternalSyntheticLambda30(1);
        communalHubKt$$ExternalSyntheticLambda30.f$0 = sizeInfo;
        VarHandle.storeStoreFence();
        int size = listResizeOngoingItems.size();
        CommunalHubKt$WidgetContent$3$1.AnonymousClass1 anonymousClass1 = new CommunalHubKt$WidgetContent$3$1.AnonymousClass1(2);
        anonymousClass1.$viewModel = communalHubKt$$ExternalSyntheticLambda59;
        anonymousClass1.$model = listResizeOngoingItems;
        VarHandle.storeStoreFence();
        CommunalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$2 communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$2 = new CommunalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$2();
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$2.$span = communalHubKt$$ExternalSyntheticLambda30;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$2.$items = listResizeOngoingItems;
        VarHandle.storeStoreFence();
        CommunalHubKt$WidgetContent$4$1$1 communalHubKt$WidgetContent$4$1$1 = new CommunalHubKt$WidgetContent$4$1$1(1);
        communalHubKt$WidgetContent$4$1$1.$viewModel = listResizeOngoingItems;
        VarHandle.storeStoreFence();
        CommunalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4 communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4 = new CommunalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4();
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$items = listResizeOngoingItems;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$sizeInfo$inlined = sizeInfo;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$selectedKey$inlined = state;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$windowSize$inlined = windowSizeCategory;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$viewModel$inlined = baseCommunalViewModel;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$gridState$inlined = lazyGridState;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$dragDropState$inlined = ref$ObjectRef2;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$minContentPadding$inlined = paddingValues;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$contentListState$inlined = contentListState;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$interactionHandler$inlined = interactionHandler;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$widgetSection$inlined = communalAppWidgetSection;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$contentScope$inlined = contentScope;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$widgetConfigurator$inlined = widgetConfigurator;
        communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4.$draggingPlaceHolderAlpha$delegate$inlined = mutableState2;
        VarHandle.storeStoreFence();
        lazyGridScope.items(size, anonymousClass1, communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$2, communalHubKt$WidgetContent$4$1$1, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, communalHubKt$CommunalHubLazyGrid_4jxnFak$lambda$131$$inlined$itemsIndexed$4));
        return Unit.INSTANCE;
    }
}
