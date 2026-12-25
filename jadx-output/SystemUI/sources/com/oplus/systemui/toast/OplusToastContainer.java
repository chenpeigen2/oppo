package com.oplus.systemui.toast;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.agsl.ShadowEdge;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.toast.olivelink.OplusToastBlurParams;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.motion.MotionBlurHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusToastContainer extends LinearLayout {
    public boolean mIsSubDisPlayShow;
    public boolean motionBlurEnabled;
    private COUIShadowEdgeDrawable shadowEdgeDrawable;
    public float strokeCornerRadius;

    public /* synthetic */ OplusToastContainer(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final void applyStrokeCorner() {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.shadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            ShadowEdge.CornerType cornerType = ShadowEdge.CornerType.COMMON;
            cOUIShadowEdgeDrawable.setCornerType(0);
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.shadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable2 != null) {
            cOUIShadowEdgeDrawable2.setCornerRadius(this.strokeCornerRadius);
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable3 = this.shadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable3 != null) {
            cOUIShadowEdgeDrawable3.setWeight(OplusToastBlurParams.INSTANCE.getBLUR_TOAST_RADIUS_WEIGHT().get().floatValue());
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        ViewBlurProxy viewBlurProxy;
        Drawable background = getBackground();
        AutoBlurDrawable autoBlurDrawable = background instanceof AutoBlurDrawable ? (AutoBlurDrawable) background : null;
        if (autoBlurDrawable != null && (viewBlurProxy = autoBlurDrawable.getViewBlurProxy()) != null) {
            MotionBlurHelper motionBlurHelper$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon = viewBlurProxy.getMotionBlurHelper$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon();
            Trace.traceBegin(8L, "motionBlurHelper-refreshMotionBlurAmount");
            motionBlurHelper$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon.tryRefreshBlurAmount$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon();
            Trace.traceEnd(8L);
        }
        super.draw(canvas);
    }

    public final void init(boolean z) {
        this.motionBlurEnabled = z;
        boolean baseSubDisplayShow = OplusSubDisplayUtils.Companion.getInstance(((LinearLayout) this).mContext).getBaseSubDisplayShow();
        this.mIsSubDisPlayShow = baseSubDisplayShow;
        if (!this.motionBlurEnabled || baseSubDisplayShow) {
            this.shadowEdgeDrawable = null;
            return;
        }
        setElevation(0.0f);
        setOutlineSpotShadowColor(0);
        setOutlineAmbientShadowColor(0);
        this.shadowEdgeDrawable = new COUIShadowEdgeDrawable();
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(getContext());
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.shadowEdgeDrawable;
        if (zIsNightMode) {
            if (cOUIShadowEdgeDrawable != null) {
                cOUIShadowEdgeDrawable.setLineAlpha(OplusToastBlurParams.INSTANCE.getBLUR_TOAST_LINE_NIGHT_ALPHA().get().floatValue());
            }
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.shadowEdgeDrawable;
            if (cOUIShadowEdgeDrawable2 != null) {
                cOUIShadowEdgeDrawable2.setLineWidth(OplusToastBlurParams.INSTANCE.getBLUR_TOAST_LINE_NIGHT_WIDTH().get().floatValue());
            }
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable3 = this.shadowEdgeDrawable;
            if (cOUIShadowEdgeDrawable3 != null) {
                cOUIShadowEdgeDrawable3.setLineAngle(OplusToastBlurParams.INSTANCE.getBLUR_TOAST_LINE_NIGHT_ANGLE().get().floatValue());
            }
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable4 = this.shadowEdgeDrawable;
            if (cOUIShadowEdgeDrawable4 != null) {
                OplusToastBlurParams oplusToastBlurParams = OplusToastBlurParams.INSTANCE;
                cOUIShadowEdgeDrawable4.setFadeAlpha(oplusToastBlurParams.getBLUR_TOAST_SHADOW_IN_NIGHT_ALPHA().get().floatValue(), oplusToastBlurParams.getBLUR_TOAST_SHADOW_OUT_NIGHT_ALPHA().get().floatValue());
            }
        } else {
            if (cOUIShadowEdgeDrawable != null) {
                cOUIShadowEdgeDrawable.setLineAlpha(OplusToastBlurParams.INSTANCE.getBLUR_TOAST_LINE_LIGHT_ALPHA().get().floatValue());
            }
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable5 = this.shadowEdgeDrawable;
            if (cOUIShadowEdgeDrawable5 != null) {
                cOUIShadowEdgeDrawable5.setLineWidth(OplusToastBlurParams.INSTANCE.getBLUR_TOAST_LINE_LIGHT_WIDTH().get().floatValue());
            }
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable6 = this.shadowEdgeDrawable;
            if (cOUIShadowEdgeDrawable6 != null) {
                cOUIShadowEdgeDrawable6.setLineAngle(OplusToastBlurParams.INSTANCE.getBLUR_TOAST_LINE_LIGHT_ANGLE().get().floatValue());
            }
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable7 = this.shadowEdgeDrawable;
            if (cOUIShadowEdgeDrawable7 != null) {
                OplusToastBlurParams oplusToastBlurParams2 = OplusToastBlurParams.INSTANCE;
                cOUIShadowEdgeDrawable7.setFadeAlpha(oplusToastBlurParams2.getBLUR_TOAST_SHADOW_IN_LIGHT_ALPHA().get().floatValue(), oplusToastBlurParams2.getBLUR_TOAST_SHADOW_OUT_LIGHT_ALPHA().get().floatValue());
            }
        }
        applyStrokeCorner();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        super.onAttachedToWindow();
        if (!this.motionBlurEnabled || this.mIsSubDisPlayShow || (cOUIShadowEdgeDrawable = this.shadowEdgeDrawable) == null) {
            return;
        }
        cOUIShadowEdgeDrawable.setCallback(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewBlurProxy viewBlurProxy;
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        super.onDetachedFromWindow();
        if (this.motionBlurEnabled && !this.mIsSubDisPlayShow && (cOUIShadowEdgeDrawable = this.shadowEdgeDrawable) != null) {
            cOUIShadowEdgeDrawable.setCallback(null);
        }
        Drawable background = getBackground();
        AutoBlurDrawable autoBlurDrawable = background instanceof AutoBlurDrawable ? (AutoBlurDrawable) background : null;
        if (autoBlurDrawable == null || (viewBlurProxy = autoBlurDrawable.getViewBlurProxy()) == null) {
            return;
        }
        viewBlurProxy.setBlurEnabled(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        super.onDraw(canvas);
        if (!this.motionBlurEnabled || this.mIsSubDisPlayShow || (cOUIShadowEdgeDrawable = this.shadowEdgeDrawable) == null) {
            return;
        }
        cOUIShadowEdgeDrawable.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.motionBlurEnabled || this.mIsSubDisPlayShow || (cOUIShadowEdgeDrawable = this.shadowEdgeDrawable) == null) {
            return;
        }
        cOUIShadowEdgeDrawable.setBounds(0, 0, i, i2);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        ViewBlurProxy viewBlurProxy;
        Drawable background = getBackground();
        AutoBlurDrawable autoBlurDrawable = background instanceof AutoBlurDrawable ? (AutoBlurDrawable) background : null;
        return super.verifyDrawable(drawable) || !(autoBlurDrawable == null || (viewBlurProxy = autoBlurDrawable.getViewBlurProxy()) == null || !viewBlurProxy.verifyDrawable(drawable));
    }

    public OplusToastContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusToastContainer(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OplusToastContainer(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public OplusToastContainer(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.strokeCornerRadius = getResources().getDimensionPixelSize(R.dimen.oplus_toast_mutl_line_radius);
    }
}
