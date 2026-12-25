package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFlashlightButtonIconAnimator {
    public static final Companion Companion = new Companion();
    public final float offTranslationYPx;
    private COUISpringAnimation onEffectSpringAnimation;
    private View onEffectView;
    private COUISpringAnimation springAnimation;
    private List<? extends View> translationViews = CollectionsKt__CollectionsKt.emptyList();
    public boolean isFlashlightOn = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusFlashlightButtonIconAnimator(Context context) {
        this.offTranslationYPx = context.getResources().getDimension(R.dimen.qs_flashlight_button_icon_off_translation_y);
    }

    public static COUISpringAnimation createSpringAnimation(View view, COUIDynamicAnimation.AnonymousClass1 anonymousClass1, float f, float f2, OplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0 oplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0) {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(anonymousClass1, view);
        cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(0.3f).setResponse(0.5f));
        cOUISpringAnimation.setMinimumVisibleChange(f2);
        cOUISpringAnimation.setStartValue(f);
        if (oplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0 != null) {
            OplusFlashlightButtonIconAnimator$createSpringAnimation$1$1$1 oplusFlashlightButtonIconAnimator$createSpringAnimation$1$1$1 = new OplusFlashlightButtonIconAnimator$createSpringAnimation$1$1$1();
            oplusFlashlightButtonIconAnimator$createSpringAnimation$1$1$1.$listener = oplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0;
            oplusFlashlightButtonIconAnimator$createSpringAnimation$1$1$1.$view = view;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(oplusFlashlightButtonIconAnimator$createSpringAnimation$1$1$1);
        }
        return cOUISpringAnimation;
    }

    public final void bind(List<? extends View> list, View view, boolean z) {
        boolean z2;
        List<? extends View> list2 = this.translationViews;
        if (list2.size() != list.size()) {
            z2 = false;
            break;
        }
        Iterable indices = CollectionsKt__CollectionsKt.getIndices(list2);
        if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
            IntIterator it = indices.iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                if (list2.get(iNextInt) != list.get(iNextInt)) {
                    z2 = false;
                    break;
                }
            }
        }
        z2 = true;
        boolean z3 = this.onEffectView == view;
        if (z2 && z3) {
            return;
        }
        if (!z2) {
            COUISpringAnimation cOUISpringAnimation = this.springAnimation;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
            this.springAnimation = null;
            this.translationViews = list;
            float f = z ? 0.0f : this.offTranslationYPx;
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).setTranslationY(f);
            }
        }
        if (!z3) {
            COUISpringAnimation cOUISpringAnimation2 = this.onEffectSpringAnimation;
            if (cOUISpringAnimation2 != null) {
                cOUISpringAnimation2.cancel();
            }
            this.onEffectSpringAnimation = null;
            this.onEffectView = view;
            if (view != null) {
                if (z) {
                    view.setVisibility(0);
                    view.setAlpha(1.0f);
                } else {
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
            }
        }
        this.isFlashlightOn = z;
    }

    public final void release() {
        COUISpringAnimation cOUISpringAnimation = this.springAnimation;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.springAnimation = null;
        this.translationViews = CollectionsKt__CollectionsKt.emptyList();
        COUISpringAnimation cOUISpringAnimation2 = this.onEffectSpringAnimation;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        this.onEffectSpringAnimation = null;
        this.onEffectView = null;
    }

    public final void setFlashlightStatus(boolean z) {
        if (this.isFlashlightOn == z) {
            return;
        }
        this.isFlashlightOn = z;
        float f = z ? 0.0f : this.offTranslationYPx;
        View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.translationViews);
        if (view != null) {
            COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = this.springAnimation;
            if (cOUISpringAnimationCreateSpringAnimation == null) {
                cOUISpringAnimationCreateSpringAnimation = createSpringAnimation(view, COUIDynamicAnimation.TRANSLATION_Y, view.getTranslationY(), 0.01f, null);
                OplusFlashlightButtonIconAnimator$animateTo$animation$1$1 oplusFlashlightButtonIconAnimator$animateTo$animation$1$1 = new OplusFlashlightButtonIconAnimator$animateTo$animation$1$1();
                oplusFlashlightButtonIconAnimator$animateTo$animation$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                cOUISpringAnimationCreateSpringAnimation.addUpdateListener(oplusFlashlightButtonIconAnimator$animateTo$animation$1$1);
                this.springAnimation = cOUISpringAnimationCreateSpringAnimation;
            }
            cOUISpringAnimationCreateSpringAnimation.animateToFinalPosition(f);
        }
        float f2 = z ? 1.0f : 0.0f;
        View view2 = this.onEffectView;
        if (view2 == null) {
            return;
        }
        if (f2 > 0.0f) {
            view2.setVisibility(0);
        }
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation2 = this.onEffectSpringAnimation;
        if (cOUISpringAnimationCreateSpringAnimation2 == null) {
            float alpha = view2.getAlpha();
            OplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0 oplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0 = new OplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0();
            oplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimationCreateSpringAnimation2 = createSpringAnimation(view2, COUIDynamicAnimation.ALPHA, alpha, 0.00390625f, oplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0);
            this.onEffectSpringAnimation = cOUISpringAnimationCreateSpringAnimation2;
        }
        cOUISpringAnimationCreateSpringAnimation2.animateToFinalPosition(f2);
    }
}
