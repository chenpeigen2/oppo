package com.android.systemui.screenshot;

import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ScreenshotSoundPolicy {
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher bgDispatcher;
    public boolean cameraOpen;
    private final Executor mainExecutor;
    private final MediaShutterSoundPolicy shutterPolicy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotSoundPolicy$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CameraManager $cameraManager;
        int label;
        final /* synthetic */ ScreenshotSoundPolicy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CameraManager cameraManager, ScreenshotSoundPolicy screenshotSoundPolicy, Continuation continuation) {
            super(2, continuation);
            this.$cameraManager = cameraManager;
            this.this$0 = screenshotSoundPolicy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$cameraManager, this.this$0, continuation);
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
            CameraManager cameraManager = this.$cameraManager;
            Executor executor = this.this$0.mainExecutor;
            final ScreenshotSoundPolicy screenshotSoundPolicy = this.this$0;
            cameraManager.registerAvailabilityCallback(executor, new CameraManager.AvailabilityCallback() { // from class: com.android.systemui.screenshot.ScreenshotSoundPolicy.1.1
                public final void onCameraClosed(String str) {
                    screenshotSoundPolicy.cameraOpen = false;
                }

                public final void onCameraOpened(String str, String str2) {
                    screenshotSoundPolicy.cameraOpen = true;
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotSoundPolicy$shouldForceShutterSound$1, reason: invalid class name and case insensitive filesystem */
    final class C15701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C15701(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenshotSoundPolicy.this.shouldForceShutterSound(this);
        }
    }

    public ScreenshotSoundPolicy(CameraManager cameraManager, MediaShutterSoundPolicy mediaShutterSoundPolicy, Executor executor, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.shutterPolicy = mediaShutterSoundPolicy;
        this.mainExecutor = executor;
        this.bgDispatcher = coroutineDispatcher;
        this.applicationScope = coroutineScope;
        BuildersKt.launch$default(coroutineScope, coroutineDispatcher, null, new AnonymousClass1(cameraManager, this, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object shouldForceShutterSound(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.screenshot.ScreenshotSoundPolicy.C15701
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.screenshot.ScreenshotSoundPolicy$shouldForceShutterSound$1 r0 = (com.android.systemui.screenshot.ScreenshotSoundPolicy.C15701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.ScreenshotSoundPolicy$shouldForceShutterSound$1 r0 = new com.android.systemui.screenshot.ScreenshotSoundPolicy$shouldForceShutterSound$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.screenshot.MediaShutterSoundPolicy r5 = r4.shutterPolicy
            r0.label = r3
            java.lang.Object r5 = r5.mustPlayShutterSound(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L4b
            boolean r4 = r4.cameraOpen
            if (r4 == 0) goto L4b
            goto L4c
        L4b:
            r3 = 0
        L4c:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ScreenshotSoundPolicy.shouldForceShutterSound(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
