package com.android.systemui.statusbar.notification.collection.coordinator;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.OplusNotifCoordinatorsEx;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.oplus.systemui.notification.NotificationSortEx;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotifCoordinatorsImpl implements NotifCoordinators {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotifCoordinators";
    private final List<Coordinator> mCoordinators;
    private final List<Object> mCoreCoordinators = new ArrayList();
    private final List<NotifSectioner> mOrderedSections;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotifCoordinatorsImpl(SectionStyleProvider sectionStyleProvider, HideLocallyDismissedNotifsCoordinator hideLocallyDismissedNotifsCoordinator, HideNotifsForOtherUsersCoordinator hideNotifsForOtherUsersCoordinator, KeyguardCoordinator keyguardCoordinator, OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, RankingCoordinator rankingCoordinator, ColorizedFgsCoordinator colorizedFgsCoordinator, DeviceProvisionedCoordinator deviceProvisionedCoordinator, BubbleCoordinator bubbleCoordinator, HeadsUpCoordinator headsUpCoordinator, GutsCoordinator gutsCoordinator, ConversationCoordinator conversationCoordinator, DebugModeCoordinator debugModeCoordinator, GroupCountCoordinator groupCountCoordinator, GroupWhenCoordinator groupWhenCoordinator, MediaCoordinator mediaCoordinator, PreparationCoordinator preparationCoordinator, RemoteInputCoordinator remoteInputCoordinator, RowAlertTimeCoordinator rowAlertTimeCoordinator, RowAppearanceCoordinator rowAppearanceCoordinator, StackCoordinator stackCoordinator, ShadeEventCoordinator shadeEventCoordinator, SmartspaceDedupingCoordinator smartspaceDedupingCoordinator, ViewConfigCoordinator viewConfigCoordinator, VisualStabilityCoordinator visualStabilityCoordinator, SensitiveContentCoordinator sensitiveContentCoordinator, DismissibilityCoordinator dismissibilityCoordinator, NotificationStatsLoggerCoordinator notificationStatsLoggerCoordinator, BundleCoordinator bundleCoordinator, Lazy lazy, Lazy lazy2, SummarizationCoordinator summarizationCoordinator, HighlightsCoordinator highlightsCoordinator, HsuCoordinator hsuCoordinator) {
        ArrayList arrayList = new ArrayList();
        this.mCoordinators = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.mOrderedSections = arrayList2;
        arrayList.add(hideLocallyDismissedNotifsCoordinator);
        arrayList.add(hideNotifsForOtherUsersCoordinator);
        arrayList.add(keyguardCoordinator);
        arrayList.add(lockScreenMinimalismCoordinator);
        arrayList.add(originalUnseenKeyguardCoordinator);
        arrayList.add(rankingCoordinator);
        arrayList.add(colorizedFgsCoordinator);
        arrayList.add(deviceProvisionedCoordinator);
        arrayList.add(bubbleCoordinator);
        arrayList.add(debugModeCoordinator);
        arrayList.add(conversationCoordinator);
        arrayList.add(groupCountCoordinator);
        arrayList.add(groupWhenCoordinator);
        arrayList.add(mediaCoordinator);
        arrayList.add(rowAlertTimeCoordinator);
        arrayList.add(rowAppearanceCoordinator);
        arrayList.add(stackCoordinator);
        arrayList.add(shadeEventCoordinator);
        arrayList.add(viewConfigCoordinator);
        arrayList.add(visualStabilityCoordinator);
        arrayList.add(sensitiveContentCoordinator);
        arrayList.add(smartspaceDedupingCoordinator);
        arrayList.add(headsUpCoordinator);
        arrayList.add(gutsCoordinator);
        arrayList.add(preparationCoordinator);
        arrayList.add(remoteInputCoordinator);
        arrayList.add(dismissibilityCoordinator);
        arrayList.add(summarizationCoordinator);
        arrayList.add(notificationStatsLoggerCoordinator);
        arrayList2.add(lockScreenMinimalismCoordinator.getTopOngoingSectioner());
        arrayList2.add(headsUpCoordinator.getSectioner());
        arrayList2.add(lockScreenMinimalismCoordinator.getTopUnseenSectioner());
        arrayList2.add(colorizedFgsCoordinator.getSectioner());
        arrayList2.add(conversationCoordinator.getPriorityPeopleSectioner());
        arrayList2.add(conversationCoordinator.getPeopleAlertingSectioner());
        arrayList2.add(rankingCoordinator.getAlertingSectioner());
        arrayList2.add(rankingCoordinator.getSilentSectioner());
        arrayList2.add(rankingCoordinator.getMinimizedSectioner());
        ((NotificationSortEx) lazy.get()).modifyOrderedSection(conversationCoordinator, headsUpCoordinator, arrayList2);
        sectionStyleProvider.setMinimizedSections(SetsKt__SetsJVMKt.setOf(rankingCoordinator.getMinimizedSectioner()));
        sectionStyleProvider.setSilentSections(CollectionsKt__CollectionsKt.listOf((Object[]) new NotifSectioner[]{rankingCoordinator.getSilentSectioner(), rankingCoordinator.getMinimizedSectioner()}));
        ((OplusNotifCoordinatorsEx) lazy2.get()).init(arrayList, arrayList2, rankingCoordinator);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        Iterator<Object> it = this.mCoreCoordinators.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        Iterator<Coordinator> it2 = this.mCoordinators.iterator();
        while (it2.hasNext()) {
            it2.next().attach(notifPipeline);
        }
        notifPipeline.setSections(this.mOrderedSections);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.NotifCoordinators, com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump("core coordinators", this.mCoreCoordinators);
        pipelineDumper.dump("normal coordinators", this.mCoordinators);
    }
}
