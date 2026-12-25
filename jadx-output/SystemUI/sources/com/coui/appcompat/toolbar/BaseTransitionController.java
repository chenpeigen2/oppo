package com.coui.appcompat.toolbar;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class BaseTransitionController {
    private static final float BLUR_QUANTIZE_STEP = 0.5f;
    protected static final float MIN_VISIBLE_CHANGE_SCALE = 0.001f;
    protected static final float VIEW_PROP_RESTING_STATE = 0.99f;
    protected final boolean mBlurEnabled;
    protected final List<COUISpringAnimation> mRunningAnimations = new ArrayList();
    protected final Set<View> mAnimatedViews = new HashSet();
    protected final Map<View, Float> mCurrentBlur = new HashMap();
    protected final Map<View, Float> mAppliedBlurRadius = new HashMap();

    public BaseTransitionController() {
        COUIMaterialStateManager.INSTANCE.getClass();
        this.mBlurEnabled = COUIMaterialStateManager.MATERIAL_BLUR_ENABLE;
    }

    private void applyBlurApi31(View view, float f) {
        float fRound = f <= 0.5f ? 0.0f : Math.round(f / 0.5f) * 0.5f;
        Float f2 = this.mAppliedBlurRadius.get(view);
        if (f2 == null || Float.compare(f2.floatValue(), fRound) != 0) {
            this.mAppliedBlurRadius.put(view, Float.valueOf(fRound));
            if (fRound <= 0.0f) {
                view.setRenderEffect(null);
            } else {
                view.setRenderEffect(RenderEffect.createBlurEffect(fRound, fRound, Shader.TileMode.CLAMP));
            }
        }
    }

    private void cancelSpringAnimationsInList() {
        for (int size = this.mRunningAnimations.size() - 1; size >= 0; size--) {
            COUISpringAnimation cOUISpringAnimation = this.mRunningAnimations.get(size);
            if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
                cOUISpringAnimation.cancel();
            }
        }
    }

    private static void clearBlurApi31(View view) {
        view.setRenderEffect(null);
    }

    public static void clearBlurEffect(View view) {
        clearBlurApi31(view);
    }

    public void applyBlur(View view, float f) {
        if (this.mBlurEnabled) {
            applyBlurApi31(view, f);
        }
    }

    public void cancelAll() {
        cancelSpringAnimationsInList();
        this.mRunningAnimations.clear();
    }

    public abstract boolean isAtRestingState(View view);

    public abstract void resetView(View view);
}
