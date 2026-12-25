package com.android.systemui.statusbar.notification;

import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.internal.widget.ConversationLayout;
import com.android.internal.widget.MessagingGroup;
import com.android.internal.widget.MessagingImageMessage;
import com.android.internal.widget.MessagingLayout;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManager;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Function;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimatedImageNotificationManager {
    private final BindEventManager bindEventManager;
    private final HeadsUpManager headsUpManager;
    public boolean isStatusBarExpanded;
    private final CommonNotifCollection notifCollection;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements OnHeadsUpChangedListener {
        public /* synthetic */ AnimatedImageNotificationManager this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
            AnimatedImageNotificationManager.access$updateAnimatedImageDrawables(this.this$0, notificationEntry);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$bind$2, reason: invalid class name */
    public final class AnonymousClass2 implements StatusBarStateController.StateListener {
        public /* synthetic */ AnimatedImageNotificationManager this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onExpandedChanged(boolean z) {
            AnimatedImageNotificationManager animatedImageNotificationManager = this.this$0;
            animatedImageNotificationManager.isStatusBarExpanded = z;
            Iterator<T> it = animatedImageNotificationManager.notifCollection.getAllNotifs().iterator();
            while (it.hasNext()) {
                AnimatedImageNotificationManager.access$updateAnimatedImageDrawables(animatedImageNotificationManager, (NotificationEntry) it.next());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$bind$3, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass3 implements BindEventManager.Listener, FunctionAdapter {
        public /* synthetic */ AnimatedImageNotificationManager $tmp0;

        public final boolean equals(Object obj) {
            if ((obj instanceof BindEventManager.Listener) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new AdaptedFunctionReference(1, this.$tmp0, AnimatedImageNotificationManager.class, "updateAnimatedImageDrawables", "updateAnimatedImageDrawables(Lcom/android/systemui/statusbar/notification/collection/NotificationEntry;)Lkotlin/Unit;", 8);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // com.android.systemui.statusbar.notification.collection.inflation.BindEventManager.Listener
        public final void onViewBound(NotificationEntry notificationEntry) {
            AnimatedImageNotificationManager.access$updateAnimatedImageDrawables(this.$tmp0, notificationEntry);
        }
    }

    public AnimatedImageNotificationManager(CommonNotifCollection commonNotifCollection, BindEventManager bindEventManager, HeadsUpManager headsUpManager, StatusBarStateController statusBarStateController) {
        this.notifCollection = commonNotifCollection;
        this.bindEventManager = bindEventManager;
        this.headsUpManager = headsUpManager;
        this.statusBarStateController = statusBarStateController;
    }

    public static final void access$updateAnimatedImageDrawables(AnimatedImageNotificationManager animatedImageNotificationManager, NotificationEntry notificationEntry) {
        Sequence sequenceEmptySequence;
        ExpandableNotificationRow row = notificationEntry.getRow();
        if (row != null) {
            final int i = 1;
            final int i2 = 0;
            boolean z = row.mIsHeadsUp || animatedImageNotificationManager.isStatusBarExpanded;
            NotificationContentView[] layouts = row.getLayouts();
            if (layouts == null || (sequenceEmptySequence = ArraysKt___ArraysKt.asSequence(layouts)) == null) {
                sequenceEmptySequence = SequencesKt__SequencesKt.emptySequence();
            }
            Sequence sequenceFlatMap = SequencesKt___SequencesKt.flatMap(SequencesKt___SequencesKt.flatMap(sequenceEmptySequence, new Function1() { // from class: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ArrayList messagingGroups;
                    ArrayList messagingGroups2;
                    Sequence sequenceAsSequence;
                    switch (i2) {
                        case 0:
                            return ArraysKt___ArraysKt.asSequence(((NotificationContentView) obj).getAllViews());
                        case 1:
                            ConversationLayout conversationLayout = (View) obj;
                            ConversationLayout conversationLayout2 = conversationLayout instanceof ConversationLayout ? conversationLayout : null;
                            if (conversationLayout2 != null && (messagingGroups2 = conversationLayout2.getMessagingGroups()) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(messagingGroups2)) != null) {
                                return sequenceAsSequence;
                            }
                            MessagingLayout messagingLayout = conversationLayout instanceof MessagingLayout ? (MessagingLayout) conversationLayout : null;
                            return (messagingLayout == null || (messagingGroups = messagingLayout.getMessagingGroups()) == null) ? SequencesKt__SequencesKt.emptySequence() : CollectionsKt___CollectionsKt.asSequence(messagingGroups);
                        case 2:
                            return ConvenienceExtensionsKt.getChildren(((MessagingGroup) obj).getMessageContainer());
                        default:
                            MessagingImageMessage messagingImageMessage = (View) obj;
                            MessagingImageMessage messagingImageMessage2 = messagingImageMessage instanceof MessagingImageMessage ? messagingImageMessage : null;
                            if (messagingImageMessage2 == null) {
                                return null;
                            }
                            Drawable drawable = messagingImageMessage2.getDrawable();
                            if (drawable instanceof AnimatedImageDrawable) {
                                return (AnimatedImageDrawable) drawable;
                            }
                            return null;
                    }
                }
            }), new Function1() { // from class: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ArrayList messagingGroups;
                    ArrayList messagingGroups2;
                    Sequence sequenceAsSequence;
                    switch (i) {
                        case 0:
                            return ArraysKt___ArraysKt.asSequence(((NotificationContentView) obj).getAllViews());
                        case 1:
                            ConversationLayout conversationLayout = (View) obj;
                            ConversationLayout conversationLayout2 = conversationLayout instanceof ConversationLayout ? conversationLayout : null;
                            if (conversationLayout2 != null && (messagingGroups2 = conversationLayout2.getMessagingGroups()) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(messagingGroups2)) != null) {
                                return sequenceAsSequence;
                            }
                            MessagingLayout messagingLayout = conversationLayout instanceof MessagingLayout ? (MessagingLayout) conversationLayout : null;
                            return (messagingLayout == null || (messagingGroups = messagingLayout.getMessagingGroups()) == null) ? SequencesKt__SequencesKt.emptySequence() : CollectionsKt___CollectionsKt.asSequence(messagingGroups);
                        case 2:
                            return ConvenienceExtensionsKt.getChildren(((MessagingGroup) obj).getMessageContainer());
                        default:
                            MessagingImageMessage messagingImageMessage = (View) obj;
                            MessagingImageMessage messagingImageMessage2 = messagingImageMessage instanceof MessagingImageMessage ? messagingImageMessage : null;
                            if (messagingImageMessage2 == null) {
                                return null;
                            }
                            Drawable drawable = messagingImageMessage2.getDrawable();
                            if (drawable instanceof AnimatedImageDrawable) {
                                return (AnimatedImageDrawable) drawable;
                            }
                            return null;
                    }
                }
            });
            final int i3 = 2;
            Sequence sequenceFlatMap2 = SequencesKt___SequencesKt.flatMap(sequenceFlatMap, new Function1() { // from class: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ArrayList messagingGroups;
                    ArrayList messagingGroups2;
                    Sequence sequenceAsSequence;
                    switch (i3) {
                        case 0:
                            return ArraysKt___ArraysKt.asSequence(((NotificationContentView) obj).getAllViews());
                        case 1:
                            ConversationLayout conversationLayout = (View) obj;
                            ConversationLayout conversationLayout2 = conversationLayout instanceof ConversationLayout ? conversationLayout : null;
                            if (conversationLayout2 != null && (messagingGroups2 = conversationLayout2.getMessagingGroups()) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(messagingGroups2)) != null) {
                                return sequenceAsSequence;
                            }
                            MessagingLayout messagingLayout = conversationLayout instanceof MessagingLayout ? (MessagingLayout) conversationLayout : null;
                            return (messagingLayout == null || (messagingGroups = messagingLayout.getMessagingGroups()) == null) ? SequencesKt__SequencesKt.emptySequence() : CollectionsKt___CollectionsKt.asSequence(messagingGroups);
                        case 2:
                            return ConvenienceExtensionsKt.getChildren(((MessagingGroup) obj).getMessageContainer());
                        default:
                            MessagingImageMessage messagingImageMessage = (View) obj;
                            MessagingImageMessage messagingImageMessage2 = messagingImageMessage instanceof MessagingImageMessage ? messagingImageMessage : null;
                            if (messagingImageMessage2 == null) {
                                return null;
                            }
                            Drawable drawable = messagingImageMessage2.getDrawable();
                            if (drawable instanceof AnimatedImageDrawable) {
                                return (AnimatedImageDrawable) drawable;
                            }
                            return null;
                    }
                }
            });
            final int i4 = 3;
            for (AnimatedImageDrawable animatedImageDrawable : SequencesKt___SequencesKt.mapNotNull(sequenceFlatMap2, new Function1() { // from class: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ArrayList messagingGroups;
                    ArrayList messagingGroups2;
                    Sequence sequenceAsSequence;
                    switch (i4) {
                        case 0:
                            return ArraysKt___ArraysKt.asSequence(((NotificationContentView) obj).getAllViews());
                        case 1:
                            ConversationLayout conversationLayout = (View) obj;
                            ConversationLayout conversationLayout2 = conversationLayout instanceof ConversationLayout ? conversationLayout : null;
                            if (conversationLayout2 != null && (messagingGroups2 = conversationLayout2.getMessagingGroups()) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(messagingGroups2)) != null) {
                                return sequenceAsSequence;
                            }
                            MessagingLayout messagingLayout = conversationLayout instanceof MessagingLayout ? (MessagingLayout) conversationLayout : null;
                            return (messagingLayout == null || (messagingGroups = messagingLayout.getMessagingGroups()) == null) ? SequencesKt__SequencesKt.emptySequence() : CollectionsKt___CollectionsKt.asSequence(messagingGroups);
                        case 2:
                            return ConvenienceExtensionsKt.getChildren(((MessagingGroup) obj).getMessageContainer());
                        default:
                            MessagingImageMessage messagingImageMessage = (View) obj;
                            MessagingImageMessage messagingImageMessage2 = messagingImageMessage instanceof MessagingImageMessage ? messagingImageMessage : null;
                            if (messagingImageMessage2 == null) {
                                return null;
                            }
                            Drawable drawable = messagingImageMessage2.getDrawable();
                            if (drawable instanceof AnimatedImageDrawable) {
                                return (AnimatedImageDrawable) drawable;
                            }
                            return null;
                    }
                }
            })) {
                if (z) {
                    animatedImageDrawable.start();
                } else {
                    animatedImageDrawable.stop();
                }
            }
        }
    }

    public final void bind() {
        HeadsUpManager headsUpManager = this.headsUpManager;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        headsUpManager.addListener(anonymousClass1);
        StatusBarStateController statusBarStateController = this.statusBarStateController;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        statusBarStateController.addCallback(anonymousClass2);
        BindEventManager bindEventManager = this.bindEventManager;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$tmp0 = this;
        VarHandle.storeStoreFence();
        bindEventManager.addListener(anonymousClass3);
    }
}
