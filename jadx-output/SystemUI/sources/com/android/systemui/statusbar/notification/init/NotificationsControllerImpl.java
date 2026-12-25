package com.android.systemui.statusbar.notification.init;

import android.service.notification.SnoozeCriterion;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper;
import com.android.systemui.statusbar.NotificationInteractionTracker;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.notification.AnimatedImageNotificationManager;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationClicker;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda10;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotifPipelineChoreographer;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda13;
import com.android.systemui.statusbar.notification.collection.TargetSdkResolver;
import com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer;
import com.android.systemui.statusbar.notification.collection.inflation.NotificationRowBinderImpl;
import com.android.systemui.statusbar.notification.collection.init.NotifPipelineInitializer;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionInconsistencyTracker;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipelineInitializer;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.util.Assert;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationsControllerImpl implements NotificationsController {
    private final AnimatedImageNotificationManager animatedImageNotificationManager;
    private final NotificationClicker.Builder clickerBuilder;
    private final Lazy commonNotifCollection;
    private final NotifBindPipelineInitializer notifBindPipelineInitializer;
    private final Lazy notifPipeline;
    private final Lazy notifPipelineInitializer;
    private final NotificationListener notificationListener;
    private final NotificationRowBinderImpl notificationRowBinder;
    private final NotificationMediaManager notificationsMediaManager;
    private final PeopleSpaceWidgetManager peopleSpaceWidgetManager;
    private final TargetSdkResolver targetSdkResolver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.init.NotificationsControllerImpl$initialize$1, reason: invalid class name */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ NotificationListContainer $listContainer;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            this.$listContainer.cleanUpViewStateForEntry(notificationEntry);
        }
    }

    public NotificationsControllerImpl(NotificationListener notificationListener, Lazy lazy, Lazy lazy2, TargetSdkResolver targetSdkResolver, Lazy lazy3, NotifBindPipelineInitializer notifBindPipelineInitializer, NotificationRowBinderImpl notificationRowBinderImpl, NotificationMediaManager notificationMediaManager, NotificationClicker.Builder builder, AnimatedImageNotificationManager animatedImageNotificationManager, PeopleSpaceWidgetManager peopleSpaceWidgetManager) {
        this.notificationListener = notificationListener;
        this.commonNotifCollection = lazy;
        this.notifPipeline = lazy2;
        this.targetSdkResolver = targetSdkResolver;
        this.notifPipelineInitializer = lazy3;
        this.notifBindPipelineInitializer = notifBindPipelineInitializer;
        this.notificationRowBinder = notificationRowBinderImpl;
        this.notificationsMediaManager = notificationMediaManager;
        this.clickerBuilder = builder;
        this.animatedImageNotificationManager = animatedImageNotificationManager;
        this.peopleSpaceWidgetManager = peopleSpaceWidgetManager;
    }

    @Override // com.android.systemui.statusbar.notification.init.NotificationsController
    public void initialize(NotificationPresenter notificationPresenter, NotificationListContainer notificationListContainer, NotificationActivityStarter notificationActivityStarter) {
        this.notificationListener.registerAsSystemService();
        NotifPipeline notifPipeline = (NotifPipeline) this.notifPipeline.get();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$listContainer = notificationListContainer;
        VarHandle.storeStoreFence();
        notifPipeline.addCollectionListener(anonymousClass1);
        this.notificationRowBinder.setNotificationClicker(this.clickerBuilder.build(notificationActivityStarter));
        NotificationRowBinderImpl notificationRowBinderImpl = this.notificationRowBinder;
        notificationRowBinderImpl.mPresenter = notificationPresenter;
        notificationRowBinderImpl.mListContainer = notificationListContainer;
        notificationRowBinderImpl.mIconManager.attach();
        NotifBindPipelineInitializer notifBindPipelineInitializer = this.notifBindPipelineInitializer;
        notifBindPipelineInitializer.mNotifBindPipeline.setStage(notifBindPipelineInitializer.mRowContentBindStage);
        this.animatedImageNotificationManager.bind();
        NotifPipelineInitializer notifPipelineInitializer = (NotifPipelineInitializer) this.notifPipelineInitializer.get();
        NotificationListener notificationListener = this.notificationListener;
        NotificationRowBinderImpl notificationRowBinderImpl2 = this.notificationRowBinder;
        notifPipelineInitializer.mDumpManager.registerDumpable("NotifPipeline", notifPipelineInitializer);
        notifPipelineInitializer.mNotificationService = notificationListener;
        notifPipelineInitializer.mNotifInflater.setRowBinder(notificationRowBinderImpl2);
        notifPipelineInitializer.mNotifPluggableCoordinators.attach(notifPipelineInitializer.mPipelineWrapper);
        ShadeViewManager shadeViewManagerCreate = notifPipelineInitializer.mShadeViewManagerFactory.create(notificationListContainer);
        notifPipelineInitializer.mShadeViewManager = shadeViewManagerCreate;
        RenderStageManager renderStageManager = notifPipelineInitializer.mRenderStageManager;
        shadeViewManagerCreate.attach(renderStageManager);
        ShadeListBuilder shadeListBuilder = notifPipelineInitializer.mListBuilder;
        renderStageManager.attach(shadeListBuilder);
        NotifCollection notifCollection = notifPipelineInitializer.mNotifCollection;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mDumpManager.registerDumpable("ShadeListBuilder", shadeListBuilder);
        NotificationInteractionTracker notificationInteractionTracker = shadeListBuilder.mInteractionTracker;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.mNotifCollectionListeners.addIfAbsent(notificationInteractionTracker);
        notifCollection.setBuildListener(shadeListBuilder.mReadyForBuildListener);
        NotifPipelineChoreographer notifPipelineChoreographer = shadeListBuilder.mChoreographer;
        ShadeListBuilder$$ExternalSyntheticLambda13 shadeListBuilder$$ExternalSyntheticLambda13 = new ShadeListBuilder$$ExternalSyntheticLambda13();
        shadeListBuilder$$ExternalSyntheticLambda13.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        notifPipelineChoreographer.addOnEvalListener(shadeListBuilder$$ExternalSyntheticLambda13);
        shadeListBuilder.mShadeListBuilderEx.attach(shadeListBuilder, notifCollection, shadeListBuilder.mPipelineState);
        GroupCoalescer groupCoalescer = notifPipelineInitializer.mGroupCoalescer;
        Assert.isMainThread();
        if (notifCollection.mAttached) {
            a$$ExternalSyntheticBUOutline0.m("attach() called twice");
            return;
        }
        notifCollection.mAttached = true;
        notifCollection.mNotifCollectionEx.setGroupCoalescer(groupCoalescer);
        notifCollection.mDumpManager.registerDumpable("NotifCollection", notifCollection);
        groupCoalescer.setNotificationHandler(notifCollection.mNotifHandler);
        NotifCollectionInconsistencyTracker notifCollectionInconsistencyTracker = notifCollection.mInconsistencyTracker;
        Map map = notifCollection.mNotificationSet;
        Objects.requireNonNull(map);
        NotifCollection$$ExternalSyntheticLambda10 notifCollection$$ExternalSyntheticLambda10 = new NotifCollection$$ExternalSyntheticLambda10(0);
        notifCollection$$ExternalSyntheticLambda10.f$0 = map;
        VarHandle.storeStoreFence();
        NotifCollection$$ExternalSyntheticLambda10 notifCollection$$ExternalSyntheticLambda102 = new NotifCollection$$ExternalSyntheticLambda10(1);
        notifCollection$$ExternalSyntheticLambda102.f$0 = groupCoalescer;
        VarHandle.storeStoreFence();
        notifCollectionInconsistencyTracker.attach(notifCollection$$ExternalSyntheticLambda10, notifCollection$$ExternalSyntheticLambda102);
        NotificationListener notificationListener2 = notifPipelineInitializer.mNotificationService;
        GroupCoalescer.AnonymousClass1 anonymousClass12 = groupCoalescer.mListener;
        if (notificationListener2.mNotificationHandlers.contains(anonymousClass12)) {
            Path$$ExternalSyntheticBUOutline0.m("Listener is already added");
            return;
        }
        notificationListener2.mNotificationHandlers.add(anonymousClass12);
        Log.d("NotifPipeline", "Notif pipeline initialized. rendering=true");
        this.targetSdkResolver.initialize((CommonNotifCollection) this.notifPipeline.get());
        this.notificationsMediaManager.setUpWithPresenter(notificationPresenter);
        PeopleSpaceWidgetManager peopleSpaceWidgetManager = this.peopleSpaceWidgetManager;
        NotificationListener notificationListener3 = this.notificationListener;
        PeopleSpaceWidgetManager.AnonymousClass2 anonymousClass2 = peopleSpaceWidgetManager.mListener;
        if (notificationListener3.mNotificationHandlers.contains(anonymousClass2)) {
            Path$$ExternalSyntheticBUOutline0.m("Listener is already added");
        } else {
            notificationListener3.mNotificationHandlers.add(anonymousClass2);
        }
    }

    @Override // com.android.systemui.statusbar.notification.init.NotificationsController
    public final void resetUserExpandedStates() {
        Iterator<NotificationEntry> it = ((CommonNotifCollection) this.commonNotifCollection.get()).getAllNotifs().iterator();
        while (it.hasNext()) {
            ExpandableNotificationRow expandableNotificationRow = it.next().row;
            if (expandableNotificationRow != null) {
                expandableNotificationRow.resetUserExpansion();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.init.NotificationsController
    public void setNotificationSnoozed(StatusBarNotification statusBarNotification, NotificationSwipeActionHelper.SnoozeOption snoozeOption) {
        SnoozeCriterion snoozeCriterion = snoozeOption.getSnoozeCriterion();
        NotificationListener notificationListener = this.notificationListener;
        if (snoozeCriterion != null) {
            notificationListener.snoozeNotification(statusBarNotification.getKey(), snoozeOption.getSnoozeCriterion().getId());
        } else {
            notificationListener.snoozeNotification(statusBarNotification.getKey(), snoozeOption.getMinutesToSnoozeFor() * 60 * 1000);
        }
    }
}
