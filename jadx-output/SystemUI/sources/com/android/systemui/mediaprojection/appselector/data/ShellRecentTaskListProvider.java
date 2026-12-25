package com.android.systemui.mediaprojection.appselector.data;

import android.content.pm.UserInfo;
import android.os.UserManager;
import com.android.systemui.screencapture.sharescreen.domain.interactor.ScreenCaptureShareScreenFeaturesInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.users.UserType;
import com.android.wm.shell.recents.RecentTasks;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShellRecentTaskListProvider implements RecentTaskListProvider {
    private final Executor backgroundExecutor;
    private final CoroutineDispatcher coroutineDispatcher;
    private final Optional<RecentTasks> recentTasks;
    private final Lazy recents$delegate;
    private final ScreenCaptureShareScreenFeaturesInteractor screenShareFeatureInteractor;
    private final UserManager userManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider$loadRecentTasks$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShellRecentTaskListProvider.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x013b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 446
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ShellRecentTaskListProvider(CoroutineDispatcher coroutineDispatcher, Executor executor, Optional<RecentTasks> optional, UserTracker userTracker, UserManager userManager, ScreenCaptureShareScreenFeaturesInteractor screenCaptureShareScreenFeaturesInteractor) {
        this.coroutineDispatcher = coroutineDispatcher;
        this.backgroundExecutor = executor;
        this.recentTasks = optional;
        this.userTracker = userTracker;
        this.userManager = userManager;
        this.screenShareFeatureInteractor = screenCaptureShareScreenFeaturesInteractor;
        ShellRecentTaskListProvider$$ExternalSyntheticLambda0 shellRecentTaskListProvider$$ExternalSyntheticLambda0 = new ShellRecentTaskListProvider$$ExternalSyntheticLambda0();
        shellRecentTaskListProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.recents$delegate = LazyKt__LazyJVMKt.lazy(shellRecentTaskListProvider$$ExternalSyntheticLambda0);
    }

    public static final Object access$getTasks(ShellRecentTaskListProvider shellRecentTaskListProvider, RecentTasks recentTasks, Continuation continuation) {
        shellRecentTaskListProvider.getClass();
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        int userId = shellRecentTaskListProvider.userTracker.getUserId();
        Executor executor = shellRecentTaskListProvider.backgroundExecutor;
        ShellRecentTaskListProvider$getTasks$2$1 shellRecentTaskListProvider$getTasks$2$1 = new ShellRecentTaskListProvider$getTasks$2$1();
        shellRecentTaskListProvider$getTasks$2$1.$continuation = safeContinuation;
        VarHandle.storeStoreFence();
        recentTasks.getRecentTasks(Integer.MAX_VALUE, 2, userId, executor, shellRecentTaskListProvider$getTasks$2$1);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static final UserType access$toUserType(ShellRecentTaskListProvider shellRecentTaskListProvider, UserInfo userInfo) {
        shellRecentTaskListProvider.getClass();
        return userInfo.isCloneProfile() ? UserType.CLONED : userInfo.isManagedProfile() ? UserType.WORK : userInfo.isPrivateProfile() ? UserType.PRIVATE : UserType.MAIN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecentTasks getRecents() {
        return (RecentTasks) this.recents$delegate.getValue();
    }

    @Override // com.android.systemui.mediaprojection.appselector.data.RecentTaskListProvider
    public Object loadRecentTasks(Continuation continuation) {
        return BuildersKt.withContext(this.coroutineDispatcher, new AnonymousClass2(null), continuation);
    }
}
