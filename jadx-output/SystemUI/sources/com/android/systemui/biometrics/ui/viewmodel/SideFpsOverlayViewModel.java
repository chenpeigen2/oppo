package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import com.android.systemui.biometrics.domain.interactor.SideFpsSensorInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SideFpsOverlayViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SideFpsOverlayViewModel";
    private final MutableStateFlow _lottieBounds;
    private final Context applicationContext;
    private final StateFlow displayRotation;
    private final Flow indicatorAsset;
    private final Flow lottieCallbacks;
    private final Flow overlayViewParams;
    private final Flow overlayViewProperties;
    private final Flow overlayViewRotation;
    private final Flow sensorLocation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OverlayViewProperties {
        public final int indicatorAsset;
        public final float overlayViewRotation;

        public OverlayViewProperties(float f, int i) {
            this.indicatorAsset = i;
            this.overlayViewRotation = f;
        }

        public final OverlayViewProperties copy(int i, float f) {
            return new OverlayViewProperties(f, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OverlayViewProperties)) {
                return false;
            }
            OverlayViewProperties overlayViewProperties = (OverlayViewProperties) obj;
            return this.indicatorAsset == overlayViewProperties.indicatorAsset && Float.compare(this.overlayViewRotation, overlayViewProperties.overlayViewRotation) == 0;
        }

        public final int getIndicatorAsset() {
            return this.indicatorAsset;
        }

        public final float getOverlayViewRotation() {
            return this.overlayViewRotation;
        }

        public final int hashCode() {
            return Float.hashCode(this.overlayViewRotation) + (Integer.hashCode(this.indicatorAsset) * 31);
        }

        public String toString() {
            return "OverlayViewProperties(indicatorAsset=" + this.indicatorAsset + ", overlayViewRotation=" + this.overlayViewRotation + ")";
        }
    }

    public SideFpsOverlayViewModel(Context context, DeviceEntrySideFpsOverlayInteractor deviceEntrySideFpsOverlayInteractor, DisplayStateInteractor displayStateInteractor, SideFpsSensorInteractor sideFpsSensorInteractor) {
        this.applicationContext = context;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._lottieBounds = MutableStateFlow;
        StateFlow currentRotation = displayStateInteractor.getCurrentRotation();
        this.displayRotation = currentRotation;
        Flow sensorLocation = sideFpsSensorInteractor.getSensorLocation();
        this.sensorLocation = sensorLocation;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(currentRotation, sensorLocation, new SideFpsOverlayViewModel$indicatorAsset$1(3, null)));
        this.indicatorAsset = flowDistinctUntilChanged;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.combine(currentRotation, sensorLocation, new SideFpsOverlayViewModel$overlayViewRotation$1(3, null)));
        this.overlayViewRotation = flowDistinctUntilChanged2;
        this.overlayViewProperties = FlowKt.combine(flowDistinctUntilChanged, flowDistinctUntilChanged2, new SideFpsOverlayViewModel$overlayViewProperties$1(3, null));
        this.overlayViewParams = FlowKt.combine(MutableStateFlow, sensorLocation, currentRotation, new SideFpsOverlayViewModel$overlayViewParams$1(this, null));
        this.lottieCallbacks = FlowKt.combine(MutableStateFlow, deviceEntrySideFpsOverlayInteractor.getShowIndicatorForDeviceEntry(), new SideFpsOverlayViewModel$lottieCallbacks$1(this, null));
    }

    public final WindowManager.LayoutParams getDefaultOverlayViewParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2024, 16777512, -3);
        layoutParams.setTitle(TAG);
        layoutParams.setFitInsetsTypes(0);
        layoutParams.gravity = 51;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.privateFlags = 536870976;
        return layoutParams;
    }

    public final Flow getLottieCallbacks() {
        return this.lottieCallbacks;
    }

    public final Flow getOverlayViewParams() {
        return this.overlayViewParams;
    }

    public final Flow getOverlayViewProperties() {
        return this.overlayViewProperties;
    }

    public final void setLottieBounds(Rect rect) {
        this._lottieBounds.setValue(rect);
    }
}
