package com.android.systemui.screencapture.record.camera.ui.viewmodel;

import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.SystemProperties;
import android.util.Size;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DefaultTransformableState$transformScope$1;
import androidx.compose.foundation.gestures.TransformScope;
import androidx.compose.foundation.gestures.TransformableState;
import androidx.compose.foundation.gestures.TransformableStateKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.record.camera.data.model.StreamConfiguration;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenCaptureCameraTransformationInteractor;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor;
import com.android.systemui.screencapture.record.shared.model.ScreenRecordEvent;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import com.android.systemui.ui.geometry.OffsetExtKt;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCameraTransformationViewModel extends HydratedActivatable {
    public static final Companion Companion = new Companion();
    private static final String SHOW_SELFIE_TOUCH_BOUNDS_PROPERTY = "debug.sysui.screen_record_show_selfie_touch_bounds";
    private final State cameraSubjectBounds$delegate;
    private final MutableState safeGestureBounds$delegate;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    public final boolean shouldShowTouchBounds;
    private final State subjectSize$delegate;
    private final MutableState surfaceScreenBounds$delegate;
    private final State surfaceToScreenMatrix$delegate;
    private final State surfaceTransformation$delegate;
    private final State touchableRegion$delegate;
    private final State transformableByTouchAnywhere$delegate;
    private final TransformableState transformableState;
    private final ScreenCaptureCameraTransformationInteractor transformationInteractor;
    private final MutableState uiBounds$delegate;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getSHOW_SELFIE_TOUCH_BOUNDS_PROPERTY$annotations() {
        }

        public final String getSHOW_SELFIE_TOUCH_BOUNDS_PROPERTY() {
            return ScreenCaptureCameraTransformationViewModel.SHOW_SELFIE_TOUCH_BOUNDS_PROPERTY;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ScreenCaptureCameraTransformationViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03992 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ ScreenCaptureCameraTransformationViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03992(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenCaptureCameraTransformationViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03992 c03992 = new C03992(this.this$0, continuation);
                c03992.Z$0 = ((Boolean) obj).booleanValue();
                return c03992;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C03992) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.transformationInteractor.setTransforming(z);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function3 {
            /* synthetic */ boolean Z$0;
            /* synthetic */ boolean Z$1;
            int label;
            final /* synthetic */ ScreenCaptureCameraTransformationViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel, Continuation continuation) {
                super(3, continuation);
                this.this$0 = screenCaptureCameraTransformationViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, (Continuation) obj3);
                anonymousClass3.Z$0 = zBooleanValue;
                anonymousClass3.Z$1 = zBooleanValue2;
                return anonymousClass3.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                boolean z2 = this.Z$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (z && !z2) {
                    boolean zIsRecording = ((ScreenRecordingStatus) this.this$0.screenRecordingServiceInteractor.getStatus().getValue()).isRecording();
                    ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel = this.this$0;
                    if (zIsRecording) {
                        screenCaptureCameraTransformationViewModel.uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_SURFACE_ADJUSTED_MID_RECORDING);
                    } else {
                        screenCaptureCameraTransformationViewModel.uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_SURFACE_ADJUSTED_PRE_RECORDING);
                    }
                }
                return Boxing.boxBoolean(false);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel$onActivated$2$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ ScreenCaptureCameraTransformationViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel$onActivated$2$6$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass1) create((TransformScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    TransformScope transformScope = (TransformScope) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Offset.Companion companion = Offset.Companion;
                    long jM2843getZeroF1C5BW0 = companion.m2843getZeroF1C5BW0();
                    DefaultTransformableState$transformScope$1 defaultTransformableState$transformScope$1 = (DefaultTransformableState$transformScope$1) transformScope;
                    defaultTransformableState$transformScope$1.getClass();
                    defaultTransformableState$transformScope$1.m258transformByWithCentroidIEwrmTk(companion.m2842getUnspecifiedF1C5BW0(), 1.0f, jM2843getZeroF1C5BW0, 0.0f);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel, Continuation continuation) {
                super(3, continuation);
                this.this$0 = screenCaptureCameraTransformationViewModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.this$0, (Continuation) obj3);
                anonymousClass6.L$0 = (Rect) obj;
                anonymousClass6.L$1 = (Rect) obj2;
                return anonymousClass6.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Rect rect = (Rect) this.L$0;
                Rect rect2 = (Rect) this.L$1;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!rect.isEmpty() && !rect2.isEmpty()) {
                        TransformableState transformableState = this.this$0.getTransformableState();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(rect);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(rect2);
                        this.label = 1;
                        if (transformableState.transform(MutatePriority.Default, anonymousClass1, this) == coroutine_suspended) {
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
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ScreenCaptureCameraTransformationViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel = ScreenCaptureCameraTransformationViewModel.this;
            ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4 screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4 = new ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4(1);
            screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4.f$0 = screenCaptureCameraTransformationViewModel;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(FlowKt.onEach(SnapshotStateKt.snapshotFlow(screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4), new C03992(ScreenCaptureCameraTransformationViewModel.this, null)), new AnonymousClass3(ScreenCaptureCameraTransformationViewModel.this, null)), coroutineScope);
            ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel2 = ScreenCaptureCameraTransformationViewModel.this;
            ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4 screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda42 = new ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4(2);
            screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda42.f$0 = screenCaptureCameraTransformationViewModel2;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda42);
            ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel3 = ScreenCaptureCameraTransformationViewModel.this;
            ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4 screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda43 = new ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4(3);
            screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda43.f$0 = screenCaptureCameraTransformationViewModel3;
            VarHandle.storeStoreFence();
            return FlowKt.launchIn(FlowKt.combine(flowSnapshotFlow, SnapshotStateKt.snapshotFlow(screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda43), new AnonymousClass6(ScreenCaptureCameraTransformationViewModel.this, null)), coroutineScope);
        }
    }

    /* renamed from: $r8$lambda$V5lwEOqQIQ966jSp3-Sp5fPFUTk, reason: not valid java name */
    public static Region m6591$r8$lambda$V5lwEOqQIQ966jSp3Sp5fPFUTk(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel) {
        Path Path;
        Region region = new Region();
        if (screenCaptureCameraTransformationViewModel.getTransformableByTouchAnywhere()) {
            region.set(screenCaptureCameraTransformationViewModel.getUiBounds());
            return region;
        }
        Path Path2 = AndroidPath_androidKt.Path();
        Path cameraSubjectBounds = screenCaptureCameraTransformationViewModel.getCameraSubjectBounds();
        if (cameraSubjectBounds == null) {
            Rect surfaceScreenBounds = screenCaptureCameraTransformationViewModel.getSurfaceScreenBounds();
            Path = AndroidPath_androidKt.Path();
            Path.addRect(surfaceScreenBounds, Path.Direction.Clockwise);
        } else {
            Path = cameraSubjectBounds;
        }
        screenCaptureCameraTransformationViewModel.transformCameraSubjectBounds(Path, Path2, screenCaptureCameraTransformationViewModel.getCameraSubjectBounds() != null, screenCaptureCameraTransformationViewModel.getOffsetX(), screenCaptureCameraTransformationViewModel.getOffsetY(), screenCaptureCameraTransformationViewModel.getScale(), screenCaptureCameraTransformationViewModel.getRotation());
        if (Path2 instanceof AndroidPath) {
            region.setPath(((AndroidPath) Path2).getInternalPath(), screenCaptureCameraTransformationViewModel.getUiBounds());
            return region;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Unable to obtain android.graphics.Path");
        return null;
    }

    public static Unit $r8$lambda$aX8Naea32Av26VMBXZ0so35J2C8(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel, float f, Offset offset, float f2) {
        Path Path = AndroidPath_androidKt.Path();
        Rect surfaceScreenBounds = screenCaptureCameraTransformationViewModel.getSurfaceScreenBounds();
        Path Path2 = AndroidPath_androidKt.Path();
        Path2.addRect(surfaceScreenBounds, Path.Direction.Clockwise);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.packedValue >> 32)) + screenCaptureCameraTransformationViewModel.getOffsetX();
        float offsetY = screenCaptureCameraTransformationViewModel.getOffsetY();
        long j = offset.packedValue;
        int i = (int) (j & 4294967295L);
        screenCaptureCameraTransformationViewModel.transformCameraSubjectBounds(Path2, Path, false, fIntBitsToFloat, Float.intBitsToFloat(i) + offsetY, screenCaptureCameraTransformationViewModel.getScale() * f, screenCaptureCameraTransformationViewModel.getRotation() + f2);
        long jM2851getCenterF1C5BW0 = Path.getBounds().m2851getCenterF1C5BW0();
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(OffsetExtKt.m6886coerceIn3MmeM6k(jM2851getCenterF1C5BW0, screenCaptureCameraTransformationViewModel.getSafeGestureBounds()), jM2851getCenterF1C5BW0);
        screenCaptureCameraTransformationViewModel.setScale(screenCaptureCameraTransformationViewModel.getScale() * f);
        screenCaptureCameraTransformationViewModel.setRotation(screenCaptureCameraTransformationViewModel.getRotation() + f2);
        if (screenCaptureCameraTransformationViewModel.getTransformableByTouchAnywhere()) {
            screenCaptureCameraTransformationViewModel.setOffsetX(Float.intBitsToFloat((int) (j >> 32)) + screenCaptureCameraTransformationViewModel.getOffsetX());
            screenCaptureCameraTransformationViewModel.setOffsetY(Float.intBitsToFloat(i) + screenCaptureCameraTransformationViewModel.getOffsetY());
        } else {
            int i2 = (int) (j >> 32);
            double rotation = screenCaptureCameraTransformationViewModel.getRotation() * 0.017453292f;
            float fIntBitsToFloat2 = (Float.intBitsToFloat(i2) * ((float) Math.cos(rotation))) - (Float.intBitsToFloat(i) * ((float) Math.sin(rotation)));
            float fIntBitsToFloat3 = (Float.intBitsToFloat(i) * ((float) Math.cos(rotation))) + (Float.intBitsToFloat(i2) * ((float) Math.sin(rotation)));
            long jM2836timestuRUvjQ = Offset.m2836timestuRUvjQ(screenCaptureCameraTransformationViewModel.getScale(), (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L));
            screenCaptureCameraTransformationViewModel.setOffsetX(Float.intBitsToFloat((int) (jM2836timestuRUvjQ >> 32)) + screenCaptureCameraTransformationViewModel.getOffsetX());
            screenCaptureCameraTransformationViewModel.setOffsetY(Float.intBitsToFloat((int) (jM2836timestuRUvjQ & 4294967295L)) + screenCaptureCameraTransformationViewModel.getOffsetY());
        }
        screenCaptureCameraTransformationViewModel.setOffsetX(Float.intBitsToFloat((int) (jM2834minusMKHz9U >> 32)) + screenCaptureCameraTransformationViewModel.getOffsetX());
        screenCaptureCameraTransformationViewModel.setOffsetY(Float.intBitsToFloat((int) (jM2834minusMKHz9U & 4294967295L)) + screenCaptureCameraTransformationViewModel.getOffsetY());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScreenCaptureCameraTransformationViewModel(ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenRecordCameraInteractor screenRecordCameraInteractor, ScreenCaptureCameraTransformationInteractor screenCaptureCameraTransformationInteractor, UiEventLogger uiEventLogger) {
        super(3, null, false);
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.transformationInteractor = screenCaptureCameraTransformationInteractor;
        this.uiEventLogger = uiEventLogger;
        final int i = 1;
        this.shouldShowTouchBounds = Build.IS_DEBUGGABLE && SystemProperties.getBoolean(SHOW_SELFIE_TOUCH_BOUNDS_PROPERTY, false);
        StateFlow status = screenRecordingServiceInteractor.getStatus();
        final Object[] objArr4 = objArr3 == true ? 1 : 0;
        this.transformableByTouchAnywhere$delegate = mapHydrate(status, "ScreenCaptureCameraTransformationViewModel#transformableByTouchAnywhere", new Function1() { // from class: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Size outputStreamSize;
                android.graphics.Path boundaryPath;
                switch (objArr4) {
                    case 0:
                        return Boolean.valueOf(!((ScreenRecordingStatus) obj).isRecording());
                    case 1:
                        StreamConfiguration streamConfiguration = (StreamConfiguration) obj;
                        return (streamConfiguration == null || (outputStreamSize = streamConfiguration.getOutputStreamSize()) == null) ? new Size(0, 0) : outputStreamSize;
                    default:
                        Region region = (Region) obj;
                        if (region == null || (boundaryPath = region.getBoundaryPath()) == null) {
                            return null;
                        }
                        return AndroidPath_androidKt.asComposePath(boundaryPath);
                }
            }
        });
        this.subjectSize$delegate = mapHydrate(screenRecordCameraInteractor.getStreamConfiguration(), "ScreenCaptureCameraTransformationViewModel#transformableByTouchAnywhere", new Function1() { // from class: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Size outputStreamSize;
                android.graphics.Path boundaryPath;
                switch (i) {
                    case 0:
                        return Boolean.valueOf(!((ScreenRecordingStatus) obj).isRecording());
                    case 1:
                        StreamConfiguration streamConfiguration = (StreamConfiguration) obj;
                        return (streamConfiguration == null || (outputStreamSize = streamConfiguration.getOutputStreamSize()) == null) ? new Size(0, 0) : outputStreamSize;
                    default:
                        Region region = (Region) obj;
                        if (region == null || (boundaryPath = region.getBoundaryPath()) == null) {
                            return null;
                        }
                        return AndroidPath_androidKt.asComposePath(boundaryPath);
                }
            }
        });
        Rect.Companion companion = Rect.Companion;
        this.surfaceScreenBounds$delegate = SnapshotStateKt.mutableStateOf(companion.getZero(), SnapshotStateKt.structuralEqualityPolicy());
        ScreenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2 screenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2 = new ScreenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2(objArr2 == true ? 1 : 0);
        screenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.surfaceToScreenMatrix$delegate = SnapshotStateKt.derivedStateOf(screenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2);
        this.uiBounds$delegate = SnapshotStateKt.mutableStateOf(new Region(), SnapshotStateKt.structuralEqualityPolicy());
        this.safeGestureBounds$delegate = SnapshotStateKt.mutableStateOf(companion.getZero(), SnapshotStateKt.structuralEqualityPolicy());
        final int i2 = 2;
        this.cameraSubjectBounds$delegate = mapHydrate(screenRecordCameraInteractor.getCameraSubjectBounds(), "ScreenCaptureCameraTransformationViewModel#cameraSubjectBounds", new Function1() { // from class: com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Size outputStreamSize;
                android.graphics.Path boundaryPath;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(!((ScreenRecordingStatus) obj).isRecording());
                    case 1:
                        StreamConfiguration streamConfiguration = (StreamConfiguration) obj;
                        return (streamConfiguration == null || (outputStreamSize = streamConfiguration.getOutputStreamSize()) == null) ? new Size(0, 0) : outputStreamSize;
                    default:
                        Region region = (Region) obj;
                        if (region == null || (boundaryPath = region.getBoundaryPath()) == null) {
                            return null;
                        }
                        return AndroidPath_androidKt.asComposePath(boundaryPath);
                }
            }
        });
        ScreenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2 screenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$22 = new ScreenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2(i);
        screenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$22.this$0 = this;
        VarHandle.storeStoreFence();
        this.surfaceTransformation$delegate = SnapshotStateKt.derivedStateOf(screenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$22);
        ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda3 screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda3 = new ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda3();
        screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.transformableState = TransformableStateKt.TransformableState(screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda3);
        ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4 screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4 = new ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4(objArr == true ? 1 : 0);
        screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.touchableRegion$delegate = SnapshotStateKt.derivedStateOf(screenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4);
    }

    private final Path getCameraSubjectBounds() {
        return (Path) this.cameraSubjectBounds$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getSafeGestureBounds() {
        return (Rect) this.safeGestureBounds$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Size getSubjectSize() {
        return (Size) this.subjectSize$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getSurfaceScreenBounds() {
        return (Rect) this.surfaceScreenBounds$delegate.getValue();
    }

    /* renamed from: getSurfaceToScreenMatrix-sQKQjiQ, reason: not valid java name */
    private final float[] m6592getSurfaceToScreenMatrixsQKQjiQ() {
        return ((Matrix) this.surfaceToScreenMatrix$delegate.getValue()).m3105unboximpl();
    }

    private final Region getUiBounds() {
        return (Region) this.uiBounds$delegate.getValue();
    }

    private final void setOffsetX(float f) {
        this.transformationInteractor.setOffsetX(f);
    }

    private final void setOffsetY(float f) {
        this.transformationInteractor.setOffsetY(f);
    }

    private final void setRotation(float f) {
        this.transformationInteractor.setRotation(f);
    }

    private final void setSafeGestureBounds(Rect rect) {
        this.safeGestureBounds$delegate.setValue(rect);
    }

    private final void setScale(float f) {
        this.transformationInteractor.setScale(f);
    }

    private final void setSurfaceScreenBounds(Rect rect) {
        this.surfaceScreenBounds$delegate.setValue(rect);
    }

    private final void setUiBounds(Region region) {
        this.uiBounds$delegate.setValue(region);
    }

    public final float getOffsetX() {
        return this.transformationInteractor.getOffsetX();
    }

    public final float getOffsetY() {
        return this.transformationInteractor.getOffsetY();
    }

    public final float getRotation() {
        return this.transformationInteractor.getRotation();
    }

    public final float getScale() {
        return this.transformationInteractor.getScale();
    }

    public final boolean getShouldShowTouchBounds() {
        return this.shouldShowTouchBounds;
    }

    /* renamed from: getSurfaceTransformation-sQKQjiQ, reason: not valid java name */
    public final float[] m6593getSurfaceTransformationsQKQjiQ() {
        return ((Matrix) this.surfaceTransformation$delegate.getValue()).m3105unboximpl();
    }

    public final Region getTouchableRegion() {
        return (Region) this.touchableRegion$delegate.getValue();
    }

    public final boolean getTransformableByTouchAnywhere() {
        return ((Boolean) this.transformableByTouchAnywhere$delegate.getValue()).booleanValue();
    }

    public final TransformableState getTransformableState() {
        return this.transformableState;
    }

    public final State mapHydrate(StateFlow stateFlow, String str, Function1 function1) {
        ScreenCaptureCameraTransformationViewModel$mapHydrate$$inlined$map$1 screenCaptureCameraTransformationViewModel$mapHydrate$$inlined$map$1 = new ScreenCaptureCameraTransformationViewModel$mapHydrate$$inlined$map$1();
        screenCaptureCameraTransformationViewModel$mapHydrate$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        screenCaptureCameraTransformationViewModel$mapHydrate$$inlined$map$1.$callee$inlined = function1;
        VarHandle.storeStoreFence();
        return hydratedStateOf(screenCaptureCameraTransformationViewModel$mapHydrate$$inlined$map$1, str, function1.invoke(stateFlow.getValue()));
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onSurfaceScreenBoundsUpdated(Rect rect) {
        setSurfaceScreenBounds(rect);
    }

    public final void onUiBoundsChanged(Rect rect, Rect rect2) {
        RectF androidRectF = RectHelper_androidKt.toAndroidRectF(rect);
        android.graphics.Rect rect3 = new android.graphics.Rect();
        androidRectF.roundOut(rect3);
        setUiBounds(new Region(rect3));
        setSafeGestureBounds(rect2);
    }

    public final void transformCameraSubjectBounds(Path path, Path path2, boolean z, float f, float f2, float f3, float f4) {
        AndroidPath androidPath = (AndroidPath) path2;
        androidPath.reset();
        androidPath.mo2923addPathUv8p0NA(path, Offset.Companion.m2843getZeroF1C5BW0());
        if (z) {
            androidPath.mo2927transform58bKbWc(m6592getSurfaceToScreenMatrixsQKQjiQ());
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (getSurfaceScreenBounds().m2851getCenterF1C5BW0() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (getSurfaceScreenBounds().m2851getCenterF1C5BW0() & 4294967295L));
        float[] fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        Matrix.m3097resetToPivotedTransformimpl$default(fArrM3091constructorimpl, fIntBitsToFloat, fIntBitsToFloat2, f, f2, 0.0f, 0.0f, f4, f3, f3, 1136);
        androidPath.mo2927transform58bKbWc(fArrM3091constructorimpl);
    }
}
