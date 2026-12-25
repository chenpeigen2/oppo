package com.android.systemui.keyguard.ui.binder;

import android.view.ViewGroup;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.OplusRepeatWhenAttachedUnlockEx;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardIndicationAreaViewModel;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.phone.KeyguardIndicationTextView;
import com.android.systemui.util.kotlin.DisposableHandles;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardIndicationAreaBinder {
    private static final String TAG = "KeyguardIndicationAreaBinder";
    public static final KeyguardIndicationAreaBinder INSTANCE = new KeyguardIndicationAreaBinder();
    private static final Lazy repeatWhenAttachedUnlockEx$delegate = LazyKt__LazyJVMKt.lazy(new KeyguardIndicationAreaBinder$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ConfigurationBasedDimensions {
        public final int defaultBurnInPreventionYOffsetPx;
        public final int indicationAreaPaddingPx;
        public final int indicationTextSizePx;

        public ConfigurationBasedDimensions(int i, int i2, int i3) {
            this.defaultBurnInPreventionYOffsetPx = i;
            this.indicationAreaPaddingPx = i2;
            this.indicationTextSizePx = i3;
        }

        public final ConfigurationBasedDimensions copy(int i, int i2, int i3) {
            return new ConfigurationBasedDimensions(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigurationBasedDimensions)) {
                return false;
            }
            ConfigurationBasedDimensions configurationBasedDimensions = (ConfigurationBasedDimensions) obj;
            return this.defaultBurnInPreventionYOffsetPx == configurationBasedDimensions.defaultBurnInPreventionYOffsetPx && this.indicationAreaPaddingPx == configurationBasedDimensions.indicationAreaPaddingPx && this.indicationTextSizePx == configurationBasedDimensions.indicationTextSizePx;
        }

        public final int getDefaultBurnInPreventionYOffsetPx() {
            return this.defaultBurnInPreventionYOffsetPx;
        }

        public final int getIndicationAreaPaddingPx() {
            return this.indicationAreaPaddingPx;
        }

        public final int getIndicationTextSizePx() {
            return this.indicationTextSizePx;
        }

        public final int hashCode() {
            return Integer.hashCode(this.indicationTextSizePx) + MonoSpline$$ExternalSyntheticOutline0.m(this.indicationAreaPaddingPx, Integer.hashCode(this.defaultBurnInPreventionYOffsetPx) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.indicationTextSizePx, ")", FloatList$$ExternalSyntheticOutline0.m("ConfigurationBasedDimensions(defaultBurnInPreventionYOffsetPx=", this.defaultBurnInPreventionYOffsetPx, this.indicationAreaPaddingPx, ", indicationAreaPaddingPx=", ", indicationTextSizePx="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements DisposableHandle {
        public /* synthetic */ KeyguardIndicationController $indicationController;
        public /* synthetic */ ViewGroup $previous;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            ViewGroup viewGroup = this.$previous;
            if (viewGroup != null) {
                this.$indicationController.setIndicationArea(viewGroup);
            }
        }
    }

    public static final DisposableHandle bind(ViewGroup viewGroup, KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, KeyguardIndicationController keyguardIndicationController) {
        DisposableHandles disposableHandles = new DisposableHandles();
        ViewGroup indicationArea = keyguardIndicationController.getIndicationArea();
        keyguardIndicationController.setIndicationArea(viewGroup);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$previous = indicationArea;
        anonymousClass1.$indicationController = keyguardIndicationController;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass1);
        KeyguardIndicationTextView keyguardIndicationTextView = (KeyguardIndicationTextView) viewGroup.findViewById(R.id.keyguard_indication_text);
        KeyguardIndicationTextView keyguardIndicationTextView2 = (KeyguardIndicationTextView) viewGroup.findViewById(R.id.keyguard_indication_text_bottom);
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        KeyguardIndicationAreaBinder keyguardIndicationAreaBinder = INSTANCE;
        keyguardIndicationAreaBinder.getClass();
        keyguardIndicationAreaBinder.getRepeatWhenAttachedUnlockEx().repeatWhenAttachedUnlock(viewGroup, false, Dispatchers.getMain().getImmediate(), new KeyguardIndicationAreaBinder$bind$disposableHandle$1(keyguardIndicationAreaViewModel, viewGroup, StateFlowKt.MutableStateFlow(new ConfigurationBasedDimensions(viewGroup.getResources().getDimensionPixelOffset(R.dimen.default_burn_in_prevention_offset), viewGroup.getResources().getDimensionPixelOffset(R.dimen.keyguard_indication_area_padding), viewGroup.getResources().getDimensionPixelSize(R.dimen.kgd_indication_text_size))), keyguardIndicationTextView, keyguardIndicationTextView2, keyguardIndicationController, null));
        return disposableHandles;
    }

    private final OplusRepeatWhenAttachedUnlockEx getRepeatWhenAttachedUnlockEx() {
        return (OplusRepeatWhenAttachedUnlockEx) repeatWhenAttachedUnlockEx$delegate.getValue();
    }
}
