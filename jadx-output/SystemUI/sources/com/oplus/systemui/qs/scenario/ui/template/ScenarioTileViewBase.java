package com.oplus.systemui.qs.scenario.ui.template;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.TextSwitcher;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.TileIconColorState;
import com.oplus.systemui.qs.base.res.widget.QSIconViewProxy;
import com.oplus.systemui.qs.scenario.ui.template.ScenarioTileViewBase;
import com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.view.TextSwitcherExtKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ScenarioTileViewBase extends QsDetailTileBaseView {
    public static final Companion Companion = new Companion();
    private static final COUISpringInterpolator LABEL_ACTIVE_INTERPOLATOR = new COUISpringInterpolator(0.9d, 0.0d);
    private AnimatorSet labelAnimatorSet;
    private Boolean lastSecondLabelVisible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScenarioTileViewBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public static final void access$startLabelAnim(final ScenarioTileViewBase scenarioTileViewBase, View view, final View view2, float f, final boolean z, final CharSequence charSequence, final CharSequence charSequence2) {
        AnimatorSet animatorSet = scenarioTileViewBase.labelAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        final AnimatorSet animatorSet2 = new AnimatorSet();
        Animator[] animatorArr = new Animator[3];
        Property property = View.TRANSLATION_Y;
        animatorArr[0] = createObjectAnimator(view, property, view.getTranslationY(), z ? 0.0f : f, z);
        float translationY = view2.getTranslationY();
        if (z) {
            f = 0.0f;
        }
        animatorArr[1] = createObjectAnimator(view2, property, translationY, f, z);
        animatorArr[2] = createObjectAnimator(view2, View.ALPHA, view2.getAlpha(), z ? 1.0f : 0.0f, z);
        animatorSet2.playTogether(animatorArr);
        animatorSet2.setStartDelay(z ? 17L : 0L);
        animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.qs.scenario.ui.template.ScenarioTileViewBase$startLabelAnim$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                ref$BooleanRef.element = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (!ref$BooleanRef.element && !z) {
                    ScenarioTileViewBase scenarioTileViewBase2 = scenarioTileViewBase;
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    ScenarioTileViewBase.Companion companion = ScenarioTileViewBase.Companion;
                    scenarioTileViewBase2.applyLabelTexts(charSequence3, charSequence4, true);
                    view2.setVisibility(scenarioTileViewBase.getSecondLabelHiddenVisibility());
                }
                if (scenarioTileViewBase.labelAnimatorSet == animatorSet2) {
                    scenarioTileViewBase.labelAnimatorSet = null;
                }
            }
        });
        animatorSet2.start();
        scenarioTileViewBase.labelAnimatorSet = animatorSet2;
    }

    public static ObjectAnimator createObjectAnimator(View view, Property property, float f, float f2, boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f, f2);
        objectAnimatorOfFloat.setDuration(z ? 400L : 350L);
        objectAnimatorOfFloat.setInterpolator(LABEL_ACTIVE_INTERPOLATOR);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextSwitcher getLabelSwitcher() {
        return (TextSwitcher) findViewById(R.id.tile_label);
    }

    private final TextSwitcher getSecondLabelSwitcher() {
        return (TextSwitcher) findViewById(R.id.tile_label_desc);
    }

    public static TextView getSwitcherTextView(TextSwitcher textSwitcher) {
        View currentView = textSwitcher != null ? textSwitcher.getCurrentView() : null;
        TextView textView = currentView instanceof TextView ? (TextView) currentView : null;
        if (textView != null) {
            return textView;
        }
        View childAt = textSwitcher != null ? textSwitcher.getChildAt(0) : null;
        if (childAt instanceof TextView) {
            return (TextView) childAt;
        }
        return null;
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView
    public void applyLabelColor(ColorStateList colorStateList) {
        TextSwitcher labelSwitcher = getLabelSwitcher();
        if (labelSwitcher != null) {
            TextSwitcherExtKt.setTextColor(labelSwitcher, colorStateList);
        } else {
            super.applyLabelColor(colorStateList);
        }
    }

    public final void applyLabelTexts(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        TextSwitcher labelSwitcher = getLabelSwitcher();
        if (labelSwitcher != null) {
            TextView switcherTextView = getSwitcherTextView(labelSwitcher);
            if (!Intrinsics.areEqual(charSequence, switcherTextView != null ? switcherTextView.getText() : null)) {
                if (z) {
                    labelSwitcher.setCurrentText(charSequence);
                } else {
                    labelSwitcher.setText(charSequence);
                }
            }
        }
        TextSwitcher secondLabelSwitcher = getSecondLabelSwitcher();
        if (secondLabelSwitcher != null) {
            TextView switcherTextView2 = getSwitcherTextView(secondLabelSwitcher);
            if (Intrinsics.areEqual(charSequence2, switcherTextView2 != null ? switcherTextView2.getText() : null)) {
                return;
            }
            if (z) {
                secondLabelSwitcher.setCurrentText(charSequence2);
            } else {
                secondLabelSwitcher.setText(charSequence2);
            }
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView
    public void applySecondLabelColor(ColorStateList colorStateList) {
        TextSwitcher secondLabelSwitcher = getSecondLabelSwitcher();
        if (secondLabelSwitcher != null) {
            TextSwitcherExtKt.setTextColor(secondLabelSwitcher, colorStateList);
        } else {
            super.applySecondLabelColor(colorStateList);
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView
    public View getLabelHostView() {
        TextSwitcher labelSwitcher = getLabelSwitcher();
        return labelSwitcher != null ? labelSwitcher : super.getLabelHostView();
    }

    public int getSecondLabelHiddenVisibility() {
        return 4;
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView
    public View getSecondLabelHostView() {
        TextSwitcher secondLabelSwitcher = getSecondLabelSwitcher();
        return secondLabelSwitcher != null ? secondLabelSwitcher : super.getSecondLabelHostView();
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public void onDrawableUpdate() {
        getBgDrawable().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getScenarioTileViewDrawable().getValue(), getIvBg(), true, 4));
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public void onOutlineUpdate() {
        getBgDrawable().setPathProvider((CornerOutlineProvider) SepQSResPool.INSTANCE.getTileOutline().getValue());
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView
    public TextView provideLabelTextView() {
        TextView switcherTextView = getSwitcherTextView(getLabelSwitcher());
        return switcherTextView == null ? super.provideLabelTextView() : switcherTextView;
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView
    public TextView provideSecondLabelTextView() {
        TextView switcherTextView = getSwitcherTextView(getSecondLabelSwitcher());
        return switcherTextView == null ? super.provideSecondLabelTextView() : switcherTextView;
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView
    public void refreshLabel(QSTile.State state) {
        TextSwitcher labelSwitcher = getLabelSwitcher();
        TextSwitcher secondLabelSwitcher = getSecondLabelSwitcher();
        if (labelSwitcher == null || secondLabelSwitcher == null) {
            super.refreshLabel(state);
            return;
        }
        boolean zShouldShowSecondLabel = shouldShowSecondLabel(state);
        Boolean bool = this.lastSecondLabelVisible;
        boolean z = (bool == null || bool.equals(Boolean.valueOf(zShouldShowSecondLabel)) || !isAttachedToWindow()) ? false : true;
        if (!z || zShouldShowSecondLabel) {
            applyLabelTexts(state.label, state.secondaryLabel, z);
        }
        CharSequence charSequence = state.label;
        CharSequence charSequence2 = state.secondaryLabel;
        View labelHostView = getLabelHostView();
        View secondLabelHostView = getSecondLabelHostView();
        ScenarioTileViewBase$updateLabelTranslation$1 scenarioTileViewBase$updateLabelTranslation$1 = new ScenarioTileViewBase$updateLabelTranslation$1();
        scenarioTileViewBase$updateLabelTranslation$1.this$0 = this;
        scenarioTileViewBase$updateLabelTranslation$1.$secondLabelHost = secondLabelHostView;
        scenarioTileViewBase$updateLabelTranslation$1.$shouldShowSecondLabel = zShouldShowSecondLabel;
        scenarioTileViewBase$updateLabelTranslation$1.$labelHost = labelHostView;
        scenarioTileViewBase$updateLabelTranslation$1.$targetLabel = charSequence;
        scenarioTileViewBase$updateLabelTranslation$1.$targetSecondLabel = charSequence2;
        VarHandle.storeStoreFence();
        secondLabelHostView.post(scenarioTileViewBase$updateLabelTranslation$1);
    }

    public boolean shouldShowSecondLabel(QSTile.State state) {
        int i = state.state;
        return (i == 1 || i == 0 || TextUtils.isEmpty(state.secondaryLabel)) ? false : true;
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void updateIconTint() {
        TileIconColorState tileIconColorState = (TileIconColorState) SepQSResPool.INSTANCE.getDetailTileIconColorState().getValue();
        QSIconViewProxy iconViewProxy = getIconViewProxy();
        ColorStateList colorStateList = null;
        if (tileIconColorState != null) {
            QSTile.State state = getState();
            colorStateList = tileIconColorState.getColorStateList(state != null ? Integer.valueOf(state.colorfulConfig) : null);
        }
        iconViewProxy.setTintList(colorStateList);
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView
    public final void updateSize() {
    }

    public ScenarioTileViewBase(Context context, int i) {
        this(context, null, i);
    }
}
