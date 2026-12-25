package com.android.systemui.statusbar.notification.row;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.widget.MessagingMessage;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.ConversationNotificationProcessor;
import com.android.systemui.statusbar.notification.CustomViewMemorySizeExceededException;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusResetContextFontScaleAndDensity;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflateDelayStrategy;
import com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.NotifLayoutInflaterFactory;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import com.android.systemui.statusbar.notification.row.shared.NewRemoteViews;
import com.android.systemui.statusbar.notification.row.shared.NotificationContentModel;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.policy.InflatedSmartReplyState;
import com.android.systemui.statusbar.policy.InflatedSmartReplyViewHolder;
import com.android.systemui.statusbar.policy.SmartReplyStateInflater;
import com.android.systemui.util.Assert;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
/* loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl implements NotificationRowContentBinder {
    private static final String APPLY_TRACE_METHOD = "NotificationRowContentBinderImpl#apply";
    private static final String ASYNC_TASK_TRACE_METHOD = "NotificationRowContentBinderImpl.AsyncInflationTask";
    public static final Companion Companion = new Companion();
    public static final String TAG = "NotifContentInflater";
    private final ConversationNotificationProcessor conversationProcessor;
    private final HeadsUpStyleProvider headsUpStyleProvider;
    public boolean inflateSynchronously;
    private final Executor inflationExecutor;
    private final NotificationRowContentBinderLogger logger;
    private final NotifLayoutInflaterFactory.Provider notifLayoutInflaterFactoryProvider;
    private final Lazy oplusResetContextFontScaleAndDensity;
    private final PromotedNotificationContentExtractor promotedNotificationContentExtractor;
    private final NotificationRemoteInputManager remoteInputManager;
    private final NotifRemoteViewCache remoteViewCache;
    private final SmartReplyStateInflater smartReplyStateInflater;
    private Notification.UserProfileBadgeProvider userProfileBadgeProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public abstract class ApplyCallback {
        public abstract RemoteViews getRemoteView();

        public abstract void setResultView(View view);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class AsyncInflationTask extends AsyncTask implements NotificationRowContentBinder.InflationCallback, InflationTask {
        public static final Companion Companion = new Companion();
        private final NotificationRowContentBinder.BindParams bindParams;
        private final NotificationRowContentBinder.InflationCallback callback;
        private CancellationSignal cancellationSignal;
        private final ConversationNotificationProcessor conversationProcessor;
        private final NotificationEntry entry;
        private final HeadsUpStyleProvider headsUpStyleProvider;
        public final boolean inflateSynchronously;
        private final Executor inflationExecutor;
        private final NotificationRowContentBinderLogger logger;
        public final boolean needRequestUx;
        private final NotifLayoutInflaterFactory.Provider notifLayoutInflaterFactoryProvider;
        private final OplusResetContextFontScaleAndDensity oplusResetContextFontScaleAndDensity;
        private final PromotedNotificationContentExtractor promotedNotificationContentExtractor;
        public final int reInflateFlags;
        private final NotifRemoteViewCache remoteViewCache;
        private final RemoteViews.InteractionHandler remoteViewClickHandler;
        private final ExpandableNotificationRow row;
        private final SmartReplyStateInflater smartRepliesInflater;
        private final Notification.UserProfileBadgeProvider userProfileBadgeProvider;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Companion {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class RtlEnabledContext extends ContextWrapper {
            public RtlEnabledContext(Context context) {
                super(context);
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public ApplicationInfo getApplicationInfo() {
                ApplicationInfo applicationInfo = new ApplicationInfo(super.getApplicationInfo());
                applicationInfo.flags |= 4194304;
                return applicationInfo;
            }
        }

        public AsyncInflationTask(Executor executor, boolean z, Notification.UserProfileBadgeProvider userProfileBadgeProvider, int i, NotifRemoteViewCache notifRemoteViewCache, NotificationEntry notificationEntry, ConversationNotificationProcessor conversationNotificationProcessor, ExpandableNotificationRow expandableNotificationRow, NotificationRowContentBinder.BindParams bindParams, NotificationRowContentBinder.InflationCallback inflationCallback, RemoteViews.InteractionHandler interactionHandler, SmartReplyStateInflater smartReplyStateInflater, NotifLayoutInflaterFactory.Provider provider, HeadsUpStyleProvider headsUpStyleProvider, PromotedNotificationContentExtractor promotedNotificationContentExtractor, NotificationRowContentBinderLogger notificationRowContentBinderLogger, OplusResetContextFontScaleAndDensity oplusResetContextFontScaleAndDensity) {
            this.inflationExecutor = executor;
            this.inflateSynchronously = z;
            this.userProfileBadgeProvider = userProfileBadgeProvider;
            this.reInflateFlags = i;
            this.remoteViewCache = notifRemoteViewCache;
            this.entry = notificationEntry;
            this.conversationProcessor = conversationNotificationProcessor;
            this.row = expandableNotificationRow;
            this.bindParams = bindParams;
            this.callback = inflationCallback;
            this.remoteViewClickHandler = interactionHandler;
            this.smartRepliesInflater = smartReplyStateInflater;
            this.notifLayoutInflaterFactoryProvider = provider;
            this.headsUpStyleProvider = headsUpStyleProvider;
            this.promotedNotificationContentExtractor = promotedNotificationContentExtractor;
            this.logger = notificationRowContentBinderLogger;
            this.oplusResetContextFontScaleAndDensity = oplusResetContextFontScaleAndDensity;
            boolean z2 = false;
            if (ScrimUtil.isLowGaussianLevel(expandableNotificationRow.getContext(), false) && notificationEntry.getSbn().getNotification().isStyle(Notification.CallStyle.class)) {
                z2 = true;
            }
            this.needRequestUx = z2;
            notificationEntry.setInflationTask(this);
            if (z2) {
                OplusSysUiSchedMgr.Companion.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_HEADSUP_INCALL_INFLATION);
            }
        }

        public static final InflationProgress access$doInBackgroundInternal(AsyncInflationTask asyncInflationTask) throws Throwable {
            Set<Uri> wantedUriSet;
            StatusBarNotification sbn = asyncInflationTask.entry.getSbn();
            try {
                Notification.addFieldsFromContext(asyncInflationTask.getContext().getPackageManager().getApplicationInfoAsUser(sbn.getPackageName(), 8192, UserHandle.getUserId(sbn.getUid())), sbn.getNotification());
            } catch (PackageManager.NameNotFoundException unused) {
            }
            Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(asyncInflationTask.getContext(), sbn.getNotification());
            Notification.UserProfileBadgeProvider userProfileBadgeProvider = asyncInflationTask.userProfileBadgeProvider;
            if (userProfileBadgeProvider != null) {
                builderRecoverBuilder.setUserProfileBadgeProvider(userProfileBadgeProvider);
            }
            Context packageContext = sbn.getPackageContext(asyncInflationTask.getContext());
            Context rtlEnabledContext = builderRecoverBuilder.usesTemplate() ? new RtlEnabledContext(packageContext) : packageContext;
            asyncInflationTask.oplusResetContextFontScaleAndDensity.reSetContextFontScaleAndDisplayDensity(rtlEnabledContext, asyncInflationTask.row);
            Companion companion = NotificationRowContentBinderImpl.Companion;
            int i = asyncInflationTask.reInflateFlags;
            NotificationEntry notificationEntry = asyncInflationTask.entry;
            NotificationRowContentBinder.BindParams bindParams = asyncInflationTask.bindParams;
            Context context = asyncInflationTask.getContext();
            ExpandableNotificationRow expandableNotificationRow = asyncInflationTask.row;
            NotifLayoutInflaterFactory.Provider provider = asyncInflationTask.notifLayoutInflaterFactoryProvider;
            HeadsUpStyleProvider headsUpStyleProvider = asyncInflationTask.headsUpStyleProvider;
            ConversationNotificationProcessor conversationNotificationProcessor = asyncInflationTask.conversationProcessor;
            PromotedNotificationContentExtractor promotedNotificationContentExtractor = asyncInflationTask.promotedNotificationContentExtractor;
            NotificationRowContentBinderLogger notificationRowContentBinderLogger = asyncInflationTask.logger;
            OplusResetContextFontScaleAndDensity oplusResetContextFontScaleAndDensity = asyncInflationTask.oplusResetContextFontScaleAndDensity;
            companion.getClass();
            InflationProgress inflationProgressBeginInflationAsync = Companion.beginInflationAsync(i, notificationEntry, builderRecoverBuilder, bindParams, context, rtlEnabledContext, expandableNotificationRow, provider, headsUpStyleProvider, conversationNotificationProcessor, promotedNotificationContentExtractor, notificationRowContentBinderLogger, oplusResetContextFontScaleAndDensity);
            asyncInflationTask.logger.logAsyncTaskProgress(asyncInflationTask.row.getLoggingKey(), "getting existing smart reply state (on wrong thread!)");
            InflatedSmartReplyState existingSmartReplyState = asyncInflationTask.row.getExistingSmartReplyState();
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(asyncInflationTask.entry), "inflating smart reply views");
            Context context2 = rtlEnabledContext;
            Companion.access$inflateSmartReplyViews(companion, inflationProgressBeginInflationAsync, asyncInflationTask.reInflateFlags, asyncInflationTask.entry, asyncInflationTask.getContext(), context2, existingSmartReplyState, asyncInflationTask.smartRepliesInflater, asyncInflationTask.logger);
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(asyncInflationTask.entry), "inflating single line view");
            SingleLineViewModel singleLineViewModel = inflationProgressBeginInflationAsync.getContentModel().getSingleLineViewModel();
            inflationProgressBeginInflationAsync.setInflatedSingleLineView(singleLineViewModel != null ? SingleLineViewInflater.inflatePrivateSingleLineView(singleLineViewModel.getPayload(), asyncInflationTask.reInflateFlags, asyncInflationTask.entry, asyncInflationTask.getContext(), asyncInflationTask.logger) : null);
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(asyncInflationTask.entry), "inflating public single line view");
            SingleLineViewModel publicSingleLineViewModel = inflationProgressBeginInflationAsync.getContentModel().getPublicSingleLineViewModel();
            inflationProgressBeginInflationAsync.setInflatedPublicSingleLineView(publicSingleLineViewModel != null ? SingleLineViewInflater.inflatePublicSingleLineView(publicSingleLineViewModel.getPayload(), asyncInflationTask.reInflateFlags, asyncInflationTask.entry, asyncInflationTask.getContext(), asyncInflationTask.logger) : null);
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(asyncInflationTask.entry), "loading RON images");
            inflationProgressBeginInflationAsync.getRowImageInflater().loadImagesSynchronously(context2);
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(asyncInflationTask.entry), "loaded RON images: " + inflationProgressBeginInflationAsync.getRowImageInflater().toDebugString());
            NotificationInlineImageResolver imageResolver = asyncInflationTask.row.getImageResolver();
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(asyncInflationTask.entry), "waiting for preloaded images");
            if (imageResolver.hasCache() && (wantedUriSet = imageResolver.getWantedUriSet()) != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() + 1000;
                NotificationInlineImageResolver$$ExternalSyntheticLambda1 notificationInlineImageResolver$$ExternalSyntheticLambda1 = new NotificationInlineImageResolver$$ExternalSyntheticLambda1();
                notificationInlineImageResolver$$ExternalSyntheticLambda1.f$0 = imageResolver;
                notificationInlineImageResolver$$ExternalSyntheticLambda1.f$1 = jElapsedRealtime;
                VarHandle.storeStoreFence();
                wantedUriSet.forEach(notificationInlineImageResolver$$ExternalSyntheticLambda1);
            }
            return inflationProgressBeginInflationAsync;
        }

        private final Context getContext() {
            return this.oplusResetContextFontScaleAndDensity.getOplusContext(this.row.getContext());
        }

        @Override // com.android.systemui.statusbar.InflationTask
        public final void abort() {
            this.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(this.entry), "cancelling inflate");
            cancel(true);
            if (this.cancellationSignal != null) {
                this.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(this.entry), "cancelling apply");
                CancellationSignal cancellationSignal = this.cancellationSignal;
                cancellationSignal.getClass();
                cancellationSignal.cancel();
            }
            this.logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(this.entry), "aborted");
        }

        @Override // android.os.AsyncTask
        public final /* synthetic */ Object doInBackground(Object[] objArr) {
            return new Result(m6754doInBackgroundIoAF18A((Void[]) objArr));
        }

        /* renamed from: doInBackground-IoAF18A, reason: not valid java name */
        public Object m6754doInBackgroundIoAF18A(Void... voidArr) {
            Object objM10817constructorimpl;
            String str = Trace.isTagEnabled(4096L) ? "NotificationContentInflater.AsyncInflationTask#doInBackground" : null;
            boolean z = str != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                try {
                    objM10817constructorimpl = Result.m10817constructorimpl(access$doInBackgroundInternal(this));
                } catch (Exception e) {
                    this.logger.logAsyncTaskException(NotificationUtilsKt.getLogKeyNonNull(this.entry), "inflating", e);
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(e));
                }
                return objM10817constructorimpl;
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        }

        @VisibleForTesting
        public final int getReInflateFlags() {
            return this.reInflateFlags;
        }

        public final void handleError(Exception exc) {
            NotificationEntry notificationEntry = this.entry;
            notificationEntry.mRunningTask = null;
            StatusBarNotification sbn = notificationEntry.getSbn();
            Log.e(NotificationRowContentBinderImpl.TAG, "couldn't inflate view for notification ".concat(sbn.getPackageName() + "/0x" + Integer.toHexString(sbn.getId())), exc);
            NotificationRowContentBinder.InflationCallback inflationCallback = this.callback;
            if (inflationCallback != null) {
                inflationCallback.handleInflationException$1(exc instanceof InflationException ? (InflationException) exc : new InflationException(RowInflaterTask$$ExternalSyntheticOutline0.m("Couldn't inflate contentViews: ", exc)));
            }
            NotificationInlineImageResolver imageResolver = this.row.getImageResolver();
            if (imageResolver.hasCache()) {
                imageResolver.mImageCache.mCache.forEach(new NotificationInlineImageCache$$ExternalSyntheticLambda1());
            }
            if (this.needRequestUx) {
                OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_HEADSUP_INCALL_INFLATION);
            }
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public void handleInflationException(Exception exc) {
            handleError(exc);
        }

        /* JADX WARN: Removed duplicated region for block: B:93:0x016a  */
        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onAsyncInflationFinished() {
            /*
                Method dump skipped, instructions count: 718
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.AsyncInflationTask.onAsyncInflationFinished():void");
        }

        @Override // android.os.AsyncTask
        public void onCancelled(Object obj) {
            Trace.endAsyncSection(NotificationRowContentBinderImpl.ASYNC_TASK_TRACE_METHOD, System.identityHashCode(this));
            if (this.needRequestUx) {
                OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_HEADSUP_INCALL_INFLATION);
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Object obj) {
            AsyncInflationTask asyncInflationTask;
            Trace.endAsyncSection(NotificationRowContentBinderImpl.ASYNC_TASK_TRACE_METHOD, System.identityHashCode(this));
            Object objM10820unboximpl = ((Result) obj).m10820unboximpl();
            if (objM10820unboximpl instanceof Result.Failure) {
                asyncInflationTask = this;
            } else {
                asyncInflationTask = this;
                asyncInflationTask.cancellationSignal = Companion.access$apply(NotificationRowContentBinderImpl.Companion, this.inflationExecutor, this.inflateSynchronously, this.bindParams.isMinimized, (InflationProgress) objM10820unboximpl, this.reInflateFlags, this.remoteViewCache, this.entry, this.row, this.remoteViewClickHandler, asyncInflationTask, this.logger);
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10820unboximpl);
            if (thM10818exceptionOrNullimpl != null) {
                asyncInflationTask.handleError((Exception) thM10818exceptionOrNullimpl);
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            Trace.beginAsyncSection(NotificationRowContentBinderImpl.ASYNC_TASK_TRACE_METHOD, System.identityHashCode(this));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        public final class RemoteViewsUpdater {
            private final NotificationEntry entry;
            public final int reInflateFlags;
            private final NotifRemoteViewCache remoteViewCache;

            public RemoteViewsUpdater(int i, NotificationEntry notificationEntry, NotifRemoteViewCache notifRemoteViewCache) {
                this.reInflateFlags = i;
                this.entry = notificationEntry;
                this.remoteViewCache = notifRemoteViewCache;
            }

            public final <V extends View> void setContentView(int i, RemoteViews remoteViews, V v, Function1 function1) {
                boolean z = (i & 6) != 0;
                if ((this.reInflateFlags & i) != 0) {
                    if (v != null) {
                        function1.invoke(v);
                        SparseArray sparseArray = (SparseArray) ((ArrayMap) ((NotifRemoteViewCacheImpl) this.remoteViewCache).mNotifCachedContentViews).get(this.entry);
                        if (sparseArray == null) {
                            return;
                        }
                        sparseArray.put(i, remoteViews);
                        return;
                    }
                    if (z && remoteViews == null) {
                        function1.invoke(null);
                        ((NotifRemoteViewCacheImpl) this.remoteViewCache).removeCachedView(this.entry, i);
                        return;
                    }
                    if (((NotifRemoteViewCacheImpl) this.remoteViewCache).getCachedView(this.entry, i) != null) {
                        SparseArray sparseArray2 = (SparseArray) ((ArrayMap) ((NotifRemoteViewCacheImpl) this.remoteViewCache).mNotifCachedContentViews).get(this.entry);
                        if (sparseArray2 == null) {
                            return;
                        }
                        sparseArray2.put(i, remoteViews);
                    }
                }
            }

            public final void setSmartReplies(int i, RemoteViews remoteViews, InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder, Function1 function1) {
                if ((this.reInflateFlags & i) != 0) {
                    if (remoteViews != null) {
                        function1.invoke(inflatedSmartReplyViewHolder);
                    } else {
                        function1.invoke(null);
                    }
                }
            }
        }

        public static final CancellationSignal access$apply(Companion companion, Executor executor, boolean z, boolean z2, final InflationProgress inflationProgress, int i, NotifRemoteViewCache notifRemoteViewCache, final NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, RemoteViews.InteractionHandler interactionHandler, AsyncInflationTask asyncInflationTask, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
            NotificationContentView notificationContentView;
            final NotificationRowContentBinderLogger notificationRowContentBinderLogger2 = notificationRowContentBinderLogger;
            companion.getClass();
            Trace.beginAsyncSection(NotificationRowContentBinderImpl.APPLY_TRACE_METHOD, System.identityHashCode(expandableNotificationRow));
            NotificationContentView privateLayout = expandableNotificationRow.getPrivateLayout();
            NotificationContentView publicLayout = expandableNotificationRow.getPublicLayout();
            InflationTaskTracker inflationTaskTracker = new InflationTaskTracker();
            OplusResetContextFontScaleAndDensity oplusResetContextFontScaleAndDensity = inflationProgress.getOplusResetContextFontScaleAndDensity();
            Context contextCreateDarkModeContext = oplusResetContextFontScaleAndDensity != null ? oplusResetContextFontScaleAndDensity.createDarkModeContext(inflationProgress.getPackageContext(), expandableNotificationRow) : null;
            if ((i & 1) == 0 || inflationProgress.getRemoteViews().getContracted() == null) {
                notificationContentView = publicLayout;
            } else {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z3 = !companion.canReapplyRemoteView(inflationProgress.getRemoteViews().getContracted(), notifRemoteViewCacheImpl.getCachedView(notificationEntry, 1));
                ApplyCallback applyCallback = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$1
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public RemoteViews getRemoteView() {
                        return inflationProgress.getRemoteViews().getContracted();
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public void setResultView(View view) {
                        notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "contracted view applied");
                        inflationProgress.setInflatedContentView(view);
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "applying contracted view");
                notificationContentView = publicLayout;
                companion.applyRemoteView(executor, z, z2, inflationProgress, i, 1, notifRemoteViewCacheImpl, notificationEntry, expandableNotificationRow, z3, interactionHandler, asyncInflationTask, privateLayout, privateLayout.getContractedChild(), privateLayout.getVisibleWrapper(0), inflationTaskTracker, applyCallback, notificationRowContentBinderLogger2, contextCreateDarkModeContext);
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger2;
            }
            if ((i & 2) != 0 && inflationProgress.getRemoteViews().getExpanded() != null) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl2 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z4 = !companion.canReapplyRemoteView(inflationProgress.getRemoteViews().getExpanded(), notifRemoteViewCacheImpl2.getCachedView(notificationEntry, 2));
                ApplyCallback applyCallback2 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$2
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public RemoteViews getRemoteView() {
                        return inflationProgress.getRemoteViews().getExpanded();
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public void setResultView(View view) {
                        notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "expanded view applied");
                        inflationProgress.setInflatedExpandedView(view);
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "applying expanded view");
                NotificationRowContentBinderLogger notificationRowContentBinderLogger3 = notificationRowContentBinderLogger2;
                companion.applyRemoteView(executor, z, z2, inflationProgress, i, 2, notifRemoteViewCacheImpl2, notificationEntry, expandableNotificationRow, z4, interactionHandler, asyncInflationTask, privateLayout, privateLayout.getExpandedChild(), privateLayout.getVisibleWrapper(1), inflationTaskTracker, applyCallback2, notificationRowContentBinderLogger3, contextCreateDarkModeContext);
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger3;
            }
            if ((i & 4) != 0 && inflationProgress.getRemoteViews().getHeadsUp() != null) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl3 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z5 = !companion.canReapplyRemoteView(inflationProgress.getRemoteViews().getHeadsUp(), notifRemoteViewCacheImpl3.getCachedView(notificationEntry, 4));
                ApplyCallback applyCallback3 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$3
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public RemoteViews getRemoteView() {
                        return inflationProgress.getRemoteViews().getHeadsUp();
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public void setResultView(View view) {
                        notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "heads up view applied");
                        inflationProgress.setInflatedHeadsUpView(view);
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "applying heads up view");
                NotificationRowContentBinderLogger notificationRowContentBinderLogger4 = notificationRowContentBinderLogger2;
                companion.applyRemoteView(executor, z, z2, inflationProgress, i, 4, notifRemoteViewCacheImpl3, notificationEntry, expandableNotificationRow, z5, interactionHandler, asyncInflationTask, privateLayout, privateLayout.getHeadsUpChild(), privateLayout.getVisibleWrapper(2), inflationTaskTracker, applyCallback3, notificationRowContentBinderLogger4, null);
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger4;
            }
            if ((i & 8) != 0) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl4 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z6 = !companion.canReapplyRemoteView(inflationProgress.getRemoteViews().getPublic(), notifRemoteViewCacheImpl4.getCachedView(notificationEntry, 8));
                ApplyCallback applyCallback4 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$4
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public RemoteViews getRemoteView() {
                        RemoteViews remoteViews = inflationProgress.getRemoteViews().getPublic();
                        remoteViews.getClass();
                        return remoteViews;
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public void setResultView(View view) {
                        notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "public view applied");
                        inflationProgress.setInflatedPublicView(view);
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "applying public view");
                NotificationContentView notificationContentView2 = notificationContentView;
                NotificationRowContentBinderLogger notificationRowContentBinderLogger5 = notificationRowContentBinderLogger2;
                companion.applyRemoteView(executor, z, z2, inflationProgress, i, 8, notifRemoteViewCacheImpl4, notificationEntry, expandableNotificationRow, z6, interactionHandler, asyncInflationTask, notificationContentView2, notificationContentView.getContractedChild(), notificationContentView2.getVisibleWrapper(0), inflationTaskTracker, applyCallback4, notificationRowContentBinderLogger5, null);
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger5;
            }
            NotificationChildrenContainer childrenContainerNonNull = expandableNotificationRow.getChildrenContainerNonNull();
            if ((i & 32) != 0) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl5 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z7 = !companion.canReapplyRemoteView(inflationProgress.getRemoteViews().getNormalGroupHeader(), notifRemoteViewCacheImpl5.getCachedView(notificationEntry, 32));
                ApplyCallback applyCallback5 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$5
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public RemoteViews getRemoteView() {
                        RemoteViews normalGroupHeader = inflationProgress.getRemoteViews().getNormalGroupHeader();
                        normalGroupHeader.getClass();
                        return normalGroupHeader;
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public void setResultView(View view) {
                        notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "group header view applied");
                        inflationProgress.setInflatedGroupHeaderView((NotificationHeaderView) view);
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "applying group header view");
                NotificationRowContentBinderLogger notificationRowContentBinderLogger6 = notificationRowContentBinderLogger2;
                companion.applyRemoteView(executor, z, z2, inflationProgress, i, 32, notifRemoteViewCacheImpl5, notificationEntry, expandableNotificationRow, z7, interactionHandler, asyncInflationTask, childrenContainerNonNull, childrenContainerNonNull.getGroupHeader(), childrenContainerNonNull.getNotificationHeaderWrapper(), inflationTaskTracker, applyCallback5, notificationRowContentBinderLogger6, null);
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger6;
            }
            if ((i & 64) != 0) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl6 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z8 = !companion.canReapplyRemoteView(inflationProgress.getRemoteViews().getMinimizedGroupHeader(), notifRemoteViewCacheImpl6.getCachedView(notificationEntry, 64));
                ApplyCallback applyCallback6 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$6
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public RemoteViews getRemoteView() {
                        RemoteViews minimizedGroupHeader = inflationProgress.getRemoteViews().getMinimizedGroupHeader();
                        minimizedGroupHeader.getClass();
                        return minimizedGroupHeader;
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public void setResultView(View view) {
                        notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "low-priority group header view applied");
                        inflationProgress.setInflatedMinimizedGroupHeaderView((NotificationHeaderView) view);
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "applying low priority group header view");
                companion.applyRemoteView(executor, z, z2, inflationProgress, i, 64, notifRemoteViewCacheImpl6, notificationEntry, expandableNotificationRow, z8, interactionHandler, asyncInflationTask, childrenContainerNonNull, childrenContainerNonNull.getMinimizedNotificationHeader(), childrenContainerNonNull.getMinimizedGroupHeaderWrapper(), inflationTaskTracker, applyCallback6, notificationRowContentBinderLogger2, null);
            }
            finishIfDone(inflationProgress, z2, i, notifRemoteViewCache, inflationTaskTracker, asyncInflationTask, notificationEntry, expandableNotificationRow, notificationRowContentBinderLogger);
            CancellationSignal cancellationSignal = new CancellationSignal();
            NotificationRowContentBinderImpl$Companion$apply$1 notificationRowContentBinderImpl$Companion$apply$1 = new NotificationRowContentBinderImpl$Companion$apply$1();
            notificationRowContentBinderImpl$Companion$apply$1.$logger = notificationRowContentBinderLogger;
            notificationRowContentBinderImpl$Companion$apply$1.$entry = notificationEntry;
            notificationRowContentBinderImpl$Companion$apply$1.$row = expandableNotificationRow;
            notificationRowContentBinderImpl$Companion$apply$1.$runningInflations = inflationTaskTracker;
            VarHandle.storeStoreFence();
            cancellationSignal.setOnCancelListener(notificationRowContentBinderImpl$Companion$apply$1);
            return cancellationSignal;
        }

        public static final Notification.Builder access$createSensitiveContentMessageNotification(Companion companion, Notification notification, Notification.Style style, Context context, Context context2) {
            companion.getClass();
            Notification.Builder builder = new Notification.Builder(context2, notification.getChannelId());
            builder.setContentTitle(notification.extras.getCharSequence("android.title"));
            CharSequence string = context.getString(R.string.redacted_otp_notification_single_line_text);
            if (style instanceof Notification.MessagingStyle) {
                Notification.MessagingStyle messagingStyle = (Notification.MessagingStyle) style;
                Notification.MessagingStyle messagingStyle2 = new Notification.MessagingStyle(messagingStyle.getUser());
                messagingStyle2.setConversationTitle(messagingStyle.getConversationTitle());
                messagingStyle2.setGroupConversation(false);
                messagingStyle2.setConversationType(messagingStyle.getConversationType());
                messagingStyle2.setShortcutIcon(messagingStyle.getShortcutIcon());
                messagingStyle2.setBuilder(builder);
                Notification.MessagingStyle.Message messageFindLatestIncomingMessage = Notification.MessagingStyle.findLatestIncomingMessage(messagingStyle.getMessages());
                if (messageFindLatestIncomingMessage != null) {
                    messagingStyle2.addMessage(new Notification.MessagingStyle.Message(string, messageFindLatestIncomingMessage.getTimestamp(), messageFindLatestIncomingMessage.getSenderPerson()));
                }
                builder.setStyle(messagingStyle2);
            } else {
                builder.setContentText(string).getClass();
            }
            builder.setLargeIcon(notification.getLargeIcon());
            builder.setSmallIcon(notification.getSmallIcon());
            builder.setWhen(notification.getWhen());
            return builder;
        }

        public static final void access$inflateSmartReplyViews(Companion companion, InflationProgress inflationProgress, int i, NotificationEntry notificationEntry, Context context, Context context2, InflatedSmartReplyState inflatedSmartReplyState, SmartReplyStateInflater smartReplyStateInflater, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
            NotificationEntry notificationEntry2;
            Context context3;
            Context context4;
            SmartReplyStateInflater smartReplyStateInflater2;
            companion.getClass();
            boolean z = false;
            boolean z2 = ((i & 1) == 0 || inflationProgress.getRemoteViews().getContracted() == null) ? false : true;
            boolean z3 = ((i & 2) == 0 || inflationProgress.getRemoteViews().getExpanded() == null) ? false : true;
            if ((i & 4) != 0 && inflationProgress.getRemoteViews().getHeadsUp() != null) {
                z = true;
            }
            if (z2 || z3 || z) {
                notificationRowContentBinderLogger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "inflating contracted smart reply state");
                inflationProgress.setInflatedSmartReplyState(smartReplyStateInflater.inflateSmartReplyState(notificationEntry));
            }
            if (z3) {
                notificationRowContentBinderLogger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "inflating expanded smart reply state");
                InflatedSmartReplyState inflatedSmartReplyState2 = inflationProgress.getInflatedSmartReplyState();
                inflatedSmartReplyState2.getClass();
                InflatedSmartReplyViewHolder inflatedSmartReplyViewHolderInflateSmartReplyViewHolder = smartReplyStateInflater.inflateSmartReplyViewHolder(context, context2, notificationEntry, inflatedSmartReplyState, inflatedSmartReplyState2);
                smartReplyStateInflater2 = smartReplyStateInflater;
                context3 = context;
                context4 = context2;
                notificationEntry2 = notificationEntry;
                inflationProgress.setExpandedInflatedSmartReplies(inflatedSmartReplyViewHolderInflateSmartReplyViewHolder);
            } else {
                notificationEntry2 = notificationEntry;
                context3 = context;
                context4 = context2;
                smartReplyStateInflater2 = smartReplyStateInflater;
            }
            if (z) {
                notificationRowContentBinderLogger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry2), "inflating heads up smart reply state");
                InflatedSmartReplyState inflatedSmartReplyState3 = inflationProgress.getInflatedSmartReplyState();
                inflatedSmartReplyState3.getClass();
                inflationProgress.setHeadsUpInflatedSmartReplies(smartReplyStateInflater2.inflateSmartReplyViewHolder(context3, context4, notificationEntry2, inflatedSmartReplyState, inflatedSmartReplyState3));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:85:0x0246  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.InflationProgress beginInflationAsync(int r29, com.android.systemui.statusbar.notification.collection.NotificationEntry r30, android.app.Notification.Builder r31, com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.BindParams r32, android.content.Context r33, android.content.Context r34, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r35, com.android.systemui.statusbar.notification.row.NotifLayoutInflaterFactory.Provider r36, com.android.systemui.statusbar.notification.row.HeadsUpStyleProvider r37, com.android.systemui.statusbar.notification.ConversationNotificationProcessor r38, com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor r39, com.android.systemui.statusbar.notification.row.NotificationRowContentBinderLogger r40, com.android.systemui.statusbar.notification.collection.OplusResetContextFontScaleAndDensity r41) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 586
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.Companion.beginInflationAsync(int, com.android.systemui.statusbar.notification.collection.NotificationEntry, android.app.Notification$Builder, com.android.systemui.statusbar.notification.row.NotificationRowContentBinder$BindParams, android.content.Context, android.content.Context, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, com.android.systemui.statusbar.notification.row.NotifLayoutInflaterFactory$Provider, com.android.systemui.statusbar.notification.row.HeadsUpStyleProvider, com.android.systemui.statusbar.notification.ConversationNotificationProcessor, com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor, com.android.systemui.statusbar.notification.row.NotificationRowContentBinderLogger, com.android.systemui.statusbar.notification.collection.OplusResetContextFontScaleAndDensity):com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$InflationProgress");
        }

        public static boolean finishIfDone(InflationProgress inflationProgress, boolean z, int i, NotifRemoteViewCache notifRemoteViewCache, InflationTaskTracker inflationTaskTracker, NotificationRowContentBinder.InflationCallback inflationCallback, NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
            NotificationContentView privateLayout;
            Assert.isMainThread();
            if (inflationTaskTracker.isAnyActive()) {
                return false;
            }
            notificationRowContentBinderLogger.logAsyncTaskProgress(expandableNotificationRow.getLoggingKey(), "finishing");
            NotificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1 notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1 = new NotificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1();
            notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1.$endListener = inflationCallback;
            notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1.$row = expandableNotificationRow;
            notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1.$result = inflationProgress;
            notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1.$entry = notificationEntry;
            notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1.$reInflateFlags = i;
            notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1.$remoteViewCache = notifRemoteViewCache;
            notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1.$isMinimized = z;
            VarHandle.storeStoreFence();
            if (inflationCallback == null || ((OplusNotificationEntryExImpl) notificationEntry.mNotificationEntryEx).isMcsTop == 0 || ((privateLayout = expandableNotificationRow.getPrivateLayout()) != null && expandableNotificationRow.isChildInGroup() && privateLayout.getSingleLineView() == null)) {
                notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1.run();
                return true;
            }
            ((NotifInflateDelayStrategy) DependencyEx.sDependency.getDependency(NotifInflateDelayStrategy.class)).addTask(notificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1);
            return true;
        }

        public static void handleInflationError(InflationTaskTracker inflationTaskTracker, Exception exc, ExpandableNotificationRow expandableNotificationRow, NotificationEntry notificationEntry, NotificationRowContentBinder.InflationCallback inflationCallback, NotificationRowContentBinderLogger notificationRowContentBinderLogger, String str) {
            Assert.isMainThread();
            notificationRowContentBinderLogger.logAsyncTaskException(expandableNotificationRow != null ? expandableNotificationRow.getLoggingKey() : null, str, exc);
            inflationTaskTracker.cancelAll();
            if (inflationCallback != null) {
                inflationCallback.handleInflationException$1(exc);
            }
        }

        public static final void withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively(RemoteViews remoteViews, NotifLayoutInflaterFactory.Provider provider, ExpandableNotificationRow expandableNotificationRow, int i) {
            NotifLayoutInflaterFactory notifLayoutInflaterFactoryProvide = provider.provide(expandableNotificationRow, i);
            if (remoteViews != null) {
                NotificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1 notificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1 = new NotificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1();
                notificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1.$layoutInflaterFactory = notifLayoutInflaterFactoryProvide;
                VarHandle.storeStoreFence();
                remoteViews.visitRemoteViews(notificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1);
            }
        }

        @VisibleForTesting
        public final void applyRemoteView(Executor executor, boolean z, boolean z2, InflationProgress inflationProgress, int i, int i2, NotifRemoteViewCache notifRemoteViewCache, NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, boolean z3, RemoteViews.InteractionHandler interactionHandler, NotificationRowContentBinder.InflationCallback inflationCallback, ViewGroup viewGroup, View view, NotificationViewWrapper notificationViewWrapper, InflationTaskTracker inflationTaskTracker, ApplyCallback applyCallback, NotificationRowContentBinderLogger notificationRowContentBinderLogger, Context context) {
            CancellationSignal cancellationSignalReapplyAsync;
            RemoteViews remoteView = applyCallback.getRemoteView();
            if (z) {
                try {
                    if (z3) {
                        View viewApply = remoteView.apply(context == null ? inflationProgress.getPackageContext() : context, viewGroup, interactionHandler);
                        validateView(viewApply, notificationEntry, expandableNotificationRow.getResources());
                        applyCallback.setResultView(viewApply);
                        return;
                    } else {
                        if (view == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        if (notificationViewWrapper == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        remoteView.reapply(context == null ? inflationProgress.getPackageContext() : context, view, interactionHandler);
                        validateView(view, notificationEntry, expandableNotificationRow.getResources());
                        notificationViewWrapper.onReinflated();
                        return;
                    }
                } catch (Exception e) {
                    handleInflationError(inflationTaskTracker, e, expandableNotificationRow, notificationEntry, inflationCallback, notificationRowContentBinderLogger, "applying view synchronously");
                    inflationTaskTracker.registerRemoteViews(i2, new CancellationSignal());
                    return;
                }
            }
            NotificationRowContentBinderImpl$Companion$applyRemoteView$listener$1 notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1 = new NotificationRowContentBinderImpl$Companion$applyRemoteView$listener$1();
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$row = expandableNotificationRow;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$entry = notificationEntry;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$runningInflations = inflationTaskTracker;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$callback = inflationCallback;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$logger = notificationRowContentBinderLogger;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$inflationId = i2;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$isNewView = z3;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$applyCallback = applyCallback;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$existingWrapper = notificationViewWrapper;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$result = inflationProgress;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$isMinimized = z2;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$reInflateFlags = i;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$remoteViewCache = notifRemoteViewCache;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$newContentView = remoteView;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$remoteViewContext = context;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$parentLayout = viewGroup;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$remoteViewClickHandler = interactionHandler;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$existingView = view;
            VarHandle.storeStoreFence();
            if (z3) {
                cancellationSignalReapplyAsync = remoteView.applyAsync(context == null ? inflationProgress.getPackageContext() : context, viewGroup, executor, notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1, interactionHandler);
                cancellationSignalReapplyAsync.getClass();
            } else {
                cancellationSignalReapplyAsync = remoteView.reapplyAsync(context == null ? inflationProgress.getPackageContext() : context, view, executor, notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1, interactionHandler);
                cancellationSignalReapplyAsync.getClass();
            }
            inflationTaskTracker.registerRemoteViews(i2, cancellationSignalReapplyAsync);
        }

        @VisibleForTesting
        public final boolean canReapplyRemoteView(RemoteViews remoteViews, RemoteViews remoteViews2) {
            return (remoteViews == null && remoteViews2 == null) || !(remoteViews == null || remoteViews2 == null || remoteViews2.getPackage() == null || remoteViews.getPackage() == null || !Intrinsics.areEqual(remoteViews.getPackage(), remoteViews2.getPackage()) || remoteViews.getLayoutId() != remoteViews2.getLayoutId() || remoteViews2.hasFlags(1));
        }

        @VisibleForTesting
        public final String isValidView(View view, NotificationEntry notificationEntry, Resources resources) {
            if (notificationEntry.targetSdk < 31) {
                Notification notification = notificationEntry.getSbn().getNotification();
                if (notification.contentView != null || notification.bigContentView != null || notification.headsUpContentView != null) {
                    String str = Trace.isTagEnabled(4096L) ? "NotificationContentInflater#satisfiesMinHeightRequirement" : null;
                    boolean z = str != null;
                    if (z) {
                        TraceUtilsKt.beginSlice(4096L, str);
                    }
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(resources.getDimensionPixelSize(R.dimen.notification_validation_reference_width), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                        z = view.getMeasuredHeight() >= resources.getDimensionPixelSize(R.dimen.notification_validation_minimum_allowed_height);
                    } finally {
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                    }
                }
            }
            if (z) {
                return null;
            }
            return "inflated notification does not meet minimum height requirement";
        }

        public final void validateView(View view, NotificationEntry notificationEntry, Resources resources) throws InflationException {
            String strIsValidView = isValidView(view, notificationEntry, resources);
            if (strIsValidView != null) {
                throw new InflationException(strIsValidView);
            }
            if (NotificationCustomContentMemoryVerifier.requiresImageViewMemorySizeCheck(notificationEntry) && !NotificationCustomContentMemoryVerifier.satisfiesMemoryLimits(view, notificationEntry)) {
                throw new CustomViewMemorySizeExceededException("Custom view memory size exceeded");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public final class InflationProgress {
        private final NotificationContentModel contentModel;
        private InflatedSmartReplyViewHolder expandedInflatedSmartReplies;
        private InflatedSmartReplyViewHolder headsUpInflatedSmartReplies;
        private View inflatedContentView;
        private View inflatedExpandedView;
        private NotificationHeaderView inflatedGroupHeaderView;
        private View inflatedHeadsUpView;
        private NotificationHeaderView inflatedMinimizedGroupHeaderView;
        private HybridNotificationView inflatedPublicSingleLineView;
        private View inflatedPublicView;
        private HybridNotificationView inflatedSingleLineView;
        private InflatedSmartReplyState inflatedSmartReplyState;
        private final OplusResetContextFontScaleAndDensity oplusResetContextFontScaleAndDensity;
        private final Context packageContext;
        private final PromotedNotificationContentModels promotedContent;
        private final NewRemoteViews remoteViews;
        private final RowImageInflater rowImageInflater;

        public InflationProgress(@VisibleForTesting Context context, RowImageInflater rowImageInflater, NewRemoteViews newRemoteViews, NotificationContentModel notificationContentModel, PromotedNotificationContentModels promotedNotificationContentModels, OplusResetContextFontScaleAndDensity oplusResetContextFontScaleAndDensity) {
            this.packageContext = context;
            this.rowImageInflater = rowImageInflater;
            this.remoteViews = newRemoteViews;
            this.contentModel = notificationContentModel;
            this.promotedContent = promotedNotificationContentModels;
            this.oplusResetContextFontScaleAndDensity = oplusResetContextFontScaleAndDensity;
        }

        public final NotificationContentModel getContentModel() {
            return this.contentModel;
        }

        public final InflatedSmartReplyViewHolder getExpandedInflatedSmartReplies() {
            return this.expandedInflatedSmartReplies;
        }

        public final InflatedSmartReplyViewHolder getHeadsUpInflatedSmartReplies() {
            return this.headsUpInflatedSmartReplies;
        }

        public final View getInflatedContentView() {
            return this.inflatedContentView;
        }

        public final View getInflatedExpandedView() {
            return this.inflatedExpandedView;
        }

        public final NotificationHeaderView getInflatedGroupHeaderView() {
            return this.inflatedGroupHeaderView;
        }

        public final View getInflatedHeadsUpView() {
            return this.inflatedHeadsUpView;
        }

        public final NotificationHeaderView getInflatedMinimizedGroupHeaderView() {
            return this.inflatedMinimizedGroupHeaderView;
        }

        public final HybridNotificationView getInflatedPublicSingleLineView() {
            return this.inflatedPublicSingleLineView;
        }

        public final View getInflatedPublicView() {
            return this.inflatedPublicView;
        }

        public final HybridNotificationView getInflatedSingleLineView() {
            return this.inflatedSingleLineView;
        }

        public final InflatedSmartReplyState getInflatedSmartReplyState() {
            return this.inflatedSmartReplyState;
        }

        public final OplusResetContextFontScaleAndDensity getOplusResetContextFontScaleAndDensity() {
            return this.oplusResetContextFontScaleAndDensity;
        }

        public final Context getPackageContext() {
            return this.packageContext;
        }

        public final PromotedNotificationContentModels getPromotedContent() {
            return this.promotedContent;
        }

        public final NewRemoteViews getRemoteViews() {
            return this.remoteViews;
        }

        public final RowImageInflater getRowImageInflater() {
            return this.rowImageInflater;
        }

        public final void setExpandedInflatedSmartReplies(InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder) {
            this.expandedInflatedSmartReplies = inflatedSmartReplyViewHolder;
        }

        public final void setHeadsUpInflatedSmartReplies(InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder) {
            this.headsUpInflatedSmartReplies = inflatedSmartReplyViewHolder;
        }

        public final void setInflatedContentView(View view) {
            this.inflatedContentView = view;
        }

        public final void setInflatedExpandedView(View view) {
            this.inflatedExpandedView = view;
        }

        public final void setInflatedGroupHeaderView(NotificationHeaderView notificationHeaderView) {
            this.inflatedGroupHeaderView = notificationHeaderView;
        }

        public final void setInflatedHeadsUpView(View view) {
            this.inflatedHeadsUpView = view;
        }

        public final void setInflatedMinimizedGroupHeaderView(NotificationHeaderView notificationHeaderView) {
            this.inflatedMinimizedGroupHeaderView = notificationHeaderView;
        }

        public final void setInflatedPublicSingleLineView(HybridNotificationView hybridNotificationView) {
            this.inflatedPublicSingleLineView = hybridNotificationView;
        }

        public final void setInflatedPublicView(View view) {
            this.inflatedPublicView = view;
        }

        public final void setInflatedSingleLineView(HybridNotificationView hybridNotificationView) {
            this.inflatedSingleLineView = hybridNotificationView;
        }

        public final void setInflatedSmartReplyState(InflatedSmartReplyState inflatedSmartReplyState) {
            this.inflatedSmartReplyState = inflatedSmartReplyState;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InflationTaskTracker {
        private final HashMap<Integer, CancellationSignal> remoteViews = new HashMap<>();

        public final void cancelAll() {
            Iterator<T> it = this.remoteViews.values().iterator();
            while (it.hasNext()) {
                ((CancellationSignal) it.next()).cancel();
            }
        }

        public final boolean isAnyActive() {
            return !this.remoteViews.isEmpty();
        }

        public final void registerRemoteViews(int i, CancellationSignal cancellationSignal) {
            this.remoteViews.put(Integer.valueOf(i), cancellationSignal);
        }

        public final void unregisterRemoteViews(int i) {
            this.remoteViews.remove(Integer.valueOf(i));
        }
    }

    public NotificationRowContentBinderImpl(NotifRemoteViewCache notifRemoteViewCache, NotificationRemoteInputManager notificationRemoteInputManager, ConversationNotificationProcessor conversationNotificationProcessor, Executor executor, SmartReplyStateInflater smartReplyStateInflater, NotifLayoutInflaterFactory.Provider provider, HeadsUpStyleProvider headsUpStyleProvider, PromotedNotificationContentExtractor promotedNotificationContentExtractor, NotificationRowContentBinderLogger notificationRowContentBinderLogger, Lazy lazy) {
        this.remoteViewCache = notifRemoteViewCache;
        this.remoteInputManager = notificationRemoteInputManager;
        this.conversationProcessor = conversationNotificationProcessor;
        this.inflationExecutor = executor;
        this.smartReplyStateInflater = smartReplyStateInflater;
        this.notifLayoutInflaterFactoryProvider = provider;
        this.headsUpStyleProvider = headsUpStyleProvider;
        this.promotedNotificationContentExtractor = promotedNotificationContentExtractor;
        this.logger = notificationRowContentBinderLogger;
        this.oplusResetContextFontScaleAndDensity = lazy;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder
    public void bindContent(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, int i, NotificationRowContentBinder.BindParams bindParams, boolean z, NotificationRowContentBinder.InflationCallback inflationCallback) {
        NotificationEntry notificationEntry2;
        boolean z2 = expandableNotificationRow.mRemoved;
        NotificationRowContentBinderLogger notificationRowContentBinderLogger = this.logger;
        if (z2) {
            notificationRowContentBinderLogger.logNotBindingRowWasRemoved(expandableNotificationRow.getLoggingKey());
            return;
        }
        notificationRowContentBinderLogger.logBinding(expandableNotificationRow.getLoggingKey(), i);
        StatusBarNotification sbn = notificationEntry.getSbn();
        NotificationInlineImageResolver imageResolver = expandableNotificationRow.getImageResolver();
        Notification notification = sbn.getNotification();
        if (imageResolver.hasCache()) {
            HashSet hashSet = new HashSet();
            Bundle bundle = notification.extras;
            if (bundle != null) {
                Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
                List<Notification.MessagingStyle.Message> messagesFromBundleArray = parcelableArray == null ? null : Notification.MessagingStyle.Message.getMessagesFromBundleArray(parcelableArray);
                if (messagesFromBundleArray != null) {
                    for (Notification.MessagingStyle.Message message : messagesFromBundleArray) {
                        if (MessagingMessage.hasImage(message)) {
                            hashSet.add(message.getDataUri());
                        }
                    }
                }
                Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
                List<Notification.MessagingStyle.Message> messagesFromBundleArray2 = parcelableArray2 != null ? Notification.MessagingStyle.Message.getMessagesFromBundleArray(parcelableArray2) : null;
                if (messagesFromBundleArray2 != null) {
                    for (Notification.MessagingStyle.Message message2 : messagesFromBundleArray2) {
                        if (MessagingMessage.hasImage(message2)) {
                            hashSet.add(message2.getDataUri());
                        }
                    }
                }
                imageResolver.mWantedUriSet = hashSet;
            }
            Set<Uri> wantedUriSet = imageResolver.getWantedUriSet();
            NotificationInlineImageResolver$$ExternalSyntheticLambda0 notificationInlineImageResolver$$ExternalSyntheticLambda0 = new NotificationInlineImageResolver$$ExternalSyntheticLambda0();
            notificationInlineImageResolver$$ExternalSyntheticLambda0.f$0 = imageResolver;
            VarHandle.storeStoreFence();
            wantedUriSet.forEach(notificationInlineImageResolver$$ExternalSyntheticLambda0);
        }
        if (z) {
            notificationEntry2 = notificationEntry;
            SparseArray sparseArray = (SparseArray) ((ArrayMap) ((NotifRemoteViewCacheImpl) this.remoteViewCache).mNotifCachedContentViews).get(notificationEntry2);
            if (sparseArray != null) {
                sparseArray.clear();
            }
        } else {
            notificationEntry2 = notificationEntry;
        }
        if ((i & 1) != 0) {
            expandableNotificationRow.getPrivateLayout().removeContentInactiveRunnable(0);
        }
        if ((i & 2) != 0) {
            expandableNotificationRow.getPrivateLayout().removeContentInactiveRunnable(1);
        }
        if ((i & 4) != 0) {
            expandableNotificationRow.getPrivateLayout().removeContentInactiveRunnable(2);
        }
        if ((i & 8) != 0) {
            expandableNotificationRow.getPublicLayout().removeContentInactiveRunnable(0);
        }
        if ((i & 16) != 0) {
            expandableNotificationRow.getPrivateLayout().removeContentInactiveRunnable(3);
        }
        if ((i & 128) != 0) {
            expandableNotificationRow.getPublicLayout().removeContentInactiveRunnable(3);
        }
        AsyncInflationTask asyncInflationTask = new AsyncInflationTask(this.inflationExecutor, this.inflateSynchronously, this.userProfileBadgeProvider, i, this.remoteViewCache, notificationEntry2, this.conversationProcessor, expandableNotificationRow, bindParams, inflationCallback, this.remoteInputManager.getRemoteViewsOnClickHandler(), this.smartReplyStateInflater, this.notifLayoutInflaterFactoryProvider, this.headsUpStyleProvider, this.promotedNotificationContentExtractor, this.logger, (OplusResetContextFontScaleAndDensity) this.oplusResetContextFontScaleAndDensity.get());
        if (this.inflateSynchronously) {
            asyncInflationTask.onPostExecute(new Result(asyncInflationTask.m6754doInBackgroundIoAF18A(new Void[0])));
        } else {
            asyncInflationTask.executeOnExecutor(this.inflationExecutor, new Void[0]);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder
    public boolean cancelBind(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow) {
        boolean z;
        InflationTask inflationTask = notificationEntry.mRunningTask;
        if (inflationTask != null) {
            inflationTask.abort();
            notificationEntry.mRunningTask = null;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.logger.logCancelBindAbortedTask(expandableNotificationRow.getLoggingKey());
        }
        return z;
    }

    @VisibleForTesting
    public final InflationProgress inflateNotificationViews(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, NotificationRowContentBinder.BindParams bindParams, boolean z, int i, Notification.Builder builder, Context context, SmartReplyStateInflater smartReplyStateInflater, PromotedNotificationContentExtractor promotedNotificationContentExtractor) throws Throwable {
        Context context2 = expandableNotificationRow.getContext();
        Companion companion = Companion;
        context2.getClass();
        NotifLayoutInflaterFactory.Provider provider = this.notifLayoutInflaterFactoryProvider;
        HeadsUpStyleProvider headsUpStyleProvider = this.headsUpStyleProvider;
        ConversationNotificationProcessor conversationNotificationProcessor = this.conversationProcessor;
        NotificationRowContentBinderLogger notificationRowContentBinderLogger = this.logger;
        companion.getClass();
        InflationProgress inflationProgressBeginInflationAsync = Companion.beginInflationAsync(i, notificationEntry, builder, bindParams, context2, context, expandableNotificationRow, provider, headsUpStyleProvider, conversationNotificationProcessor, promotedNotificationContentExtractor, notificationRowContentBinderLogger, null);
        Companion.access$inflateSmartReplyViews(companion, inflationProgressBeginInflationAsync, i, notificationEntry, context2, context, expandableNotificationRow.getExistingSmartReplyState(), smartReplyStateInflater, this.logger);
        SingleLineViewModel singleLineViewModel = inflationProgressBeginInflationAsync.getContentModel().getSingleLineViewModel();
        inflationProgressBeginInflationAsync.setInflatedSingleLineView(singleLineViewModel != null ? SingleLineViewInflater.inflatePrivateSingleLineView(singleLineViewModel.getPayload(), i, notificationEntry, context2, this.logger) : null);
        SingleLineViewModel publicSingleLineViewModel = inflationProgressBeginInflationAsync.getContentModel().getPublicSingleLineViewModel();
        inflationProgressBeginInflationAsync.setInflatedPublicSingleLineView(publicSingleLineViewModel != null ? SingleLineViewInflater.inflatePublicSingleLineView(publicSingleLineViewModel.getPayload(), i, notificationEntry, context2, this.logger) : null);
        Companion.access$apply(companion, this.inflationExecutor, z, bindParams.isMinimized, inflationProgressBeginInflationAsync, i, this.remoteViewCache, notificationEntry, expandableNotificationRow, this.remoteInputManager.getRemoteViewsOnClickHandler(), null, this.logger);
        return inflationProgressBeginInflationAsync;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder
    @VisibleForTesting
    public void setInflateSynchronously(boolean z) {
        this.inflateSynchronously = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder
    @VisibleForTesting
    public void setUserProfileBadgeProvider(Notification.UserProfileBadgeProvider userProfileBadgeProvider) {
        this.userProfileBadgeProvider = userProfileBadgeProvider;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder
    @SuppressLint({"WrongConstant"})
    public void unbindContent(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, int i) {
        this.logger.logUnbinding(expandableNotificationRow.getLoggingKey(), i);
        int i2 = 1;
        int i3 = 1;
        while (i != 0) {
            if ((i & i3) != 0) {
                int i4 = 0;
                if (i3 != 1) {
                    int i5 = 2;
                    if (i3 == 2) {
                        NotificationContentView privateLayout = expandableNotificationRow.getPrivateLayout();
                        NotificationRowContentBinderImpl$freeNotificationView$1 notificationRowContentBinderImpl$freeNotificationView$1 = new NotificationRowContentBinderImpl$freeNotificationView$1(i2);
                        notificationRowContentBinderImpl$freeNotificationView$1.$row = expandableNotificationRow;
                        notificationRowContentBinderImpl$freeNotificationView$1.this$0 = this;
                        notificationRowContentBinderImpl$freeNotificationView$1.$entry = notificationEntry;
                        VarHandle.storeStoreFence();
                        privateLayout.performWhenContentInactive(1, notificationRowContentBinderImpl$freeNotificationView$1);
                    } else if (i3 != 4) {
                        int i6 = 3;
                        if (i3 == 8) {
                            NotificationContentView publicLayout = expandableNotificationRow.getPublicLayout();
                            NotificationRowContentBinderImpl$freeNotificationView$1 notificationRowContentBinderImpl$freeNotificationView$12 = new NotificationRowContentBinderImpl$freeNotificationView$1(i6);
                            notificationRowContentBinderImpl$freeNotificationView$12.$row = expandableNotificationRow;
                            notificationRowContentBinderImpl$freeNotificationView$12.this$0 = this;
                            notificationRowContentBinderImpl$freeNotificationView$12.$entry = notificationEntry;
                            VarHandle.storeStoreFence();
                            publicLayout.performWhenContentInactive(0, notificationRowContentBinderImpl$freeNotificationView$12);
                        } else if (i3 == 16) {
                            NotificationContentView privateLayout2 = expandableNotificationRow.getPrivateLayout();
                            NotificationRowContentBinderImpl$freeNotificationView$5 notificationRowContentBinderImpl$freeNotificationView$5 = new NotificationRowContentBinderImpl$freeNotificationView$5(0);
                            notificationRowContentBinderImpl$freeNotificationView$5.$row = expandableNotificationRow;
                            VarHandle.storeStoreFence();
                            privateLayout2.performWhenContentInactive(3, notificationRowContentBinderImpl$freeNotificationView$5);
                        } else if (i3 == 128) {
                            NotificationContentView publicLayout2 = expandableNotificationRow.getPublicLayout();
                            NotificationRowContentBinderImpl$freeNotificationView$5 notificationRowContentBinderImpl$freeNotificationView$52 = new NotificationRowContentBinderImpl$freeNotificationView$5(1);
                            notificationRowContentBinderImpl$freeNotificationView$52.$row = expandableNotificationRow;
                            VarHandle.storeStoreFence();
                            publicLayout2.performWhenContentInactive(3, notificationRowContentBinderImpl$freeNotificationView$52);
                        }
                    } else {
                        NotificationContentView privateLayout3 = expandableNotificationRow.getPrivateLayout();
                        NotificationRowContentBinderImpl$freeNotificationView$1 notificationRowContentBinderImpl$freeNotificationView$13 = new NotificationRowContentBinderImpl$freeNotificationView$1(i5);
                        notificationRowContentBinderImpl$freeNotificationView$13.$row = expandableNotificationRow;
                        notificationRowContentBinderImpl$freeNotificationView$13.this$0 = this;
                        notificationRowContentBinderImpl$freeNotificationView$13.$entry = notificationEntry;
                        VarHandle.storeStoreFence();
                        privateLayout3.performWhenContentInactive(2, notificationRowContentBinderImpl$freeNotificationView$13);
                    }
                } else {
                    NotificationContentView privateLayout4 = expandableNotificationRow.getPrivateLayout();
                    NotificationRowContentBinderImpl$freeNotificationView$1 notificationRowContentBinderImpl$freeNotificationView$14 = new NotificationRowContentBinderImpl$freeNotificationView$1(i4);
                    notificationRowContentBinderImpl$freeNotificationView$14.$row = expandableNotificationRow;
                    notificationRowContentBinderImpl$freeNotificationView$14.this$0 = this;
                    notificationRowContentBinderImpl$freeNotificationView$14.$entry = notificationEntry;
                    VarHandle.storeStoreFence();
                    privateLayout4.performWhenContentInactive(0, notificationRowContentBinderImpl$freeNotificationView$14);
                }
            }
            i &= ~i3;
            i3 <<= 1;
        }
    }
}
