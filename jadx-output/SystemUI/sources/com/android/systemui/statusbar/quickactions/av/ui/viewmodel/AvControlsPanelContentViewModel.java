package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor;
import com.android.systemui.statusbar.quickactions.av.shared.model.DesktopEffectModel;
import com.android.systemui.statusbar.quickactions.av.shared.model.SensorActivityModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.CameraFramingViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.CameraGlobalSwitchViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.LiveCaptionsViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.MicrophoneGlobalSwitchViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioMicViewModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AvControlsPanelContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(AvControlsPanelContentViewModel.class, "showStudioLookControls", "getShowStudioLookControls()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, AvControlsPanelContentViewModel.class, "showBlurControls", "getShowBlurControls()Z", 0), new PropertyReference1Impl(AvControlsPanelContentViewModel.class, "showCameraFramingButton", "getShowCameraFramingButton()Z", 0), new PropertyReference1Impl(AvControlsPanelContentViewModel.class, "showStudioMicButton", "getShowStudioMicButton()Z", 0), new PropertyReference1Impl(AvControlsPanelContentViewModel.class, "showLiveCaptionsButton", "getShowLiveCaptionsButton()Z", 0)};
    private final AvControlsChipInteractor avControlsChipInteractor;
    private final BlurButtonViewModel.Factory blurButtonViewModelFactory;
    private final CameraFramingViewModel.Factory cameraFramingViewModelFactory;
    private final CameraGlobalSwitchViewModel.Factory cameraGlobalSwitchViewModelFactory;
    private final DesktopEffectInteractor desktopEffectInteractor;
    private final LiveCaptionsViewModel.Factory liveCaptionsViewModelFactory;
    private final MicrophoneGlobalSwitchViewModel.Factory microphoneGlobalSwitchViewModelFactory;
    private final SensorActivityViewModel.Factory sensorActivityViewModelFactory;
    private final Function1 setCurrentPage;
    private final ReadOnlyProperty showBlurControls$delegate;
    private final ReadOnlyProperty showCameraFramingButton$delegate;
    private final ReadOnlyProperty showLiveCaptionsButton$delegate;
    private final ReadOnlyProperty showStudioLookControls$delegate;
    private final ReadOnlyProperty showStudioMicButton$delegate;
    private final StudioLookButtonViewModel.Factory studioLookButtonViewModelFactory;
    private final StudioMicViewModel.Factory studioMicViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AvControlsPanelContentViewModel create(Function1 function1);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Sensor {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Sensor[] $VALUES;
        public static final Sensor CAMERA;
        public static final Sensor MICROPHONE;

        static {
            Sensor sensor = new Sensor("CAMERA", 0);
            CAMERA = sensor;
            Sensor sensor2 = new Sensor("MICROPHONE", 1);
            MICROPHONE = sensor2;
            Sensor[] sensorArr = {sensor, sensor2};
            $VALUES = sensorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sensorArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Sensor valueOf(String str) {
            return (Sensor) Enum.valueOf(Sensor.class, str);
        }

        public static Sensor[] values() {
            return (Sensor[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel$showControl$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ Sensor $sensor;
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Sensor sensor, Continuation continuation) {
            super(3, continuation);
            this.$sensor = sensor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$sensor, (Continuation) obj3);
            anonymousClass3.L$0 = (SensorActivityModel) obj;
            anonymousClass3.Z$0 = zBooleanValue;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            SensorActivityModel sensorActivityModel = (SensorActivityModel) this.L$0;
            boolean z2 = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z2) {
                if (sensorActivityModel instanceof SensorActivityModel.Active) {
                    int iOrdinal = ((SensorActivityModel.Active) sensorActivityModel).getSensors().ordinal();
                    z = true;
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                        } else if (this.$sensor != Sensor.MICROPHONE) {
                        }
                    } else if (this.$sensor != Sensor.CAMERA) {
                    }
                } else if (!(sensorActivityModel instanceof SensorActivityModel.Inactive)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                z = false;
            } else {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvControlsPanelContentViewModel(AvControlsChipInteractor avControlsChipInteractor, DesktopEffectInteractor desktopEffectInteractor, SensorActivityViewModel.Factory factory, CameraGlobalSwitchViewModel.Factory factory2, MicrophoneGlobalSwitchViewModel.Factory factory3, StudioLookButtonViewModel.Factory factory4, BlurButtonViewModel.Factory factory5, StudioMicViewModel.Factory factory6, LiveCaptionsViewModel.Factory factory7, CameraFramingViewModel.Factory factory8, Function1 function1) {
        super(3, null, false);
        final int i = 3;
        final int i2 = 0;
        this.avControlsChipInteractor = avControlsChipInteractor;
        this.desktopEffectInteractor = desktopEffectInteractor;
        this.sensorActivityViewModelFactory = factory;
        this.cameraGlobalSwitchViewModelFactory = factory2;
        this.microphoneGlobalSwitchViewModelFactory = factory3;
        this.studioLookButtonViewModelFactory = factory4;
        this.blurButtonViewModelFactory = factory5;
        this.studioMicViewModelFactory = factory6;
        this.liveCaptionsViewModelFactory = factory7;
        this.cameraFramingViewModelFactory = factory8;
        this.setCurrentPage = function1;
        Sensor sensor = Sensor.CAMERA;
        Flow flowShowControl = showControl(sensor, new Function1() { // from class: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean blurSupported;
                DesktopEffectModel desktopEffectModel = (DesktopEffectModel) obj;
                switch (i2) {
                    case 0:
                        KProperty[] kPropertyArr = AvControlsPanelContentViewModel.$$delegatedProperties;
                        return Boolean.valueOf(desktopEffectModel.getFaceRetouchSupported() || desktopEffectModel.getPortraitRelightSupported());
                    case 1:
                        KProperty[] kPropertyArr2 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getBlurSupported();
                        break;
                    case 2:
                        KProperty[] kPropertyArr3 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getCameraFramingSupported();
                        break;
                    default:
                        KProperty[] kPropertyArr4 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getStudioMicSupported();
                        break;
                }
                return Boolean.valueOf(blurSupported);
            }
        });
        Boolean bool = Boolean.FALSE;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(flowShowControl, (Flow) bool);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.showStudioLookControls$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        final int i3 = 1;
        this.showBlurControls$delegate = hydratedStateOf(showControl(sensor, new Function1() { // from class: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean blurSupported;
                DesktopEffectModel desktopEffectModel = (DesktopEffectModel) obj;
                switch (i3) {
                    case 0:
                        KProperty[] kPropertyArr2 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        return Boolean.valueOf(desktopEffectModel.getFaceRetouchSupported() || desktopEffectModel.getPortraitRelightSupported());
                    case 1:
                        KProperty[] kPropertyArr22 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getBlurSupported();
                        break;
                    case 2:
                        KProperty[] kPropertyArr3 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getCameraFramingSupported();
                        break;
                    default:
                        KProperty[] kPropertyArr4 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getStudioMicSupported();
                        break;
                }
                return Boolean.valueOf(blurSupported);
            }
        }), (Flow) bool).provideDelegate(this, kPropertyArr[1]);
        final int i4 = 2;
        this.showCameraFramingButton$delegate = hydratedStateOf(showControl(sensor, new Function1() { // from class: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean blurSupported;
                DesktopEffectModel desktopEffectModel = (DesktopEffectModel) obj;
                switch (i4) {
                    case 0:
                        KProperty[] kPropertyArr2 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        return Boolean.valueOf(desktopEffectModel.getFaceRetouchSupported() || desktopEffectModel.getPortraitRelightSupported());
                    case 1:
                        KProperty[] kPropertyArr22 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getBlurSupported();
                        break;
                    case 2:
                        KProperty[] kPropertyArr3 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getCameraFramingSupported();
                        break;
                    default:
                        KProperty[] kPropertyArr4 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getStudioMicSupported();
                        break;
                }
                return Boolean.valueOf(blurSupported);
            }
        }), (Flow) bool).provideDelegate(this, kPropertyArr[2]);
        this.showStudioMicButton$delegate = hydratedStateOf(showControl(Sensor.MICROPHONE, new Function1() { // from class: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean blurSupported;
                DesktopEffectModel desktopEffectModel = (DesktopEffectModel) obj;
                switch (i) {
                    case 0:
                        KProperty[] kPropertyArr2 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        return Boolean.valueOf(desktopEffectModel.getFaceRetouchSupported() || desktopEffectModel.getPortraitRelightSupported());
                    case 1:
                        KProperty[] kPropertyArr22 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getBlurSupported();
                        break;
                    case 2:
                        KProperty[] kPropertyArr3 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getCameraFramingSupported();
                        break;
                    default:
                        KProperty[] kPropertyArr4 = AvControlsPanelContentViewModel.$$delegatedProperties;
                        blurSupported = desktopEffectModel.getStudioMicSupported();
                        break;
                }
                return Boolean.valueOf(blurSupported);
            }
        }), (Flow) bool).provideDelegate(this, kPropertyArr[3]);
        StateFlow model = desktopEffectInteractor.getModel();
        AvControlsPanelContentViewModel$special$$inlined$map$1 avControlsPanelContentViewModel$special$$inlined$map$1 = new AvControlsPanelContentViewModel$special$$inlined$map$1(0);
        avControlsPanelContentViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = model;
        VarHandle.storeStoreFence();
        this.showLiveCaptionsButton$delegate = hydratedStateOf((Flow) avControlsPanelContentViewModel$special$$inlined$map$1, (AvControlsPanelContentViewModel$special$$inlined$map$1) bool).provideDelegate(this, kPropertyArr[4]);
    }

    public final AvControlsChipInteractor getAvControlsChipInteractor() {
        return this.avControlsChipInteractor;
    }

    public final BlurButtonViewModel.Factory getBlurButtonViewModelFactory() {
        return this.blurButtonViewModelFactory;
    }

    public final CameraFramingViewModel.Factory getCameraFramingViewModelFactory() {
        return this.cameraFramingViewModelFactory;
    }

    public final CameraGlobalSwitchViewModel.Factory getCameraGlobalSwitchViewModelFactory() {
        return this.cameraGlobalSwitchViewModelFactory;
    }

    public final DesktopEffectInteractor getDesktopEffectInteractor() {
        return this.desktopEffectInteractor;
    }

    public final LiveCaptionsViewModel.Factory getLiveCaptionsViewModelFactory() {
        return this.liveCaptionsViewModelFactory;
    }

    public final MicrophoneGlobalSwitchViewModel.Factory getMicrophoneGlobalSwitchViewModelFactory() {
        return this.microphoneGlobalSwitchViewModelFactory;
    }

    public final SensorActivityViewModel.Factory getSensorActivityViewModelFactory() {
        return this.sensorActivityViewModelFactory;
    }

    public final Function1 getSetCurrentPage() {
        return this.setCurrentPage;
    }

    public final boolean getShowBlurControls() {
        return ((Boolean) this.showBlurControls$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final boolean getShowCameraFramingButton() {
        return ((Boolean) this.showCameraFramingButton$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final boolean getShowLiveCaptionsButton() {
        return ((Boolean) this.showLiveCaptionsButton$delegate.getValue(this, $$delegatedProperties[4])).booleanValue();
    }

    public final boolean getShowStudioLookControls() {
        return ((Boolean) this.showStudioLookControls$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final boolean getShowStudioMicButton() {
        return ((Boolean) this.showStudioMicButton$delegate.getValue(this, $$delegatedProperties[3])).booleanValue();
    }

    public final StudioLookButtonViewModel.Factory getStudioLookButtonViewModelFactory() {
        return this.studioLookButtonViewModelFactory;
    }

    public final StudioMicViewModel.Factory getStudioMicViewModelFactory() {
        return this.studioMicViewModelFactory;
    }

    public final Flow showControl(Sensor sensor, Function1 function1) {
        StateFlow model = this.avControlsChipInteractor.getModel();
        AvControlsPanelContentViewModel$special$$inlined$map$1 avControlsPanelContentViewModel$special$$inlined$map$1 = new AvControlsPanelContentViewModel$special$$inlined$map$1(1);
        avControlsPanelContentViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = model;
        VarHandle.storeStoreFence();
        StateFlow model2 = this.desktopEffectInteractor.getModel();
        AvControlsPanelContentViewModel$showControl$$inlined$map$2 avControlsPanelContentViewModel$showControl$$inlined$map$2 = new AvControlsPanelContentViewModel$showControl$$inlined$map$2();
        avControlsPanelContentViewModel$showControl$$inlined$map$2.$this_unsafeTransform$inlined = model2;
        avControlsPanelContentViewModel$showControl$$inlined$map$2.$isEffectSupported$inlined = function1;
        VarHandle.storeStoreFence();
        return FlowKt.combine(avControlsPanelContentViewModel$special$$inlined$map$1, avControlsPanelContentViewModel$showControl$$inlined$map$2, new AnonymousClass3(sensor, null));
    }
}
