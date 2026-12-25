package com.android.systemui.user.domain.interactor;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserLockedInteractor {
    private final CoroutineDispatcher backgroundDispatcher;
    private final SelectedUserInteractor selectedUserInteractor;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserLockedInteractor$isCurrentUserStorageLocked$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserLockedInteractor.this.isCurrentUserStorageLocked(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserLockedInteractor$isUserUnlocked$1, reason: invalid class name and case insensitive filesystem */
    final class C17091 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public C17091(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17091 c17091 = UserLockedInteractor.this.new C17091(continuation);
            c17091.L$0 = obj;
            return c17091;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17091) create((UserInfo) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserInfo userInfo = (UserInfo) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return UserLockedInteractor.this.isUserUnlocked(userInfo.getUserHandle());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public UserLockedInteractor(CoroutineDispatcher coroutineDispatcher, UserRepository userRepository, SelectedUserInteractor selectedUserInteractor) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.userRepository = userRepository;
        this.selectedUserInteractor = selectedUserInteractor;
    }

    public final CoroutineDispatcher getBackgroundDispatcher() {
        return this.backgroundDispatcher;
    }

    public final SelectedUserInteractor getSelectedUserInteractor() {
        return this.selectedUserInteractor;
    }

    public final UserRepository getUserRepository() {
        return this.userRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isCurrentUserStorageLocked(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.user.domain.interactor.UserLockedInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.user.domain.interactor.UserLockedInteractor$isCurrentUserStorageLocked$1 r0 = (com.android.systemui.user.domain.interactor.UserLockedInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.domain.interactor.UserLockedInteractor$isCurrentUserStorageLocked$1 r0 = new com.android.systemui.user.domain.interactor.UserLockedInteractor$isCurrentUserStorageLocked$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L42
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            android.os.UserHandle r5 = android.os.UserHandle.CURRENT
            kotlinx.coroutines.flow.Flow r4 = r4.isUserUnlocked(r5)
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r4, r0)
            if (r5 != r1) goto L42
            return r1
        L42:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            r4 = r4 ^ r3
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserLockedInteractor.isCurrentUserStorageLocked(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Flow isUserUnlocked(UserHandle userHandle) {
        return FlowKt.flowOn(Intrinsics.areEqual(userHandle, UserHandle.CURRENT) ? LatestConflatedKt.flatMapLatestConflated(this.selectedUserInteractor.getSelectedUserInfo(), new C17091(null)) : this.userRepository.isUserUnlocked(userHandle), this.backgroundDispatcher);
    }
}
