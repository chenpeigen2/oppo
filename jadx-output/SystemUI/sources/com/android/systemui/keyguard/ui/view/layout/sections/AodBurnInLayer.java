package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.helper.widget.Layer;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AodBurnInLayer extends Layer {
    private final ViewTreeObserver.OnPreDrawListener _predrawListener;
    public float _scaleX;
    public float _scaleY;
    public float _translationX;
    public float _translationY;

    public AodBurnInLayer(Context context) {
        super(context);
        this._scaleX = 1.0f;
        this._scaleY = 1.0f;
        AodBurnInLayer$_predrawListener$1 aodBurnInLayer$_predrawListener$1 = new AodBurnInLayer$_predrawListener$1();
        aodBurnInLayer$_predrawListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._predrawListener = aodBurnInLayer$_predrawListener$1;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void addView(View view) {
        if (view == null || ArraysKt___ArraysKt.contains(getReferencedIds(), view.getId())) {
            return;
        }
        super.addView(view);
    }

    @Override // android.view.View
    public float getScaleX() {
        return this._scaleX;
    }

    @Override // android.view.View
    public float getScaleY() {
        return this._scaleY;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this._translationX;
    }

    @Override // android.view.View
    public float getTranslationY() {
        return this._translationY;
    }

    public final void registerListener(View view) {
    }

    @Override // androidx.constraintlayout.helper.widget.Layer, android.view.View
    public void setScaleX(float f) {
        this._scaleX = f;
        super.setScaleX(f);
    }

    @Override // androidx.constraintlayout.helper.widget.Layer, android.view.View
    public void setScaleY(float f) {
        this._scaleY = f;
        super.setScaleY(f);
    }

    @Override // androidx.constraintlayout.helper.widget.Layer, android.view.View
    public void setTranslationX(float f) {
        this._translationX = f;
        super.setTranslationX(f);
    }

    @Override // androidx.constraintlayout.helper.widget.Layer, android.view.View
    public void setTranslationY(float f) {
        this._translationY = f;
        super.setTranslationY(f);
    }

    public final void unregisterListener(View view) {
    }
}
