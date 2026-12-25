package com.oplus.systemui.palmunlock.helper;

import android.os.PowerManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class HandUpGestureHelper$startPalmDetectTimeout$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PowerManager.WakeLock $wakeLock;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$startPalmDetectTimeout$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(2, continuation);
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
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).cancelFaceAuth();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandUpGestureHelper$startPalmDetectTimeout$1(PowerManager.WakeLock wakeLock, Continuation continuation) {
        super(2, continuation);
        this.$wakeLock = wakeLock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HandUpGestureHelper$startPalmDetectTimeout$1(this.$wakeLock, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HandUpGestureHelper$startPalmDetectTimeout$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(500, r7) != r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L24
            if (r1 == r3) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L15:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L1c:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L37
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            android.os.PowerManager$WakeLock r8 = r7.$wakeLock
            r8.acquire()
            r7.label = r3
            r5 = 2300(0x8fc, double:1.1364E-320)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)
            if (r8 != r0) goto L37
            goto L54
        L37:
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$startPalmDetectTimeout$1$1 r1 = new com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$startPalmDetectTimeout$1$1
            r3 = 0
            r1.<init>(r4, r3)
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r8 != r0) goto L4a
            goto L54
        L4a:
            r7.label = r2
            r1 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r1, r7)
            if (r8 != r0) goto L55
        L54:
            return r0
        L55:
            android.os.PowerManager$WakeLock r8 = r7.$wakeLock
            boolean r8 = r8.isHeld()
            if (r8 == 0) goto L62
            android.os.PowerManager$WakeLock r7 = r7.$wakeLock
            r7.release()
        L62:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$startPalmDetectTimeout$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
