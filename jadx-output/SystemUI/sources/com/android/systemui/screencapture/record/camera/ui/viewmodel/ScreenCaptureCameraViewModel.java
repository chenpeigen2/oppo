package com.android.systemui.screencapture.record.camera.ui.viewmodel;

import android.util.Size;
import android.view.Display;
import android.view.Surface;
import androidx.compose.runtime.State;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.record.camera.data.model.StreamConfiguration;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor;
import com.android.systemui.screencapture.record.camera.shared.model.CameraState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCameraViewModel extends HydratedActivatable {
    private final State areTapsSupported$delegate;
    private final State outputStreamSize$delegate;
    private final ScreenRecordCameraInteractor screenRecordCameraInteractor;
    private final ScreenRecordCameraSurfaceInteractor screenRecordCameraSurfaceInteractor;
    private final State shouldShowCamera$delegate;
    private final State surfaceSize$delegate;
    private final Channel taps;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ScreenCaptureCameraViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$1, reason: invalid class name */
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
            return ScreenCaptureCameraViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ScreenCaptureCameraViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C04001 implements FlowCollector {
                public /* synthetic */ ScreenCaptureCameraViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object objOnTap = this.this$0.screenRecordCameraInteractor.onTap(continuation);
                    return objOnTap == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnTap : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ScreenCaptureCameraViewModel screenCaptureCameraViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenCaptureCameraViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowConsumeAsFlow = FlowKt.consumeAsFlow(this.this$0.taps);
                    ScreenCaptureCameraViewModel screenCaptureCameraViewModel = this.this$0;
                    C04001 c04001 = new C04001();
                    c04001.this$0 = screenCaptureCameraViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (FlowExtKt.collectTraced(flowConsumeAsFlow, "ScreenCaptureCameraViewModel#taps", c04001, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ScreenCaptureCameraViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(ScreenCaptureCameraViewModel.this, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenCaptureCameraViewModel(ScreenRecordCameraSurfaceInteractor screenRecordCameraSurfaceInteractor, ScreenRecordCameraInteractor screenRecordCameraInteractor) {
        super(3, null, false);
        this.screenRecordCameraSurfaceInteractor = screenRecordCameraSurfaceInteractor;
        this.screenRecordCameraInteractor = screenRecordCameraInteractor;
        this.taps = ChannelKt.Channel$default(0, 7, null);
        StateFlow state = screenRecordCameraInteractor.getState();
        final Object[] objArr = 0 == true ? 1 : 0;
        this.shouldShowCamera$delegate = mapHydrate$1(state, "ScreenCaptureCameraViewModel#shouldShowCamera", new Function1() { // from class: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (objArr) {
                    case 0:
                        return Boolean.valueOf(((CameraState) obj) == CameraState.Started);
                    case 1:
                        StreamConfiguration streamConfiguration = (StreamConfiguration) obj;
                        if (streamConfiguration != null) {
                            return streamConfiguration.getCameraStreamSize();
                        }
                        return null;
                    default:
                        StreamConfiguration streamConfiguration2 = (StreamConfiguration) obj;
                        if (streamConfiguration2 != null) {
                            return streamConfiguration2.getOutputStreamSize();
                        }
                        return null;
                }
            }
        });
        final int i = 1;
        this.surfaceSize$delegate = mapHydrate$1(screenRecordCameraInteractor.getStreamConfiguration(), "ScreenCaptureCameraViewModel#surfaceSize", new Function1() { // from class: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(((CameraState) obj) == CameraState.Started);
                    case 1:
                        StreamConfiguration streamConfiguration = (StreamConfiguration) obj;
                        if (streamConfiguration != null) {
                            return streamConfiguration.getCameraStreamSize();
                        }
                        return null;
                    default:
                        StreamConfiguration streamConfiguration2 = (StreamConfiguration) obj;
                        if (streamConfiguration2 != null) {
                            return streamConfiguration2.getOutputStreamSize();
                        }
                        return null;
                }
            }
        });
        final int i2 = 2;
        this.outputStreamSize$delegate = mapHydrate$1(screenRecordCameraInteractor.getStreamConfiguration(), "ScreenCaptureCameraViewModel#outputStreamSize", new Function1() { // from class: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(((CameraState) obj) == CameraState.Started);
                    case 1:
                        StreamConfiguration streamConfiguration = (StreamConfiguration) obj;
                        if (streamConfiguration != null) {
                            return streamConfiguration.getCameraStreamSize();
                        }
                        return null;
                    default:
                        StreamConfiguration streamConfiguration2 = (StreamConfiguration) obj;
                        if (streamConfiguration2 != null) {
                            return streamConfiguration2.getOutputStreamSize();
                        }
                        return null;
                }
            }
        });
        this.areTapsSupported$delegate = hydratedStateOf(screenRecordCameraInteractor.getCanTap(), "ScreenCaptureCameraViewModel#areTapsSupported");
    }

    public final boolean getAreTapsSupported() {
        return ((Boolean) this.areTapsSupported$delegate.getValue()).booleanValue();
    }

    public final Size getOutputStreamSize() {
        return (Size) this.outputStreamSize$delegate.getValue();
    }

    public final Boolean getShouldShowCamera() {
        return (Boolean) this.shouldShowCamera$delegate.getValue();
    }

    public final Size getSurfaceSize() {
        return (Size) this.surfaceSize$delegate.getValue();
    }

    public final State mapHydrate$1(StateFlow stateFlow, String str, Function1 function1) {
        ScreenCaptureCameraViewModel$mapHydrate$$inlined$map$1 screenCaptureCameraViewModel$mapHydrate$$inlined$map$1 = new ScreenCaptureCameraViewModel$mapHydrate$$inlined$map$1();
        screenCaptureCameraViewModel$mapHydrate$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        screenCaptureCameraViewModel$mapHydrate$$inlined$map$1.$callee$inlined = function1;
        VarHandle.storeStoreFence();
        return hydratedStateOf(screenCaptureCameraViewModel$mapHydrate$$inlined$map$1, str, function1.invoke(stateFlow.getValue()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r7, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$1 r0 = (com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$1 r0 = new com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L43
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.label = r5
            java.lang.Object r7 = super.onActivated(r0)
            if (r7 != r1) goto L43
            goto L50
        L43:
            com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$2 r7 = new com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel$onActivated$2
            r7.<init>(r3)
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r7, r0)
            if (r6 != r1) goto L51
        L50:
            return r1
        L51:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onDisplayReady(Display display) {
        this.screenRecordCameraInteractor.onDisplayReady(display.getUniqueId(), display.getRotation());
    }

    public final void onSurfaceClicked() {
        this.taps.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }

    public final void onSurfaceDestroyed() {
        this.screenRecordCameraSurfaceInteractor.stopStream();
    }

    public final void onSurfaceReady(Surface surface, int i, int i2) {
        this.screenRecordCameraSurfaceInteractor.startStream(surface, i, i2);
    }
}
