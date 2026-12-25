package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor;
import com.android.systemui.util.Assert;
import com.android.systemui.wmshell.BubblesManager;
import com.android.wm.shell.bubbles.Bubbles;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BubbleCoordinator implements Coordinator {
    public final Optional mBubblesManagerOptional;
    public final Optional mBubblesOptional;
    public final AnonymousClass2 mDismissInterceptor;
    public final AnonymousClass3 mNotifCallback;
    public final NotifCollection mNotifCollection;
    public NotifPipeline mNotifPipeline;
    public NotifDismissInterceptor.OnEndDismissInterception mOnEndDismissInterception;
    public final Set mInterceptedDismissalEntries = new HashSet();
    public final AnonymousClass1 mNotifFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator.1
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            BubbleCoordinator bubbleCoordinator = BubbleCoordinator.this;
            return bubbleCoordinator.mBubblesOptional.isPresent() && ((Bubbles) bubbleCoordinator.mBubblesOptional.get()).isBubbleNotificationSuppressedFromShade(notificationEntry.getKey(), notificationEntry.getSbn().getGroupKey());
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements NotifDismissInterceptor {
        public /* synthetic */ BubbleCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor
        public String getName() {
            return "BubbleCoordinator";
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor
        public void setCallback(NotifDismissInterceptor.OnEndDismissInterception onEndDismissInterception) {
            this.this$0.mOnEndDismissInterception = onEndDismissInterception;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator$3, reason: invalid class name */
    public final class AnonymousClass3 {
        public /* synthetic */ BubbleCoordinator this$0;

        public final void removeNotification(NotificationEntry notificationEntry, DismissedByUserStats dismissedByUserStats) {
            BubbleCoordinator bubbleCoordinator = this.this$0;
            if (!bubbleCoordinator.mInterceptedDismissalEntries.contains(notificationEntry.getKey())) {
                if (bubbleCoordinator.mNotifPipeline.getEntry(notificationEntry.getKey()) != null) {
                    bubbleCoordinator.mNotifCollection.dismissNotification(notificationEntry, dismissedByUserStats);
                    return;
                }
                return;
            }
            bubbleCoordinator.mInterceptedDismissalEntries.remove(notificationEntry.getKey());
            NotifDismissInterceptor.OnEndDismissInterception onEndDismissInterception = bubbleCoordinator.mOnEndDismissInterception;
            AnonymousClass2 anonymousClass2 = bubbleCoordinator.mDismissInterceptor;
            NotifCollection notifCollection = ((NotifCollection$$ExternalSyntheticLambda4) onEndDismissInterception).f$0;
            notifCollection.getClass();
            Assert.isMainThread();
            if (notifCollection.mAttached) {
                notifCollection.checkForReentrantCall();
                if (notificationEntry.mDismissInterceptors.remove(anonymousClass2)) {
                    if (((ArrayList) notificationEntry.mDismissInterceptors).size() > 0) {
                        return;
                    }
                    notifCollection.dismissNotification(notificationEntry, dismissedByUserStats);
                    return;
                }
                throw ((IllegalStateException) notifCollection.mEulogizer.record(new IllegalStateException("Cannot end dismiss interceptor for interceptor \"" + anonymousClass2.getName() + "\" (" + anonymousClass2 + ")")));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator$1] */
    public BubbleCoordinator(Optional<BubblesManager> optional, Optional<Bubbles> optional2, NotifCollection notifCollection) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDismissInterceptor = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifCallback = anonymousClass3;
        this.mBubblesManagerOptional = optional;
        this.mBubblesOptional = optional2;
        this.mNotifCollection = notifCollection;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.mNotifPipeline = notifPipeline;
        notifPipeline.addNotificationDismissInterceptor(this.mDismissInterceptor);
        this.mNotifPipeline.addPreGroupFilter(this.mNotifFilter);
        Optional optional = this.mBubblesManagerOptional;
        BubbleCoordinator$$ExternalSyntheticLambda0 bubbleCoordinator$$ExternalSyntheticLambda0 = new BubbleCoordinator$$ExternalSyntheticLambda0();
        bubbleCoordinator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(bubbleCoordinator$$ExternalSyntheticLambda0);
    }
}
