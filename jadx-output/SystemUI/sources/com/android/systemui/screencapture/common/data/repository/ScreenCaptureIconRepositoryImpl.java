package com.android.systemui.screencapture.common.data.repository;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.os.UserManager;
import com.android.systemui.shared.system.PackageManagerWrapper;
import com.android.users.UserType;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureIconRepositoryImpl implements ScreenCaptureIconRepository {
    private final CoroutineContext bgContext;
    private final Context context;
    private final Provider iconFactoryProvider;
    private final PackageManager packageManager;
    private final PackageManagerWrapper packageManagerWrapper;
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$getIconTypeForUser$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenCaptureIconRepositoryImpl.this.new AnonymousClass2(this.$userId, continuation);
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
            UserInfo userInfo = ScreenCaptureIconRepositoryImpl.this.userManager.getUserInfo(this.$userId);
            return userInfo.isCloneProfile() ? UserType.CLONED : userInfo.isManagedProfile() ? UserType.WORK : userInfo.isPrivateProfile() ? UserType.PRIVATE : UserType.MAIN;
        }
    }

    public ScreenCaptureIconRepositoryImpl(CoroutineContext coroutineContext, Context context, UserManager userManager, PackageManagerWrapper packageManagerWrapper, PackageManager packageManager, Provider provider) {
        this.bgContext = coroutineContext;
        this.context = context;
        this.userManager = userManager;
        this.packageManagerWrapper = packageManagerWrapper;
        this.packageManager = packageManager;
        this.iconFactoryProvider = provider;
    }

    @SuppressLint({"MissingPermission"})
    public final Object getIconTypeForUser(int i, Continuation continuation) {
        return BuildersKt.withContext(this.bgContext, new AnonymousClass2(i, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepository
    /* renamed from: loadIcon-BWLJW6A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo6577loadIconBWLJW6A(android.content.ComponentName r11, int r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1 r0 = (com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1 r0 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.L$0
            android.content.ComponentName r10 = (android.content.ComponentName) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto L56
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L34:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.coroutines.CoroutineContext r14 = r10.bgContext
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$2 r4 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl$loadIcon$2
            r9 = 0
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r10
            r0.I$0 = r7
            r0.Z$0 = r8
            r0.label = r3
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r4, r0)
            if (r14 != r1) goto L56
            return r1
        L56:
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r10 = r14.m10820unboximpl()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.data.repository.ScreenCaptureIconRepositoryImpl.mo6577loadIconBWLJW6A(android.content.ComponentName, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
