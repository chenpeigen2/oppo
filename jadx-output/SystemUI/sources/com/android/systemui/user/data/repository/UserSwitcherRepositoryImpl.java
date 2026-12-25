package com.android.systemui.user.data.repository;

import android.content.Context;
import android.os.Handler;
import android.os.UserManager;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.UserInfoController;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserSwitcherRepositoryImpl implements UserSwitcherRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "UserSwitcherRepositoryImpl";
    private final CoroutineDispatcher bgDispatcher;
    private final Handler bgHandler;
    private final Context context;
    private final GlobalSettings globalSetting;
    public final boolean isUserSwitchingMustGoThroughLoginScreen;
    public final boolean showUserSwitcherForSingleUser;
    private final UserInfoController userInfoController;
    private final UserManager userManager;
    private final UserRepository userRepository;
    private final UserSwitcherController userSwitcherController;
    private final Flow isEnabled = FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null));
    private final Flow currentUserName = FlowConflatedKt.conflatedCallbackFlow(new UserSwitcherRepositoryImpl$currentUserName$1(this, null));
    private final Flow currentUserInfo = FlowConflatedKt.conflatedCallbackFlow(new UserSwitcherRepositoryImpl$currentUserInfo$1(this, null));
    private final Flow userSwitcherStatus = FlowKt.distinctUntilChanged(FlowKt.transformLatest(isEnabled(), new UserSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r5v6, types: [kotlinx.coroutines.channels.SendChannel] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.Object invokeSuspend$updateState(kotlinx.coroutines.channels.ProducerScope r5, com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
            /*
                boolean r0 = r7 instanceof com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$updateState$1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$updateState$1 r0 = (com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$updateState$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$updateState$1 r0 = new com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$updateState$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L40
                if (r2 != r3) goto L39
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.channels.SendChannel r5 = (kotlinx.coroutines.channels.SendChannel) r5
                java.lang.Object r6 = r0.L$2
                com.android.systemui.common.coroutine.ChannelExt r6 = (com.android.systemui.common.coroutine.ChannelExt) r6
                java.lang.Object r1 = r0.L$1
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r1 = (com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl) r1
                java.lang.Object r0 = r0.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                kotlin.ResultKt.throwOnFailure(r7)
                goto L61
            L39:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L40:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.common.coroutine.ChannelExt r7 = com.android.systemui.common.coroutine.ChannelExt.INSTANCE
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$1 = r2
                r0.L$2 = r7
                r0.L$3 = r5
                r0.label = r3
                java.lang.Object r6 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.access$isUserSwitcherEnabled(r6, r0)
                if (r6 != r1) goto L5e
                return r1
            L5e:
                r4 = r7
                r7 = r6
                r6 = r4
            L61:
                java.lang.String r0 = "UserSwitcherRepositoryImpl"
                com.android.systemui.common.coroutine.ChannelExt.trySendWithFailureLogging$default(r6, r5, r7, r0)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.AnonymousClass1.invokeSuspend$updateState(kotlinx.coroutines.channels.ProducerScope, com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = UserSwitcherRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x007a, code lost:
        
            if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r10, r9) == r0) goto L15;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                r2 = r0
                kotlinx.coroutines.channels.ProducerScope r2 = (kotlinx.coroutines.channels.ProducerScope) r2
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r7 = 2
                r8 = 1
                if (r1 == 0) goto L2a
                if (r1 == r8) goto L22
                if (r1 != r7) goto L1b
                java.lang.Object r9 = r9.L$1
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$observer$1 r9 = (com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$observer$1) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L7d
            L1b:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L22:
                java.lang.Object r1 = r9.L$1
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$observer$1 r1 = (com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$observer$1) r1
                kotlin.ResultKt.throwOnFailure(r10)
                goto L5e
            L2a:
                kotlin.ResultKt.throwOnFailure(r10)
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r10 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.this
                com.android.systemui.util.settings.GlobalSettings r4 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.access$getGlobalSetting$p(r10)
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r10 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.this
                android.os.Handler r5 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.access$getBgHandler$p(r10)
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r10 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.this
                com.android.systemui.user.data.repository.UserRepository r10 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.access$getUserRepository$p(r10)
                android.content.pm.UserInfo r10 = r10.getSelectedUserInfo()
                int r6 = r10.id
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$observer$1 r1 = new com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$observer$1
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r3 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.this
                r1.<init>(r4, r5, r6)
                r1.setListening(r8)
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl r10 = com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.this
                r9.L$0 = r2
                r9.L$1 = r1
                r9.label = r8
                java.lang.Object r10 = invokeSuspend$updateState(r2, r10, r9)
                if (r10 != r0) goto L5e
                goto L7c
            L5e:
                com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 r10 = new com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0
                r10.<init>()
                r10.f$0 = r1
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r9.L$0 = r3
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r9.L$1 = r1
                r9.label = r7
                java.lang.Object r9 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r10, r9)
                if (r9 != r0) goto L7d
            L7c:
                return r0
            L7d:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public UserSwitcherRepositoryImpl(Context context, Handler handler, CoroutineDispatcher coroutineDispatcher, UserManager userManager, UserSwitcherController userSwitcherController, UserInfoController userInfoController, GlobalSettings globalSettings, UserRepository userRepository) {
        this.context = context;
        this.bgHandler = handler;
        this.bgDispatcher = coroutineDispatcher;
        this.userManager = userManager;
        this.userSwitcherController = userSwitcherController;
        this.userInfoController = userInfoController;
        this.globalSetting = globalSettings;
        this.userRepository = userRepository;
        this.showUserSwitcherForSingleUser = context.getResources().getBoolean(R.bool.qs_show_user_switcher_for_single_user);
        this.isUserSwitchingMustGoThroughLoginScreen = context.getResources().getBoolean(17892072);
    }

    public static final Object access$isUserSwitcherEnabled(UserSwitcherRepositoryImpl userSwitcherRepositoryImpl, Continuation continuation) {
        return BuildersKt.withContext(userSwitcherRepositoryImpl.bgDispatcher, new UserSwitcherRepositoryImpl$isUserSwitcherEnabled$2(userSwitcherRepositoryImpl, null), continuation);
    }

    @Override // com.android.systemui.user.data.repository.UserSwitcherRepository
    public Flow getUserSwitcherStatus() {
        return this.userSwitcherStatus;
    }

    @Override // com.android.systemui.user.data.repository.UserSwitcherRepository
    public Flow isEnabled() {
        return this.isEnabled;
    }
}
