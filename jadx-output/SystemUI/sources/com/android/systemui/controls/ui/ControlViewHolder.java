package com.android.systemui.controls.ui;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.service.controls.Control;
import android.service.controls.actions.ControlAction;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.RangeTemplate;
import android.service.controls.templates.StatelessTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.service.controls.templates.ThumbnailTemplate;
import android.service.controls.templates.ToggleRangeTemplate;
import android.service.controls.templates.ToggleTemplate;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.controls.ControlsMetricsLogger;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.utils.SafeIconLoader;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlViewHolder {
    private final GradientDrawable baseLayer;
    private Behavior behavior;
    private final DelayableExecutor bgExecutor;
    private final CanUseIconPredicate canUseIconPredicate;
    private final ImageView chevronIcon;
    private final ClipDrawable clipLayer;
    private final Context context;
    private final ControlActionCoordinator controlActionCoordinator;
    private final ControlsController controlsController;
    private final ControlsMetricsLogger controlsMetricsLogger;
    public final int currentUserId;
    public ControlWithState cws;
    private final ImageView icon;
    public boolean isLoading;
    private ControlAction lastAction;
    private Dialog lastChallengeDialog;
    private final ViewGroup layout;
    private CharSequence nextStatusText;
    private final Function0 onDialogCancel;
    private final SafeIconLoader safeIconLoader;
    private ValueAnimator stateAnimator;
    private final TextView status;
    private Animator statusAnimator;
    private final TextView subtitle;
    private final TextView title;
    public final float toggleBackgroundIntensity;
    private final DelayableExecutor uiExecutor;
    public final int uid;
    public boolean userInteractionInProgress;
    private Dialog visibleDialog;
    public static final Companion Companion = new Companion();
    private static final Set<Integer> FORCE_PANEL_DEVICES = SetsKt__SetsKt.setOf((Object[]) new Integer[]{49, 50});
    private static final int[] ATTR_ENABLED = {R.attr.state_enabled};
    private static final int[] ATTR_DISABLED = {-16842910};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$1, reason: invalid class name */
    public final class AnonymousClass1 implements Supplier {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Supplier
        public final StatusBehavior get() {
            return new StatusBehavior();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$10, reason: invalid class name */
    public final class AnonymousClass10 implements Supplier {
        public static final AnonymousClass10 INSTANCE = new AnonymousClass10();

        @Override // java.util.function.Supplier
        public final DefaultBehavior get() {
            return new DefaultBehavior();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$2, reason: invalid class name */
    public final class AnonymousClass2 implements Supplier {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.function.Supplier
        public final TouchBehavior get() {
            return new TouchBehavior();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$3, reason: invalid class name */
    public final class AnonymousClass3 implements Supplier {
        public /* synthetic */ ControlViewHolder this$0;

        @Override // java.util.function.Supplier
        public final ThumbnailBehavior get() {
            return new ThumbnailBehavior(this.this$0.getCurrentUserId(), this.this$0.getSafeIconLoader());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$4, reason: invalid class name */
    public final class AnonymousClass4 implements Supplier {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        @Override // java.util.function.Supplier
        public final TouchBehavior get() {
            return new TouchBehavior();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$5, reason: invalid class name */
    public final class AnonymousClass5 implements Supplier {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        @Override // java.util.function.Supplier
        public final ToggleBehavior get() {
            return new ToggleBehavior();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$6, reason: invalid class name */
    public final class AnonymousClass6 implements Supplier {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        @Override // java.util.function.Supplier
        public final TouchBehavior get() {
            return new TouchBehavior();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$7, reason: invalid class name */
    public final class AnonymousClass7 implements Supplier {
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        @Override // java.util.function.Supplier
        public final ToggleRangeBehavior get() {
            return new ToggleRangeBehavior();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$8, reason: invalid class name */
    public final class AnonymousClass8 implements Supplier {
        public static final AnonymousClass8 INSTANCE = new AnonymousClass8();

        @Override // java.util.function.Supplier
        public final ToggleRangeBehavior get() {
            return new ToggleRangeBehavior();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$9, reason: invalid class name */
    public final class AnonymousClass9 implements Supplier {
        public static final AnonymousClass9 INSTANCE = new AnonymousClass9();

        @Override // java.util.function.Supplier
        public final TemperatureControlBehavior get() {
            return new TemperatureControlBehavior();
        }
    }

    public static Unit $r8$lambda$cePCohk7bkwnKUpqb4eqkso8coA(ControlViewHolder controlViewHolder) {
        controlViewHolder.lastChallengeDialog = null;
        return Unit.INSTANCE;
    }

    public ControlViewHolder(ViewGroup viewGroup, ControlsController controlsController, DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, ControlActionCoordinator controlActionCoordinator, ControlsMetricsLogger controlsMetricsLogger, int i, int i2, SafeIconLoader safeIconLoader) {
        this.layout = viewGroup;
        this.controlsController = controlsController;
        this.uiExecutor = delayableExecutor;
        this.bgExecutor = delayableExecutor2;
        this.controlActionCoordinator = controlActionCoordinator;
        this.controlsMetricsLogger = controlsMetricsLogger;
        this.uid = i;
        this.currentUserId = i2;
        this.safeIconLoader = safeIconLoader;
        this.canUseIconPredicate = new CanUseIconPredicate(i2);
        this.toggleBackgroundIntensity = viewGroup.getContext().getResources().getFraction(com.android.systemui.R.fraction.controls_toggle_bg_intensity, 1, 1);
        this.icon = (ImageView) viewGroup.requireViewById(com.android.systemui.R.id.icon);
        TextView textView = (TextView) viewGroup.requireViewById(com.android.systemui.R.id.status);
        this.status = textView;
        this.nextStatusText = "";
        this.title = (TextView) viewGroup.requireViewById(com.android.systemui.R.id.title);
        this.subtitle = (TextView) viewGroup.requireViewById(com.android.systemui.R.id.subtitle);
        this.chevronIcon = (ImageView) viewGroup.requireViewById(com.android.systemui.R.id.chevron_icon);
        this.context = viewGroup.getContext();
        ControlViewHolder$$ExternalSyntheticLambda0 controlViewHolder$$ExternalSyntheticLambda0 = new ControlViewHolder$$ExternalSyntheticLambda0();
        controlViewHolder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onDialogCancel = controlViewHolder$$ExternalSyntheticLambda0;
        LayerDrawable layerDrawable = (LayerDrawable) viewGroup.getBackground();
        layerDrawable.mutate();
        this.clipLayer = (ClipDrawable) layerDrawable.findDrawableByLayerId(com.android.systemui.R.id.clip_layer);
        this.baseLayer = (GradientDrawable) layerDrawable.findDrawableByLayerId(com.android.systemui.R.id.background);
        textView.setSelected(true);
    }

    private final void setEnabled(boolean z) {
        this.status.setEnabled(z);
        this.icon.setEnabled(z);
        this.chevronIcon.setEnabled(z);
    }

    public final void action(ControlAction controlAction) {
        this.lastAction = controlAction;
        this.controlsController.action(getCws().getComponentName(), getCws().getCi(), controlAction);
    }

    public final void actionResponse(int i) {
        this.controlActionCoordinator.enableActionOnTouch(getCws().getCi().getControlId());
        boolean z = this.lastChallengeDialog != null;
        if (i == 0) {
            this.lastChallengeDialog = null;
            setErrorStatus();
            return;
        }
        if (i == 1) {
            this.lastChallengeDialog = null;
            return;
        }
        if (i == 2) {
            this.lastChallengeDialog = null;
            setErrorStatus();
            return;
        }
        if (i == 3) {
            Dialog dialogCreateConfirmationDialog = ChallengeDialogs.INSTANCE.createConfirmationDialog(this, this.onDialogCancel);
            this.lastChallengeDialog = dialogCreateConfirmationDialog;
            if (dialogCreateConfirmationDialog != null) {
                dialogCreateConfirmationDialog.show();
                return;
            }
            return;
        }
        if (i == 4) {
            Dialog dialogCreatePinDialog = ChallengeDialogs.INSTANCE.createPinDialog(this, false, z, this.onDialogCancel);
            this.lastChallengeDialog = dialogCreatePinDialog;
            if (dialogCreatePinDialog != null) {
                dialogCreatePinDialog.show();
                return;
            }
            return;
        }
        if (i != 5) {
            return;
        }
        Dialog dialogCreatePinDialog2 = ChallengeDialogs.INSTANCE.createPinDialog(this, true, z, this.onDialogCancel);
        this.lastChallengeDialog = dialogCreatePinDialog2;
        if (dialogCreatePinDialog2 != null) {
            dialogCreatePinDialog2.show();
        }
    }

    public final void animateStatusChange(Function0 function0, boolean z) {
        Animator animator = this.statusAnimator;
        if (animator != null) {
            animator.cancel();
        }
        if (!z) {
            function0.invoke();
            return;
        }
        int i = 0;
        int i2 = 2;
        if (this.isLoading) {
            function0.invoke();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.status, "alpha", 0.45f);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
            objectAnimatorOfFloat.setStartDelay(900L);
            objectAnimatorOfFloat.start();
            this.statusAnimator = objectAnimatorOfFloat;
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.status, "alpha", 0.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        Interpolator interpolator = Interpolators.LINEAR;
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        objectAnimatorOfFloat2.addListener(new ControlViewHolder$animateStatusChange$2$1(function0, i2));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.status, "alpha", 1.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.addListener(new ControlViewHolder$animateStatusChange$2$1(this, i));
        animatorSet.start();
        this.statusAnimator = animatorSet;
    }

    public final void applyBackgroundChange(Drawable drawable, int i, int i2, int i3, float f) {
        drawable.setAlpha(i);
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i2);
        }
        this.baseLayer.setColor(i3);
        this.layout.setAlpha(f);
    }

    public final void applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        List listListOf;
        ColorStateList color;
        ColorStateList customColor;
        int i2 = 1;
        RenderInfo renderInfoLookup = RenderInfo.Companion.lookup(this.context, getCws().getComponentName(), (getControlStatus() == 1 || getControlStatus() == 0) ? getDeviceType() : -1000, i);
        ColorStateList colorStateList = this.context.getResources().getColorStateList(renderInfoLookup.getForeground(), this.context.getTheme());
        CharSequence charSequence = this.nextStatusText;
        Control control = getCws().getControl();
        if (Intrinsics.areEqual(charSequence, this.status.getText())) {
            z2 = false;
        }
        ControlViewHolder$$ExternalSyntheticLambda1 controlViewHolder$$ExternalSyntheticLambda1 = new ControlViewHolder$$ExternalSyntheticLambda1();
        controlViewHolder$$ExternalSyntheticLambda1.f$0 = this;
        controlViewHolder$$ExternalSyntheticLambda1.f$1 = z;
        controlViewHolder$$ExternalSyntheticLambda1.f$2 = charSequence;
        controlViewHolder$$ExternalSyntheticLambda1.f$3 = renderInfoLookup;
        controlViewHolder$$ExternalSyntheticLambda1.f$4 = colorStateList;
        controlViewHolder$$ExternalSyntheticLambda1.f$5 = control;
        VarHandle.storeStoreFence();
        animateStatusChange(controlViewHolder$$ExternalSyntheticLambda1, z2);
        int enabledBackground = renderInfoLookup.getEnabledBackground();
        int color2 = this.context.getResources().getColor(com.android.systemui.R.color.control_default_background, this.context.getTheme());
        if (z) {
            Control control2 = getCws().getControl();
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((control2 == null || (customColor = control2.getCustomColor()) == null) ? this.context.getResources().getColor(enabledBackground, this.context.getTheme()) : customColor.getColorForState(new int[]{R.attr.state_enabled}, customColor.getDefaultColor())), 255});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(this.context.getResources().getColor(com.android.systemui.R.color.control_default_background, this.context.getTheme())), 0});
        }
        int iIntValue = ((Number) listListOf.get(0)).intValue();
        int iIntValue2 = ((Number) listListOf.get(1)).intValue();
        if (this.behavior instanceof ToggleRangeBehavior) {
            color2 = ColorUtils.blendARGB(color2, iIntValue, this.toggleBackgroundIntensity);
        }
        int i3 = color2;
        Drawable drawable = this.clipLayer.getDrawable();
        if (drawable != null) {
            this.clipLayer.setAlpha(0);
            ValueAnimator valueAnimator = this.stateAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (!z2) {
                applyBackgroundChange(drawable, iIntValue2, iIntValue, i3, 1.0f);
                return;
            }
            int defaultColor = (!(drawable instanceof GradientDrawable) || (color = ((GradientDrawable) drawable).getColor()) == null) ? iIntValue : color.getDefaultColor();
            ColorStateList color3 = this.baseLayer.getColor();
            int defaultColor2 = color3 != null ? color3.getDefaultColor() : i3;
            float alpha = this.layout.getAlpha();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.clipLayer.getAlpha(), iIntValue2);
            ControlViewHolder$startBackgroundAnimation$1$1 controlViewHolder$startBackgroundAnimation$1$1 = new ControlViewHolder$startBackgroundAnimation$1$1();
            controlViewHolder$startBackgroundAnimation$1$1.$oldClipColor = defaultColor;
            controlViewHolder$startBackgroundAnimation$1$1.$newClipColor = iIntValue;
            controlViewHolder$startBackgroundAnimation$1$1.$oldBaseColor = defaultColor2;
            controlViewHolder$startBackgroundAnimation$1$1.$newBaseColor = i3;
            controlViewHolder$startBackgroundAnimation$1$1.$oldAlpha = alpha;
            controlViewHolder$startBackgroundAnimation$1$1.this$0 = this;
            controlViewHolder$startBackgroundAnimation$1$1.$clipDrawable = drawable;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(controlViewHolder$startBackgroundAnimation$1$1);
            valueAnimatorOfInt.addListener(new ControlViewHolder$animateStatusChange$2$1(this, i2));
            valueAnimatorOfInt.setDuration(700L);
            valueAnimatorOfInt.setInterpolator(Interpolators.CONTROL_STATE);
            valueAnimatorOfInt.start();
            this.stateAnimator = valueAnimatorOfInt;
        }
    }

    public final Behavior bindBehavior(Behavior behavior, Supplier<? extends Behavior> supplier, int i) {
        Behavior behavior2 = supplier.get();
        if (behavior == null || behavior.getClass() != behavior2.getClass()) {
            behavior2.initialize(this);
            this.layout.setAccessibilityDelegate(null);
            behavior = behavior2;
        }
        behavior.bind(getCws(), i);
        return behavior;
    }

    public final void bindData(ControlWithState controlWithState, boolean z) {
        if (this.userInteractionInProgress) {
            return;
        }
        setCws(controlWithState);
        if (getControlStatus() == 0 || getControlStatus() == 2) {
            this.title.setText(controlWithState.getCi().getControlTitle());
            this.subtitle.setText(controlWithState.getCi().getControlSubtitle());
        } else {
            Control control = controlWithState.getControl();
            if (control != null) {
                this.title.setText(control.getTitle());
                this.subtitle.setText(control.getSubtitle());
                this.chevronIcon.setVisibility(usePanel() ? 0 : 4);
            }
        }
        if (controlWithState.getControl() != null) {
            this.layout.setClickable(true);
            ViewGroup viewGroup = this.layout;
            ControlViewHolder$bindData$2$1 controlViewHolder$bindData$2$1 = new ControlViewHolder$bindData$2$1();
            controlViewHolder$bindData$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            viewGroup.setOnLongClickListener(controlViewHolder$bindData$2$1);
            this.controlActionCoordinator.runPendingAction(controlWithState.getCi().getControlId());
        }
        boolean z2 = this.isLoading;
        this.isLoading = false;
        this.behavior = bindBehavior(this.behavior, findBehaviorClass(getControlStatus(), getControlTemplate(), getDeviceType()), 0);
        updateContentDescription();
        if (!z2 || this.isLoading) {
            return;
        }
        this.controlsMetricsLogger.refreshEnd(this, z);
    }

    public final void dismiss() {
        Dialog dialog = this.lastChallengeDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.lastChallengeDialog = null;
        Dialog dialog2 = this.visibleDialog;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
        this.visibleDialog = null;
    }

    public final Supplier<? extends Behavior> findBehaviorClass(int i, ControlTemplate controlTemplate, int i2) {
        if (i != 1) {
            return AnonymousClass1.INSTANCE;
        }
        if (Intrinsics.areEqual(controlTemplate, ControlTemplate.NO_TEMPLATE)) {
            return AnonymousClass2.INSTANCE;
        }
        if (!(controlTemplate instanceof ThumbnailTemplate)) {
            return i2 == 50 ? AnonymousClass4.INSTANCE : controlTemplate instanceof ToggleTemplate ? AnonymousClass5.INSTANCE : controlTemplate instanceof StatelessTemplate ? AnonymousClass6.INSTANCE : controlTemplate instanceof ToggleRangeTemplate ? AnonymousClass7.INSTANCE : controlTemplate instanceof RangeTemplate ? AnonymousClass8.INSTANCE : controlTemplate instanceof TemperatureControlTemplate ? AnonymousClass9.INSTANCE : AnonymousClass10.INSTANCE;
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass3;
    }

    public final Behavior getBehavior() {
        return this.behavior;
    }

    public final DelayableExecutor getBgExecutor() {
        return this.bgExecutor;
    }

    public final ImageView getChevronIcon() {
        return this.chevronIcon;
    }

    public final ClipDrawable getClipLayer() {
        return this.clipLayer;
    }

    public final Context getContext() {
        return this.context;
    }

    public final ControlActionCoordinator getControlActionCoordinator() {
        return this.controlActionCoordinator;
    }

    public final int getControlStatus() {
        Control control = getCws().getControl();
        if (control != null) {
            return control.getStatus();
        }
        return 0;
    }

    public final ControlTemplate getControlTemplate() {
        ControlTemplate controlTemplate;
        Control control = getCws().getControl();
        return (control == null || (controlTemplate = control.getControlTemplate()) == null) ? ControlTemplate.NO_TEMPLATE : controlTemplate;
    }

    public final ControlsController getControlsController() {
        return this.controlsController;
    }

    public final ControlsMetricsLogger getControlsMetricsLogger() {
        return this.controlsMetricsLogger;
    }

    public final int getCurrentUserId() {
        return this.currentUserId;
    }

    public final ControlWithState getCws() {
        ControlWithState controlWithState = this.cws;
        if (controlWithState != null) {
            return controlWithState;
        }
        return null;
    }

    public final int getDeviceType() {
        Control control = getCws().getControl();
        return control != null ? control.getDeviceType() : getCws().getCi().getDeviceType();
    }

    public final ImageView getIcon() {
        return this.icon;
    }

    public final ControlAction getLastAction() {
        return this.lastAction;
    }

    public final ViewGroup getLayout() {
        return this.layout;
    }

    public final SafeIconLoader getSafeIconLoader() {
        return this.safeIconLoader;
    }

    public final TextView getStatus() {
        return this.status;
    }

    public final CharSequence getStatusText() {
        return this.status.getText();
    }

    public final TextView getSubtitle() {
        return this.subtitle;
    }

    public final TextView getTitle() {
        return this.title;
    }

    public final DelayableExecutor getUiExecutor() {
        return this.uiExecutor;
    }

    public final int getUid() {
        return this.uid;
    }

    public final boolean getUserInteractionInProgress() {
        return this.userInteractionInProgress;
    }

    public final Dialog getVisibleDialog() {
        return this.visibleDialog;
    }

    public final void setBehavior(Behavior behavior) {
        this.behavior = behavior;
    }

    public final void setCws(ControlWithState controlWithState) {
        this.cws = controlWithState;
    }

    public final void setErrorStatus() throws Resources.NotFoundException {
        String string = this.context.getResources().getString(com.android.systemui.R.string.controls_error_failed);
        ControlViewHolder$$ExternalSyntheticLambda2 controlViewHolder$$ExternalSyntheticLambda2 = new ControlViewHolder$$ExternalSyntheticLambda2();
        controlViewHolder$$ExternalSyntheticLambda2.f$0 = this;
        controlViewHolder$$ExternalSyntheticLambda2.f$1 = string;
        VarHandle.storeStoreFence();
        animateStatusChange(controlViewHolder$$ExternalSyntheticLambda2, true);
    }

    public final void setLastAction(ControlAction controlAction) {
        this.lastAction = controlAction;
    }

    public final void setLoading(boolean z) {
        this.isLoading = z;
    }

    public final void setStatusText(CharSequence charSequence, boolean z) {
        if (z) {
            this.status.setAlpha(1.0f);
            this.status.setText(charSequence);
            updateContentDescription();
        }
        this.nextStatusText = charSequence;
    }

    public final void setStatusTextSize(float f) {
        this.status.setTextSize(0, f);
    }

    public final void setUserInteractionInProgress(boolean z) {
        this.userInteractionInProgress = z;
    }

    public final void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public final void updateContentDescription() {
        this.layout.setContentDescription(((Object) this.title.getText()) + " " + ((Object) this.subtitle.getText()) + " " + ((Object) this.status.getText()));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStatusRow$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean r2, java.lang.CharSequence r3, android.graphics.drawable.Drawable r4, android.content.res.ColorStateList r5, android.service.controls.Control r6) {
        /*
            r1 = this;
            r1.setEnabled(r2)
            android.widget.TextView r0 = r1.status
            r0.setText(r3)
            r1.updateContentDescription()
            android.widget.TextView r3 = r1.status
            r3.setTextColor(r5)
            if (r6 == 0) goto L40
            android.graphics.drawable.Icon r3 = r6.getCustomIcon()
            if (r3 == 0) goto L40
            com.android.systemui.controls.ui.CanUseIconPredicate r6 = r1.canUseIconPredicate
            java.lang.Object r6 = r6.invoke(r3)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L27
            goto L28
        L27:
            r3 = 0
        L28:
            if (r3 == 0) goto L40
            com.android.systemui.utils.SafeIconLoader r6 = r1.safeIconLoader
            android.graphics.drawable.Drawable r6 = r6.load(r3)
            android.widget.ImageView r0 = r1.icon
            r0.setImageDrawable(r6)
            android.widget.ImageView r0 = r1.icon
            android.content.res.ColorStateList r3 = r3.getTintList()
            r0.setImageTintList(r3)
            if (r6 != 0) goto L79
        L40:
            boolean r3 = r4 instanceof android.graphics.drawable.StateListDrawable
            android.widget.ImageView r6 = r1.icon
            if (r3 == 0) goto L69
            android.graphics.drawable.Drawable r3 = r6.getDrawable()
            if (r3 == 0) goto L56
            android.widget.ImageView r3 = r1.icon
            android.graphics.drawable.Drawable r3 = r3.getDrawable()
            boolean r3 = r3 instanceof android.graphics.drawable.StateListDrawable
            if (r3 != 0) goto L5b
        L56:
            android.widget.ImageView r3 = r1.icon
            r3.setImageDrawable(r4)
        L5b:
            if (r2 == 0) goto L60
            int[] r2 = com.android.systemui.controls.ui.ControlViewHolder.ATTR_ENABLED
            goto L62
        L60:
            int[] r2 = com.android.systemui.controls.ui.ControlViewHolder.ATTR_DISABLED
        L62:
            android.widget.ImageView r3 = r1.icon
            r4 = 1
            r3.setImageState(r2, r4)
            goto L6c
        L69:
            r6.setImageDrawable(r4)
        L6c:
            int r2 = r1.getDeviceType()
            r3 = 52
            if (r2 == r3) goto L79
            android.widget.ImageView r2 = r1.icon
            r2.setImageTintList(r5)
        L79:
            android.widget.ImageView r2 = r1.chevronIcon
            android.widget.ImageView r1 = r1.icon
            android.content.res.ColorStateList r1 = r1.getImageTintList()
            r2.setImageTintList(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.ui.ControlViewHolder.updateStatusRow$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean, java.lang.CharSequence, android.graphics.drawable.Drawable, android.content.res.ColorStateList, android.service.controls.Control):void");
    }

    public final boolean usePanel() {
        return FORCE_PANEL_DEVICES.contains(Integer.valueOf(getDeviceType())) || Intrinsics.areEqual(getControlTemplate(), ControlTemplate.NO_TEMPLATE);
    }
}
