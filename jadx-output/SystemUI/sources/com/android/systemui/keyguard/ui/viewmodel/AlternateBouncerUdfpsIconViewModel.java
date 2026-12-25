package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerUdfpsIconViewModel {
    private final Flow accessibilityDelegateHint;
    private final AccessibilityInteractor accessibilityInteractor;
    private final Flow alpha;
    private final Flow bgAlpha;
    private final Flow bgColor;
    private final Context context;
    private final Flow fgIconColor;
    private final Flow fgIconPadding;
    private final Flow fgViewModel;
    private final Flow iconLocation;
    private final Flow isSupported;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final Flow udfpsSensorBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class IconLocation {
        public final int bottom;
        public final int height;
        public final int left;
        public final int right;
        public final int top;
        public final int width;

        public IconLocation(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
            this.width = i3 - i;
            this.height = i4 - i2;
        }

        public final IconLocation copy(int i, int i2, int i3, int i4) {
            return new IconLocation(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IconLocation)) {
                return false;
            }
            IconLocation iconLocation = (IconLocation) obj;
            return this.left == iconLocation.left && this.top == iconLocation.top && this.right == iconLocation.right && this.bottom == iconLocation.bottom;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            return Integer.hashCode(this.bottom) + MonoSpline$$ExternalSyntheticOutline0.m(this.right, MonoSpline$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31);
        }

        public String toString() {
            return TimerSpan$$ExternalSyntheticOutline0.m(this.right, this.bottom, ", bottom=", ")", FloatList$$ExternalSyntheticOutline0.m("IconLocation(left=", this.left, this.top, ", top=", ", right="));
        }
    }

    public AlternateBouncerUdfpsIconViewModel(Context context, ConfigurationInteractor configurationInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, AlternateBouncerViewModel alternateBouncerViewModel, StatusBarKeyguardViewManager statusBarKeyguardViewManager, AccessibilityInteractor accessibilityInteractor) {
        this.context = context;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.accessibilityInteractor = accessibilityInteractor;
        StateFlow stateFlowIsUdfpsSupported = deviceEntryUdfpsInteractor.isUdfpsSupported();
        this.isSupported = stateFlowIsUdfpsSupported;
        Flow transitionToAlternateBouncerProgress = alternateBouncerViewModel.getTransitionToAlternateBouncerProgress();
        AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1 alternateBouncerUdfpsIconViewModel$special$$inlined$map$1 = new AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1(0);
        alternateBouncerUdfpsIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionToAlternateBouncerProgress;
        VarHandle.storeStoreFence();
        this.alpha = alternateBouncerUdfpsIconViewModel$special$$inlined$map$1;
        StateFlow udfpsOverlayParams = udfpsOverlayInteractor.getUdfpsOverlayParams();
        AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1 alternateBouncerUdfpsIconViewModel$special$$inlined$map$12 = new AlternateBouncerUdfpsIconViewModel$special$$inlined$map$1(2);
        alternateBouncerUdfpsIconViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = udfpsOverlayParams;
        VarHandle.storeStoreFence();
        this.udfpsSensorBounds = FlowKt.distinctUntilChanged(alternateBouncerUdfpsIconViewModel$special$$inlined$map$12);
        this.iconLocation = FlowKt.transformLatest(stateFlowIsUdfpsSupported, new AlternateBouncerUdfpsIconViewModel$special$$inlined$flatMapLatest$1(this, null));
        this.accessibilityDelegateHint = FlowKt.transformLatest(accessibilityInteractor.isEnabled(), new AlternateBouncerUdfpsIconViewModel$special$$inlined$flatMapLatest$2(3, null));
        Flow onAnyConfigurationChange = configurationInteractor.getOnAnyConfigurationChange();
        AlternateBouncerUdfpsIconViewModel$special$$inlined$map$3 alternateBouncerUdfpsIconViewModel$special$$inlined$map$3 = new AlternateBouncerUdfpsIconViewModel$special$$inlined$map$3();
        alternateBouncerUdfpsIconViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = onAnyConfigurationChange;
        alternateBouncerUdfpsIconViewModel$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(alternateBouncerUdfpsIconViewModel$special$$inlined$map$3, new AlternateBouncerUdfpsIconViewModel$fgIconColor$2(this, null));
        this.fgIconColor = flowOnStart;
        Flow iconPadding = udfpsOverlayInteractor.getIconPadding();
        this.fgIconPadding = iconPadding;
        this.fgViewModel = FlowKt.combine(flowOnStart, iconPadding, new AlternateBouncerUdfpsIconViewModel$fgViewModel$1(3, null));
        this.bgColor = deviceEntryBackgroundViewModel.getColor();
        this.bgAlpha = FlowKt.flowOf(Float.valueOf(1.0f));
    }

    public final Flow getAccessibilityDelegateHint() {
        return this.accessibilityDelegateHint;
    }

    public final Flow getAlpha() {
        return this.alpha;
    }

    public final Flow getBgAlpha() {
        return this.bgAlpha;
    }

    public final Flow getBgColor() {
        return this.bgColor;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Flow getFgViewModel() {
        return this.fgViewModel;
    }

    public final Flow getIconLocation() {
        return this.iconLocation;
    }

    public final Flow getUdfpsSensorBounds() {
        return this.udfpsSensorBounds;
    }

    public final void onTapped() {
        this.statusBarKeyguardViewManager.showPrimaryBouncer("AlternateBouncerUdfpsIconViewModel#onTapped", true);
    }
}
