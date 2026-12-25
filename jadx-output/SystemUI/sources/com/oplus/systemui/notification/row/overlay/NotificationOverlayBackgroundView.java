package com.oplus.systemui.notification.row.overlay;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.platformblur.MultiPlatformBlurHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationOverlayBackgroundView extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    private Drawable aodDrawable;
    private Function0 authorViewBlurProxyGetter;
    private final Rect bounds;
    private ViewBlurProxy currentBlurProxy;
    private Drawable defaultDrawable;
    private Function1 drawBoundsGetter;
    public boolean enableBlur;
    private Function0 maskColorGetter;
    private final Lazy materialColorDrawable$delegate;
    public int normalColor;

    public NotificationOverlayBackgroundView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.authorViewBlurProxyGetter = NotificationOverlayBackgroundView$authorViewBlurProxyGetter$1.INSTANCE;
        this.maskColorGetter = new NotificationOverlayBackgroundView$$ExternalSyntheticLambda0();
        this.drawBoundsGetter = new NotificationOverlayBackgroundView$$ExternalSyntheticLambda1();
        this.defaultDrawable = SmoothRoundExKt.getSmoothDrawable(context, R.color.notification_material_background_color_compass);
        NotificationOverlayBackgroundView$$ExternalSyntheticLambda2 notificationOverlayBackgroundView$$ExternalSyntheticLambda2 = new NotificationOverlayBackgroundView$$ExternalSyntheticLambda2();
        notificationOverlayBackgroundView$$ExternalSyntheticLambda2.f$0 = context;
        VarHandle.storeStoreFence();
        this.materialColorDrawable$delegate = LazyKt__LazyJVMKt.lazy(notificationOverlayBackgroundView$$ExternalSyntheticLambda2);
        this.normalColor = context.getColor(R.color.notification_material_background_color_compass);
        this.bounds = new Rect();
    }

    private final Drawable getMaterialColorDrawable() {
        return (Drawable) this.materialColorDrawable$delegate.getValue();
    }

    private final int getOverlayBackgroundColor() {
        int currentMaterialColor = ((MaterialColorManager) DependencyEx.sDependency.getDependency(MaterialColorManager.class)).getCurrentMaterialColor();
        return currentMaterialColor != 0 ? currentMaterialColor : this.normalColor;
    }

    public final void cloneBlurConfig(ViewBlurProxy viewBlurProxy) {
        BlurConfig blurConfig;
        ViewBlurProxy viewBlurProxy2;
        ViewBlurProxy viewBlurProxy3 = this.currentBlurProxy;
        if (viewBlurProxy3 == null || (blurConfig = viewBlurProxy3.getBlurConfig()) == null) {
            return;
        }
        BlurConfig blurConfig2 = viewBlurProxy.getBlurConfig();
        boolean z = (blurConfig.getLeftTopCornerRadius() == blurConfig2.getLeftTopCornerRadius() && blurConfig.getRightTopCornerRadius() == blurConfig2.getRightTopCornerRadius() && blurConfig.getLeftBottomCornerRadius() == blurConfig2.getLeftBottomCornerRadius() && blurConfig.getRightBottomCornerRadius() == blurConfig2.getRightBottomCornerRadius()) ? false : true;
        if (z) {
            blurConfig.setLeftTopCornerRadius(blurConfig2.getLeftTopCornerRadius());
            blurConfig.setRightTopCornerRadius(blurConfig2.getRightTopCornerRadius());
            blurConfig.setLeftBottomCornerRadius(blurConfig2.getLeftBottomCornerRadius());
            blurConfig.setRightBottomCornerRadius(blurConfig2.getRightBottomCornerRadius());
        }
        ViewBlurProxy viewBlurProxy4 = this.currentBlurProxy;
        if (Intrinsics.areEqual(viewBlurProxy4 != null ? viewBlurProxy4.getBlurType() : null, viewBlurProxy.getBlurType())) {
            if (!z || (viewBlurProxy2 = this.currentBlurProxy) == null) {
                return;
            }
            viewBlurProxy2.applyBlurConfig();
            return;
        }
        ViewBlurProxy viewBlurProxy5 = this.currentBlurProxy;
        if (viewBlurProxy5 != null) {
            viewBlurProxy5.setBlurType(viewBlurProxy.getBlurType());
        }
    }

    public final Drawable getAodDrawable() {
        return this.aodDrawable;
    }

    public final Function0 getAuthorViewBlurProxyGetter() {
        return this.authorViewBlurProxyGetter;
    }

    public final Drawable getBlurDrawable() {
        if (!ScrimUtil.isHighGaussianLevel(getContext()) || FeatureOption.getDisableKeyguardBlurStacking()) {
            ViewBlurProxy viewBlurProxy = this.currentBlurProxy;
            if (viewBlurProxy != null) {
                ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
                return viewBlurProxy.getBlurDrawable(null);
            }
        } else {
            ViewBlurProxy viewBlurProxy2 = this.currentBlurProxy;
            if (viewBlurProxy2 != null) {
                ViewBlurProxy.Companion companion2 = ViewBlurProxy.Companion;
                return viewBlurProxy2.getStackBlurDrawable(2, null);
            }
        }
        return null;
    }

    public final ViewBlurProxy getCurrentBlurProxy() {
        return this.currentBlurProxy;
    }

    public final Function1 getDrawBoundsGetter() {
        return this.drawBoundsGetter;
    }

    public final boolean getEnableBlur() {
        return this.enableBlur;
    }

    public final Function0 getMaskColorGetter() {
        return this.maskColorGetter;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDraw(android.graphics.Canvas r7) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.overlay.NotificationOverlayBackgroundView.onDraw(android.graphics.Canvas):void");
    }

    public final void preApplyBlurConfig() {
        ViewBlurProxy viewBlurProxy;
        Function0 function0 = this.authorViewBlurProxyGetter;
        if (function0 == null || (viewBlurProxy = (ViewBlurProxy) function0.invoke()) == null) {
            return;
        }
        cloneBlurConfig(viewBlurProxy);
    }

    public final void setAodDrawable(Drawable drawable) {
        this.aodDrawable = drawable;
    }

    public final void setAuthorViewBlurProxyGetter(Function0 function0) {
        this.authorViewBlurProxyGetter = function0;
    }

    public final void setDrawBoundsGetter(Function1 function1) {
        this.drawBoundsGetter = function1;
    }

    public final void setEnableBlur(boolean z) {
        MultiPlatformBlurHelper multiPlatformBlurHelper;
        if (this.enableBlur == z) {
            return;
        }
        this.enableBlur = z;
        if (z) {
            ViewBlurManager viewBlurManager = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
            ViewBlurProxy viewBlurProxyRequireBlurProxyForView = viewBlurManager != null ? viewBlurManager.requireBlurProxyForView(this, ViewBlurManager.CardType.NOTIFICATION) : null;
            this.currentBlurProxy = viewBlurProxyRequireBlurProxyForView;
            if (viewBlurProxyRequireBlurProxyForView != null && (multiPlatformBlurHelper = viewBlurProxyRequireBlurProxyForView.getMultiPlatformBlurHelper()) != null) {
                multiPlatformBlurHelper.setBlurEnabled(ScrimUtil.isHighGaussianLevel(getContext()));
            }
        } else {
            ViewBlurManager viewBlurManager2 = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
            if (viewBlurManager2 != null) {
                viewBlurManager2.releaseBlurProxyForView(this, true, "NotificationOverlayBackgroundView setEnableBlur false");
            }
            ViewBlurProxy viewBlurProxy = this.currentBlurProxy;
            if (viewBlurProxy != null) {
                viewBlurProxy.setBlurEnabled(false);
            }
            this.currentBlurProxy = null;
        }
        invalidate();
    }

    public final void setMaskColorGetter(Function0 function0) {
        this.maskColorGetter = function0;
    }

    @Override // android.view.View
    public String toString() {
        return super.toString() + ", enableBlur=" + this.enableBlur + ", currentBlurProxy=" + this.currentBlurProxy;
    }

    public final void updateResource() {
        this.defaultDrawable = SmoothRoundExKt.getSmoothDrawable(getContext(), R.color.notification_material_background_color_compass);
        this.normalColor = getContext().getColor(R.color.notification_material_background_color_compass);
        invalidate();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        ViewBlurProxy viewBlurProxy = this.currentBlurProxy;
        Drawable blurDrawable = null;
        if (viewBlurProxy != null) {
            ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
            blurDrawable = viewBlurProxy.getBlurDrawable(null);
        }
        return Intrinsics.areEqual(drawable, blurDrawable) || Intrinsics.areEqual(drawable, this.defaultDrawable);
    }

    public NotificationOverlayBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public NotificationOverlayBackgroundView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ NotificationOverlayBackgroundView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public NotificationOverlayBackgroundView(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
