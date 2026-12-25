package com.coui.appcompat.seekbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.seekbar.core.COUISeekBarAdvanced;
import com.coui.appcompat.seekbar.renderer.IProgressRenderer;
import com.coui.appcompat.seekbar.renderer.IThumbRenderer;
import com.coui.appcompat.seekbar.renderer.TexturedThumbRenderer;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.support.seekbar.R$styleable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUISeekBar extends COUISeekBarAdvanced {
    public static final Companion Companion = new Companion();
    public int mContainerThemeColor;
    public boolean mIsProgressColorCustomized;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSeekBarChangeListener {
        void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z);

        void onStartTrackingTouch(COUISeekBar cOUISeekBar);

        void onStopTrackingTouch(COUISeekBar cOUISeekBar);
    }

    public /* synthetic */ COUISeekBar(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.couiSeekBarStyle : i, (i3 & 8) != 0 ? R.style.COUISeekBar : i2);
    }

    private final TexturedThumbRenderer getTexturedThumbRenderer() {
        IThumbRenderer mThumbRenderer = getMThumbRenderer();
        if (mThumbRenderer instanceof TexturedThumbRenderer) {
            return (TexturedThumbRenderer) mThumbRenderer;
        }
        return null;
    }

    public final void applyProgressThemeColor() {
        int i;
        if (this.mIsProgressColorCustomized || (i = this.mContainerThemeColor) == 0 || i == 0) {
            return;
        }
        getState().setProgressColorStateList$coui_support_seekbar_release(COUIStateListUtil.createColorStateList(this.mContainerThemeColor, COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorDisable)));
        int color = getColor(this, getState().getProgressColorStateList(), this.mContainerThemeColor);
        getState().setProgressColor(color);
        IProgressRenderer mProgressRenderer = getMProgressRenderer();
        if (mProgressRenderer != null) {
            mProgressRenderer.setProgressColor(color);
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public IThumbRenderer createThumbRenderer() {
        return new TexturedThumbRenderer(this);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced, com.coui.appcompat.seekbar.core.COUISeekBarCore, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TexturedThumbRenderer texturedThumbRenderer;
        if (isEnabled()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                TexturedThumbRenderer texturedThumbRenderer2 = getTexturedThumbRenderer();
                if (texturedThumbRenderer2 != null && texturedThumbRenderer2.mIsEnabled) {
                    texturedThumbRenderer2.startTextureAlphaAnim(1.0f);
                    texturedThumbRenderer2.startLayerCAlphaAnim(1.0f, 0.0f, 0.5f);
                }
            } else if ((actionMasked == 1 || actionMasked == 3) && (texturedThumbRenderer = getTexturedThumbRenderer()) != null && texturedThumbRenderer.mIsEnabled) {
                texturedThumbRenderer.startTextureAlphaAnim(0.0f);
                texturedThumbRenderer.startLayerCAlphaAnim(texturedThumbRenderer.mLayerCAlpha, 1.0f, 0.3f);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public float getMinEnlargeHeight() {
        float mMaxBackgroundHeight = getMMaxBackgroundHeight() - getState().getBackgroundHeight();
        if (mMaxBackgroundHeight > 0.0f) {
            return mMaxBackgroundHeight / 2.0f;
        }
        return 0.0f;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced, com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        VibrateUtils.registerHapticObserver(getContext());
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced, com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        TexturedThumbRenderer texturedThumbRenderer = getTexturedThumbRenderer();
        if (texturedThumbRenderer != null) {
            texturedThumbRenderer.cancelAnimations();
        }
        super.onDetachedFromWindow();
        Context context = VibrateUtils.sContext;
        if (context != null) {
            context.getContentResolver().unregisterContentObserver(VibrateUtils.mHapticObserver);
            VibrateUtils.sContext = null;
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced
    public final void onSpotLightEnabledChanged(boolean z) {
        TexturedThumbRenderer texturedThumbRenderer = getTexturedThumbRenderer();
        if (texturedThumbRenderer != null) {
            texturedThumbRenderer.setEnabled(z);
        }
    }

    public final void resolveContainerThemeColor() {
        int identifier = getContext().getResources().getIdentifier("couiColorContainerTheme", "attr", getContext().getPackageName());
        if (identifier != 0) {
            this.mContainerThemeColor = COUIContextUtil.getAttrColor(identifier, 0, getContext());
        }
    }

    public void setGlitterEffectEnabled(boolean z) {
        if (getMGlitterRenderer() != null) {
            getState().setShowGlitterEffect(z);
            invalidate();
        }
    }

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener onSeekBarChangeListener) {
        COUISeekBar$setOnSeekBarChangeListener$1$1 cOUISeekBar$setOnSeekBarChangeListener$1$1;
        if (onSeekBarChangeListener != null) {
            cOUISeekBar$setOnSeekBarChangeListener$1$1 = new COUISeekBar$setOnSeekBarChangeListener$1$1();
            cOUISeekBar$setOnSeekBarChangeListener$1$1.$l = onSeekBarChangeListener;
            VarHandle.storeStoreFence();
        } else {
            cOUISeekBar$setOnSeekBarChangeListener$1$1 = null;
        }
        super.setOnSeekBarChangeListener(cOUISeekBar$setOnSeekBarChangeListener$1$1);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public void setProgressColor(ColorStateList colorStateList) {
        super.setProgressColor(colorStateList);
        if (colorStateList != null) {
            this.mIsProgressColorCustomized = true;
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void updateColors$1() {
        super.updateColors$1();
        resolveContainerThemeColor();
        applyProgressThemeColor();
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced
    public final boolean useDragTransitionAnimation() {
        return true;
    }

    public COUISeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public COUISeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public COUISeekBar(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public COUISeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.obtainStyledAttributes(attributeSet, R$styleable.COUISeekBar, i, i2).recycle();
        resolveContainerThemeColor();
        applyProgressThemeColor();
    }
}
