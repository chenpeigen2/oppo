package com.android.systemui.screencapture.domain.interactor;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureMarkupInteractor;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordParametersInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureOverlayStateInteractor {
    private final Flow isCameraInUse;
    private final Flow isMarkupInUse;
    private final Flow isVisible;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureOverlayStateInteractor$isCameraInUse$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureOverlayStateInteractor$isVisible$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z || z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public ScreenCaptureOverlayStateInteractor(CoroutineScope coroutineScope, ScreenCaptureMarkupInteractor screenCaptureMarkupInteractor, ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor, ScreenRecordCameraInteractor screenRecordCameraInteractor) {
        this.scope = coroutineScope;
        Flow enabled = screenCaptureMarkupInteractor.getEnabled();
        this.isMarkupInUse = enabled;
        Flow flowIsCameraSupported = screenRecordCameraInteractor.isCameraSupported();
        ScreenCaptureOverlayStateInteractor$$ExternalSyntheticLambda0 screenCaptureOverlayStateInteractor$$ExternalSyntheticLambda0 = new ScreenCaptureOverlayStateInteractor$$ExternalSyntheticLambda0();
        screenCaptureOverlayStateInteractor$$ExternalSyntheticLambda0.f$0 = screenCaptureRecordParametersInteractor;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(flowIsCameraSupported, SnapshotStateKt.snapshotFlow(screenCaptureOverlayStateInteractor$$ExternalSyntheticLambda0), new AnonymousClass2(3, null)));
        this.isCameraInUse = flowDistinctUntilChanged;
        this.isVisible = FlowExtKt.stateInTraced(FlowKt.combine(enabled, flowDistinctUntilChanged, new AnonymousClass1(3, null)), "ScreenCaptureOverlayStateInteractor#isVisible", coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    public final Flow isCameraInUse() {
        return this.isCameraInUse;
    }

    public final Flow isMarkupInUse() {
        return this.isMarkupInUse;
    }

    public final Flow isVisible() {
        return this.isVisible;
    }
}
