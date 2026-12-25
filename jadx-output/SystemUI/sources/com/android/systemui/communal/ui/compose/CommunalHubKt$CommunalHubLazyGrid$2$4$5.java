package com.android.systemui.communal.ui.compose;

import android.util.SizeF;
import android.widget.RemoteViews;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$CommunalHubLazyGrid$2$4$5 implements Function3 {
    public /* synthetic */ ContentListState $contentListState;
    public /* synthetic */ long $dpSize;
    public /* synthetic */ Ref$ObjectRef $dragDropState;
    public /* synthetic */ MutableState $draggingPlaceHolderAlpha$delegate;
    public /* synthetic */ int $index;
    public /* synthetic */ RemoteViews.InteractionHandler $interactionHandler;
    public /* synthetic */ boolean $isItemDragging;
    public /* synthetic */ State $isVisible$delegate;
    public /* synthetic */ CommunalContentModel $item;
    public /* synthetic */ State $itemAlpha;
    public /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
    public /* synthetic */ boolean $selected;
    public /* synthetic */ SizeF $size;
    public /* synthetic */ LazyGridItemScope $this_itemsIndexed;
    public /* synthetic */ BaseCommunalViewModel $viewModel;
    public /* synthetic */ WidgetConfigurator $widgetConfigurator;
    public /* synthetic */ CommunalAppWidgetSection $widgetSection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHubLazyGrid$2$4$5$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function3 {
        public /* synthetic */ ContentListState $contentListState;
        public /* synthetic */ long $dpSize;
        public /* synthetic */ MutableState $draggingPlaceHolderAlpha$delegate;
        public /* synthetic */ int $index;
        public /* synthetic */ RemoteViews.InteractionHandler $interactionHandler;
        public /* synthetic */ boolean $isItemDragging;
        public /* synthetic */ State $isVisible$delegate;
        public /* synthetic */ CommunalContentModel $item;
        public /* synthetic */ State $itemAlpha;
        public /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
        public /* synthetic */ boolean $selected;
        public /* synthetic */ SizeF $size;
        public /* synthetic */ BaseCommunalViewModel $viewModel;
        public /* synthetic */ WidgetConfigurator $widgetConfigurator;
        public /* synthetic */ CommunalAppWidgetSection $widgetSection;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            CommunalContentModel communalContentModel = this.$item;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Composer composer = (Composer) obj2;
            int iIntValue = ((Number) obj3).intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= composer.changed(zBooleanValue) ? 4 : 2;
            }
            if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1146684642, iIntValue, -1, "com.android.systemui.communal.ui.compose.CommunalHubLazyGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunalHub.kt:1134)");
                }
                Modifier.Companion companion = Modifier.Companion;
                Modifier modifierM498requiredSize6HolHcs = SizeKt.m498requiredSize6HolHcs(companion, this.$dpSize);
                boolean z = ((communalContentModel instanceof CommunalContentModel.WidgetPlaceholder) || this.$isItemDragging) ? false : true;
                State state = this.$itemAlpha;
                if (z) {
                    CommunalHubKt$CommunalHubLazyGrid$2$4$6$1 communalHubKt$CommunalHubLazyGrid$2$4$6$1 = new CommunalHubKt$CommunalHubLazyGrid$2$4$6$1(1);
                    communalHubKt$CommunalHubLazyGrid$2$4$6$1.$itemAlpha = state;
                    VarHandle.storeStoreFence();
                    modifierM498requiredSize6HolHcs = modifierM498requiredSize6HolHcs.then(GraphicsLayerModifierKt.graphicsLayer(companion, communalHubKt$CommunalHubLazyGrid$2$4$6$1));
                }
                boolean z2 = this.$selected && !zBooleanValue;
                boolean zBooleanValue2 = ((Boolean) this.$isVisible$delegate.getValue()).booleanValue();
                BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
                SizeF sizeF = this.$size;
                WidgetConfigurator widgetConfigurator = this.$widgetConfigurator;
                int i = this.$index;
                ContentListState contentListState = this.$contentListState;
                RemoteViews.InteractionHandler interactionHandler = this.$interactionHandler;
                CommunalAppWidgetSection communalAppWidgetSection = this.$widgetSection;
                ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
                MutableState mutableState = this.$draggingPlaceHolderAlpha$delegate;
                Object objRememberedValue = composer.rememberedValue();
                Object obj4 = objRememberedValue;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    CommunalHubKt$CommunalHubLazyGrid$2$4$7$1 communalHubKt$CommunalHubLazyGrid$2$4$7$1 = new CommunalHubKt$CommunalHubLazyGrid$2$4$7$1(1);
                    communalHubKt$CommunalHubLazyGrid$2$4$7$1.$draggingPlaceHolderAlpha$delegate = mutableState;
                    VarHandle.storeStoreFence();
                    composer.updateRememberedValue(communalHubKt$CommunalHubLazyGrid$2$4$7$1);
                    obj4 = communalHubKt$CommunalHubLazyGrid$2$4$7$1;
                }
                CommunalHubKt.CommunalContent(communalContentModel, baseCommunalViewModel, sizeF, z2, modifierM498requiredSize6HolHcs, widgetConfigurator, i, contentListState, interactionHandler, communalAppWidgetSection, resizeableItemFrameViewModel, null, zBooleanValue2, (Function0) obj4, composer, 0, 2048);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Modifier modifier = (Modifier) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        CommunalContentModel communalContentModel = this.$item;
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(modifier) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1539705348, iIntValue, -1, "com.android.systemui.communal.ui.compose.CommunalHubLazyGrid.<anonymous>.<anonymous>.<anonymous> (CommunalHub.kt:1127)");
            }
            int i = iIntValue;
            String key = communalContentModel.getKey();
            LazyGridItemScope lazyGridItemScope = this.$this_itemsIndexed;
            boolean z = this.$selected;
            long j = this.$dpSize;
            boolean z2 = this.$isItemDragging;
            BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
            SizeF sizeF = this.$size;
            WidgetConfigurator widgetConfigurator = this.$widgetConfigurator;
            int i2 = this.$index;
            ContentListState contentListState = this.$contentListState;
            RemoteViews.InteractionHandler interactionHandler = this.$interactionHandler;
            CommunalAppWidgetSection communalAppWidgetSection = this.$widgetSection;
            ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
            State state = this.$itemAlpha;
            State state2 = this.$isVisible$delegate;
            MutableState mutableState = this.$draggingPlaceHolderAlpha$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$dpSize = j;
            anonymousClass1.$item = communalContentModel;
            anonymousClass1.$isItemDragging = z2;
            anonymousClass1.$selected = z;
            anonymousClass1.$viewModel = baseCommunalViewModel;
            anonymousClass1.$size = sizeF;
            anonymousClass1.$widgetConfigurator = widgetConfigurator;
            anonymousClass1.$index = i2;
            anonymousClass1.$contentListState = contentListState;
            anonymousClass1.$interactionHandler = interactionHandler;
            anonymousClass1.$widgetSection = communalAppWidgetSection;
            anonymousClass1.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
            anonymousClass1.$itemAlpha = state;
            anonymousClass1.$isVisible$delegate = state2;
            anonymousClass1.$draggingPlaceHolderAlpha$delegate = mutableState;
            VarHandle.storeStoreFence();
            GridDragDropStateKt.DraggableItem(lazyGridItemScope, (GridDragDropState) this.$dragDropState.element, key, communalContentModel instanceof CommunalContentModel.WidgetContent, z, modifier, ComposableLambdaKt.rememberComposableLambda(1146684642, true, anonymousClass1, composer, 54), composer, ((i << 15) & 458752) | 1572864, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
