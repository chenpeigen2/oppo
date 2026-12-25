package com.android.systemui.screencapture.record.camera.domain.interactor;

import android.util.Size;
import android.view.Surface;
import com.android.systemui.screencapture.common.ScreenCaptureReleasable;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordCameraSurfaceInteractor implements ScreenCaptureReleasable {
    private final ScreenRecordCameraInteractor cameraInteractor;
    private Job consumingJob;
    private final CoroutineScope coroutineScope;
    private final MutableStateFlow surfaceStatus = StateFlowKt.MutableStateFlow(Status.Inactive.INSTANCE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Status {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface Active extends Status {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Started implements Active {
                private final Size size;
                private final Surface surface;

                public Started(Surface surface, Size size) {
                    this.surface = surface;
                    this.size = size;
                }

                public final Surface component1() {
                    return this.surface;
                }

                public final Size component2() {
                    return this.size;
                }

                public final Started copy(Surface surface, Size size) {
                    return new Started(surface, size);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Started)) {
                        return false;
                    }
                    Started started = (Started) obj;
                    return Intrinsics.areEqual(this.surface, started.surface) && Intrinsics.areEqual(this.size, started.size);
                }

                public final Size getSize() {
                    return this.size;
                }

                public final Surface getSurface() {
                    return this.surface;
                }

                public final int hashCode() {
                    return this.size.hashCode() + (this.surface.hashCode() * 31);
                }

                public String toString() {
                    return "Started(surface=" + this.surface + ", size=" + this.size + ")";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Stopped implements Active {
                public static final Stopped INSTANCE = new Stopped();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof Stopped);
                }

                public final int hashCode() {
                    return 1533240013;
                }

                public String toString() {
                    return "Stopped";
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Inactive implements Status {
            public static final Inactive INSTANCE = new Inactive();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Inactive);
            }

            public final int hashCode() {
                return -1286532493;
            }

            public String toString() {
                return WifiNetworkModelKt.TYPE_INACTIVE;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$release$1, reason: invalid class name */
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
            return ScreenRecordCameraSurfaceInteractor.this.release(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$startStream$1, reason: invalid class name and case insensitive filesystem */
    final class C15431 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15431 c15431 = new C15431(2, continuation);
            c15431.L$0 = obj;
            return c15431;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15431) create((Status) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Status status = (Status) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(status instanceof Status.Active);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$startStream$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Status.Active.Stopped stopped = Status.Active.Stopped.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(stopped, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$startStream$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = ScreenRecordCameraSurfaceInteractor.this.new AnonymousClass4((Continuation) obj3);
            anonymousClass4.L$0 = (Status.Active) obj;
            anonymousClass4.L$1 = (Status.Active) obj2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Status.Active active = (Status.Active) this.L$0;
            Status.Active active2 = (Status.Active) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (active instanceof Status.Active.Started) {
                    ScreenRecordCameraInteractor screenRecordCameraInteractor = ScreenRecordCameraSurfaceInteractor.this.cameraInteractor;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(active);
                    this.L$1 = active2;
                    this.label = 1;
                    if (screenRecordCameraInteractor.stopStream(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (active2 instanceof Status.Active.Started) {
                Status.Active.Started started = (Status.Active.Started) active2;
                ScreenRecordCameraSurfaceInteractor.this.cameraInteractor.onSurfaceReady(started.getSurface(), started.getSize());
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$startStream$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function3 {
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ScreenRecordCameraSurfaceInteractor.this.new AnonymousClass5((Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenRecordCameraInteractor screenRecordCameraInteractor = ScreenRecordCameraSurfaceInteractor.this.cameraInteractor;
                this.label = 1;
                if (screenRecordCameraInteractor.stopStream(this) == coroutine_suspended) {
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

    public ScreenRecordCameraSurfaceInteractor(CoroutineScope coroutineScope, ScreenRecordCameraInteractor screenRecordCameraInteractor) {
        this.coroutineScope = coroutineScope;
        this.cameraInteractor = screenRecordCameraInteractor;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.screencapture.common.ScreenCaptureReleasable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object release(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$release$1 r0 = (com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$release$1 r0 = new com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$release$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.MutableStateFlow r6 = r5.surfaceStatus
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor$Status$Inactive r2 = com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor.Status.Inactive.INSTANCE
            r6.setValue(r2)
            kotlinx.coroutines.Job r6 = r5.consumingJob
            if (r6 == 0) goto L47
            r0.label = r4
            java.lang.Object r6 = r6.join(r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            r5.consumingJob = r3
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor.release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void startStream(Surface surface, int i, int i2) {
        this.surfaceStatus.setValue(new Status.Active.Started(surface, new Size(i, i2)));
        if (this.consumingJob != null) {
            return;
        }
        Flow flowTakeWhile = FlowKt.takeWhile(this.surfaceStatus, new C15431(2, null));
        ScreenRecordCameraSurfaceInteractor$startStream$$inlined$map$1 screenRecordCameraSurfaceInteractor$startStream$$inlined$map$1 = new ScreenRecordCameraSurfaceInteractor$startStream$$inlined$map$1();
        screenRecordCameraSurfaceInteractor$startStream$$inlined$map$1.$this_unsafeTransform$inlined = flowTakeWhile;
        VarHandle.storeStoreFence();
        this.consumingJob = FlowKt.launchIn(FlowKt.onCompletion(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(FlowKt.onStart(screenRecordCameraSurfaceInteractor$startStream$$inlined$map$1, new AnonymousClass3(2, null)), new AnonymousClass4(null)), new AnonymousClass5(null)), this.coroutineScope);
    }

    public final void stopStream() {
        this.surfaceStatus.setValue(Status.Active.Stopped.INSTANCE);
    }
}
