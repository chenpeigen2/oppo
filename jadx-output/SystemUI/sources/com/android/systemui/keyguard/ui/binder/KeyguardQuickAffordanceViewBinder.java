package com.android.systemui.keyguard.ui.binder;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Animatable2;
import android.util.Size;
import android.view.View;
import android.widget.ImageView;
import com.android.keyguard.logging.KeyguardQuickAffordancesLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardQuickAffordanceViewBinder {
    private final String TAG = "KeyguardQuickAffordanceViewBinder";
    private final FalsingManager falsingManager;
    private final KeyguardQuickAffordanceHapticViewModel.Factory hapticsViewModelFactory;
    private final KeyguardQuickAffordancesLogger logger;
    private final MSDLPlayer msdlPlayer;
    private final VibratorHelper vibratorHelper;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface Binding {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ConfigurationBasedDimensions {
        private final Size buttonSizePx;

        public ConfigurationBasedDimensions(Size size) {
            this.buttonSizePx = size;
        }

        public final Size component1() {
            return this.buttonSizePx;
        }

        public final ConfigurationBasedDimensions copy(Size size) {
            return new ConfigurationBasedDimensions(size);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConfigurationBasedDimensions) && Intrinsics.areEqual(this.buttonSizePx, ((ConfigurationBasedDimensions) obj).buttonSizePx);
        }

        public final Size getButtonSizePx() {
            return this.buttonSizePx;
        }

        public final int hashCode() {
            return this.buttonSizePx.hashCode();
        }

        public String toString() {
            return "ConfigurationBasedDimensions(buttonSizePx=" + this.buttonSizePx + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OnClickListener implements View.OnClickListener {
        private final FalsingManager falsingManager;
        private final KeyguardQuickAffordanceViewModel viewModel;

        public OnClickListener(KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, FalsingManager falsingManager) {
            this.viewModel = keyguardQuickAffordanceViewModel;
            this.falsingManager = falsingManager;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.falsingManager.isFalseTap(1) || this.viewModel.getConfigKey() == null) {
                return;
            }
            this.viewModel.getOnClicked().invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(this.viewModel.getConfigKey(), Expandable.Companion.fromView(view), this.viewModel.getSlotId(), this.viewModel.getExtendAction()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OnLongClickListener implements View.OnLongClickListener {
        private final FalsingManager falsingManager;
        private final KeyguardQuickAffordanceHapticViewModel hapticsViewModel;
        private final KeyguardQuickAffordanceOnTouchListener onTouchListener;
        private final KeyguardQuickAffordanceViewModel viewModel;

        public OnLongClickListener(FalsingManager falsingManager, KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, KeyguardQuickAffordanceOnTouchListener keyguardQuickAffordanceOnTouchListener) {
            this.falsingManager = falsingManager;
            this.viewModel = keyguardQuickAffordanceViewModel;
            this.hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
            this.onTouchListener = keyguardQuickAffordanceOnTouchListener;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            FalsingManager falsingManager = this.falsingManager;
            if (falsingManager != null && falsingManager.isFalseLongTap(2)) {
                return true;
            }
            if (this.viewModel.getConfigKey() != null) {
                KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel = this.hapticsViewModel;
                KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = this.viewModel;
                boolean z = keyguardQuickAffordanceViewModel.isActivated;
                keyguardQuickAffordanceHapticViewModel.longPressed = true;
                keyguardQuickAffordanceViewModel.getOnClicked().invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(this.viewModel.getConfigKey(), Expandable.Companion.fromView(view), this.viewModel.getSlotId(), this.viewModel.getExtendAction()));
            }
            this.onTouchListener.cancel();
            return true;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClickUseDefaultHapticFeedback(View view) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder$bind$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Binding {
        public /* synthetic */ DisposableHandle $disposableHandle;
        public /* synthetic */ LaunchableImageView $view;

        public final void destroy() {
            this.$view.setOnApplyWindowInsetsListener(null);
            this.$disposableHandle.dispose();
        }
    }

    public KeyguardQuickAffordanceViewBinder(FalsingManager falsingManager, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, KeyguardQuickAffordancesLogger keyguardQuickAffordancesLogger, KeyguardQuickAffordanceHapticViewModel.Factory factory, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        this.falsingManager = falsingManager;
        this.vibratorHelper = vibratorHelper;
        this.msdlPlayer = mSDLPlayer;
        this.logger = keyguardQuickAffordancesLogger;
        this.hapticsViewModelFactory = factory;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
    }

    public static final void access$updateButton(KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder, ImageView imageView, KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Function1 function1) throws Resources.NotFoundException {
        ColorStateList colorStateListValueOf;
        keyguardQuickAffordanceViewBinder.getClass();
        boolean z = keyguardQuickAffordanceViewModel.isActivated;
        boolean z2 = keyguardQuickAffordanceViewModel.isClickable;
        boolean z3 = keyguardQuickAffordanceViewModel.isSelected;
        keyguardQuickAffordanceHapticViewModel.updateActivatedHistory(z);
        keyguardQuickAffordanceViewBinder.logger.logUpdate(keyguardQuickAffordanceViewModel);
        if (!keyguardQuickAffordanceViewModel.isVisible) {
            imageView.setVisibility(4);
            return;
        }
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
        }
        IconViewBinder.INSTANCE.bind(keyguardQuickAffordanceViewModel.getIcon(), imageView);
        Object drawable = imageView.getDrawable();
        Animatable2 animatable2 = drawable instanceof Animatable2 ? (Animatable2) drawable : null;
        if (animatable2 != null) {
            Icon icon = keyguardQuickAffordanceViewModel.getIcon();
            Icon.Resource resource = icon instanceof Icon.Resource ? (Icon.Resource) icon : null;
            if (resource != null) {
                Object resId = resource.getResId();
                resId.getClass();
                animatable2.start();
                if (Intrinsics.areEqual(imageView.getTag(), resId)) {
                    animatable2.stop();
                } else {
                    imageView.setTag(resId);
                }
            }
        }
        imageView.setActivated(z);
        imageView.getDrawable().setTint(imageView.getContext().getColor(z ? R.color.primary_text_disable_only_holo_dark : R.color.primary_text_holo_light));
        ((Boolean) keyguardQuickAffordanceViewBinder.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).getClass();
        if (z3) {
            colorStateListValueOf = null;
        } else {
            colorStateListValueOf = ColorStateList.valueOf(imageView.getContext().getColor(z ? R.color.profile_badge_3_dark : R.color.safe_mode_text));
        }
        imageView.setBackgroundTintList(colorStateListValueOf);
        imageView.animate().scaleX(z3 ? 1.23f : 1.0f).scaleY(z3 ? 1.23f : 1.0f).start();
        imageView.setClickable(z2);
        if (!z2) {
            imageView.setOnLongClickListener(null);
            imageView.setOnClickListener(null);
            imageView.setOnTouchListener(null);
        } else if (keyguardQuickAffordanceViewModel.getUseLongPress()) {
            KeyguardQuickAffordanceOnTouchListener keyguardQuickAffordanceOnTouchListener = new KeyguardQuickAffordanceOnTouchListener(imageView, keyguardQuickAffordanceViewModel, function1, keyguardQuickAffordanceViewBinder.vibratorHelper, keyguardQuickAffordanceViewBinder.falsingManager);
            imageView.setOnTouchListener(keyguardQuickAffordanceOnTouchListener);
            KeyguardQuickAffordanceViewBinder$updateButton$2 keyguardQuickAffordanceViewBinder$updateButton$2 = new KeyguardQuickAffordanceViewBinder$updateButton$2();
            keyguardQuickAffordanceViewBinder$updateButton$2.$messageDisplayer = function1;
            keyguardQuickAffordanceViewBinder$updateButton$2.$view = imageView;
            keyguardQuickAffordanceViewBinder$updateButton$2.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
            keyguardQuickAffordanceViewBinder$updateButton$2.this$0 = keyguardQuickAffordanceViewBinder;
            keyguardQuickAffordanceViewBinder$updateButton$2.$viewModel = keyguardQuickAffordanceViewModel;
            VarHandle.storeStoreFence();
            imageView.setOnClickListener(keyguardQuickAffordanceViewBinder$updateButton$2);
            imageView.setOnLongClickListener(new OnLongClickListener(keyguardQuickAffordanceViewBinder.falsingManager, keyguardQuickAffordanceViewModel, keyguardQuickAffordanceHapticViewModel, keyguardQuickAffordanceOnTouchListener));
        } else {
            FalsingManager falsingManager = keyguardQuickAffordanceViewBinder.falsingManager;
            if (falsingManager == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            } else {
                imageView.setOnClickListener(new OnClickListener(keyguardQuickAffordanceViewModel, falsingManager));
                ViewExtKt.updateLongClickListener(imageView, null);
            }
        }
        imageView.setSelected(z3);
    }

    public final Binding bind(LaunchableImageView launchableImageView, Flow flow, Flow flow2, Function1 function1) {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new ConfigurationBasedDimensions(new Size(launchableImageView.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_affordance_fixed_width), launchableImageView.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_affordance_fixed_height))));
        DisposableHandle disposableHandleRepeatWhenAttached$default = RepeatWhenAttachedKt.repeatWhenAttached$default(launchableImageView, null, new KeyguardQuickAffordanceViewBinder$bind$disposableHandle$1(launchableImageView, launchableImageView.getResources().getDimension(com.android.systemui.R.dimen.keyguard_affordance_fixed_radius), launchableImageView.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_shortcuts_blur_radius), flow, this, launchableImageView, this.hapticsViewModelFactory.create(), function1, flow2, MutableStateFlow, null), 3);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$view = launchableImageView;
        anonymousClass1.$disposableHandle = disposableHandleRepeatWhenAttached$default;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
