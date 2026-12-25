package com.oplus.systemui.notification.lockscreen.capsule;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.posteffect.BlurDrawable;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.posteffect.params.CornerParams;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.base.radius.SmoothRoundEx;
import com.oplus.systemui.notification.blur.NotificationPlatFormBlurParamsManager;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.lockscreen.capsule.background.CapsuleShardBackgroundDrawableManager;
import com.oplus.systemui.notification.lockscreen.capsule.metaball.CapsuleBlurCornerParams;
import com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleScrimAlphaHelper;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplus.systemui.notification.lockscreen.effect.AutoRoundRectPathProvider;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleBackgroundHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CapsuleBackgroundHelper";
    private final CornerParams conicConerParam;
    private final Context context;
    private final CornerParams g2ConerParam;
    public boolean isImmersiveState;
    public AutoRoundRectPathProvider pathProvider;
    public final int scrimColor;
    private final Paint scrimPaint;
    private CapsuleShardBackgroundDrawableManager sharedBgManager;
    private ViewBlurProxy smoothSharedViewBlurProxy;
    private ViewBlurProxy viewBlurProxy;
    public final ViewBlurManager viewBlurManager = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
    private final Lazy materialColorManager$delegate = LazyKt__LazyJVMKt.lazy(new CapsuleBackgroundHelper$$ExternalSyntheticLambda1());
    private final OplusPanoramicAodRepository oplusPanoramicAodRepository = (OplusPanoramicAodRepository) DependencyEx.sDependency.getDependency(OplusPanoramicAodRepository.class);
    private final CapsuleBlurCornerParams capsuleBlurCornerParams = new CapsuleBlurCornerParams();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public CapsuleBackgroundHelper(Context context) {
        this.context = context;
        int color = context.getColor(R.color.capsule_panoramic_aod_scrim);
        this.scrimColor = color;
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(0);
        this.scrimPaint = paint;
        SmoothRoundEx smoothRoundEx = SmoothRoundEx.INSTANCE;
        CapsuleConfig capsuleConfig = CapsuleConfig.INSTANCE;
        this.g2ConerParam = smoothRoundEx.createCapsuleCornerParams(capsuleConfig.getDefaultRadius());
        this.conicConerParam = smoothRoundEx.createMetaBallsCornerParams(capsuleConfig.getDefaultRadius());
    }

    private final MaterialColorManager getMaterialColorManager() {
        return (MaterialColorManager) this.materialColorManager$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0004, B:6:0x000a, B:8:0x0018, B:10:0x001c, B:14:0x0024, B:16:0x002c, B:18:0x0030, B:19:0x0033, B:21:0x0037, B:28:0x004d, B:39:0x007e, B:29:0x0054, B:32:0x0059, B:34:0x006f, B:38:0x0075, B:23:0x003f, B:25:0x0043), top: B:44:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawCapsuleBg(android.view.View r5, android.graphics.Canvas r6) {
        /*
            r4 = this;
            int r5 = r6.save()
            com.oplus.systemui.notification.lockscreen.effect.AutoRoundRectPathProvider r0 = r4.pathProvider     // Catch: java.lang.Throwable -> L21
            r1 = 0
            if (r0 != 0) goto La
            r0 = r1
        La:
            android.graphics.Rect r0 = r0.getClipRect()     // Catch: java.lang.Throwable -> L21
            com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleBlurHelper r2 = com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleBlurHelper.INSTANCE     // Catch: java.lang.Throwable -> L21
            android.content.Context r3 = r4.context     // Catch: java.lang.Throwable -> L21
            boolean r2 = r2.userNormalDrawable(r3)     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L33
            com.oplusos.systemui.common.blurability.ViewBlurProxy r2 = r4.viewBlurProxy     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L23
            com.oplusos.systemui.common.blurability.ViewBlurProxy$BlurType r2 = r2.getBlurType()     // Catch: java.lang.Throwable -> L21
            goto L24
        L21:
            r4 = move-exception
            goto L85
        L23:
            r2 = r1
        L24:
            com.oplusos.systemui.common.blurability.ViewBlurProxy$BlurType$BlurTypeNon r3 = com.oplusos.systemui.common.blurability.ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE     // Catch: java.lang.Throwable -> L21
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)     // Catch: java.lang.Throwable -> L21
            if (r2 != 0) goto L33
            com.oplusos.systemui.common.blurability.ViewBlurProxy r2 = r4.viewBlurProxy     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L33
            r2.setBlurType(r3)     // Catch: java.lang.Throwable -> L21
        L33:
            com.oplusos.systemui.common.blurability.ViewBlurProxy r2 = r4.smoothSharedViewBlurProxy     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L3f
            com.oplusos.systemui.common.blurability.ViewBlurProxy$Companion r3 = com.oplusos.systemui.common.blurability.ViewBlurProxy.Companion     // Catch: java.lang.Throwable -> L21
            android.graphics.drawable.Drawable r2 = r2.getBlurDrawable(r1)     // Catch: java.lang.Throwable -> L21
            if (r2 != 0) goto L4b
        L3f:
            com.oplusos.systemui.common.blurability.ViewBlurProxy r2 = r4.viewBlurProxy     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L4a
            com.oplusos.systemui.common.blurability.ViewBlurProxy$Companion r3 = com.oplusos.systemui.common.blurability.ViewBlurProxy.Companion     // Catch: java.lang.Throwable -> L21
            android.graphics.drawable.Drawable r2 = r2.getBlurDrawable(r1)     // Catch: java.lang.Throwable -> L21
            goto L4b
        L4a:
            r2 = r1
        L4b:
            if (r2 == 0) goto L54
            r2.setBounds(r0)     // Catch: java.lang.Throwable -> L21
            r2.draw(r6)     // Catch: java.lang.Throwable -> L21
            goto L7e
        L54:
            com.oplus.systemui.notification.lockscreen.effect.AutoRoundRectPathProvider r0 = r4.pathProvider     // Catch: java.lang.Throwable -> L21
            if (r0 != 0) goto L59
            r0 = r1
        L59:
            android.graphics.Path r0 = r0.getClipPath()     // Catch: java.lang.Throwable -> L21
            r6.clipPath(r0)     // Catch: java.lang.Throwable -> L21
            int r0 = r4.getBackgroundColor()     // Catch: java.lang.Throwable -> L21
            r6.drawColor(r0)     // Catch: java.lang.Throwable -> L21
            android.graphics.Paint r0 = r4.scrimPaint     // Catch: java.lang.Throwable -> L21
            int r0 = r0.getAlpha()     // Catch: java.lang.Throwable -> L21
            if (r0 <= 0) goto L7e
            com.oplus.systemui.notification.lockscreen.effect.AutoRoundRectPathProvider r0 = r4.pathProvider     // Catch: java.lang.Throwable -> L21
            if (r0 != 0) goto L74
            goto L75
        L74:
            r1 = r0
        L75:
            android.graphics.Path r0 = r1.getClipPath()     // Catch: java.lang.Throwable -> L21
            android.graphics.Paint r4 = r4.scrimPaint     // Catch: java.lang.Throwable -> L21
            r6.drawPath(r0, r4)     // Catch: java.lang.Throwable -> L21
        L7e:
            r6.restore()     // Catch: java.lang.Throwable -> L21
            r6.restoreToCount(r5)
            return
        L85:
            r6.restoreToCount(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.CapsuleBackgroundHelper.drawCapsuleBg(android.view.View, android.graphics.Canvas):void");
    }

    public final boolean enablePathProvider(boolean z, boolean z2) {
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy == null) {
            return false;
        }
        boolean zUpdateBlurDrawableCornerParams = this.capsuleBlurCornerParams.updateBlurDrawableCornerParams(viewBlurProxy.getBlurConfig(), z);
        if (zUpdateBlurDrawableCornerParams && z2) {
            viewBlurProxy.applyBlurConfig();
        }
        return zUpdateBlurDrawableCornerParams;
    }

    public final void ensureBlurDrawable() {
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy != null && viewBlurProxy.getCachePlatformStaticBlurDrawable() == null) {
            viewBlurProxy.getBlurDrawable(null);
        }
    }

    public final int getBackgroundColor() {
        return this.isImmersiveState ? this.context.getColor(R.color.lockscreen_capsule_background_color_immersive) : getMaterialColorManager().getCurrentCapsuleMaterialColor() != 0 ? getMaterialColorManager().getCurrentCapsuleMaterialColor() : this.context.getColor(R.color.capsule_background_color);
    }

    public final MetaBallBlurDrawable getBlurDrawable() {
        PlatformBlurDrawable cachePlatformStaticBlurDrawable;
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        BlurDrawable blurDrawable = (viewBlurProxy == null || (cachePlatformStaticBlurDrawable = viewBlurProxy.getCachePlatformStaticBlurDrawable()) == null) ? null : cachePlatformStaticBlurDrawable.getBlurDrawable();
        if (blurDrawable instanceof MetaBallBlurDrawable) {
            return (MetaBallBlurDrawable) blurDrawable;
        }
        return null;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void initBackground(View view, AutoRoundRectPathProvider autoRoundRectPathProvider) {
        this.pathProvider = autoRoundRectPathProvider;
        ViewBlurProxy viewBlurProxyRequireBlurProxyForView = requireBlurProxyForView(view);
        this.viewBlurProxy = viewBlurProxyRequireBlurProxyForView;
        if (viewBlurProxyRequireBlurProxyForView != null) {
            viewBlurProxyRequireBlurProxyForView.applyBlurConfig();
        }
        CapsuleConfig.INSTANCE.getClass();
        if (CapsuleConfig.isMiddleOrHighAnimLevel) {
            view.setLayerType(2, null);
        }
    }

    public final void initSharedBgManager(CapsuleShardBackgroundDrawableManager capsuleShardBackgroundDrawableManager) {
        this.sharedBgManager = capsuleShardBackgroundDrawableManager;
    }

    public final void onClearTransient(View view) {
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy != null) {
            viewBlurProxy.onVisibilityAggregated(false);
        }
        this.viewBlurManager.releaseBlurProxyForView(view, true, "capsule remove");
        this.viewBlurProxy = null;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy != null) {
            BlurConfig blurConfig = viewBlurProxy.getBlurConfig();
            blurConfig.setCornerRadius(CapsuleConfig.INSTANCE.getDefaultRadius());
            blurConfig.getGradientStrokeCornerParam().setRadius(blurConfig.getCornerRadius());
            viewBlurProxy.applyBlurConfig();
        }
    }

    public final ViewBlurProxy requireBlurProxyForView(View view) {
        ViewBlurProxy viewBlurProxyRequireBlurProxyForView$default = ViewBlurManager.requireBlurProxyForView$default(this.viewBlurManager, view, ViewBlurManager.CardType.CAPSULE, 0.0f, null, 8);
        viewBlurProxyRequireBlurProxyForView$default.getBlurConfig().setCornerRadius(CapsuleConfig.INSTANCE.getDefaultRadius());
        viewBlurProxyRequireBlurProxyForView$default.getBlurConfig().setRadiusWeight(null);
        viewBlurProxyRequireBlurProxyForView$default.getBlurConfig().setGradientStrokeCornerParam(SmoothRoundEx.INSTANCE.createCapsuleCornerParams(viewBlurProxyRequireBlurProxyForView$default.getBlurConfig().getCornerRadius()));
        viewBlurProxyRequireBlurProxyForView$default.setBlurType(ScrimUtil.isMiddleOrHighAnimLevel(this.context, false) ? ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE : ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE);
        viewBlurProxyRequireBlurProxyForView$default.getBlurConfig().setSupportMetaBall(true);
        BlurConfig blurConfig = viewBlurProxyRequireBlurProxyForView$default.getBlurConfig();
        CapsuleBackgroundHelper$$ExternalSyntheticLambda0 capsuleBackgroundHelper$$ExternalSyntheticLambda0 = new CapsuleBackgroundHelper$$ExternalSyntheticLambda0();
        capsuleBackgroundHelper$$ExternalSyntheticLambda0.f$0 = viewBlurProxyRequireBlurProxyForView$default;
        VarHandle.storeStoreFence();
        blurConfig.setOnBlurDrawableCreated(capsuleBackgroundHelper$$ExternalSyntheticLambda0);
        return viewBlurProxyRequireBlurProxyForView$default;
    }

    public final void setImmersiveState(boolean z) {
        this.isImmersiveState = z;
    }

    public final void setScrimAlpha(float f) {
        int iComputeScrimAlphaBase = (int) (CapsuleScrimAlphaHelper.INSTANCE.computeScrimAlphaBase(CapsuleScrimAlphaHelper.ScrimAlphaType.CAPSULE_ITEM_BACKGROUND, f) * f);
        if (iComputeScrimAlphaBase != this.scrimPaint.getAlpha()) {
            this.scrimPaint.setAlpha(iComputeScrimAlphaBase);
            MetaBallBlurDrawable blurDrawable = getBlurDrawable();
            if (blurDrawable != null) {
                blurDrawable.setMetaColor(ColorUtils.setAlphaComponent(this.scrimColor, iComputeScrimAlphaBase));
            }
        }
    }

    public final void setStrokeAndShadowAlpha(float f, float f2, Float f3) {
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy == null || !NotificationPlatFormBlurParamsManager.INSTANCE.applyAodProgressToCapsule(viewBlurProxy.getBlurConfig().getGradientStrokeLineParam(), viewBlurProxy.getBlurConfig().getInnerShadowParams(), f, f2, f3)) {
            return;
        }
        viewBlurProxy.applyBlurConfig();
    }

    public final void setStrokeRadius(float f, boolean z) {
        Object blurDrawable;
        PlatformBlurDrawable platformBlurDrawable;
        BlurDrawable blurDrawable2;
        Object blurDrawable3;
        BlurDrawable blurDrawable4;
        if (z) {
            ViewBlurProxy viewBlurProxy = this.smoothSharedViewBlurProxy;
            if (viewBlurProxy != null) {
                ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
                blurDrawable3 = viewBlurProxy.getBlurDrawable(null);
            } else {
                blurDrawable3 = null;
            }
            platformBlurDrawable = blurDrawable3 instanceof PlatformBlurDrawable ? (PlatformBlurDrawable) blurDrawable3 : null;
            if (platformBlurDrawable == null || (blurDrawable4 = platformBlurDrawable.getBlurDrawable()) == null) {
                return;
            }
            this.conicConerParam.setRadius(f);
            blurDrawable4.setCornerParams(this.conicConerParam);
            return;
        }
        ViewBlurProxy viewBlurProxy2 = this.viewBlurProxy;
        if (viewBlurProxy2 != null) {
            ViewBlurProxy.Companion companion2 = ViewBlurProxy.Companion;
            blurDrawable = viewBlurProxy2.getBlurDrawable(null);
        } else {
            blurDrawable = null;
        }
        platformBlurDrawable = blurDrawable instanceof PlatformBlurDrawable ? (PlatformBlurDrawable) blurDrawable : null;
        if (platformBlurDrawable == null || (blurDrawable2 = platformBlurDrawable.getBlurDrawable()) == null) {
            return;
        }
        this.g2ConerParam.setRadius(f);
        blurDrawable2.setCornerParams(this.g2ConerParam);
    }

    public final void setStrokeState(boolean z) {
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy != null) {
            viewBlurProxy.getBlurConfig();
            if (z) {
                if (!enablePathProvider(false, false)) {
                    return;
                }
            } else if (!enablePathProvider(false, false)) {
                return;
            }
            viewBlurProxy.applyBlurConfig();
        }
    }

    public final void updateCornerWeight(boolean z) {
        Drawable blurDrawable;
        BlurDrawable blurDrawable2;
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        if (viewBlurProxy != null) {
            ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
            blurDrawable = viewBlurProxy.getBlurDrawable(null);
        } else {
            blurDrawable = null;
        }
        PlatformBlurDrawable platformBlurDrawable = blurDrawable instanceof PlatformBlurDrawable ? (PlatformBlurDrawable) blurDrawable : null;
        if (platformBlurDrawable == null || (blurDrawable2 = platformBlurDrawable.getBlurDrawable()) == null) {
            return;
        }
        this.g2ConerParam.setWeight(z ? 2.0f : 1.0f);
        blurDrawable2.setCornerParams(this.g2ConerParam);
    }

    public final void useSmoothRadius(String str, boolean z) {
        CapsuleShardBackgroundDrawableManager capsuleShardBackgroundDrawableManager = this.sharedBgManager;
        if (z) {
            this.smoothSharedViewBlurProxy = capsuleShardBackgroundDrawableManager != null ? capsuleShardBackgroundDrawableManager.requestSharedProxy() : null;
            return;
        }
        if (capsuleShardBackgroundDrawableManager != null) {
            capsuleShardBackgroundDrawableManager.releaseSharedProxy(this.smoothSharedViewBlurProxy);
        }
        this.smoothSharedViewBlurProxy = null;
    }

    public final boolean verifyDrawable(Drawable drawable) {
        ViewBlurProxy viewBlurProxy = this.viewBlurProxy;
        return viewBlurProxy != null && viewBlurProxy.verifyDrawable(drawable);
    }
}
