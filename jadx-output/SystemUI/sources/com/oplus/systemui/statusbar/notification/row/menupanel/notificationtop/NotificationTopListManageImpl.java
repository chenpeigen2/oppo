package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.Uri;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopSettingsValueProxy;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.commercialize.CommercialBlackListManager;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationTopListManageImpl implements NotificationTopListManage {
    public static final Companion Companion = new Companion();
    private static final String PACKAGE = "package";
    private static final String SPLIT_SYMBOL = ",";
    private static final String TAG = "NotificationTopListManage";
    private static volatile NotificationTopListManageImpl instance;
    public volatile boolean isRegister;
    private NotificationTopListListener notificationTopListListener;
    public final Executor mainExecutor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.MAIN_EXECUTOR);
    public final UserTracker userTracker = (UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class);
    private final CopyOnWriteArraySet<String> currentNotificationTopSet = new CopyOnWriteArraySet<>();
    private CopyOnWriteArraySet<String> preNotificationTopSet = new CopyOnWriteArraySet<>();
    private CopyOnWriteArraySet<String> diffNotificationTopSet = new CopyOnWriteArraySet<>();
    private final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null));
    private final Lazy backgroundDispatcher$delegate = LazyKt__LazyJVMKt.lazy(new NotificationTopListManageImpl$$ExternalSyntheticLambda1());
    private final AbstractObserver notificationTopListObserver = new NotificationTopSettingsValueProxy.NotificationTopListObserver() { // from class: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl$notificationTopListObserver$1
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public final void onChange(boolean z) {
            Object objM10817constructorimpl;
            super.onChange(z);
            Context context = getContext();
            if (context != null) {
                NotificationTopListManageImpl notificationTopListManageImpl = this.this$0;
                try {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "NotificationTopListManage-->updateToppedNotificationSet");
                    }
                    objM10817constructorimpl = Result.m10817constructorimpl(BuildersKt.launch$default(notificationTopListManageImpl.coroutineScope, notificationTopListManageImpl.getBackgroundDispatcher(), null, new NotificationTopListManageImpl$notificationTopListObserver$1$onChange$1$2(context, notificationTopListManageImpl, null), 2));
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
                    LogUtil.e$default(LogUtil.TAG_NOTIFICATION, "NotificationTopListManage", "updateToppedNotificationSet failed", null, 8);
                }
            }
        }
    };
    private final NotificationTopListManageImpl$appChangeReceiver$1 appChangeReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl$appChangeReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String schemeSpecificPart;
            if (context == null || intent == null) {
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("appChangeReceiver: ", intent.getAction(), "NotificationTopListManage-->", "SystemUi--Notification");
            }
            Uri data = intent.getData();
            if (data == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null) {
                return;
            }
            NotificationTopListManageImpl.access$appChangeOperation(this.this$0, context, intent, schemeSpecificPart);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NotificationTopListManage getInstance(Context context) {
            NotificationTopListManageImpl notificationTopListManageImpl;
            if (NotificationTopListManageImpl.instance == null) {
                synchronized (NotificationTopListManage.class) {
                    if (NotificationTopListManageImpl.instance == null) {
                        NotificationTopListManageImpl.instance = new NotificationTopListManageImpl();
                        if (context != null && (notificationTopListManageImpl = NotificationTopListManageImpl.instance) != null) {
                            NotificationTopListManageImpl.access$registerObserver(notificationTopListManageImpl, context);
                        }
                    }
                }
            }
            return NotificationTopListManageImpl.instance;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface NotificationTopListListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl$cancelNotificationTop$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ NotificationTopListManageImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, NotificationTopListManageImpl notificationTopListManageImpl, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = notificationTopListManageImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationTopSettingsValueProxy.Companion.putNotificationTopString(this.$context, CollectionsKt___CollectionsKt.joinToString$default(this.this$0.currentNotificationTopSet, ",", null, null, null, 62), this.this$0.userTracker.getUserId());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl$notificationTopBatchOperation$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ NotificationTopListManageImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, NotificationTopListManageImpl notificationTopListManageImpl, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = notificationTopListManageImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$context, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationTopSettingsValueProxy.Companion.putNotificationTopString(this.$context, CollectionsKt___CollectionsKt.joinToString$default(this.this$0.currentNotificationTopSet, ",", null, null, null, 62), this.this$0.userTracker.getUserId());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl$setNotificationTop$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22691 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ NotificationTopListManageImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22691(Context context, NotificationTopListManageImpl notificationTopListManageImpl, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = notificationTopListManageImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C22691(this.$context, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22691) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationTopSettingsValueProxy.Companion.putNotificationTopString(this.$context, CollectionsKt___CollectionsKt.joinToString$default(this.this$0.currentNotificationTopSet, ",", null, null, null, 62), this.this$0.userTracker.getUserId());
            return Unit.INSTANCE;
        }
    }

    public static final void access$appChangeOperation(NotificationTopListManageImpl notificationTopListManageImpl, Context context, Intent intent, String str) {
        int intExtra;
        String notificationTopKey = NotificationTopUtils.getNotificationTopKey(str, Integer.valueOf(notificationTopListManageImpl.getCurrentUserId()));
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == 525384130) {
                if (action.equals("android.intent.action.PACKAGE_REMOVED") && !intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                    notificationTopListManageImpl.cancelNotificationTop(context, notificationTopKey);
                    return;
                }
                return;
            }
            if (iHashCode != 1544582882) {
                if (iHashCode == 1732243384 && action.equals("oplus.intent.action.MULTI_APP_PACKAGE_REMOVED") && -10000 != (intExtra = intent.getIntExtra("android.intent.extra.user_handle", -10000))) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        KeyguardService$$ExternalSyntheticOutline0.m(intExtra, "multi app uninstall for userId: ", "NotificationTopListManage-->", "SystemUi--Notification");
                    }
                    notificationTopListManageImpl.cancelNotificationTop(context, NotificationTopUtils.getNotificationTopKey(str, Integer.valueOf(intExtra)));
                    return;
                }
                return;
            }
            if (action.equals("android.intent.action.PACKAGE_ADDED") && !intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Resources resources = context.getResources();
                String[] stringArray = resources != null ? resources.getStringArray(R.array.notification_top_default_list) : null;
                if (stringArray != null) {
                    for (String str2 : stringArray) {
                        if (str2 != null) {
                            linkedHashSet.add(str2);
                        }
                    }
                }
                if (linkedHashSet.contains(str)) {
                    if (notificationTopListManageImpl.currentNotificationTopSet.size() >= context.getResources().getInteger(R.integer.notification_top_max_num)) {
                        notificationTopListManageImpl.cancelNotificationTop(context, (String) CollectionsKt___CollectionsKt.first(notificationTopListManageImpl.currentNotificationTopSet));
                    }
                    notificationTopListManageImpl.setNotificationTop(context, NotificationTopUtils.getNotificationTopKey(str, Integer.valueOf(notificationTopListManageImpl.getCurrentUserId())));
                }
            }
        }
    }

    public static final void access$registerObserver(NotificationTopListManageImpl notificationTopListManageImpl, Context context) {
        if (notificationTopListManageImpl.isRegister) {
            return;
        }
        notificationTopListManageImpl.isRegister = true;
        notificationTopListManageImpl.notificationTopListObserver.registerForUserSwitch(context.getApplicationContext(), true);
        BuildersKt.launch$default(notificationTopListManageImpl.coroutineScope, notificationTopListManageImpl.getBackgroundDispatcher(), null, new NotificationTopListManageImpl$initData$1(context, notificationTopListManageImpl, null), 2);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("oplus.intent.action.MULTI_APP_PACKAGE_REMOVED");
        intentFilter.addDataScheme(PACKAGE);
        BroadcastDispatcher.registerReceiver$default((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), notificationTopListManageImpl.appChangeReceiver, intentFilter, notificationTopListManageImpl.mainExecutor, null, 0, 56);
        CommercialBlackListManager companion = CommercialBlackListManager.Companion.getInstance(context);
        NotificationTopListManageImpl$$ExternalSyntheticLambda0 notificationTopListManageImpl$$ExternalSyntheticLambda0 = new NotificationTopListManageImpl$$ExternalSyntheticLambda0();
        notificationTopListManageImpl$$ExternalSyntheticLambda0.f$0 = notificationTopListManageImpl;
        VarHandle.storeStoreFence();
        companion.setAllowCommercialBlackListManager(notificationTopListManageImpl$$ExternalSyntheticLambda0);
    }

    public static final void access$updateNotifTopDiffSet(NotificationTopListManageImpl notificationTopListManageImpl) {
        notificationTopListManageImpl.diffNotificationTopSet.clear();
        notificationTopListManageImpl.diffNotificationTopSet.addAll(CollectionsKt___CollectionsKt.union(CollectionsKt___CollectionsKt.subtract(notificationTopListManageImpl.currentNotificationTopSet, notificationTopListManageImpl.preNotificationTopSet), CollectionsKt___CollectionsKt.subtract(notificationTopListManageImpl.preNotificationTopSet, notificationTopListManageImpl.currentNotificationTopSet)));
        notificationTopListManageImpl.preNotificationTopSet.clear();
        notificationTopListManageImpl.preNotificationTopSet.addAll(notificationTopListManageImpl.currentNotificationTopSet);
    }

    public static final void access$updateNotificationTopSet(NotificationTopListManageImpl notificationTopListManageImpl, Context context) {
        Set notificationTopListFromSettings = notificationTopListManageImpl.getNotificationTopListFromSettings(context);
        notificationTopListManageImpl.currentNotificationTopSet.clear();
        notificationTopListManageImpl.currentNotificationTopSet.addAll(notificationTopListFromSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineDispatcher getBackgroundDispatcher() {
        return (CoroutineDispatcher) this.backgroundDispatcher$delegate.getValue();
    }

    public static final NotificationTopListManage getInstance(Context context) {
        return Companion.getInstance(context);
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public void addNotificationTopListListener(NotificationTopListListener notificationTopListListener) {
        this.notificationTopListListener = notificationTopListListener;
    }

    public final void cancelNotificationTop(Context context, String str) {
        if (this.currentNotificationTopSet.contains(str)) {
            this.currentNotificationTopSet.remove(str);
            BuildersKt.launch$default(this.coroutineScope, getBackgroundDispatcher(), null, new AnonymousClass1(context, this, null), 2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationTopListManage-->cancelTopNotification");
            }
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public int getCurrentUserId() {
        return this.userTracker.getUserId();
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public Set<String> getNotificationTopDiffSet() {
        return this.diffNotificationTopSet;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public int getNotificationTopIndex(String str) {
        return CollectionsKt___CollectionsKt.indexOf(this.currentNotificationTopSet, str);
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public Set<String> getNotificationTopList() {
        return this.currentNotificationTopSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Set getNotificationTopListFromSettings(android.content.Context r5) {
        /*
            r4 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopSettingsValueProxy$Companion r1 = com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopSettingsValueProxy.Companion
            com.android.systemui.settings.UserTracker r4 = r4.userTracker
            int r4 = r4.getUserId()
            java.lang.String r4 = r1.getNotificationTopString(r5, r4)
            if (r4 == 0) goto L6c
            kotlin.text.Regex r5 = new kotlin.text.Regex
            java.lang.String r1 = ","
            r5.<init>(r1)
            r1 = 0
            java.util.List r4 = r5.split(r4, r1)
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L4d
            int r5 = r4.size()
            java.util.ListIterator r5 = r4.listIterator(r5)
        L2d:
            boolean r2 = r5.hasPrevious()
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r5.previous()
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.length()
            if (r2 != 0) goto L40
            goto L2d
        L40:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            int r5 = r5.nextIndex()
            int r5 = r5 + 1
            java.util.List r4 = kotlin.collections.CollectionsKt___CollectionsKt.take(r4, r5)
            goto L51
        L4d:
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L51:
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.String[] r5 = new java.lang.String[r1]
            java.lang.Object[] r4 = r4.toArray(r5)
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r5 = r4.length
        L5c:
            if (r1 >= r5) goto L6c
            r2 = r4[r1]
            int r3 = r2.length()
            if (r3 <= 0) goto L69
            r0.add(r2)
        L69:
            int r1 = r1 + 1
            goto L5c
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl.getNotificationTopListFromSettings(android.content.Context):java.util.Set");
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public int getNotificationTopNum() {
        return this.currentNotificationTopSet.size();
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public boolean isNotificationTop(String str, Integer num) {
        if (str == null || num == null) {
            return false;
        }
        return this.currentNotificationTopSet.contains(NotificationTopUtils.getNotificationTopKey(str, Integer.valueOf(UserHandle.getUserId(num.intValue()))));
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public void notificationTopBatchOperation(Context context, String str, Integer num, Set<String> set) {
        if (context == null || str == null || num == null || set == null) {
            return;
        }
        String notificationTopKey = NotificationTopUtils.getNotificationTopKey(str, Integer.valueOf(UserHandle.getUserId(num.intValue())));
        for (String str2 : set) {
            if (this.currentNotificationTopSet.contains(str2)) {
                this.currentNotificationTopSet.remove(str2);
            }
        }
        if (!this.currentNotificationTopSet.contains(notificationTopKey)) {
            this.currentNotificationTopSet.add(notificationTopKey);
        }
        BuildersKt.launch$default(this.coroutineScope, getBackgroundDispatcher(), null, new AnonymousClass2(context, this, null), 2);
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage
    public void notificationTopOperation(Context context, String str, Integer num, boolean z) {
        if (context == null || str == null || num == null) {
            return;
        }
        String notificationTopKey = NotificationTopUtils.getNotificationTopKey(str, Integer.valueOf(UserHandle.getUserId(num.intValue())));
        if (z) {
            setNotificationTop(context, notificationTopKey);
        } else {
            cancelNotificationTop(context, notificationTopKey);
        }
    }

    public final void setNotificationTop(Context context, String str) {
        if (this.currentNotificationTopSet.contains(str)) {
            return;
        }
        this.currentNotificationTopSet.add(str);
        BuildersKt.launch$default(this.coroutineScope, getBackgroundDispatcher(), null, new C22691(context, this, null), 2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationTopListManage-->setTopNotification");
        }
    }
}
