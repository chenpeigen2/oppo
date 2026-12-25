package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.common.shared.model.Text;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemContent;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemsAdapter;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HeadlineItemsAdapterImpl implements HeadlineItemsAdapter {
    private static final Companion Companion = new Companion();
    private final Flow canShowHeadline;
    private final Flow headlineItems;
    private final OngoingActivityChipsViewModel ongoingActivityChipsViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final List<HeadlineItemContent> endContents(OngoingActivityChipModel.Active active) {
            List<HeadlineItemContent> listListOf;
            HeadlineItemContent headlineContent = toHeadlineContent(active.getContent());
            return (headlineContent == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(headlineContent)) == null) ? CollectionsKt__CollectionsKt.emptyList() : listListOf;
        }

        public final List<HeadlineItemContent> startContents(OngoingActivityChipModel.Active active) {
            HeadlineItemContent headlineIcon;
            List<HeadlineItemContent> listListOf;
            OngoingActivityChipModel.ChipIcon icon = active.getIcon();
            return (icon == null || (headlineIcon = toHeadlineIcon(icon)) == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(headlineIcon)) == null) ? CollectionsKt__CollectionsKt.emptyList() : listListOf;
        }

        public final HeadlineItemContent toHeadlineContent(OngoingActivityChipModel.Content content) {
            if (content instanceof OngoingActivityChipModel.Content.Countdown) {
                return new HeadlineItemContent.TextBasedContent.TextItem(new Text.Loaded(NumberFormat.getIntegerInstance().format(((OngoingActivityChipModel.Content.Countdown) content).getSecondsUntilStarted())));
            }
            if (content instanceof OngoingActivityChipModel.Content.ShortTimeDelta) {
                OngoingActivityChipModel.Content.ShortTimeDelta shortTimeDelta = (OngoingActivityChipModel.Content.ShortTimeDelta) content;
                return new HeadlineItemContent.TextBasedContent.ShortTimeDelta(shortTimeDelta.getTime(), shortTimeDelta.getTimeSource());
            }
            if (content instanceof OngoingActivityChipModel.Content.Timer) {
                return new HeadlineItemContent.TextBasedContent.TimerItem((OngoingActivityChipModel.Content.Timer) content);
            }
            if (content instanceof OngoingActivityChipModel.Content.Text) {
                return new HeadlineItemContent.TextBasedContent.TextItem(new Text.Loaded(((OngoingActivityChipModel.Content.Text) content).getText()));
            }
            if (content instanceof OngoingActivityChipModel.Content.TextVariants) {
                String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) ((OngoingActivityChipModel.Content.TextVariants) content).getTextVariants());
                if (str != null) {
                    return new HeadlineItemContent.TextBasedContent.TextItem(new Text.Loaded(str));
                }
                return null;
            }
            if (Intrinsics.areEqual(content, OngoingActivityChipModel.Content.IconOnly.INSTANCE)) {
                return null;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }

        public final HeadlineItemContent toHeadlineIcon(OngoingActivityChipModel.ChipIcon chipIcon) {
            if (chipIcon instanceof OngoingActivityChipModel.ChipIcon.SingleColorIcon) {
                return new HeadlineItemContent.IconItem(((OngoingActivityChipModel.ChipIcon.SingleColorIcon) chipIcon).getImpl());
            }
            if (chipIcon instanceof OngoingActivityChipModel.ChipIcon.StatusBarNotificationIcon) {
                return new HeadlineItemContent.ImageViewItem(((OngoingActivityChipModel.ChipIcon.StatusBarNotificationIcon) chipIcon).getNotificationKey());
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    public HeadlineItemsAdapterImpl(StatusBarVisibilityInteractor statusBarVisibilityInteractor, OngoingActivityChipsViewModel ongoingActivityChipsViewModel) {
        this.ongoingActivityChipsViewModel = ongoingActivityChipsViewModel;
        Flow flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
        this.canShowHeadline = flowFlowOf;
        Flow flowCombine = FlowKt.combine(flowFlowOf, ongoingActivityChipsViewModel.getChips(), HeadlineItemsAdapterImpl$headlineItems$3.INSTANCE);
        HeadlineItemsAdapterImpl$special$$inlined$map$1 headlineItemsAdapterImpl$special$$inlined$map$1 = new HeadlineItemsAdapterImpl$special$$inlined$map$1();
        headlineItemsAdapterImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.headlineItems = headlineItemsAdapterImpl$special$$inlined$map$1;
    }

    @Override // com.android.systemui.headline.ui.viewmodel.HeadlineItemsAdapter
    public Flow getHeadlineItems() {
        return this.headlineItems;
    }
}
