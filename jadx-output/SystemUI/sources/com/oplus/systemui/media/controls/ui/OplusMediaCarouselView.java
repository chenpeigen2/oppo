package com.oplus.systemui.media.controls.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.drawable.IlluminationDrawable;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.base.radius.SmoothRoundEx;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplusos.systemui.common.blurability.DebugTool;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaCarouselView extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaCarouselView";
    public int bgScrollerAmount;
    public float contextViewTransitionX;
    private final Drawable defaultBgDrawable;
    public final OplusPanoramicAodRepository oplusPanoramicAodRepository;
    private Drawable panoramicAodDrawable;
    public final ViewBlurManager viewBlurManager;
    private ViewBlurProxy viewBlurProxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusMediaCarouselView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.defaultBgDrawable = getResources().getDrawable(R.drawable.qs_media_background);
        this.oplusPanoramicAodRepository = (OplusPanoramicAodRepository) DependencyEx.sDependency.getDependency(OplusPanoramicAodRepository.class);
        this.viewBlurManager = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
        setWillNotDraw(false);
        updateBgColor();
    }

    public final Drawable getBlurDrawable() {
        Drawable blurDrawable;
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        return (viewBlurProxy == null || (blurDrawable = viewBlurProxy.getBlurDrawable(this.defaultBgDrawable)) == null) ? this.defaultBgDrawable : blurDrawable;
    }

    public final Drawable getPanoramicAodDrawable() {
        if (this.oplusPanoramicAodRepository.getPanoramicAodProgress() == 0.0f) {
            return null;
        }
        return this.panoramicAodDrawable;
    }

    public final ViewBlurProxy getViewBlurProxy() {
        return this.viewBlurProxy;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.viewBlurProxy = this.viewBlurManager.requireBlurProxyForView(this, (4 & 2) == 0, SmoothRoundEx.INSTANCE.getDefaultWeight());
        this.viewBlurManager.refreshBlurType(this);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        if (this.defaultBgDrawable instanceof IlluminationDrawable) {
            ((IlluminationDrawable) this.defaultBgDrawable).setTintList(ColorStateList.valueOf(getContext().getResources().getColor(R.color.media_panel_bg)));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.viewBlurManager.releaseBlurProxyForView(this, true, "mediaCarouselView detach");
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy != null) {
            viewBlurProxy.setBlurEnabled(false);
        }
        this.viewBlurProxy = null;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable blurDrawable;
        Drawable panoramicAodDrawable;
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy == null || (blurDrawable = viewBlurProxy.getBlurDrawable(this.defaultBgDrawable)) == null) {
            blurDrawable = this.defaultBgDrawable;
        }
        ViewBlurProxy viewBlurProxy2 = this.viewBlurProxy;
        boolean z = true;
        if (!Intrinsics.areEqual(viewBlurProxy2 != null ? viewBlurProxy2.getBlurType() : null, ViewBlurProxy.BlurType.BlurTypeMotion.INSTANCE) || Intrinsics.areEqual(blurDrawable, this.defaultBgDrawable)) {
            blurDrawable.setBounds(0, 0, getWidth(), getHeight());
            if (getPanoramicAodDrawable() == null || (blurDrawable instanceof PlatformBlurDrawable)) {
                z = false;
            }
        } else {
            int width = ((ViewGroup) getParent()).getWidth();
            int i = this.bgScrollerAmount;
            int i2 = width + i;
            float f = this.contextViewTransitionX;
            if (f < 0.0f) {
                i = (int) (i - f);
            } else if (f > 0.0f) {
                i2 = (int) (i2 - f);
            }
            blurDrawable.setBounds(i, 0, i2, getHeight());
        }
        if (DebugTool.INSTANCE.getOpenDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusMediaCarouselView-->".concat("[onDraw] " + blurDrawable + ", bounds= " + blurDrawable.getBounds()));
        }
        blurDrawable.draw(canvas);
        if (z && (panoramicAodDrawable = getPanoramicAodDrawable()) != null) {
            panoramicAodDrawable.setBounds(blurDrawable.getBounds());
            panoramicAodDrawable.draw(canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("[onVisibilityAggregated] ", "OplusMediaCarouselView-->", "SystemUi--Notification", z);
        }
        super.onVisibilityAggregated(z);
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy != null) {
            viewBlurProxy.onVisibilityAggregated(z);
        }
    }

    public final void setPanoramicAodDrawable(Drawable drawable) {
        this.panoramicAodDrawable = drawable;
    }

    public final void updateBgColor() {
        Resources resources;
        if (this.defaultBgDrawable instanceof IlluminationDrawable) {
            Context context = getContext();
            Integer numValueOf = (context == null || (resources = context.getResources()) == null) ? null : Integer.valueOf(resources.getColor(R.color.media_panel_bg));
            if (numValueOf != null) {
                ((IlluminationDrawable) this.defaultBgDrawable).setTintList(ColorStateList.valueOf(numValueOf.intValue()));
            }
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        ViewBlurProxy viewBlurProxy;
        return super.verifyDrawable(drawable) || ((viewBlurProxy = this.viewBlurProxy) != null && viewBlurProxy.verifyDrawable(drawable));
    }
}
