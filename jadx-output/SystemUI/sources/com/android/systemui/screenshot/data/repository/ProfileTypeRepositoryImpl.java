package com.android.systemui.screenshot.data.repository;

import android.os.UserManager;
import com.android.systemui.screenshot.data.model.ProfileType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ProfileTypeRepositoryImpl implements ProfileTypeRepository {
    private final CoroutineDispatcher background;
    private final Map<Integer, ProfileType> cache = new LinkedHashMap();
    private final Mutex mutex = MutexKt.Mutex(false);
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileTypeRepositoryImpl.this.getProfileType(0, this);
        }
    }

    public ProfileTypeRepositoryImpl(UserManager userManager, CoroutineDispatcher coroutineDispatcher) {
        this.userManager = userManager;
        this.background = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.screenshot.data.repository.ProfileTypeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getProfileType(int r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$1 r0 = (com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$1 r0 = new com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L37
            int r9 = r0.I$0
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L34
            goto L88
        L34:
            r8 = move-exception
            goto La0
        L37:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r6
        L3d:
            int r9 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r2
            goto L61
        L4b:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.sync.Mutex r10 = r8.mutex
            r0.L$0 = r10
            r0.I$0 = r9
            r0.I$1 = r3
            r0.label = r5
            java.lang.Object r2 = r10.lock(r6, r0)
            if (r2 != r1) goto L5f
            goto L86
        L5f:
            r5 = r10
            r10 = r3
        L61:
            java.util.Map<java.lang.Integer, com.android.systemui.screenshot.data.model.ProfileType> r2 = r8.cache     // Catch: java.lang.Throwable -> L99
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)     // Catch: java.lang.Throwable -> L99
            java.lang.Object r2 = r2.get(r7)     // Catch: java.lang.Throwable -> L99
            com.android.systemui.screenshot.data.model.ProfileType r2 = (com.android.systemui.screenshot.data.model.ProfileType) r2     // Catch: java.lang.Throwable -> L99
            if (r2 != 0) goto L9c
            kotlinx.coroutines.CoroutineDispatcher r2 = r8.background     // Catch: java.lang.Throwable -> L99
            com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$2$1 r7 = new com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl$getProfileType$2$1     // Catch: java.lang.Throwable -> L99
            r7.<init>(r8, r9, r6)     // Catch: java.lang.Throwable -> L99
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L99
            r0.I$0 = r9     // Catch: java.lang.Throwable -> L99
            r0.I$1 = r10     // Catch: java.lang.Throwable -> L99
            r0.I$2 = r3     // Catch: java.lang.Throwable -> L99
            r0.label = r4     // Catch: java.lang.Throwable -> L99
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r2, r7, r0)     // Catch: java.lang.Throwable -> L99
            if (r10 != r1) goto L87
        L86:
            return r1
        L87:
            r0 = r5
        L88:
            r1 = r10
            com.android.systemui.screenshot.data.model.ProfileType r1 = (com.android.systemui.screenshot.data.model.ProfileType) r1     // Catch: java.lang.Throwable -> L34
            java.util.Map<java.lang.Integer, com.android.systemui.screenshot.data.model.ProfileType> r8 = r8.cache     // Catch: java.lang.Throwable -> L34
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)     // Catch: java.lang.Throwable -> L34
            r8.put(r9, r1)     // Catch: java.lang.Throwable -> L34
            r2 = r10
            com.android.systemui.screenshot.data.model.ProfileType r2 = (com.android.systemui.screenshot.data.model.ProfileType) r2     // Catch: java.lang.Throwable -> L34
            r5 = r0
            goto L9c
        L99:
            r8 = move-exception
            r0 = r5
            goto La0
        L9c:
            r5.unlock(r6)
            return r2
        La0:
            r0.unlock(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.data.repository.ProfileTypeRepositoryImpl.getProfileType(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
