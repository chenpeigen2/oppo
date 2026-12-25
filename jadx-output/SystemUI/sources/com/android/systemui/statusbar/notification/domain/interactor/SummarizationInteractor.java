package com.android.systemui.statusbar.notification.domain.interactor;

import android.graphics.drawable.AnimatedVectorDrawable;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.data.repository.SummarizationAnimationRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SummarizationInteractor {
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final Flow animationReadyEntryKeys;
    private final SummarizationAnimationRepository repository;
    private final ShadeInteractor shadeInteractor;
    private final Flow shadeStateAllowsAnimation;

    public SummarizationInteractor(SummarizationAnimationRepository summarizationAnimationRepository, ShadeInteractor shadeInteractor, ActiveNotificationsInteractor activeNotificationsInteractor) {
        this.repository = summarizationAnimationRepository;
        this.shadeInteractor = shadeInteractor;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        Flow flowIsShadeFullyExpanded = shadeInteractor.isShadeFullyExpanded();
        SummarizationInteractor$special$$inlined$map$1 summarizationInteractor$special$$inlined$map$1 = new SummarizationInteractor$special$$inlined$map$1();
        summarizationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsShadeFullyExpanded;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(summarizationInteractor$special$$inlined$map$1);
        this.shadeStateAllowsAnimation = flowDistinctUntilChanged;
        this.animationReadyEntryKeys = FlowKt.combine(activeNotificationsInteractor.getTopLevelRepresentativeNotifications(), flowDistinctUntilChanged, new SummarizationInteractor$animationReadyEntryKeys$1(this, null));
    }

    public final void cleanupEntry(NotificationEntry notificationEntry) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.notification_summarization_allow_animation to be enabled.");
    }

    public final ActiveNotificationsInteractor getActiveNotificationsInteractor() {
        return this.activeNotificationsInteractor;
    }

    public final Flow getAnimationReadyEntryKeys() {
        return this.animationReadyEntryKeys;
    }

    public final SummarizationAnimationRepository getRepository() {
        return this.repository;
    }

    public final ShadeInteractor getShadeInteractor() {
        return this.shadeInteractor;
    }

    public final Flow getShadeStateAllowsAnimation() {
        return this.shadeStateAllowsAnimation;
    }

    public final AnimatedVectorDrawable iconForEntry(String str) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.notification_summarization_allow_animation to be enabled.");
        return null;
    }

    public final void onTriggered(String str) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.notification_summarization_allow_animation to be enabled.");
    }

    public final void trackDecoratedEntry(NotificationEntry notificationEntry, AnimatedVectorDrawable animatedVectorDrawable) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.notification_summarization_allow_animation to be enabled.");
    }
}
