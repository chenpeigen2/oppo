package com.android.keyguard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.internal.graphics.ColorUtils;
import com.android.settingslib.Utils;
import com.android.systemui.Dependency;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusLockIconView extends FrameLayout implements Dumpable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mAod;
    public final ImageView mBgView;
    public float mDozeAmount;
    public final Lazy mExt;
    public int mIconType;
    public final EffectiveAnimationView mLockIcon;
    public Point mLockIconCenter;
    public int mLockIconColor;
    public int mLockIconPadding;
    public float mRadius;
    public final RectF mSensorRect;
    public boolean mUseBackground;

    @SuppressLint({"ClickableViewAccessibility"})
    public OplusLockIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OplusLockIconView$$ExternalSyntheticLambda1 oplusLockIconView$$ExternalSyntheticLambda1 = new OplusLockIconView$$ExternalSyntheticLambda1();
        oplusLockIconView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mExt = LazyKt__LazyJVMKt.lazy(oplusLockIconView$$ExternalSyntheticLambda1);
        this.mLockIconCenter = new Point(0, 0);
        this.mUseBackground = false;
        this.mDozeAmount = 0.0f;
        this.mSensorRect = new RectF();
        ImageView imageView = new ImageView(context, attributeSet);
        this.mBgView = imageView;
        imageView.setId(R.id.lock_icon_bg);
        this.mBgView.setImageDrawable(context.getDrawable(R.drawable.fingerprint_bg));
        this.mBgView.setVisibility(4);
        addView(this.mBgView);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mBgView.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        this.mBgView.setLayoutParams(layoutParams);
        if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).useOplusBiometricUnlock()) {
            getExt().addOplusIconView(context, attributeSet, this);
            EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById(R.id.lock_icon);
            this.mLockIcon = effectiveAnimationView;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                return;
            }
            return;
        }
        EffectiveAnimationView effectiveAnimationView2 = new EffectiveAnimationView(context, attributeSet);
        this.mLockIcon = effectiveAnimationView2;
        effectiveAnimationView2.setId(R.id.lock_icon);
        this.mLockIcon.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mLockIcon.setImageDrawable(context.getDrawable(R.drawable.super_lock_icon));
        addView(this.mLockIcon);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mLockIcon.getLayoutParams();
        layoutParams2.height = -1;
        layoutParams2.width = -1;
        layoutParams2.gravity = 17;
        this.mLockIcon.setLayoutParams(layoutParams2);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("Lock Icon View Parameters:", "    Center in px (x, y)= (", printWriter);
        sbM.append(this.mLockIconCenter.x);
        sbM.append(", ");
        sbM.append(this.mLockIconCenter.y);
        sbM.append(")");
        printWriter.println(sbM.toString());
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    Radius in pixels: "), this.mRadius, printWriter, "    Drawable padding: "), this.mLockIconPadding, printWriter);
        int i = this.mIconType;
        printWriter.println("    mIconType=".concat(i != -1 ? i != 0 ? i != 1 ? i != 2 ? "invalid" : "unlock" : "fingerprint" : "lock" : PersonalityData.NONE_LIVE_CLOCK));
        printWriter.println("    mAod=" + this.mAod);
        printWriter.println("Lock Icon View actual measurements:");
        printWriter.println("    topLeft= (" + getX() + ", " + getY() + ")");
        StringBuilder sb = new StringBuilder("    width=");
        sb.append(getWidth());
        sb.append(" height=");
        sb.append(getHeight());
        printWriter.println(sb.toString());
    }

    public OplusLockIconViewEx getExt() {
        return (OplusLockIconViewEx) this.mExt.getValue();
    }

    public float getLocationBottom() {
        this.mLockIcon.getGlobalVisibleRect(new Rect());
        return r0.bottom;
    }

    public float getLocationTop() {
        this.mLockIcon.getGlobalVisibleRect(new Rect());
        return r0.top;
    }

    public EffectiveAnimationView getLockIcon() {
        return this.mLockIcon;
    }

    public int getLockIconColor() {
        return this.mLockIconColor;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void setCenterLocation(Point point, float f, int i) {
        this.mLockIconCenter = point;
        this.mRadius = f;
        this.mLockIconPadding = i;
        this.mLockIcon.setPadding(i, i, i, i);
        RectF rectF = this.mSensorRect;
        Point point2 = this.mLockIconCenter;
        float f2 = point2.x;
        float f3 = this.mRadius;
        float f4 = point2.y;
        rectF.set(f2 - f3, f4 - f3, f2 + f3, f4 + f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        if (layoutParams != null) {
            RectF rectF2 = this.mSensorRect;
            float f5 = rectF2.right;
            float f6 = rectF2.left;
            layoutParams.width = (int) (f5 - f6);
            float f7 = rectF2.bottom;
            float f8 = rectF2.top;
            layoutParams.height = (int) (f7 - f8);
            layoutParams.topMargin = (int) f8;
            layoutParams.setMarginStart((int) f6);
            setLayoutParams(layoutParams);
        }
    }

    public void setDozeAmount(float f) {
        this.mDozeAmount = f;
        updateColorAndBackgroundVisibility();
    }

    public void setImageDrawable(Drawable drawable) {
        this.mLockIcon.setImageDrawable(drawable);
        if (this.mUseBackground) {
            ImageView imageView = this.mBgView;
            if (drawable == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
            }
        }
    }

    public void setUseBackground(boolean z) {
        this.mUseBackground = z;
        updateColorAndBackgroundVisibility();
    }

    public final void updateColorAndBackgroundVisibility() {
        if (!this.mUseBackground || this.mLockIcon.getDrawable() == null) {
            this.mLockIconColor = getExt().getLockIconColorWithoutBackground(getContext());
            this.mBgView.setVisibility(8);
        } else {
            this.mLockIconColor = ColorUtils.blendARGB(Utils.getColorAttrDefaultColor(android.R.attr.textColorPrimary, 0, getContext()), -1, this.mDozeAmount);
            this.mBgView.setImageTintList(ColorStateList.valueOf(Utils.getColorAttrDefaultColor(android.R.^attr-private.colorPopupBackground, 0, getContext())));
            this.mBgView.setAlpha(1.0f - this.mDozeAmount);
            this.mBgView.setVisibility(0);
        }
        getExt().updateLockIconColor(this.mLockIconColor);
    }

    public final void updateIcon(int i, boolean z) {
        int[] iArr;
        this.mIconType = i;
        this.mAod = z;
        EffectiveAnimationView effectiveAnimationView = this.mLockIcon;
        if (i == -1) {
            iArr = new int[0];
        } else {
            int[] iArr2 = new int[2];
            if (i == 0) {
                iArr2[0] = 16842916;
            } else if (i == 1) {
                iArr2[0] = 16842917;
            } else if (i == 2) {
                iArr2[0] = 16842918;
            }
            if (z) {
                iArr2[1] = 16842915;
            } else {
                iArr2[1] = -16842915;
            }
            iArr = iArr2;
        }
        effectiveAnimationView.setImageState(iArr, true);
    }
}
