package com.android.systemui.settings;

import android.app.IActivityManager;
import android.app.UserSwitchObserver;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IRemoteCallback;
import android.os.RemoteException;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.Assert;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import javax.inject.Provider;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class UserTrackerImpl extends BroadcastReceiver implements UserTracker, Dumpable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private static final String TAG = "UserTrackerImpl";
    private Job afterUserSwitchingJob;
    private final CoroutineScope appScope;
    private final CoroutineDispatcher backgroundContext;
    private final Handler backgroundHandler;
    private final Context context;
    private final DumpManager dumpManager;
    private final Provider featureFlagsProvider;
    private final IActivityManager iActivityManager;
    public boolean initialized;
    public boolean isBeforeUserSwitching;
    public boolean isUserSwitching;
    private final SynchronizedDelegate userContext$delegate;
    private final SynchronizedDelegate userHandle$delegate;
    private final SynchronizedDelegate userId$delegate;
    private final SynchronizedDelegate userInfo$delegate;
    private final UserManager userManager;
    private Job userSwitchingJob;
    private final Object mutex = new Object();
    private final SynchronizedDelegate userProfiles$delegate = new SynchronizedDelegate(CollectionsKt__CollectionsKt.emptyList());
    private final List<DataItem> callbacks = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class SynchronizedDelegate implements ReadWriteProperty {
        private Object value;

        public SynchronizedDelegate(Object obj) {
            this.value = obj;
        }

        @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
        public Object getValue(UserTrackerImpl userTrackerImpl, KProperty kProperty) {
            Object obj;
            if (!userTrackerImpl.getInitialized()) {
                Path$$ExternalSyntheticBUOutline0.m$1(FileProvider$$ExternalSyntheticOutline0.m("Must initialize before getting ", kProperty.getName()));
                return null;
            }
            synchronized (userTrackerImpl.mutex) {
                obj = this.value;
            }
            return obj;
        }

        @Override // kotlin.properties.ReadWriteProperty
        public void setValue(UserTrackerImpl userTrackerImpl, KProperty kProperty, Object obj) {
            synchronized (userTrackerImpl.mutex) {
                this.value = obj;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $newUserId;
        final /* synthetic */ Function0 $onDone;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ UserTrackerImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2$2, reason: invalid class name and collision with other inner class name */
        final class C04212 extends SuspendLambda implements Function2 {
            final /* synthetic */ UserTracker.Callback $callback;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ UserTrackerImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements Runnable {
                public /* synthetic */ Mutex $mutex;

                @Override // java.lang.Runnable
                public final void run() {
                    this.$mutex.unlock(null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04212(UserTrackerImpl userTrackerImpl, UserTracker.Callback callback, Continuation continuation) {
                super(2, continuation);
                this.this$0 = userTrackerImpl;
                this.$callback = callback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04212 c04212 = new C04212(this.this$0, this.$callback, continuation);
                c04212.L$0 = obj;
                return c04212;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04212) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Job job;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex Mutex = MutexKt.Mutex(true);
                    Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, this.this$0.backgroundContext, null, new UserTrackerImpl$handleUserSwitchingCoroutines$2$2$thresholdLogJob$1(this.$callback, null), 5);
                    UserTracker.Callback callback = this.$callback;
                    int userId = this.this$0.getUserId();
                    Context userContext = this.this$0.getUserContext();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$mutex = Mutex;
                    VarHandle.storeStoreFence();
                    callback.onUserChanging(userId, userContext, anonymousClass1);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(Mutex);
                    this.L$2 = jobLaunchTraced$default;
                    this.label = 1;
                    if (Mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = jobLaunchTraced$default;
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    job = (Job) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                Job.Key key = Job.Key;
                job.cancel(null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, UserTrackerImpl userTrackerImpl, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$newUserId = i;
            this.this$0 = userTrackerImpl;
            this.$onDone = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$newUserId, this.this$0, this.$onDone, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            Iterator it;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Assert.isNotMainThread();
                Log.i(UserTrackerImpl.TAG, "Switching to user " + this.$newUserId);
                List list2 = this.this$0.callbacks;
                UserTrackerImpl userTrackerImpl = this.this$0;
                synchronized (list2) {
                    list = CollectionsKt___CollectionsKt.toList(userTrackerImpl.callbacks);
                }
                it = list.iterator();
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Iterator it2 = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
                it = it2;
            }
            while (it.hasNext()) {
                DataItem dataItem = (DataItem) it.next();
                UserTracker.Callback callback = dataItem.getCallback().get();
                if (callback != null) {
                    Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, ExecutorsKt.from(dataItem.getExecutor()), null, new C04212(this.this$0, callback, null), 5);
                    this.L$0 = coroutineScope;
                    this.L$1 = it;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(dataItem);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(callback);
                    this.label = 1;
                    if (jobLaunchTraced$default.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            this.$onDone.invoke();
            return Unit.INSTANCE;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(UserTrackerImpl.class, "userId", "getUserId()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, new MutablePropertyReference1Impl(UserTrackerImpl.class, "userHandle", "getUserHandle()Landroid/os/UserHandle;", 0), new MutablePropertyReference1Impl(UserTrackerImpl.class, "userContext", "getUserContext()Landroid/content/Context;", 0), new MutablePropertyReference1Impl(UserTrackerImpl.class, "userInfo", "getUserInfo()Landroid/content/pm/UserInfo;", 0), new MutablePropertyReference1Impl(UserTrackerImpl.class, "userProfiles", "getUserProfiles()Ljava/util/List;", 0)};
        Companion = new Companion();
    }

    public UserTrackerImpl(Context context, Provider provider, UserManager userManager, IActivityManager iActivityManager, DumpManager dumpManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Handler handler) {
        this.context = context;
        this.featureFlagsProvider = provider;
        this.userManager = userManager;
        this.iActivityManager = iActivityManager;
        this.dumpManager = dumpManager;
        this.appScope = coroutineScope;
        this.backgroundContext = coroutineDispatcher;
        this.backgroundHandler = handler;
        this.userId$delegate = new SynchronizedDelegate(Integer.valueOf(context.getUserId()));
        this.userHandle$delegate = new SynchronizedDelegate(context.getUser());
        this.userContext$delegate = new SynchronizedDelegate(context);
        this.userInfo$delegate = new SynchronizedDelegate(new UserInfo(context.getUserId(), "", 0));
    }

    @Deprecated
    public static /* synthetic */ void getUserId$annotations() {
    }

    private final Pair<Context, List<UserInfo>> setUserIdInternal(int i) {
        Object next;
        List profiles = this.userManager.getProfiles(i);
        UserHandle userHandle = new UserHandle(i);
        Context contextCreateContextAsUser = this.context.createContextAsUser(userHandle, 0);
        synchronized (this.mutex) {
            try {
                setUserId(i);
                OsBinderCacheUtils.setCurrentUserId(i);
                setUserHandle(userHandle);
                setUserContext(contextCreateContextAsUser);
                profiles.getClass();
                List list = profiles;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new UserInfo((UserInfo) it.next()));
                }
                setUserProfiles(arrayList);
                Iterator it2 = profiles.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (((UserInfo) next).id == i) {
                        break;
                    }
                }
                UserInfo userInfo = (UserInfo) next;
                if (userInfo != null) {
                    setUserInfo(userInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Log.i(TAG, "setUserIdInternal userid " + i + "   profiles= " + profiles + "  userProfiles= " + getUserProfiles());
        return TuplesKt.to(contextCreateContextAsUser, profiles);
    }

    @Override // com.android.systemui.settings.UserTracker
    public void addCallback(UserTracker.Callback callback, Executor executor) {
        synchronized (this.callbacks) {
            this.callbacks.add(new DataItem(new WeakReference(callback), executor));
        }
    }

    @Override // com.android.systemui.settings.UserTracker, com.android.systemui.settings.UserContextProvider
    public Context createCurrentUserContext(Context context) {
        Context contextCreateContextAsUser;
        synchronized (this.mutex) {
            contextCreateContextAsUser = context.createContextAsUser(getUserHandle(), 0);
        }
        return contextCreateContextAsUser;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        List list;
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "Initialized: ", this.initialized);
        if (this.initialized) {
            printWriter.println("userId: " + getUserId());
            List<UserInfo> userProfiles = getUserProfiles();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
            Iterator<T> it = userProfiles.iterator();
            while (it.hasNext()) {
                arrayList.add(((UserInfo) it.next()).toFullString());
            }
            printWriter.println("userProfiles: " + arrayList);
        }
        synchronized (this.callbacks) {
            list = CollectionsKt___CollectionsKt.toList(this.callbacks);
        }
        printWriter.println("Callbacks:");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            UserTracker.Callback callback = ((DataItem) it2.next()).getCallback().get();
            if (callback != null) {
                printWriter.println("  " + callback);
            }
        }
    }

    public final boolean getInitialized() {
        return this.initialized;
    }

    @Override // com.android.systemui.settings.UserTracker, com.android.systemui.settings.UserContentResolverProvider
    public ContentResolver getUserContentResolver() {
        return getUserContext().getContentResolver();
    }

    @Override // com.android.systemui.settings.UserTracker, com.android.systemui.settings.UserContextProvider
    public Context getUserContext() {
        return (Context) this.userContext$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.android.systemui.settings.UserTracker
    public UserHandle getUserHandle() {
        return (UserHandle) this.userHandle$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.android.systemui.settings.UserTracker
    public int getUserId() {
        return ((Number) this.userId$delegate.getValue(this, $$delegatedProperties[0])).intValue();
    }

    @Override // com.android.systemui.settings.UserTracker
    public UserInfo getUserInfo() {
        return (UserInfo) this.userInfo$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.android.systemui.settings.UserTracker
    public List<UserInfo> getUserProfiles() {
        return (List) this.userProfiles$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final void handleBeforeUserSwitching(int i) throws InterruptedException {
        List<DataItem> list;
        final int i2;
        setUserIdInternal(i);
        synchronized (this.callbacks) {
            list = CollectionsKt___CollectionsKt.toList(this.callbacks);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        for (DataItem dataItem : list) {
            final UserTracker.Callback callback = dataItem.getCallback().get();
            if (callback != null) {
                i2 = i;
                dataItem.getExecutor().execute(new Runnable() { // from class: com.android.systemui.settings.UserTrackerImpl$handleBeforeUserSwitching$$inlined$notifySubscribers$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        final long jCurrentTimeMillis2 = System.currentTimeMillis();
                        final UserTracker.Callback callback2 = callback;
                        final CountDownLatch countDownLatch2 = countDownLatch;
                        final long j = jCurrentTimeMillis;
                        if (Trace.isTagEnabled(4096L)) {
                            str = "UserTrackerImpl::" + callback2;
                        } else {
                            str = null;
                        }
                        boolean z = str != null;
                        if (z) {
                            TraceUtilsKt.beginSlice(4096L, str);
                        }
                        try {
                            callback2.onBeforeUserSwitching(i2, new Runnable() { // from class: com.android.systemui.settings.UserTrackerImpl$handleBeforeUserSwitching$$inlined$notifySubscribers$1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    countDownLatch2.countDown();
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    if (jCurrentTimeMillis3 - j > 1000 || countDownLatch2.getCount() == 0) {
                                        UserTracker.Callback callback3 = callback2;
                                        long count = countDownLatch2.getCount();
                                        long j2 = jCurrentTimeMillis2;
                                        long j3 = j;
                                        long j4 = j2 - j3;
                                        StringBuilder sb = new StringBuilder("UserTrackerImpl::");
                                        sb.append(callback3);
                                        sb.append(" No.");
                                        sb.append(count);
                                        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, " dispatch took ", j4, "ms, finish took ");
                                        sb.append(jCurrentTimeMillis3 - j2);
                                        sb.append("ms, total took ");
                                        sb.append(jCurrentTimeMillis3 - j3);
                                        sb.append("ms");
                                        Log.i("UserTrackerImpl", sb.toString());
                                    }
                                }
                            });
                            if (z) {
                                Trace.traceEnd(4096L);
                            }
                        } finally {
                        }
                    }
                });
            } else {
                i2 = i;
                countDownLatch.countDown();
            }
            i = i2;
        }
        countDownLatch.await();
    }

    public final void handleUserSwitchComplete(int i) {
        List<DataItem> list;
        final UserTrackerImpl userTrackerImpl;
        final int i2;
        Assert.isNotMainThread();
        Log.i(TAG, "Switched to user " + i);
        synchronized (this.callbacks) {
            list = CollectionsKt___CollectionsKt.toList(this.callbacks);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        for (DataItem dataItem : list) {
            final UserTracker.Callback callback = dataItem.getCallback().get();
            if (callback != null) {
                userTrackerImpl = this;
                i2 = i;
                dataItem.getExecutor().execute(new Runnable(countDownLatch, jCurrentTimeMillis, i2, userTrackerImpl) { // from class: com.android.systemui.settings.UserTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1
                    public final /* synthetic */ int $newUserId$inlined;
                    public final /* synthetic */ UserTrackerImpl this$0;

                    {
                        this.$newUserId$inlined = i2;
                        this.this$0 = userTrackerImpl;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        System.currentTimeMillis();
                        UserTracker.Callback callback2 = this.$callback;
                        if (Trace.isTagEnabled(4096L)) {
                            str = "UserTrackerImpl::" + callback2;
                        } else {
                            str = null;
                        }
                        boolean z = str != null;
                        if (z) {
                            TraceUtilsKt.beginSlice(4096L, str);
                        }
                        try {
                            callback2.onUserChanged(this.$newUserId$inlined, this.this$0.getUserContext());
                            callback2.onProfilesChanged(this.this$0.getUserProfiles());
                        } finally {
                            if (z) {
                                Trace.traceEnd(4096L);
                            }
                        }
                    }
                });
            } else {
                userTrackerImpl = this;
                i2 = i;
                countDownLatch.countDown();
            }
            i = i2;
            this = userTrackerImpl;
        }
    }

    public final void handleUserSwitching(int i) throws InterruptedException {
        List<DataItem> list;
        final UserTrackerImpl userTrackerImpl;
        final int i2;
        Assert.isNotMainThread();
        Log.i(TAG, "Switching to user " + i);
        synchronized (this.callbacks) {
            list = CollectionsKt___CollectionsKt.toList(this.callbacks);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        for (DataItem dataItem : list) {
            final UserTracker.Callback callback = dataItem.getCallback().get();
            if (callback != null) {
                userTrackerImpl = this;
                i2 = i;
                dataItem.getExecutor().execute(new Runnable() { // from class: com.android.systemui.settings.UserTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        final long jCurrentTimeMillis2 = System.currentTimeMillis();
                        final UserTracker.Callback callback2 = callback;
                        final CountDownLatch countDownLatch2 = countDownLatch;
                        final long j = jCurrentTimeMillis;
                        if (Trace.isTagEnabled(4096L)) {
                            str = "UserTrackerImpl::" + callback2;
                        } else {
                            str = null;
                        }
                        boolean z = str != null;
                        if (z) {
                            TraceUtilsKt.beginSlice(4096L, str);
                        }
                        try {
                            callback2.onUserChanging(i2, userTrackerImpl.getUserContext(), new Runnable() { // from class: com.android.systemui.settings.UserTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    countDownLatch2.countDown();
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    if (jCurrentTimeMillis3 - j > 1000 || countDownLatch2.getCount() == 0) {
                                        UserTracker.Callback callback3 = callback2;
                                        long count = countDownLatch2.getCount();
                                        long j2 = jCurrentTimeMillis2;
                                        long j3 = j;
                                        long j4 = j2 - j3;
                                        StringBuilder sb = new StringBuilder("UserTrackerImpl::");
                                        sb.append(callback3);
                                        sb.append(" No.");
                                        sb.append(count);
                                        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, " dispatch took ", j4, "ms, finish took ");
                                        sb.append(jCurrentTimeMillis3 - j2);
                                        sb.append("ms, total took ");
                                        sb.append(jCurrentTimeMillis3 - j3);
                                        sb.append("ms");
                                        Log.i("UserTrackerImpl", sb.toString());
                                    }
                                }
                            });
                            if (z) {
                                Trace.traceEnd(4096L);
                            }
                        } finally {
                        }
                    }
                });
            } else {
                userTrackerImpl = this;
                i2 = i;
                countDownLatch.countDown();
            }
            i = i2;
            this = userTrackerImpl;
        }
        countDownLatch.await();
    }

    public Object handleUserSwitchingCoroutines(int i, Function0 function0, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(i, this, function0, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public void initialize(Function0 function0) {
        if (this.initialized) {
            return;
        }
        if (this.context.getUser().isSystem()) {
            this.iActivityManager.registerUserSwitchObserver(new UserSwitchObserver() { // from class: com.android.systemui.settings.UserTrackerImpl$registerUserSwitchObserver$1
                public void onBeforeUserSwitching(int i, IRemoteCallback iRemoteCallback) throws InterruptedException {
                    UserTrackerImpl userTrackerImpl = this.this$0;
                    userTrackerImpl.isBeforeUserSwitching = true;
                    userTrackerImpl.handleBeforeUserSwitching(i);
                    if (iRemoteCallback != null) {
                        iRemoteCallback.sendResult((Bundle) null);
                    }
                }

                public void onUserSwitchComplete(int i) {
                    this.this$0.setUserSwitching(false);
                    boolean zIsEnabled = ((FeatureFlagsClassic) this.this$0.featureFlagsProvider.get()).isEnabled(Flags.USER_TRACKER_BACKGROUND_CALLBACKS);
                    UserTrackerImpl userTrackerImpl = this.this$0;
                    if (!zIsEnabled) {
                        userTrackerImpl.handleUserSwitchComplete(i);
                        return;
                    }
                    Job job = userTrackerImpl.afterUserSwitchingJob;
                    if (job != null) {
                        Job.Key key = Job.Key;
                        job.cancel(null);
                    }
                    UserTrackerImpl userTrackerImpl2 = this.this$0;
                    userTrackerImpl2.afterUserSwitchingJob = CoroutineTracingKt.launchTraced$default(userTrackerImpl2.appScope, null, this.this$0.backgroundContext, null, new UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitchComplete$1(this.this$0, i, null), 5);
                }

                public void onUserSwitching(int i, IRemoteCallback iRemoteCallback) throws InterruptedException {
                    UserTrackerImpl userTrackerImpl = this.this$0;
                    userTrackerImpl.isBeforeUserSwitching = false;
                    userTrackerImpl.setUserSwitching(true);
                    if (!((FeatureFlagsClassic) this.this$0.featureFlagsProvider.get()).isEnabled(Flags.USER_TRACKER_BACKGROUND_CALLBACKS)) {
                        if (iRemoteCallback != null) {
                            try {
                                iRemoteCallback.sendResult((Bundle) null);
                            } catch (RemoteException e) {
                                Log.e("UserTrackerImpl", "onUserSwitching: sendResult error", e);
                            }
                        }
                        this.this$0.handleUserSwitching(i);
                        return;
                    }
                    Job job = this.this$0.userSwitchingJob;
                    if (job != null) {
                        Job.Key key = Job.Key;
                        job.cancel(null);
                    }
                    UserTrackerImpl userTrackerImpl2 = this.this$0;
                    userTrackerImpl2.userSwitchingJob = CoroutineTracingKt.launchTraced$default(userTrackerImpl2.appScope, null, this.this$0.backgroundContext, null, new UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1(this.this$0, i, iRemoteCallback, null), 5);
                }
            }, TAG);
        } else {
            ChildHelper$$ExternalSyntheticOutline0.m(this.context.getUserId(), "Context user (", ") is not system user, not registering user switch observer.", TAG);
        }
        int iIntValue = ((Number) function0.invoke()).intValue();
        Log.i(TAG, "Starting user: " + iIntValue);
        this.initialized = true;
        setUserIdInternal(iIntValue);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction("android.intent.action.USER_INFO_CHANGED");
        intentFilter.addAction("android.intent.action.PROFILE_ADDED");
        intentFilter.addAction("android.intent.action.PROFILE_REMOVED");
        intentFilter.addAction("android.intent.action.PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.PROFILE_UNAVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_ADDED");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_REMOVED");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNLOCKED");
        this.context.registerReceiverForAllUsers(this, intentFilter, null, this.backgroundHandler);
        this.dumpManager.registerNormalDumpable(TAG, this);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        List<DataItem> list;
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -1823736795:
                    if (!action.equals("android.intent.action.PROFILE_REMOVED")) {
                        return;
                    }
                    break;
                case -1462075554:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_UNLOCKED")) {
                        return;
                    }
                    break;
                case -1238404651:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_UNAVAILABLE")) {
                        return;
                    }
                    break;
                case -1112607227:
                    if (!action.equals("android.intent.action.PROFILE_ADDED")) {
                        return;
                    }
                    break;
                case -1062385259:
                    if (!action.equals("android.intent.action.PROFILE_UNAVAILABLE")) {
                        return;
                    }
                    break;
                case -864107122:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_AVAILABLE")) {
                        return;
                    }
                    break;
                case -385593787:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_ADDED")) {
                        return;
                    }
                    break;
                case -201513518:
                    if (!action.equals("android.intent.action.USER_INFO_CHANGED")) {
                        return;
                    }
                    break;
                case -19011148:
                    if (!action.equals("android.intent.action.LOCALE_CHANGED")) {
                        return;
                    }
                    break;
                case 1051477093:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_REMOVED")) {
                        return;
                    }
                    break;
                case 2014285134:
                    if (!action.equals("android.intent.action.PROFILE_AVAILABLE")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            Assert.isNotMainThread();
            if (this.isBeforeUserSwitching || this.isUserSwitching) {
                Log.w(TAG, "Skipping profile change notification during user switch");
                return;
            }
            List aliveUsers = this.userManager.getAliveUsers();
            ArrayList arrayList = new ArrayList();
            for (Object obj : aliveUsers) {
                if (((UserInfo) obj).id == getUserId()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                ChildHelper$$ExternalSyntheticOutline0.m(getUserId(), "UserId ", ", may have been deleted, ignoring handleProfilesChanged()", TAG);
                return;
            }
            try {
                final List list2 = (List) setUserIdInternal(getUserId()).component2();
                synchronized (this.callbacks) {
                    list = CollectionsKt___CollectionsKt.toList(this.callbacks);
                }
                final CountDownLatch countDownLatch = new CountDownLatch(list.size());
                final long jCurrentTimeMillis = System.currentTimeMillis();
                for (DataItem dataItem : list) {
                    final UserTracker.Callback callback = dataItem.getCallback().get();
                    if (callback != null) {
                        dataItem.getExecutor().execute(new Runnable(countDownLatch, jCurrentTimeMillis, list2) { // from class: com.android.systemui.settings.UserTrackerImpl$handleProfilesChanged$$inlined$notifySubscribers$1
                            public final /* synthetic */ List $profiles$inlined;

                            {
                                this.$profiles$inlined = list2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str;
                                System.currentTimeMillis();
                                UserTracker.Callback callback2 = this.$callback;
                                if (Trace.isTagEnabled(4096L)) {
                                    str = "UserTrackerImpl::" + callback2;
                                } else {
                                    str = null;
                                }
                                boolean z = str != null;
                                if (z) {
                                    TraceUtilsKt.beginSlice(4096L, str);
                                }
                                try {
                                    callback2.onProfilesChanged(this.$profiles$inlined);
                                } finally {
                                    if (z) {
                                        Trace.traceEnd(4096L);
                                    }
                                }
                            }
                        });
                    } else {
                        countDownLatch.countDown();
                    }
                }
            } catch (SecurityException e) {
                Log.e(TAG, "Unable to process profile change", e);
            }
        }
    }

    @Override // com.android.systemui.settings.UserTracker
    public void removeCallback(final UserTracker.Callback callback) {
        synchronized (this.callbacks) {
            this.callbacks.removeIf(new Predicate() { // from class: com.android.systemui.settings.UserTrackerImpl$removeCallback$1$1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((DataItem) obj).sameOrEmpty(callback);
                }
            });
        }
    }

    public void setUserContext(Context context) {
        this.userContext$delegate.setValue(this, $$delegatedProperties[2], (Object) context);
    }

    public void setUserHandle(UserHandle userHandle) {
        this.userHandle$delegate.setValue(this, $$delegatedProperties[1], (Object) userHandle);
    }

    public void setUserId(int i) {
        this.userId$delegate.setValue(this, $$delegatedProperties[0], (Object) Integer.valueOf(i));
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userInfo$delegate.setValue(this, $$delegatedProperties[3], (Object) userInfo);
    }

    public void setUserProfiles(List<? extends UserInfo> list) {
        this.userProfiles$delegate.setValue(this, $$delegatedProperties[4], (Object) list);
    }

    public void setUserSwitching(boolean z) {
        this.isUserSwitching = z;
    }
}
