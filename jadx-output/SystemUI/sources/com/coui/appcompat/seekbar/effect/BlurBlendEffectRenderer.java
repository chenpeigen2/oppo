package com.coui.appcompat.seekbar.effect;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.effect.IEffectRenderer;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.oplus.view.material.OplusMaterialBaseParams;
import com.oplus.view.material.OplusMaterialCornerParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BlurBlendEffectRenderer implements IEffectRenderer {
    public static final Companion Companion = new Companion();
    private static final String LAYER1_COLOR = "#66333333";
    private static final String LAYER2_COLOR = "#4DFFFFFF";
    private final View hostView;
    public boolean mEnabled;
    private final Rect mBaseRect = new Rect();
    private EffectParams mParams = new EffectParams();
    public float mLastBgRadius = -1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public BlurBlendEffectRenderer(View view) {
        this.hostView = view;
    }

    public final void clearOnDetach() {
        if (this.mEnabled) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, this.hostView);
            this.mEnabled = false;
        }
        this.mLastBgRadius = -1.0f;
        this.mBaseRect.setEmpty();
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void drawEffect(Canvas canvas, SeekBarState seekBarState, float f) {
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public DrawPhase getDrawPhase() {
        return IEffectRenderer.DefaultImpls.getDrawPhase(this);
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public EffectParams getEffectParams() {
        return this.mParams;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public final boolean isEnabled() {
        return this.mEnabled;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void setEffectParams(EffectParams effectParams) {
        this.mParams = effectParams;
    }

    public final void updateBaseParams(RectF rectF, float f) {
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        Rect rect = this.mBaseRect;
        boolean z = (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) ? false : true;
        boolean z2 = this.mLastBgRadius == f;
        if (z || !z2) {
            if (z) {
                rect.set(i, i2, i3, i4);
                COUIMaterialEffect.setBaseParams(this.hostView, new OplusMaterialBaseParams(0, this.mBaseRect));
            }
            if (z2) {
                return;
            }
            this.mLastBgRadius = f;
            COUIMaterialEffect.setCornerParams(this.hostView, new OplusMaterialCornerParams(f, 1.0f));
        }
    }

    public final void updateState(boolean z, boolean z2) {
        boolean z3 = (z || z2 || COUIMaterialStateManager.INSTANCE.isLowAnimationLevel() || !COUIMaterialStateManager.materialVersionCheck()) ? false : true;
        if (z3 == this.mEnabled) {
            return;
        }
        if (z3) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(RenderEffect.createColorFilterEffect(new BlendModeColorFilter(Color.parseColor(LAYER2_COLOR), BlendMode.SOFT_LIGHT), RenderEffect.createColorFilterEffect(new BlendModeColorFilter(Color.parseColor(LAYER1_COLOR), BlendMode.LIGHTEN), RenderEffect.createBlurEffect(30.0f, 30.0f, Shader.TileMode.MIRROR))), this.hostView);
        } else {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, this.hostView);
        }
        this.mEnabled = z3;
    }
}
