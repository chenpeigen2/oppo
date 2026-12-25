package com.coui.appcompat.state;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class StatefulDrawable extends Drawable implements DrawableStateProxy, IStateEffect {
    public final DrawableStateManager mDrawableStateManager;

    public StatefulDrawable(String str) {
        this.mDrawableStateManager = new DrawableStateManager(str, this);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final int getTouchType() {
        return this.mDrawableStateManager.getTouchType();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        this.mDrawableStateManager.getClass();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        this.mDrawableStateManager.onStateChange(iArr);
        return super.onStateChange(iArr);
    }

    public abstract /* synthetic */ void setAnimateEnabled(boolean z);

    public void setDrawableEnabled(boolean z) {
        this.mDrawableStateManager.setDrawableEnabled(z);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setFocusEntered() {
        this.mDrawableStateManager.setFocusEntered();
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setFocusExited() {
        this.mDrawableStateManager.setFocusExited();
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setHoverEntered() {
        this.mDrawableStateManager.setHoverEntered();
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setHoverExited() {
        this.mDrawableStateManager.setHoverExited();
    }

    public void setTouchEntered() {
        this.mDrawableStateManager.setTouchEntered();
    }

    public void setTouchExited() {
        this.mDrawableStateManager.setTouchExited();
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setTouchSelectEntered() {
        this.mDrawableStateManager.setTouchSelectEntered();
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setTouchSelectExited() {
        this.mDrawableStateManager.setTouchSelectExited();
    }
}
