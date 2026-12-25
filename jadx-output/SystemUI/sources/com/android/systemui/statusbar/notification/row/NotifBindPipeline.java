package com.android.systemui.statusbar.notification.row;

import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.row.NotificationEntryProcessorFactoryLooperImpl;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.policy.RemoteInputView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotifBindPipeline {
    public final AnonymousClass1 mCollectionListener;
    public final NotifBindPipelineLogger mLogger;
    public BindStage mStage;
    public final Processor mStartProcessor;
    public final Map mBindEntries = new ArrayMap();
    public final List mScratchCallbacksList = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.NotifBindPipeline$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ NotifBindPipeline this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryCleanUp(NotificationEntry notificationEntry) {
            NotifBindPipeline notifBindPipeline = this.this$0;
            ExpandableNotificationRow expandableNotificationRow = ((BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).remove(notificationEntry)).row;
            if (expandableNotificationRow != null) {
                RowContentBindStage rowContentBindStage = (RowContentBindStage) notifBindPipeline.mStage;
                if (rowContentBindStage.mBinder.cancelBind(notificationEntry, expandableNotificationRow)) {
                    rowContentBindStage.mLogger.logAbortStageCancelledBind(notificationEntry);
                }
            }
            ((ArrayMap) notifBindPipeline.mStage.mContentParams).remove(notificationEntry);
            NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor handlerProcessor = (NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor) notifBindPipeline.mStartProcessor;
            handlerProcessor.getClass();
            handlerProcessor.cancel(notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryInit(NotificationEntry notificationEntry) {
            NotifBindPipeline notifBindPipeline = this.this$0;
            ((ArrayMap) notifBindPipeline.mBindEntries).put(notificationEntry, new BindEntry());
            Map map = notifBindPipeline.mStage.mContentParams;
            RowContentBindParams rowContentBindParams = new RowContentBindParams();
            rowContentBindParams.mContentViews = 3;
            rowContentBindParams.mRedactionType = 0;
            rowContentBindParams.mDirtyContentViews = 3;
            ((ArrayMap) map).put(notificationEntry, rowContentBindParams);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            if (expandableNotificationRow != null) {
                expandableNotificationRow.mRemoved = true;
                expandableNotificationRow.mTranslationWhenRemoved = expandableNotificationRow.getTranslationY();
                expandableNotificationRow.mWasChildInGroupWhenRemoved = expandableNotificationRow.isChildInGroup();
                if (expandableNotificationRow.isChildInGroup()) {
                    expandableNotificationRow.mTranslationWhenRemoved = expandableNotificationRow.getNotificationParent().getTranslationY() + expandableNotificationRow.mTranslationWhenRemoved;
                }
                for (NotificationContentView notificationContentView : expandableNotificationRow.mLayouts) {
                    RemoteInputView remoteInputView = notificationContentView.mExpandedRemoteInput;
                    if (remoteInputView != null) {
                        remoteInputView.mRemoved = true;
                    }
                    RemoteInputView remoteInputView2 = notificationContentView.mHeadsUpRemoteInput;
                    if (remoteInputView2 != null) {
                        remoteInputView2.mRemoved = true;
                    }
                    NotificationViewWrapper notificationViewWrapper = notificationContentView.mExpandedWrapper;
                    if (notificationViewWrapper != null) {
                        notificationViewWrapper.setRemoved();
                    }
                    NotificationViewWrapper notificationViewWrapper2 = notificationContentView.mContractedWrapper;
                    if (notificationViewWrapper2 != null) {
                        notificationViewWrapper2.setRemoved();
                    }
                    NotificationViewWrapper notificationViewWrapper3 = notificationContentView.mHeadsUpWrapper;
                    if (notificationViewWrapper3 != null) {
                        notificationViewWrapper3.setRemoved();
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BindCallback {
        void onBindFinished(NotificationEntry notificationEntry);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BindEntry {
        public final Set callbacks = new ArraySet();
        public boolean invalidated;
        public ExpandableNotificationRow row;
    }

    public NotifBindPipeline(CommonNotifCollection commonNotifCollection, NotifBindPipelineLogger notifBindPipelineLogger, NotificationEntryProcessorFactory notificationEntryProcessorFactory) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCollectionListener = anonymousClass1;
        commonNotifCollection.addCollectionListener(anonymousClass1);
        this.mLogger = notifBindPipelineLogger;
        NotifBindPipeline$$ExternalSyntheticLambda0 notifBindPipeline$$ExternalSyntheticLambda0 = new NotifBindPipeline$$ExternalSyntheticLambda0();
        notifBindPipeline$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStartProcessor = notificationEntryProcessorFactory.create(notifBindPipeline$$ExternalSyntheticLambda0);
    }

    public final void requestPipelineRun(NotificationEntry notificationEntry) {
        NotifBindPipelineLogger notifBindPipelineLogger = this.mLogger;
        notifBindPipelineLogger.logRequestPipelineRun(notificationEntry);
        ExpandableNotificationRow expandableNotificationRow = ((BindEntry) ((ArrayMap) this.mBindEntries).get(notificationEntry)).row;
        if (expandableNotificationRow == null) {
            notifBindPipelineLogger.logRequestPipelineRowNotSet(notificationEntry);
            return;
        }
        RowContentBindStage rowContentBindStage = (RowContentBindStage) this.mStage;
        if (rowContentBindStage.mBinder.cancelBind(notificationEntry, expandableNotificationRow)) {
            rowContentBindStage.mLogger.logAbortStageCancelledBind(notificationEntry);
        }
        NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor handlerProcessor = (NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor) this.mStartProcessor;
        handlerProcessor.getClass();
        handlerProcessor.request(notificationEntry);
    }

    public void setStage(BindStage bindStage) {
        this.mLogger.logStageSet(bindStage.getClass().getName());
        this.mStage = bindStage;
        NotifBindPipeline$$ExternalSyntheticLambda3 notifBindPipeline$$ExternalSyntheticLambda3 = new NotifBindPipeline$$ExternalSyntheticLambda3();
        notifBindPipeline$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        bindStage.setBindRequestListener(notifBindPipeline$$ExternalSyntheticLambda3);
    }
}
