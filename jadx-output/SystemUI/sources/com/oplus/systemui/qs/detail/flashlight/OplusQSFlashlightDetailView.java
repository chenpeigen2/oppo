package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.shared.utils.DeviceUtils;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplusos.systemui.common.flashlight.OplusFlashLightLevelHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQSFlashlightDetailView extends LaunchableFrameLayout {
    private static final String TAG = "OplusQSFlashlightDetailView";
    private Context cachedNightContext;
    private FlashlightEffectHost effectHost;
    public boolean effectsAttached;
    private final Lazy fullEffectHost$delegate;
    private final Lazy isLowGaussian$delegate;
    private final Lazy liteEffectHost$delegate;
    private View mFlashlightButtonIcon;
    private final OplusFlashlightButtonIconAnimator mFlashlightButtonIconAnimator;
    private View mFlashlightButtonIconInner;
    private View mFlashlightCard;
    private OplusFlashlightDashedArcView mFlashlightDashedArc;
    private ImageView mFlashlightIconShell;
    private ImageView mFlashlightOnEffect;
    private TextView mFlashlightText;
    private TextView mFlashlightTorchText;
    public boolean mIsFlashLightOn;
    public boolean mIsLandscape;
    private Function0 onSecondaryStructureRebuilt;
    public static final Companion Companion = new Companion();
    private static volatile Function1 factory = new OplusQSFlashlightDetailView$$ExternalSyntheticLambda3();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public final OplusQSFlashlightDetailView create(Context context) {
            return (OplusQSFlashlightDetailView) OplusQSFlashlightDetailView.factory.invoke(context);
        }

        public final void installFactory(Function1 function1) {
            OplusQSFlashlightDetailView.factory = function1;
        }
    }

    public OplusQSFlashlightDetailView(Context context) throws Resources.NotFoundException {
        super(context);
        this.mFlashlightButtonIconAnimator = new OplusFlashlightButtonIconAnimator(context);
        final int i = 0;
        this.liteEffectHost$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        OplusQSFlashlightDetailView.Companion companion = OplusQSFlashlightDetailView.Companion;
                        return new LiteFlashlightEffectHost();
                    default:
                        OplusQSFlashlightDetailView.Companion companion2 = OplusQSFlashlightDetailView.Companion;
                        return new FullFlashlightEffectHost();
                }
            }
        });
        final int i2 = 1;
        this.fullEffectHost$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        OplusQSFlashlightDetailView.Companion companion = OplusQSFlashlightDetailView.Companion;
                        return new LiteFlashlightEffectHost();
                    default:
                        OplusQSFlashlightDetailView.Companion companion2 = OplusQSFlashlightDetailView.Companion;
                        return new FullFlashlightEffectHost();
                }
            }
        });
        OplusQSFlashlightDetailView$$ExternalSyntheticLambda2 oplusQSFlashlightDetailView$$ExternalSyntheticLambda2 = new OplusQSFlashlightDetailView$$ExternalSyntheticLambda2();
        oplusQSFlashlightDetailView$$ExternalSyntheticLambda2.f$0 = context;
        VarHandle.storeStoreFence();
        this.isLowGaussian$delegate = LazyKt__LazyJVMKt.lazy(oplusQSFlashlightDetailView$$ExternalSyntheticLambda2);
        getResources().getBoolean(R.bool.status_bar_qs_icon_tint_color);
        QsUtil.isPowerSavingMode();
        this.mIsLandscape = DeviceUtil.isLandscape(context);
        inflateSecondaryLayout();
        onThreeFlashConfigure();
    }

    private final FullFlashlightEffectHost getFullEffectHost() {
        return (FullFlashlightEffectHost) this.fullEffectHost$delegate.getValue();
    }

    private final LiteFlashlightEffectHost getLiteEffectHost() {
        return (LiteFlashlightEffectHost) this.liteEffectHost$delegate.getValue();
    }

    private final Context getNightDrawableContext() {
        Context context = this.cachedNightContext;
        if (context != null) {
            return context;
        }
        Context context2 = getContext();
        Configuration configuration = new Configuration(getResources().getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | 32;
        Context contextCreateConfigurationContext = context2.createConfigurationContext(configuration);
        this.cachedNightContext = contextCreateConfigurationContext;
        return contextCreateConfigurationContext;
    }

    public static void setSpacerHeight(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        if (((ViewGroup.MarginLayoutParams) layoutParams2).height == i && layoutParams2.matchConstraintPercentHeight == 0.0f && layoutParams2.verticalWeight == 0.0f) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = i;
        layoutParams2.matchConstraintPercentHeight = 0.0f;
        layoutParams2.verticalWeight = 0.0f;
    }

    public final void applyProgressToUi(float f, float f2, ProgressRenderMode progressRenderMode) {
        Pair<Float, Float> pairMapDragProgressToEffectHost = OplusFlashLightLevelHelper.mapDragProgressToEffectHost(f, f2);
        float fFloatValue = ((Number) pairMapDragProgressToEffectHost.component1()).floatValue();
        float fFloatValue2 = ((Number) pairMapDragProgressToEffectHost.component2()).floatValue();
        FlashlightEffectHost flashlightEffectHost = this.effectHost;
        if (flashlightEffectHost != null) {
            ((BaseFlashlightEffectHost) flashlightEffectHost).updateProgress(fFloatValue, fFloatValue2, progressRenderMode);
        }
    }

    public final void attachFlashlightEffectsInternal() {
        BaseFlashlightEffectHost liteEffectHost = ((Boolean) this.isLowGaussian$delegate.getValue()).booleanValue() ? getLiteEffectHost() : getFullEffectHost();
        FlashlightEffectHost flashlightEffectHost = this.effectHost;
        if (flashlightEffectHost != liteEffectHost) {
            if (flashlightEffectHost != null) {
                ((BaseFlashlightEffectHost) flashlightEffectHost).release();
            }
            this.effectHost = liteEffectHost;
        }
        liteEffectHost.release();
        liteEffectHost.attach(this);
        this.effectsAttached = true;
    }

    public final void bindFlashlightShellButtonArc(Context context) {
        ImageView imageView = this.mFlashlightIconShell;
        if (imageView != null) {
            imageView.setImageDrawable(context.getDrawable(R.drawable.oplus_qs_flashlight_shell));
        }
        View view = this.mFlashlightButtonIcon;
        ImageView imageView2 = view instanceof ImageView ? (ImageView) view : null;
        if (imageView2 != null) {
            imageView2.setImageDrawable(context.getDrawable(R.drawable.oplus_qs_flashlight_button));
        }
        OplusFlashlightDashedArcView oplusFlashlightDashedArcView = this.mFlashlightDashedArc;
        if (oplusFlashlightDashedArcView != null) {
            oplusFlashlightDashedArcView.setArcColor(context.getColor(R.color.qs_flashlight_top_arc_color));
        }
    }

    public final void destroyDialog() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSFlashlightDetailView-->destroyDialog()");
        }
        this.onSecondaryStructureRebuilt = null;
        onThreeFlashSecondaryViewDismissed();
        onThreeFlashReset();
        FlashlightEffectHost flashlightEffectHost = this.effectHost;
        if (flashlightEffectHost != null) {
            ((BaseFlashlightEffectHost) flashlightEffectHost).release();
        }
        this.effectHost = null;
        this.mFlashlightButtonIconAnimator.release();
        this.mFlashlightButtonIcon = null;
        this.mFlashlightButtonIconInner = null;
        this.mFlashlightCard = null;
        this.mFlashlightDashedArc = null;
        this.mFlashlightIconShell = null;
        this.mFlashlightOnEffect = null;
        this.mFlashlightText = null;
        this.mFlashlightTorchText = null;
        this.cachedNightContext = null;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        List<CharSequence> text;
        if (accessibilityEvent != null && (text = accessibilityEvent.getText()) != null) {
            text.add("");
        }
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public final boolean getEffectsAttached() {
        return this.effectsAttached;
    }

    public final Function0 getOnSecondaryStructureRebuilt() {
        return this.onSecondaryStructureRebuilt;
    }

    @Override // com.android.systemui.animation.view.LaunchableFrameLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public final void inflateSecondaryLayout() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("inflateInitialLayout() isLandscape = ", "OplusQSFlashlightDetailView-->", "SystemUi--QuickSettings", this.mIsLandscape);
        }
        LayoutInflater.from(getContext()).inflate(R.layout.oplus_qs_flashlight_secondary_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.flashlight_card);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(FlashlightCardBgDrawableUtils.INSTANCE.create(viewFindViewById));
        } else {
            viewFindViewById = null;
        }
        this.mFlashlightCard = viewFindViewById;
        this.mFlashlightText = (TextView) findViewById(R.id.flashlight_text);
        this.mFlashlightTorchText = (TextView) findViewById(R.id.flashlight_torch_text);
        this.mFlashlightButtonIcon = findViewById(R.id.flashlight_icon_button);
        this.mFlashlightButtonIconInner = findViewById(R.id.flashlight_icon_button_inner);
        this.mFlashlightIconShell = (ImageView) findViewById(R.id.flashlight_icon_shell);
        this.mFlashlightOnEffect = (ImageView) findViewById(R.id.flashlight_on_effect);
        this.mFlashlightDashedArc = (OplusFlashlightDashedArcView) findViewById(R.id.qs_flashlight_dashed_arc);
        this.mFlashlightButtonIconAnimator.bind(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{this.mFlashlightButtonIcon, this.mFlashlightButtonIconInner}), this.mFlashlightOnEffect, this.mIsFlashLightOn);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSFlashlightDetailView-->".concat("onConfigurationChanged() " + (configuration != null ? Integer.valueOf(configuration.orientation) : null)));
        }
        onThreeFlashConfigure();
        boolean z = false;
        if (configuration != null && configuration.orientation == 2) {
            z = true;
        }
        if (this.mIsLandscape != z) {
            this.mIsLandscape = z;
            rebuildStructureForOrientation(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSFlashlightDetailView-->onDetachedFromWindow()");
        }
        destroyDialog();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int size;
        ConstraintLayout constraintLayout;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        DeviceUtils.INSTANCE.getClass();
        if ((DeviceUtils.isTablet() || DeviceUtil.shouldUseLargeFoldConfig(getResources())) && View.MeasureSpec.getMode(i2) == 1073741824 && (size = View.MeasureSpec.getSize(i2)) > 0 && (constraintLayout = (ConstraintLayout) findViewById(R.id.constraint_layout)) != null && (viewFindViewById = constraintLayout.findViewById(R.id.top_spacer)) != null && (viewFindViewById2 = constraintLayout.findViewById(R.id.middle_spacer)) != null && (viewFindViewById3 = constraintLayout.findViewById(R.id.bottom_spacer)) != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                ViewGroup.LayoutParams layoutParams3 = viewFindViewById3.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    int dimensionPixelSize = (((size - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin) - getResources().getDimensionPixelSize(R.dimen.qs_flashlight_large_text_layer_height)) - getResources().getDimensionPixelSize(R.dimen.qs_flashlight_card_height);
                    if (dimensionPixelSize <= 0) {
                        LogUtil.w$default(LogUtil.TAG_QS, TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("applyLargeScreenSpacerHeights: pool=", dimensionPixelSize, size, ", container=", ", skip"), null, 8);
                    } else {
                        int i3 = (dimensionPixelSize * 3) / 8;
                        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.qs_flashlight_middle_spacer_max);
                        if (i3 > dimensionPixelSize2) {
                            i3 = dimensionPixelSize2;
                        }
                        int i4 = dimensionPixelSize - i3;
                        int i5 = (i4 * 3) / 5;
                        setSpacerHeight(i5, viewFindViewById);
                        setSpacerHeight(i3, viewFindViewById2);
                        setSpacerHeight(i4 - i5, viewFindViewById3);
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public void onThreeFlashConfigure() {
    }

    public void onThreeFlashReset() {
    }

    public void onThreeFlashSecondaryViewDismissed() {
    }

    public void onThreeFlashSecondaryViewShowed() {
    }

    public final void rebuildStructureForOrientation(boolean z) {
        removeAllViews();
        inflateSecondaryLayout();
        if (isShown()) {
            View viewFindViewById = findViewById(R.id.flashlight_dialog_outer_scrim);
            if (viewFindViewById != null) {
                viewFindViewById.setAlpha(1.0f);
            }
            View viewFindViewById2 = findViewById(R.id.flashlight_dialog_text_layer);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setAlpha(1.0f);
            }
        }
        if (z) {
            refreshAppearance();
            onThreeFlashConfigure();
            onThreeFlashSecondaryViewShowed();
        }
        boolean z2 = this.effectsAttached;
        if (z2) {
            FlashlightEffectHost flashlightEffectHost = this.effectHost;
            if (flashlightEffectHost != null) {
                ((BaseFlashlightEffectHost) flashlightEffectHost).release();
            }
            this.effectHost = null;
            this.effectsAttached = false;
        }
        if (z2) {
            attachFlashlightEffectsInternal();
        }
        Function0 function0 = this.onSecondaryStructureRebuilt;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void refreshAppearance() {
        if (QsColorUtil.isGlobalThemeApplied(getContext())) {
            int color = getContext().getColor(R.color.status_bar_qs_tile_label_color);
            TextView textView = this.mFlashlightText;
            if (textView != null) {
                textView.setTextColor(color);
            }
            TextView textView2 = this.mFlashlightTorchText;
            if (textView2 != null) {
                textView2.setTextColor(color);
            }
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
            ImageView imageView = this.mFlashlightIconShell;
            if (imageView != null) {
                imageView.setImageTintList(colorStateListValueOf);
            }
            View view = this.mFlashlightButtonIcon;
            ImageView imageView2 = view instanceof ImageView ? (ImageView) view : null;
            if (imageView2 != null) {
                imageView2.setImageTintList(colorStateListValueOf);
            }
            OplusFlashlightDashedArcView oplusFlashlightDashedArcView = this.mFlashlightDashedArc;
            if (oplusFlashlightDashedArcView != null) {
                oplusFlashlightDashedArcView.setArcColor(ColorUtils.setAlphaComponent(color, 66));
            }
        } else if (QsColorUtil.isNeedDarkThemeColor(getContext(), false)) {
            TextView textView3 = this.mFlashlightText;
            if (textView3 != null) {
                textView3.setTextColor(getContext().getColor(R.color.qs_flashlight_secondary_primary_night));
            }
            TextView textView4 = this.mFlashlightTorchText;
            if (textView4 != null) {
                textView4.setTextColor(getContext().getColor(R.color.coui_color_primary_neutral_night));
            }
            bindFlashlightShellButtonArc(getNightDrawableContext());
        } else if (QsColorUtil.isTextNeedUseLightColorWhenLight(getContext(), QsColorUtil.getQsColorState())) {
            int color2 = getContext().getColor(R.color.qs_flashlight_secondary_primary_night);
            TextView textView5 = this.mFlashlightText;
            if (textView5 != null) {
                textView5.setTextColor(color2);
            }
            TextView textView6 = this.mFlashlightTorchText;
            if (textView6 != null) {
                textView6.setTextColor(color2);
            }
            bindFlashlightShellButtonArc(getNightDrawableContext());
        } else {
            int color3 = getContext().getColor(R.color.status_bar_qs_highlight_tile_label_color);
            TextView textView7 = this.mFlashlightText;
            if (textView7 != null) {
                textView7.setTextColor(color3);
            }
            TextView textView8 = this.mFlashlightTorchText;
            if (textView8 != null) {
                textView8.setTextColor(color3);
            }
            bindFlashlightShellButtonArc(getContext());
        }
        View viewFindViewById = findViewById(R.id.flashlight_dialog_outer_scrim);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(getContext().getColor(((Boolean) this.isLowGaussian$delegate.getValue()).booleanValue() ? R.color.qs_flashlight_dialog_outer_scrim_low : R.color.qs_flashlight_dialog_outer_scrim_high));
        }
    }

    public final void renderRestrictSecondaryText(Integer num) {
        TextView textView = this.mFlashlightTorchText;
        if (textView != null) {
            if (num == null) {
                textView.setVisibility(8);
            } else {
                textView.setText(num.intValue());
                textView.setVisibility(0);
            }
        }
    }

    public final void renderSwitchState(boolean z) {
        View view;
        boolean z2 = this.mIsFlashLightOn;
        this.mIsFlashLightOn = z;
        int i = z ? R.string.qs_flashlight_on : R.string.qs_flashlight_off;
        TextView textView = this.mFlashlightText;
        if (textView != null) {
            textView.setText(i);
        }
        String string = getContext().getString(z ? R.string.notification_flashlight_hasopen : R.string.notification_flashlight_hasclose);
        View view2 = this.mFlashlightCard;
        if (view2 != null) {
            view2.setContentDescription(string);
        }
        if (z2 != z && isShown() && (view = this.mFlashlightCard) != null) {
            view.announceForAccessibility(string);
        }
        this.mFlashlightButtonIconAnimator.setFlashlightStatus(z);
    }

    public final void setCardEnabled(boolean z) {
        View view = this.mFlashlightCard;
        if (view != null) {
            view.setEnabled(z);
        }
    }

    public final void setEffectsAttached(boolean z) {
        this.effectsAttached = z;
    }

    public final void setOnSecondaryStructureRebuilt(Function0 function0) {
        this.onSecondaryStructureRebuilt = function0;
    }

    public void updateLiteEffectColorTemperature(int i) {
    }
}
