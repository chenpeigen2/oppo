package com.android.systemui.user.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.user.data.repository.UserRepository;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserLogoutInteractor {
    private final CoroutineScope applicationScope;
    private final StateFlow isLogoutEnabled;
    private final StateFlow isLogoutToSystemUserEnabled;
    private final StateFlow isPolicyManagerLogoutEnabled;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserLogoutInteractor$isLogoutEnabled$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(3, Boolean.TYPE, "or", "or(Z)Z", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return Boxing.boxBoolean(((Boolean) obj).booleanValue() | ((Boolean) obj2).booleanValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserLogoutInteractor$logOut$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17101 extends SuspendLambda implements Function2 {
        int label;

        public C17101(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserLogoutInteractor.this.new C17101(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17101) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r5.logOutWithPolicyManager(r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
        
            if (r5.logOutWithUserManager(r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1a
                if (r1 == r3) goto L16
                if (r1 != r2) goto Lf
                goto L16
            Lf:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L16:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L65
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                com.android.systemui.user.domain.interactor.UserLogoutInteractor r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.this
                com.android.systemui.user.data.repository.UserRepository r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.access$getUserRepository$p(r5)
                kotlinx.coroutines.flow.StateFlow r5 = r5.isPolicyManagerLogoutEnabled()
                java.lang.Object r5 = r5.getValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                com.android.systemui.user.domain.interactor.UserLogoutInteractor r1 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.this
                if (r5 == 0) goto L42
                com.android.systemui.user.data.repository.UserRepository r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.access$getUserRepository$p(r1)
                r4.label = r3
                java.lang.Object r4 = r5.logOutWithPolicyManager(r4)
                if (r4 != r0) goto L65
                goto L64
            L42:
                com.android.systemui.user.data.repository.UserRepository r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.access$getUserRepository$p(r1)
                kotlinx.coroutines.flow.StateFlow r5 = r5.isUserManagerLogoutEnabled()
                java.lang.Object r5 = r5.getValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L65
                com.android.systemui.user.domain.interactor.UserLogoutInteractor r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.this
                com.android.systemui.user.data.repository.UserRepository r5 = com.android.systemui.user.domain.interactor.UserLogoutInteractor.access$getUserRepository$p(r5)
                r4.label = r2
                java.lang.Object r4 = r5.logOutWithUserManager(r4)
                if (r4 != r0) goto L65
            L64:
                return r0
            L65:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserLogoutInteractor.C17101.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public UserLogoutInteractor(UserRepository userRepository, CoroutineScope coroutineScope) {
        this.userRepository = userRepository;
        this.applicationScope = coroutineScope;
        this.isLogoutEnabled = FlowKt.stateIn(FlowKt.combine(userRepository.isPolicyManagerLogoutEnabled(), userRepository.isUserManagerLogoutEnabled(), AnonymousClass1.INSTANCE), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        this.isLogoutToSystemUserEnabled = userRepository.isUserManagerLogoutEnabled();
        this.isPolicyManagerLogoutEnabled = userRepository.isPolicyManagerLogoutEnabled();
    }

    public final StateFlow isLogoutEnabled() {
        return this.isLogoutEnabled;
    }

    public final StateFlow isLogoutToSystemUserEnabled() {
        return this.isLogoutToSystemUserEnabled;
    }

    public final StateFlow isPolicyManagerLogoutEnabled() {
        return this.isPolicyManagerLogoutEnabled;
    }

    public final void logOut() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C17101(null), 7);
    }

    public final Object logOutToSystemUser(Continuation continuation) {
        Object objLogOutWithUserManager;
        return (((Boolean) this.isLogoutToSystemUserEnabled.getValue()).booleanValue() && (objLogOutWithUserManager = this.userRepository.logOutWithUserManager(continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objLogOutWithUserManager : Unit.INSTANCE;
    }
}
