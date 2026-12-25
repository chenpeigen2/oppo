package com.oplus.systemui.keyguard.ui.binder;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.android.app.animation.Interpolators;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.settingslib.Utils;
import com.android.systemui.DependencyEx;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.keyguard.OplusRepeatWhenAttachedUnlockEx;
import com.android.systemui.keyguard.shared.quickaffordance.ExtendAction;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.keyguard.comm.Comm;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardBottomAreaViewBinder {
    public static final OplusKeyguardBottomAreaViewBinder INSTANCE = new OplusKeyguardBottomAreaViewBinder();
    private static final String LAUNCHING_TARGET = "launchingTarget";
    private static final String SET_LAUNCHING_TARGET = "setLaunchingTarget";
    private static final String TAG = "OplusKeyguardBottomAreaViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Binding {
        void onConfigurationChanged(Configuration configuration);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ConfigurationBasedDimensions {
        private final Size buttonSizePx;
        public final int defaultBurnInPreventionYOffsetPx;

        public ConfigurationBasedDimensions(int i, Size size) {
            this.defaultBurnInPreventionYOffsetPx = i;
            this.buttonSizePx = size;
        }

        public final Size component2() {
            return this.buttonSizePx;
        }

        public final ConfigurationBasedDimensions copy(int i, Size size) {
            return new ConfigurationBasedDimensions(i, size);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigurationBasedDimensions)) {
                return false;
            }
            ConfigurationBasedDimensions configurationBasedDimensions = (ConfigurationBasedDimensions) obj;
            return this.defaultBurnInPreventionYOffsetPx == configurationBasedDimensions.defaultBurnInPreventionYOffsetPx && Intrinsics.areEqual(this.buttonSizePx, configurationBasedDimensions.buttonSizePx);
        }

        public final Size getButtonSizePx() {
            return this.buttonSizePx;
        }

        public final int getDefaultBurnInPreventionYOffsetPx() {
            return this.defaultBurnInPreventionYOffsetPx;
        }

        public final int hashCode() {
            return this.buttonSizePx.hashCode() + (Integer.hashCode(this.defaultBurnInPreventionYOffsetPx) * 31);
        }

        public String toString() {
            return "ConfigurationBasedDimensions(defaultBurnInPreventionYOffsetPx=" + this.defaultBurnInPreventionYOffsetPx + ", buttonSizePx=" + this.buttonSizePx + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Binding {
        public /* synthetic */ MutableStateFlow $configurationBasedDimensions;
        public /* synthetic */ ViewGroup $view;

        @Override // com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder.Binding
        public final void onConfigurationChanged(Configuration configuration) {
            MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
            OplusKeyguardBottomAreaViewBinder oplusKeyguardBottomAreaViewBinder = OplusKeyguardBottomAreaViewBinder.INSTANCE;
            ViewGroup viewGroup = this.$view;
            oplusKeyguardBottomAreaViewBinder.getClass();
            mutableStateFlow.setValue(OplusKeyguardBottomAreaViewBinder.loadFromResources(viewGroup));
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().onConfigurationChanged(configuration);
        }
    }

    public static final void access$updateButton(OplusKeyguardBottomAreaViewBinder oplusKeyguardBottomAreaViewBinder, Context context, ImageView imageView, KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, ExtendAction extendAction) throws Resources.NotFoundException {
        Drawable drawable;
        ColorStateList colorAttr;
        String configKey;
        String configKey2;
        oplusKeyguardBottomAreaViewBinder.getClass();
        if (imageView == null) {
            return;
        }
        boolean zIsActivated = imageView.isActivated();
        boolean z = keyguardQuickAffordanceViewModel.isVisible;
        boolean z2 = keyguardQuickAffordanceViewModel.isSelected;
        boolean z3 = keyguardQuickAffordanceViewModel.isActivated;
        if (!z) {
            imageView.setVisibility(4);
            return;
        }
        if (imageView.getVisibility() != 0) {
            if (oplusKeyguardUnlockAnimationControllerExImpl.getBlurPreemptiveStateOnlyInPanoramicAod()) {
                return;
            }
            imageView.setVisibility(0);
            if (keyguardQuickAffordanceViewModel.getAnimateReveal()) {
                imageView.setAlpha(0.0f);
                imageView.setTranslationY(imageView.getHeight() / 2.0f);
                imageView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN).setDuration(250L).start();
            }
        }
        boolean z4 = imageView instanceof LaunchableImageView;
        if (z4) {
            IconViewBinder.INSTANCE.bind(keyguardQuickAffordanceViewModel.getIcon(), imageView);
        } else {
            try {
                Icon icon = keyguardQuickAffordanceViewModel.getIcon();
                Icon.Resource resource = icon instanceof Icon.Resource ? (Icon.Resource) icon : null;
                if (resource != null && (drawable = context.getDrawable(resource.getResId().intValue())) != null) {
                    imageView.setImageDrawable(drawable);
                }
                ContentDescription contentDescription = keyguardQuickAffordanceViewModel.getIcon().getContentDescription();
                imageView.setContentDescription(contentDescription instanceof ContentDescription.Resource ? context.getResources().getString(((ContentDescription.Resource) contentDescription).getRes()) : contentDescription instanceof ContentDescription.Loaded ? ((ContentDescription.Loaded) contentDescription).getDescription() : null);
                ViewCompat.setAccessibilityDelegate(imageView, new OplusKeyguardBottomAreaViewBinder$updateButton$2());
            } catch (Exception e) {
                Log.i(TAG, "updateButton exception in IconViewBinder.bind " + e.getMessage());
            }
        }
        Object drawable2 = imageView.getDrawable();
        Animatable2 animatable2 = drawable2 instanceof Animatable2 ? (Animatable2) drawable2 : null;
        if (animatable2 != null) {
            Icon icon2 = keyguardQuickAffordanceViewModel.getIcon();
            Icon.Resource resource2 = icon2 instanceof Icon.Resource ? (Icon.Resource) icon2 : null;
            if (resource2 != null) {
                Integer resId = resource2.getResId();
                resId.intValue();
                animatable2.start();
                if (Intrinsics.areEqual(imageView.getTag(), resId)) {
                    animatable2.stop();
                } else {
                    imageView.setTag(resId);
                }
            }
        }
        imageView.setActivated(z3);
        imageView.getDrawable().setTint(Utils.getColorAttrDefaultColor(z3 ? R.color.primary_text_disable_only_holo_dark : R.color.primary_text_holo_light, 0, imageView.getContext()));
        if (z2) {
            colorAttr = null;
        } else {
            colorAttr = Utils.getColorAttr(z3 ? R.color.profile_badge_3_dark : R.color.safe_mode_text, imageView.getContext());
        }
        imageView.setBackgroundTintList(colorAttr);
        float f = z2 ? 1.23f : 1.0f;
        if (imageView.getScaleX() != f || imageView.getScaleY() != f) {
            if (imageView.getVisibility() != 0 || imageView.getAlpha() <= 0.0f) {
                imageView.setScaleX(f);
                imageView.setScaleY(f);
            } else {
                imageView.animate().scaleX(f).scaleY(f).start();
            }
        }
        imageView.setClickable(keyguardQuickAffordanceViewModel.isClickable);
        imageView.setOnTouchListener(null);
        Log.i(TAG, "viewModel launching... viewModel.configKey:" + keyguardQuickAffordanceViewModel.getConfigKey() + " action: " + keyguardQuickAffordanceViewModel.getExtendAction());
        if ((keyguardQuickAffordanceViewModel.getExtendAction() instanceof ExtendAction.StartApp) && keyguardQuickAffordanceViewModel.getConfigKey() != null && !Intrinsics.areEqual(extendAction, keyguardQuickAffordanceViewModel.getExtendAction()) && (configKey2 = keyguardQuickAffordanceViewModel.getConfigKey()) != null) {
            keyguardQuickAffordanceViewModel.getOnClicked().invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(configKey2, Expandable.Companion.fromView(imageView), keyguardQuickAffordanceViewModel.getSlotId(), ExtendAction.StartApp.INSTANCE));
        }
        if ((keyguardQuickAffordanceViewModel.getExtendAction() instanceof ExtendAction.ShowHint) && keyguardQuickAffordanceViewModel.getConfigKey() != null && (configKey = keyguardQuickAffordanceViewModel.getConfigKey()) != null) {
            keyguardQuickAffordanceViewModel.getOnClicked().invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(configKey, Expandable.Companion.fromView(imageView), keyguardQuickAffordanceViewModel.getSlotId(), ExtendAction.ShowHint.INSTANCE));
        }
        if (keyguardQuickAffordanceViewModel.getConfigKey() != null) {
            if (z4) {
                LaunchableImageView launchableImageView = (LaunchableImageView) imageView;
                if (launchableImageView.getMPreviewView() == null) {
                    Log.d(TAG, "updateButton: update preview");
                    String configKey3 = keyguardQuickAffordanceViewModel.getConfigKey();
                    if (configKey3 != null) {
                        keyguardQuickAffordanceViewModel.getSetPreview().invoke(configKey3, launchableImageView);
                    }
                }
                launchableImageView.setLaunchingTarget(keyguardQuickAffordanceViewModel.getPickerName());
            } else {
                Comm.CommDelegate commDelegate = Comm.Companion.get(imageView);
                if (commDelegate != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString(LAUNCHING_TARGET, keyguardQuickAffordanceViewModel.getPickerName());
                    commDelegate.call(SET_LAUNCHING_TARGET, bundle);
                }
            }
        }
        imageView.setSelected(z2);
        if (zIsActivated != z3) {
            oplusKeyguardBottomAreaController.notifyAffordanceActivationChanged(imageView);
        }
    }

    public static final Object access$updateButtonAlpha(OplusKeyguardBottomAreaViewBinder oplusKeyguardBottomAreaViewBinder, String str, Flow flow, Flow flow2, Flow flow3, Flow flow4, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, SuspendLambda suspendLambda) {
        oplusKeyguardBottomAreaViewBinder.getClass();
        OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$$inlined$map$1 oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$$inlined$map$1 = new OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$$inlined$map$1();
        oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        Flow flowCombine = FlowKt.combine(oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$$inlined$map$1, flow2, flow3, flow4, new OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$3(str, null));
        OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4 oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4 = new OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4(0);
        oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4.$viewId = str;
        oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
        VarHandle.storeStoreFence();
        Object objCollect = flowCombine.collect(oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4, suspendLambda);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public static final Binding bind(Context context, ViewGroup viewGroup, OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl) {
        View viewFindViewById = viewGroup.findViewById(com.android.systemui.R.id.ambient_indication_container);
        ImageView startButton = oplusKeyguardStyleBaseUIControllerImpl.getStartButton();
        oplusKeyguardStyleBaseUIControllerImpl.getEndButton();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        INSTANCE.getClass();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(loadFromResources(viewGroup));
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
        oplusKeyguardBottomAreaController.bindKeyguardBottomAreaView(viewGroup, oplusKeyguardBottomAreaViewModel);
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = startButton != null ? startButton.getVisibility() : 8;
        ((OplusRepeatWhenAttachedUnlockEx) DependencyEx.sDependency.getDependency(OplusRepeatWhenAttachedUnlockEx.class)).repeatWhenAttachedUnlock(viewGroup, ((OplusKeyguardBottomAreaViewModel.PreviewMode) oplusKeyguardBottomAreaViewModel.getPreviewMode().getValue()).isInPreviewMode, EmptyCoroutineContext.INSTANCE, new OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1(oplusKeyguardBottomAreaViewModel, oplusKeyguardStyleBaseUIControllerImpl, viewGroup, context, oplusKeyguardUnlockAnimationControllerExImpl, oplusKeyguardBottomAreaController, ref$IntRef, viewFindViewById, oplusKeyguardDependencyEx, null));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$configurationBasedDimensions = MutableStateFlow;
        anonymousClass1.$view = viewGroup;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static ConfigurationBasedDimensions loadFromResources(View view) {
        return new ConfigurationBasedDimensions(view.getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.default_burn_in_prevention_offset), new Size(view.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_affordance_width), view.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_affordance_height)));
    }
}
