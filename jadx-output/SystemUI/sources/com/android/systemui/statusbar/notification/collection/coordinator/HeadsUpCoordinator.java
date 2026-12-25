package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import com.android.systemui.statusbar.notification.collection.provider.LaunchFullScreenIntentProvider;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionLogger;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationActionClickManager;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class HeadsUpCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "HeadsUpCoordinator";
    private final CoroutineScope applicationScope;
    private final Consumer<NotificationEntry> mActionPressListener;
    private NotifLifetimeExtender.OnEndLifetimeExtensionCallback mEndLifetimeExtension;
    private final DelayableExecutor mExecutor;
    private final HeadsUpManager mHeadsUpManager;
    private final HeadsUpViewBinder mHeadsUpViewBinder;
    private final NodeController mIncomingHeaderController;
    private final VisualInterruptionDecisionLogger mInterruptLogger;
    private final LaunchFullScreenIntentProvider mLaunchFullScreenIntentProvider;
    private final HeadsUpCoordinator$mLifetimeExtender$1 mLifetimeExtender;
    private final HeadsUpCoordinatorLogger mLogger;
    private final HeadsUpCoordinator$mNotifCollectionListener$1 mNotifCollectionListener;
    public NotifPipeline mNotifPipeline;
    private final HeadsUpCoordinator$mNotifPromoter$1 mNotifPromoter;
    private final HeadsUpCoordinator$mOnHeadsUpChangedListener$1 mOnHeadsUpChangedListener;
    private final NotificationRemoteInputManager mRemoteInputManager;
    private final SystemClock mSystemClock;
    private final VisualInterruptionDecisionProvider mVisualInterruptionDecisionProvider;
    private final NotifCollection notifCollection;
    private final NotificationActionClickManager notificationActionClickManager;
    private final NotifSectioner sectioner;
    private final StatusBarChipsUiEventLogger statusBarChipsUiEventLogger;
    private final StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor;
    private final ArrayMap<String, Long> mEntriesBindingUntil = new ArrayMap<>();
    private final ArrayMap<String, Long> mEntriesUpdateTimes = new ArrayMap<>();
    private final ArrayMap<String, Long> mFSIUpdateCandidates = new ArrayMap<>();
    public long mNow = -1;
    private final LinkedHashMap<String, PostedEntry> mPostedEntries = new LinkedHashMap<>();
    private final ArrayMap<NotificationEntry, Runnable> mNotifsExtendingLifetime = new ArrayMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PostedEntry {
        private final NotificationEntry entry;
        public boolean isBinding;
        public boolean isFromUserAction;
        public boolean isHeadsUpEntry;
        public boolean isPinnedByUser;
        private final String key;
        public boolean shouldHeadsUpAgain;
        public boolean shouldHeadsUpEver;
        public final boolean wasAdded;
        private UpdateSource wasUpdatedBy;

        public PostedEntry(NotificationEntry notificationEntry, boolean z, UpdateSource updateSource, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
            this.entry = notificationEntry;
            this.wasAdded = z;
            this.wasUpdatedBy = updateSource;
            this.shouldHeadsUpEver = z2;
            this.shouldHeadsUpAgain = z3;
            this.isFromUserAction = z4;
            this.isHeadsUpEntry = z5;
            this.isPinnedByUser = z6;
            this.isBinding = z7;
            this.key = notificationEntry.getKey();
        }

        public final NotificationEntry component1() {
            return this.entry;
        }

        public final UpdateSource component3() {
            return this.wasUpdatedBy;
        }

        public final PostedEntry copy(NotificationEntry notificationEntry, boolean z, UpdateSource updateSource, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
            return new PostedEntry(notificationEntry, z, updateSource, z2, z3, z4, z5, z6, z7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PostedEntry)) {
                return false;
            }
            PostedEntry postedEntry = (PostedEntry) obj;
            return Intrinsics.areEqual(this.entry, postedEntry.entry) && this.wasAdded == postedEntry.wasAdded && this.wasUpdatedBy == postedEntry.wasUpdatedBy && this.shouldHeadsUpEver == postedEntry.shouldHeadsUpEver && this.shouldHeadsUpAgain == postedEntry.shouldHeadsUpAgain && this.isFromUserAction == postedEntry.isFromUserAction && this.isHeadsUpEntry == postedEntry.isHeadsUpEntry && this.isPinnedByUser == postedEntry.isPinnedByUser && this.isBinding == postedEntry.isBinding;
        }

        public final boolean getCalculateShouldBeHeadsUpNoRetract() {
            if (isHeadsUpAlready()) {
                return true;
            }
            if (this.shouldHeadsUpEver) {
                return this.wasAdded || this.shouldHeadsUpAgain;
            }
            return false;
        }

        public final boolean getCalculateShouldBeHeadsUpStrict() {
            if (this.shouldHeadsUpEver) {
                return this.wasAdded || this.shouldHeadsUpAgain || isHeadsUpAlready();
            }
            return false;
        }

        public final NotificationEntry getEntry() {
            return this.entry;
        }

        public final String getKey() {
            return this.key;
        }

        public final boolean getShouldHeadsUpAgain() {
            return this.shouldHeadsUpAgain;
        }

        public final boolean getShouldHeadsUpEver() {
            return this.shouldHeadsUpEver;
        }

        public final boolean getWasAdded() {
            return this.wasAdded;
        }

        public final boolean getWasUpdated() {
            return this.wasUpdatedBy != null;
        }

        public final UpdateSource getWasUpdatedBy() {
            return this.wasUpdatedBy;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.entry.hashCode() * 31, 31, this.wasAdded);
            UpdateSource updateSource = this.wasUpdatedBy;
            return Boolean.hashCode(this.isBinding) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM + (updateSource == null ? 0 : updateSource.hashCode())) * 31, 31, this.shouldHeadsUpEver), 31, this.shouldHeadsUpAgain), 31, this.isFromUserAction), 31, this.isHeadsUpEntry), 31, this.isPinnedByUser);
        }

        public final boolean isHeadsUpAlready() {
            return this.isHeadsUpEntry || this.isBinding;
        }

        public final void setBinding(boolean z) {
            this.isBinding = z;
        }

        public final void setFromUserAction(boolean z) {
            this.isFromUserAction = z;
        }

        public final void setHeadsUpEntry(boolean z) {
            this.isHeadsUpEntry = z;
        }

        public final void setPinnedByUser(boolean z) {
            this.isPinnedByUser = z;
        }

        public final void setShouldHeadsUpAgain(boolean z) {
            this.shouldHeadsUpAgain = z;
        }

        public final void setShouldHeadsUpEver(boolean z) {
            this.shouldHeadsUpEver = z;
        }

        public final void setWasUpdatedBy(UpdateSource updateSource) {
            this.wasUpdatedBy = updateSource;
        }

        public String toString() {
            NotificationEntry notificationEntry = this.entry;
            UpdateSource updateSource = this.wasUpdatedBy;
            boolean z = this.shouldHeadsUpEver;
            boolean z2 = this.shouldHeadsUpAgain;
            boolean z3 = this.isFromUserAction;
            boolean z4 = this.isHeadsUpEntry;
            boolean z5 = this.isPinnedByUser;
            boolean z6 = this.isBinding;
            StringBuilder sb = new StringBuilder("PostedEntry(entry=");
            sb.append(notificationEntry);
            sb.append(", wasAdded=");
            sb.append(this.wasAdded);
            sb.append(", wasUpdatedBy=");
            sb.append(updateSource);
            sb.append(", shouldHeadsUpEver=");
            sb.append(z);
            sb.append(", shouldHeadsUpAgain=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isFromUserAction=", ", isHeadsUpEntry=", sb, z2, z3);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isPinnedByUser=", ", isBinding=", sb, z4, z5);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z6);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$attach$1, reason: invalid class name */
    public final class AnonymousClass1 implements OnBeforeTransformGroupsListener {
        public /* synthetic */ HeadsUpCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener
        public final void onBeforeTransformGroups(List list) {
            this.this$0.onBeforeTransformGroups();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$attach$2, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass2 implements OnBeforeFinalizeFilterListener {
        public /* synthetic */ HeadsUpCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            this.$tmp0.onBeforeFinalizeFilter(list);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$attach$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$attach$3$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ HeadsUpCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                HeadsUpCoordinator.access$onPromotedNotificationChipTapEvent(this.this$0, (String) obj);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HeadsUpCoordinator.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow promotedNotificationChipTapEvent = HeadsUpCoordinator.this.statusBarNotificationChipsInteractor.getPromotedNotificationChipTapEvent();
                HeadsUpCoordinator headsUpCoordinator = HeadsUpCoordinator.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = headsUpCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (promotedNotificationChipTapEvent.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$bindForAsyncHeadsUp$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class C16401 implements HeadsUpViewBinder.HeadsUpBindCallback {
        public /* synthetic */ HeadsUpCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder.HeadsUpBindCallback
        public final void onHeadsUpBindFinished(NotificationEntry notificationEntry, boolean z) {
            this.$tmp0.onHeadsUpViewBound(notificationEntry, z);
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$mNotifPromoter$1] */
    public HeadsUpCoordinator(CoroutineScope coroutineScope, HeadsUpCoordinatorLogger headsUpCoordinatorLogger, VisualInterruptionDecisionLogger visualInterruptionDecisionLogger, SystemClock systemClock, NotifCollection notifCollection, HeadsUpManager headsUpManager, HeadsUpViewBinder headsUpViewBinder, VisualInterruptionDecisionProvider visualInterruptionDecisionProvider, NotificationRemoteInputManager notificationRemoteInputManager, NotificationActionClickManager notificationActionClickManager, LaunchFullScreenIntentProvider launchFullScreenIntentProvider, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, NodeController nodeController, DelayableExecutor delayableExecutor) {
        this.applicationScope = coroutineScope;
        this.mLogger = headsUpCoordinatorLogger;
        this.mInterruptLogger = visualInterruptionDecisionLogger;
        this.mSystemClock = systemClock;
        this.notifCollection = notifCollection;
        this.mHeadsUpManager = headsUpManager;
        this.mHeadsUpViewBinder = headsUpViewBinder;
        this.mVisualInterruptionDecisionProvider = visualInterruptionDecisionProvider;
        this.mRemoteInputManager = notificationRemoteInputManager;
        this.notificationActionClickManager = notificationActionClickManager;
        this.mLaunchFullScreenIntentProvider = launchFullScreenIntentProvider;
        this.statusBarNotificationChipsInteractor = statusBarNotificationChipsInteractor;
        this.statusBarChipsUiEventLogger = statusBarChipsUiEventLogger;
        this.mIncomingHeaderController = nodeController;
        this.mExecutor = delayableExecutor;
        HeadsUpCoordinator$mNotifCollectionListener$1 headsUpCoordinator$mNotifCollectionListener$1 = new HeadsUpCoordinator$mNotifCollectionListener$1();
        headsUpCoordinator$mNotifCollectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifCollectionListener = headsUpCoordinator$mNotifCollectionListener$1;
        HeadsUpCoordinator$mActionPressListener$1 headsUpCoordinator$mActionPressListener$1 = new HeadsUpCoordinator$mActionPressListener$1();
        headsUpCoordinator$mActionPressListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mActionPressListener = headsUpCoordinator$mActionPressListener$1;
        HeadsUpCoordinator$mLifetimeExtender$1 headsUpCoordinator$mLifetimeExtender$1 = new HeadsUpCoordinator$mLifetimeExtender$1();
        headsUpCoordinator$mLifetimeExtender$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLifetimeExtender = headsUpCoordinator$mLifetimeExtender$1;
        this.mNotifPromoter = new NotifPromoter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$mNotifPromoter$1
            {
                super("HeadsUpCoordinator");
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter
            public final boolean shouldPromoteToTopLevel(NotificationEntry notificationEntry) {
                return this.this$0.isGoingToShowHunNoRetract(notificationEntry);
            }
        };
        this.sectioner = new NotifSectioner() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$sectioner$1
            {
                super("HeadsUp", 2);
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public NotifComparator getComparator() {
                final HeadsUpCoordinator headsUpCoordinator = this.this$0;
                return new NotifComparator() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$sectioner$1$getComparator$1
                    {
                        super("HeadsUp");
                    }

                    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator
                    public final int compare(PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
                        HeadsUpManager headsUpManager2 = headsUpCoordinator.mHeadsUpManager;
                        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
                        NotificationEntry representativeEntry = listEntryAsListEntry != null ? listEntryAsListEntry.getRepresentativeEntry() : null;
                        ListEntry listEntryAsListEntry2 = pipelineEntry2.asListEntry();
                        return headsUpManager2.compare(representativeEntry, listEntryAsListEntry2 != null ? listEntryAsListEntry2.getRepresentativeEntry() : null);
                    }
                };
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public NodeController getHeaderNodeController() {
                return null;
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public final boolean isInSection(PipelineEntry pipelineEntry) {
                ListEntry listEntryAsListEntry;
                NotificationEntry representativeEntry;
                return (BundleUtil.Companion.isClassified(pipelineEntry) || !this.this$0.isGoingToShowHunNoRetract(pipelineEntry) || (listEntryAsListEntry = pipelineEntry.asListEntry()) == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || !representativeEntry.isRowPinned()) ? false : true;
            }
        };
        HeadsUpCoordinator$mOnHeadsUpChangedListener$1 headsUpCoordinator$mOnHeadsUpChangedListener$1 = new HeadsUpCoordinator$mOnHeadsUpChangedListener$1();
        headsUpCoordinator$mOnHeadsUpChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnHeadsUpChangedListener = headsUpCoordinator$mOnHeadsUpChangedListener$1;
    }

    public static final void access$checkForMismatchedEntry(HeadsUpCoordinator headsUpCoordinator, String str, NotificationEntry notificationEntry) {
        if (headsUpCoordinator.mHeadsUpManager.hasMismatchedEntry(notificationEntry)) {
            headsUpCoordinator.mLogger.logNotifEntryMismatch(str, notificationEntry.getKey());
        }
    }

    public static final void access$endNotifLifetimeExtensionIfExtended(HeadsUpCoordinator headsUpCoordinator, NotificationEntry notificationEntry) {
        if (headsUpCoordinator.mNotifsExtendingLifetime.containsKey(notificationEntry)) {
            Runnable runnableRemove = headsUpCoordinator.mNotifsExtendingLifetime.remove(notificationEntry);
            if (runnableRemove != null) {
                runnableRemove.run();
            }
            NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback = headsUpCoordinator.mEndLifetimeExtension;
            if (onEndLifetimeExtensionCallback != null) {
                ((NotifCollection$$ExternalSyntheticLambda4) onEndLifetimeExtensionCallback).onEndLifetimeExtension(notificationEntry, headsUpCoordinator.mLifetimeExtender);
            }
        }
    }

    public static final void access$evaluateNewFullScreenIntent(HeadsUpCoordinator headsUpCoordinator, NotificationEntry notificationEntry) {
        VisualInterruptionDecisionProvider.FullScreenIntentDecision fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision = headsUpCoordinator.mVisualInterruptionDecisionProvider.makeUnloggedFullScreenIntentDecision(notificationEntry);
        headsUpCoordinator.mVisualInterruptionDecisionProvider.logFullScreenIntentDecision(fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision);
        if (fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision.getShouldInterrupt()) {
            headsUpCoordinator.mLaunchFullScreenIntentProvider.launchFullScreenIntent(notificationEntry);
        } else if (fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision.getWouldInterruptWithoutDnd()) {
            ((SystemClockImpl) headsUpCoordinator.mSystemClock).getClass();
            headsUpCoordinator.addForFSIReconsideration(notificationEntry, System.currentTimeMillis());
        }
        notificationEntry.mIsFullScreenIntentNewlyAdded = false;
    }

    public static final boolean access$isNewEnoughForRankingUpdate(HeadsUpCoordinator headsUpCoordinator, NotificationEntry notificationEntry) {
        Long l;
        if (!headsUpCoordinator.mEntriesUpdateTimes.containsKey(notificationEntry.getKey()) || (l = headsUpCoordinator.mEntriesUpdateTimes.get(notificationEntry.getKey())) == null) {
            return false;
        }
        long jLongValue = l.longValue();
        ((SystemClockImpl) headsUpCoordinator.mSystemClock).getClass();
        return System.currentTimeMillis() - jLongValue <= 2000;
    }

    public static final void access$onPromotedNotificationChipTapEvent(HeadsUpCoordinator headsUpCoordinator, String str) {
        NotificationEntry entry = headsUpCoordinator.notifCollection.getEntry(str);
        if (entry == null) {
            headsUpCoordinator.mLogger.logPromotedNotificationForHeadsUpNotFound(str);
            return;
        }
        boolean zIsHeadsUpEntry = headsUpCoordinator.mHeadsUpManager.isHeadsUpEntry(entry.getKey());
        boolean zIsPinnedByUser = headsUpCoordinator.mHeadsUpManager.isPinnedByUser(entry.getKey());
        StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = headsUpCoordinator.statusBarChipsUiEventLogger;
        if (zIsHeadsUpEntry) {
            statusBarChipsUiEventLogger.logChipTapToHide(str, entry.getSbn().getInstanceId());
        } else {
            statusBarChipsUiEventLogger.logChipTapToShow(str, entry.getSbn().getInstanceId());
        }
        boolean z = !zIsHeadsUpEntry;
        PostedEntry postedEntry = new PostedEntry(entry, false, null, z, z, true, zIsHeadsUpEntry, zIsPinnedByUser, headsUpCoordinator.isEntryBinding(entry));
        HeadsUpCoordinatorLogger headsUpCoordinatorLogger = headsUpCoordinator.mLogger;
        if (zIsHeadsUpEntry) {
            headsUpCoordinatorLogger.logHidePromotedNotificationHeadsUp(str);
        } else {
            headsUpCoordinatorLogger.logShowPromotedNotificationHeadsUp(str);
        }
        DelayableExecutor delayableExecutor = headsUpCoordinator.mExecutor;
        HeadsUpCoordinator$onPromotedNotificationChipTapEvent$1 headsUpCoordinator$onPromotedNotificationChipTapEvent$1 = new HeadsUpCoordinator$onPromotedNotificationChipTapEvent$1();
        headsUpCoordinator$onPromotedNotificationChipTapEvent$1.this$0 = headsUpCoordinator;
        headsUpCoordinator$onPromotedNotificationChipTapEvent$1.$entry = entry;
        headsUpCoordinator$onPromotedNotificationChipTapEvent$1.$posted = postedEntry;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(headsUpCoordinator$onPromotedNotificationChipTapEvent$1);
    }

    @VisibleForTesting
    public static /* synthetic */ void getMNotifsExtendingLifetime$annotations() {
    }

    @VisibleForTesting
    public final void addForFSIReconsideration(NotificationEntry notificationEntry, long j) {
        this.mFSIUpdateCandidates.put(notificationEntry.getKey(), Long.valueOf(j));
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        this.mNotifPipeline = notifPipeline;
        this.mHeadsUpManager.addListener(this.mOnHeadsUpChangedListener);
        notifPipeline.addCollectionListener(this.mNotifCollectionListener);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeTransformGroupsListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeFinalizeFilterListener(anonymousClass2);
        notifPipeline.addPromoter(this.mNotifPromoter);
        notifPipeline.addNotificationLifetimeExtender(this.mLifetimeExtender);
        this.notificationActionClickManager.addActionClickListener(this.mActionPressListener);
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass3(null), 3);
    }

    public void bindForAsyncHeadsUp(PostedEntry postedEntry) {
        boolean z = postedEntry.isFromUserAction;
        this.mEntriesBindingUntil.put(postedEntry.getKey(), Long.valueOf(this.mNow + 1000));
        HeadsUpViewBinder headsUpViewBinder = this.mHeadsUpViewBinder;
        NotificationEntry entry = postedEntry.getEntry();
        C16401 c16401 = new C16401();
        c16401.$tmp0 = this;
        VarHandle.storeStoreFence();
        headsUpViewBinder.bindHeadsUpView(entry, z, c16401);
    }

    public void cancelHeadsUpBind(NotificationEntry notificationEntry) {
        this.mEntriesBindingUntil.remove(notificationEntry.getKey());
        this.mHeadsUpViewBinder.abortBindCallback(notificationEntry);
    }

    public final ArrayMap<String, Long> getMEntriesBindingUntil() {
        return this.mEntriesBindingUntil;
    }

    public final ArrayMap<NotificationEntry, Runnable> getMNotifsExtendingLifetime() {
        return this.mNotifsExtendingLifetime;
    }

    public final long getMNow() {
        return this.mNow;
    }

    public final LinkedHashMap<String, PostedEntry> getMPostedEntries() {
        return this.mPostedEntries;
    }

    public final NotifSectioner getSectioner() {
        return this.sectioner;
    }

    public void handlePostedEntry(PostedEntry postedEntry, HunMutator hunMutator, String str) {
        this.mLogger.logPostedEntryWillEvaluate(postedEntry, str);
        if (postedEntry.getWasAdded()) {
            if (postedEntry.getShouldHeadsUpEver()) {
                bindForAsyncHeadsUp(postedEntry);
                return;
            }
            return;
        }
        if (!postedEntry.isHeadsUpAlready()) {
            if (postedEntry.getShouldHeadsUpEver() && postedEntry.getShouldHeadsUpAgain()) {
                bindForAsyncHeadsUp(postedEntry);
                return;
            }
            return;
        }
        if (postedEntry.isPinnedByUser && !postedEntry.isFromUserAction) {
            hunMutator.updateNotification(postedEntry.getKey(), PinnedStatus.PinnedByUser);
            return;
        }
        boolean shouldHeadsUpEver = postedEntry.getShouldHeadsUpEver();
        boolean z = postedEntry.isHeadsUpEntry;
        if (shouldHeadsUpEver) {
            if (z) {
                hunMutator.updateNotification(postedEntry.getKey(), postedEntry.getShouldHeadsUpAgain() ? postedEntry.isFromUserAction ? PinnedStatus.PinnedByUser : PinnedStatus.PinnedBySystem : PinnedStatus.NotPinned);
            }
        } else if (!z) {
            cancelHeadsUpBind(postedEntry.getEntry());
        } else if (postedEntry.isFromUserAction || this.mHeadsUpManager.canRemoveImmediately(postedEntry.getEntry().getKey())) {
            hunMutator.removeNotification(postedEntry.getKey(), true);
        }
    }

    public final boolean isAttemptingToShowHun(PipelineEntry pipelineEntry) {
        NotificationEntry representativeEntry;
        ExpandableNotificationRow row;
        if (this.mHeadsUpManager.isHeadsUpEntry(pipelineEntry.getKey()) || isEntryBinding(pipelineEntry)) {
            return true;
        }
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        return (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || (row = representativeEntry.getRow()) == null) ? false : row.mHeadsupDisappearRunning;
    }

    @VisibleForTesting
    public final boolean isCandidateForFSIReconsideration(NotificationEntry notificationEntry) {
        Long l = this.mFSIUpdateCandidates.get(notificationEntry.getKey());
        if (l != null) {
            long jLongValue = l.longValue();
            ((SystemClockImpl) this.mSystemClock).getClass();
            if (System.currentTimeMillis() - jLongValue <= 2000) {
                return true;
            }
        }
        return false;
    }

    public final boolean isEntryBinding(PipelineEntry pipelineEntry) {
        Long l = this.mEntriesBindingUntil.get(pipelineEntry.getKey());
        return l != null && l.longValue() >= this.mNow;
    }

    public boolean isGoingToShowHunNoRetract(PipelineEntry pipelineEntry) {
        PostedEntry postedEntry = this.mPostedEntries.get(pipelineEntry.getKey());
        return postedEntry != null ? postedEntry.getCalculateShouldBeHeadsUpNoRetract() : isAttemptingToShowHun(pipelineEntry);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBeforeFinalizeFilter(java.util.List<? extends com.android.systemui.statusbar.notification.collection.PipelineEntry> r26) {
        /*
            Method dump skipped, instructions count: 1033
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator.onBeforeFinalizeFilter(java.util.List):void");
    }

    public final void onBeforeTransformGroups() {
        ((SystemClockImpl) this.mSystemClock).getClass();
        this.mNow = System.currentTimeMillis();
        if (this.mPostedEntries.isEmpty()) {
            return;
        }
        HunMutatorImpl hunMutatorImpl = new HunMutatorImpl(this.mHeadsUpManager);
        for (PostedEntry postedEntry : CollectionsKt___CollectionsKt.toList(this.mPostedEntries.values())) {
            if (!postedEntry.getEntry().getSbn().isGroup()) {
                handlePostedEntry(postedEntry, hunMutatorImpl, "non-group");
                this.mPostedEntries.remove(postedEntry.getKey());
            }
        }
        hunMutatorImpl.commitModifications();
    }

    public void onHeadsUpViewBound(NotificationEntry notificationEntry, boolean z) {
        this.mHeadsUpManager.showNotification(notificationEntry, z);
        this.mEntriesBindingUntil.remove(notificationEntry.getKey());
    }

    public void postNotificationAdd(boolean z, NotificationEntry notificationEntry) {
    }

    public void postNotificationRemove(NotificationEntry notificationEntry) {
    }

    public void postNotificationUpdated(Boolean bool, boolean z, boolean z2, boolean z3, NotificationEntry notificationEntry) {
    }

    public final void setMNow(long j) {
        this.mNow = j;
    }

    @VisibleForTesting
    public final void setUpdateTime(NotificationEntry notificationEntry, long j) {
        this.mEntriesUpdateTimes.put(notificationEntry.getKey(), Long.valueOf(j));
    }
}
