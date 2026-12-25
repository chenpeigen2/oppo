package com.android.systemui.keyguard.ui.viewmodel;

import android.R;
import android.content.Context;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryForegroundViewModel {
    private final Flow color;
    private final Context context;
    private final Flow isShowingAodOrDozing;
    private final Flow padding;
    private final Flow useAodIconVariant;
    private final Flow viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ForegroundIconViewModel {
        public final int padding;
        public final int tint;
        private final DeviceEntryIconView.IconType type;
        public final boolean useAodVariant;

        public ForegroundIconViewModel(DeviceEntryIconView.IconType iconType, boolean z, int i, int i2) {
            this.type = iconType;
            this.useAodVariant = z;
            this.tint = i;
            this.padding = i2;
        }

        public final DeviceEntryIconView.IconType component1() {
            return this.type;
        }

        public final ForegroundIconViewModel copy(DeviceEntryIconView.IconType iconType, boolean z, int i, int i2) {
            return new ForegroundIconViewModel(iconType, z, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForegroundIconViewModel)) {
                return false;
            }
            ForegroundIconViewModel foregroundIconViewModel = (ForegroundIconViewModel) obj;
            return this.type == foregroundIconViewModel.type && this.useAodVariant == foregroundIconViewModel.useAodVariant && this.tint == foregroundIconViewModel.tint && this.padding == foregroundIconViewModel.padding;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getTint() {
            return this.tint;
        }

        public final DeviceEntryIconView.IconType getType() {
            return this.type;
        }

        public final boolean getUseAodVariant() {
            return this.useAodVariant;
        }

        public final int hashCode() {
            return Integer.hashCode(this.padding) + MonoSpline$$ExternalSyntheticOutline0.m(this.tint, ChangeSize$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.useAodVariant), 31);
        }

        public String toString() {
            DeviceEntryIconView.IconType iconType = this.type;
            StringBuilder sb = new StringBuilder("ForegroundIconViewModel(type=");
            sb.append(iconType);
            sb.append(", useAodVariant=");
            sb.append(this.useAodVariant);
            sb.append(", tint=");
            return TimerSpan$$ExternalSyntheticOutline0.m(this.tint, this.padding, ", padding=", ")", sb);
        }
    }

    public DeviceEntryForegroundViewModel(Context context, ConfigurationInteractor configurationInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, DeviceEntryIconViewModel deviceEntryIconViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor) {
        this.context = context;
        this.isShowingAodOrDozing = FlowKt.combine(keyguardTransitionInteractor.getStartedKeyguardTransitionStep(), keyguardTransitionInteractor.transitionValue(KeyguardState.DOZING), new DeviceEntryForegroundViewModel$isShowingAodOrDozing$1(3, null));
        Flow flowTransformLatest = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new DeviceEntryForegroundViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.useAodIconVariant = flowTransformLatest;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(flowTransformLatest, new DeviceEntryForegroundViewModel$special$$inlined$flatMapLatest$2(null, deviceEntryIconViewModel, configurationInteractor, this)));
        this.color = flowDistinctUntilChanged;
        Flow flowTransformLatest2 = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsSupported(), new DeviceEntryForegroundViewModel$special$$inlined$flatMapLatest$3(null, udfpsOverlayInteractor, this, configurationInteractor));
        this.padding = flowTransformLatest2;
        this.viewModel = FlowKt.combine(deviceEntryIconViewModel.getIconType(), flowTransformLatest, flowDistinctUntilChanged, flowTransformLatest2, new DeviceEntryForegroundViewModel$viewModel$1(5, null));
    }

    public static final int access$getColor(DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, boolean z) {
        Context context = deviceEntryForegroundViewModel.context;
        return z ? Utils.getColorAttrDefaultColor(R.attr.textColorPrimary, 0, context) : Utils.getColorAttrDefaultColor(com.android.systemui.R.attr.wallpaperTextColorAccent, 0, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getUdfpsPaddingDebounceDuration() {
        return this.context.getResources().getInteger(com.android.systemui.R.integer.udfps_padding_debounce_duration);
    }

    public final Context getContext() {
        return this.context;
    }

    public final Flow getViewModel() {
        return this.viewModel;
    }
}
