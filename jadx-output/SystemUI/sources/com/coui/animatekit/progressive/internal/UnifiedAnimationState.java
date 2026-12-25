package com.coui.animatekit.progressive.internal;

import android.view.View;
import com.coui.animatekit.core.engine.OplusAnimator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UnifiedAnimationState {
    private OplusAnimator animator;
    public float desiredTranslationX;
    public float springValue;
    public int targetOffsetX;
    private List<? extends View> views = CollectionsKt__CollectionsKt.emptyList();

    public final OplusAnimator getAnimator() {
        return this.animator;
    }

    public final float getDesiredTranslationX() {
        return this.desiredTranslationX;
    }

    public final float getSpringValue() {
        return this.springValue;
    }

    public final int getTargetOffsetX() {
        return this.targetOffsetX;
    }

    public final List<View> getViews() {
        return this.views;
    }

    public final void reset() {
        this.views = CollectionsKt__CollectionsKt.emptyList();
        this.targetOffsetX = 0;
        this.springValue = 0.0f;
        this.desiredTranslationX = 0.0f;
        this.animator = null;
    }

    public final void setAnimator(OplusAnimator oplusAnimator) {
        this.animator = oplusAnimator;
    }

    public final void setDesiredTranslationX(float f) {
        this.desiredTranslationX = f;
    }

    public final void setSpringValue(float f) {
        this.springValue = f;
    }

    public final void setTargetOffsetX(int i) {
        this.targetOffsetX = i;
    }

    public final void setViews(List<? extends View> list) {
        this.views = list;
    }
}
