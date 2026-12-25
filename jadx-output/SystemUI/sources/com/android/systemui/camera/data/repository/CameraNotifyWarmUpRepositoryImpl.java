package com.android.systemui.camera.data.repository;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import com.android.systemui.log.CameraLogger;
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
/* loaded from: classes2.dex */
public final class CameraNotifyWarmUpRepositoryImpl implements CameraNotifyWarmUpRepository {
    private final String CAMERA_ID_BACK = "0";
    private final CoroutineContext bgCoroutineContext;
    private final CameraManager cameraManager;
    private final CameraLogger logger;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.camera.data.repository.CameraNotifyWarmUpRepositoryImpl$notifyCameraWarmUp$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CameraNotifyWarmUpRepositoryImpl.this.new AnonymousClass1(continuation);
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
            try {
                CameraNotifyWarmUpRepositoryImpl.this.cameraManager.warmUp(CameraNotifyWarmUpRepositoryImpl.this.CAMERA_ID_BACK);
            } catch (CameraAccessException unused) {
                CameraNotifyWarmUpRepositoryImpl.this.logger.logCameraAccessException();
            }
            return Unit.INSTANCE;
        }
    }

    public CameraNotifyWarmUpRepositoryImpl(CoroutineContext coroutineContext, CoroutineScope coroutineScope, CameraManager cameraManager, CameraLogger cameraLogger) {
        this.bgCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.cameraManager = cameraManager;
        this.logger = cameraLogger;
    }

    public final void notifyCameraWarmUp() {
        BuildersKt.launch$default(this.scope, this.bgCoroutineContext, null, new AnonymousClass1(null), 2);
    }
}
