package com.android.systemui.mediaprojection.appselector;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.mediaprojection.appselector.data.RecentTaskListProvider;
import com.android.systemui.mediaprojection.appselector.data.RecentTaskThumbnailLoader;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionAppSelectorController {
    private final ComponentName appSelectorComponentName;
    private final String callerPackageName;
    private final ScreenCaptureDevicePolicyResolver devicePolicyResolver;
    public final int hostUid;
    private final UserHandle hostUserHandle;
    public final boolean isFirstStart;
    private final MediaProjectionMetricsLogger logger;
    private final RecentTaskListProvider recentTaskListProvider;
    private final CoroutineScope scope;
    private final RecentTaskThumbnailLoader thumbnailLoader;
    private final MediaProjectionAppSelectorView view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorController$init$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaProjectionAppSelectorController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<RecentTask> list;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecentTaskListProvider recentTaskListProvider = MediaProjectionAppSelectorController.this.recentTaskListProvider;
                this.label = 1;
                obj = recentTaskListProvider.loadRecentTasks(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
                MediaProjectionAppSelectorController.this.view.bind(list);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            List list2 = (List) obj;
            MediaProjectionAppSelectorController mediaProjectionAppSelectorController = MediaProjectionAppSelectorController.this;
            List listAccess$filterAppSelector = MediaProjectionAppSelectorController.access$filterAppSelector(mediaProjectionAppSelectorController, MediaProjectionAppSelectorController.access$filterDevicePolicyRestrictedTasks(mediaProjectionAppSelectorController, list2));
            MediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1 mediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1 = new MediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1();
            mediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1.this$0 = mediaProjectionAppSelectorController;
            VarHandle.storeStoreFence();
            List<RecentTask> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listAccess$filterAppSelector, mediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1);
            MediaProjectionAppSelectorController mediaProjectionAppSelectorController2 = MediaProjectionAppSelectorController.this;
            this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
            this.L$1 = listSortedWith;
            this.label = 2;
            mediaProjectionAppSelectorController2.getClass();
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new MediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2(listSortedWith, mediaProjectionAppSelectorController2, null), this);
            if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCoroutineScope = Unit.INSTANCE;
            }
            if (objCoroutineScope != coroutine_suspended) {
                list = listSortedWith;
                MediaProjectionAppSelectorController.this.view.bind(list);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    public MediaProjectionAppSelectorController(RecentTaskListProvider recentTaskListProvider, MediaProjectionAppSelectorView mediaProjectionAppSelectorView, ScreenCaptureDevicePolicyResolver screenCaptureDevicePolicyResolver, UserHandle userHandle, CoroutineScope coroutineScope, ComponentName componentName, String str, RecentTaskThumbnailLoader recentTaskThumbnailLoader, boolean z, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, int i) {
        this.recentTaskListProvider = recentTaskListProvider;
        this.view = mediaProjectionAppSelectorView;
        this.devicePolicyResolver = screenCaptureDevicePolicyResolver;
        this.hostUserHandle = userHandle;
        this.scope = coroutineScope;
        this.appSelectorComponentName = componentName;
        this.callerPackageName = str;
        this.thumbnailLoader = recentTaskThumbnailLoader;
        this.isFirstStart = z;
        this.logger = mediaProjectionMetricsLogger;
        this.hostUid = i;
    }

    public static final List access$filterAppSelector(MediaProjectionAppSelectorController mediaProjectionAppSelectorController, List list) {
        mediaProjectionAppSelectorController.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((RecentTask) obj).getTopActivityComponent(), mediaProjectionAppSelectorController.appSelectorComponentName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List access$filterDevicePolicyRestrictedTasks(MediaProjectionAppSelectorController mediaProjectionAppSelectorController, List list) {
        mediaProjectionAppSelectorController.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (mediaProjectionAppSelectorController.devicePolicyResolver.isScreenCaptureAllowed(UserHandle.of(((RecentTask) obj).getUserId()), mediaProjectionAppSelectorController.hostUserHandle)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void destroy() {
        CoroutineScopeKt.cancel(this.scope, null);
    }

    public final void init() {
        if (this.isFirstStart) {
            this.logger.notifyAppSelectorDisplayed(this.hostUid);
        }
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final void onSelectorDismissed() {
        this.logger.notifyProjectionRequestCancelled(this.hostUid);
    }
}
