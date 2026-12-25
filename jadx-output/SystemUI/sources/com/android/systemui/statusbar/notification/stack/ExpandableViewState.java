package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import com.android.app.animation.Interpolators;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplusos.systemui.common.BaseBinder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ExpandableViewState extends ViewState {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int clipBottomAmount;
    public int clipTopAmount;
    public boolean headsUpIsVisible;
    public int height;
    public boolean hideSensitive;
    public boolean inShelf;
    public int location;
    public OplusExpandableViewStateEx mExpandableViewStateEx;
    public int notGoneIndex;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ExpandableViewState$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ ExpandableView val$child;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.val$child.setActualHeight(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    public ExpandableViewState() {
        super(true);
        this.mExpandableViewStateEx = (OplusExpandableViewStateEx) makeEx();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void animateTo(android.view.View r20, com.android.systemui.statusbar.notification.stack.AnimationProperties r21) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ExpandableViewState.animateTo(android.view.View, com.android.systemui.statusbar.notification.stack.AnimationProperties):void");
    }

    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    public void applyToView(View view) {
        OplusExpandableViewStateEx oplusExpandableViewStateEx = this.mExpandableViewStateEx;
        if (oplusExpandableViewStateEx != null) {
            oplusExpandableViewStateEx.beforeApplyToView(view);
        }
        super.applyToView(view);
        if (view instanceof ExpandableView) {
            ExpandableView expandableView = (ExpandableView) view;
            int actualHeight = expandableView.getActualHeight();
            int i = this.height;
            if (actualHeight != i) {
                expandableView.setFinalActualHeight(i);
            }
            expandableView.setHideSensitive(this.hideSensitive, false, 0L, 0L);
            float clipTopAmount = expandableView.getClipTopAmount();
            int i2 = this.clipTopAmount;
            if (clipTopAmount != i2) {
                expandableView.setClipTopAmount(i2);
            }
            this.mExpandableViewStateEx.getClass();
            expandableView.setTransformingInShelf(false);
            expandableView.setInShelf(this.inShelf);
            if (this.headsUpIsVisible) {
                expandableView.markHeadsUpSeen();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    public void cancelAnimations(View view) {
        super.cancelAnimations(view);
        PhysicsProperty physicsProperty = ExpandableView.HEIGHT_PROPERTY;
        ViewState.abortAnimation(view, R.id.height_animator_tag);
        ViewState.abortAnimation(view, R.id.top_inset_animator_tag);
        this.mExpandableViewStateEx.cancelAnimations(view);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    public void copyFrom(ViewState viewState) {
        super.copyFrom(viewState);
        if (viewState instanceof ExpandableViewState) {
            ExpandableViewState expandableViewState = (ExpandableViewState) viewState;
            this.height = expandableViewState.height;
            this.hideSensitive = expandableViewState.hideSensitive;
            this.clipTopAmount = expandableViewState.clipTopAmount;
            this.notGoneIndex = expandableViewState.notGoneIndex;
            this.location = expandableViewState.location;
            this.headsUpIsVisible = expandableViewState.headsUpIsVisible;
            this.mExpandableViewStateEx.copyFrom(expandableViewState.mExpandableViewStateEx);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    public final BaseBinder makeEx() {
        if (this.mExpandableViewStateEx == null) {
            OplusExpandableViewStateEx oplusExpandableViewStateEx = (OplusExpandableViewStateEx) DependencyEx.sDependency.createNewInstance(OplusExpandableViewStateEx.class);
            this.mExpandableViewStateEx = oplusExpandableViewStateEx;
            oplusExpandableViewStateEx.setBase(this);
        }
        return this.mExpandableViewStateEx;
    }

    public final void startClipAnimation(final ExpandableView expandableView, AnimationProperties animationProperties, final boolean z) {
        int i = R.id.bottom_inset_animator_start_value_tag;
        Integer num = (Integer) expandableView.getTag(z ? R.id.top_inset_animator_start_value_tag : R.id.bottom_inset_animator_start_value_tag);
        int i2 = R.id.bottom_inset_animator_end_value_tag;
        Integer num2 = (Integer) expandableView.getTag(z ? R.id.top_inset_animator_end_value_tag : R.id.bottom_inset_animator_end_value_tag);
        int i3 = z ? this.clipTopAmount : this.clipBottomAmount;
        if (num2 == null || num2.intValue() != i3) {
            int i4 = R.id.bottom_inset_animator_tag;
            ValueAnimator valueAnimator = (ValueAnimator) expandableView.getTag(z ? R.id.top_inset_animator_tag : R.id.bottom_inset_animator_tag);
            AnimationFilter animationFilter = animationProperties.getAnimationFilter();
            if ((z && !animationFilter.animateTopInset) || !z) {
                if (valueAnimator == null) {
                    if (z) {
                        expandableView.setClipTopAmount(i3);
                        return;
                    } else {
                        expandableView.setClipBottomAmount(i3);
                        return;
                    }
                }
                PropertyValuesHolder[] values = valueAnimator.getValues();
                int iIntValue = num.intValue() + (i3 - num2.intValue());
                values[0].setIntValues(iIntValue, i3);
                if (z) {
                    i = R.id.top_inset_animator_start_value_tag;
                }
                expandableView.setTag(i, Integer.valueOf(iIntValue));
                if (z) {
                    i2 = R.id.top_inset_animator_end_value_tag;
                }
                expandableView.setTag(i2, Integer.valueOf(i3));
                valueAnimator.setCurrentPlayTime(valueAnimator.getCurrentPlayTime());
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(z ? expandableView.getClipTopAmount() : expandableView.getClipBottomAmount(), i3);
            ExpandableViewState$$ExternalSyntheticLambda2 expandableViewState$$ExternalSyntheticLambda2 = new ExpandableViewState$$ExternalSyntheticLambda2();
            expandableViewState$$ExternalSyntheticLambda2.f$0 = z;
            expandableViewState$$ExternalSyntheticLambda2.f$1 = expandableView;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(expandableViewState$$ExternalSyntheticLambda2);
            valueAnimatorOfInt.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            valueAnimatorOfInt.setDuration(ViewState.cancelAnimatorAndGetNewDuration(valueAnimator, animationProperties.duration));
            if (animationProperties.delay > 0 && (valueAnimator == null || valueAnimator.getAnimatedFraction() == 0.0f)) {
                valueAnimatorOfInt.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(null);
            if (animationFinishListener != null) {
                valueAnimatorOfInt.addListener(animationFinishListener);
            }
            valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.stack.ExpandableViewState.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    int i5;
                    ExpandableView expandableView2 = expandableView;
                    if (z) {
                        int i6 = ExpandableViewState.$r8$clinit;
                        i5 = R.id.top_inset_animator_tag;
                    } else {
                        int i7 = ExpandableViewState.$r8$clinit;
                        i5 = R.id.bottom_inset_animator_tag;
                    }
                    expandableView2.setTag(i5, null);
                    expandableView.setTag(z ? R.id.top_inset_animator_start_value_tag : R.id.bottom_inset_animator_start_value_tag, null);
                    expandableView.setTag(z ? R.id.top_inset_animator_end_value_tag : R.id.bottom_inset_animator_end_value_tag, null);
                }
            });
            ViewState.startAnimator(valueAnimatorOfInt, animationFinishListener);
            expandableView.setTag(z ? R.id.top_inset_animator_tag : R.id.bottom_inset_animator_tag, valueAnimatorOfInt);
            if (z) {
                i = R.id.top_inset_animator_start_value_tag;
            }
            expandableView.setTag(i, Integer.valueOf(z ? expandableView.getClipTopAmount() : expandableView.getClipBottomAmount()));
            if (z) {
                i2 = R.id.top_inset_animator_end_value_tag;
            }
            expandableView.setTag(i2, Integer.valueOf(i3));
            if (z) {
                i4 = R.id.top_inset_animator_tag;
            }
            this.rowAnimatorExt.onAnimatorStart(expandableView, valueAnimatorOfInt, i4);
        }
    }
}
