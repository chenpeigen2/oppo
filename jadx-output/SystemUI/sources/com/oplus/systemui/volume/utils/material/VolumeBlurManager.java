package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.panelanimation.platformblur.PlatformBlurManager;
import com.oplus.posteffect.BlurDrawable;
import com.oplus.posteffect.BlurParam;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurChainLog;
import com.oplus.systemui.volume.utils.material.VolumeSurfaceFactory;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColor;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.drawable.MaskDrawable;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.util.GlobalActionsUtils;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeBlurManager {
    public static final VolumeBlurManager INSTANCE = new VolumeBlurManager();
    private static final String TAG = "VolumeBlurManager";
    public static volatile float barPanelBottomAmount;
    public static volatile boolean volumeSliderBlurWanted;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.utils.material.VolumeBlurManager$releaseVolumeBarProgressBlur$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ViewBlurProxy $proxy;

        @Override // java.lang.Runnable
        public final void run() {
            if (VolumeBlurManager.volumeSliderBlurWanted) {
                return;
            }
            if (Intrinsics.areEqual(this.$proxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
                this.$proxy.setBlurType(ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE);
            }
            this.$proxy.setBlurEnabled(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.utils.material.VolumeBlurManager$releaseVolumePlatformAutoBlur$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC23011 implements Runnable {
        public /* synthetic */ ViewBlurProxy $proxy;
        public /* synthetic */ View $view;

        @Override // java.lang.Runnable
        public final void run() {
            if (VolumeBlurManager.volumeSliderBlurWanted) {
                return;
            }
            VolumeBlurManager volumeBlurManager = VolumeBlurManager.INSTANCE;
            View view = this.$view;
            ViewBlurProxy viewBlurProxy = this.$proxy;
            volumeBlurManager.getClass();
            AutoBlurDrawable autoBlurDrawableFindAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findAutoBlurDrawable(view.getBackground());
            if (autoBlurDrawableFindAutoBlurDrawable == null || autoBlurDrawableFindAutoBlurDrawable.getViewBlurProxy() != viewBlurProxy) {
                OplusVolumeSeekBar oplusVolumeSeekBar = view instanceof OplusVolumeSeekBar ? (OplusVolumeSeekBar) view : null;
                AutoBlurDrawable autoBlurDrawable = oplusVolumeSeekBar != null ? oplusVolumeSeekBar.mProgressBlurDrawable : null;
                if (autoBlurDrawable == null || autoBlurDrawable.getViewBlurProxy() != viewBlurProxy) {
                    if (Intrinsics.areEqual(this.$proxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
                        this.$proxy.setBlurType(ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE);
                    }
                    this.$proxy.setBlurEnabled(false);
                    VolumeBgBlurChainLog.Phase phase = VolumeBgBlurChainLog.Phase.RELEASE;
                    View view2 = this.$view;
                    VolumeBgBlurChainLog.log$default(phase, "VolumeBlurManager.releaseVolumePlatformAutoBlur.postDisable", view2, VolumeBgBlurChainLog.surfaceOf(view2), "blurEnabled=false type=" + this.$proxy.getBlurType(), 32);
                }
            }
        }
    }

    public static final boolean activateVolumePlatformBlurEngine(Context context) {
        if (!isVolumePlatformBlurEnabled(context)) {
            return false;
        }
        INSTANCE.getClass();
        PlatformBlurManager platformBlurManagerPlatformBlurManagerOrNull = platformBlurManagerOrNull();
        if (platformBlurManagerPlatformBlurManagerOrNull == null) {
            return false;
        }
        platformBlurManagerPlatformBlurManagerOrNull.setVolumeBlurActive(true);
        return true;
    }

    public static void applyPlatformBlurMixAfterConfigWrite(ViewBlurProxy viewBlurProxy, boolean z) {
        BlurConfig blurConfig = viewBlurProxy.getBlurConfig();
        PlatformBlurDrawable cachePlatformStaticBlurDrawable = viewBlurProxy.getCachePlatformStaticBlurDrawable();
        if (z || barPanelBottomAmount != 0.0f || cachePlatformStaticBlurDrawable == null) {
            if (cachePlatformStaticBlurDrawable == null || (!z && barPanelBottomAmount <= 0.0f)) {
                viewBlurProxy.setBlurAmount(1.0f);
                viewBlurProxy.applyBlurConfig();
                if (cachePlatformStaticBlurDrawable != null) {
                    cachePlatformStaticBlurDrawable.invalidateSelf();
                    return;
                }
                return;
            }
            viewBlurProxy.setBlurAmount(1.0f);
            BlurMixConfig platformMixConfig = blurConfig.getPlatformMixConfig();
            PlatformBlurDrawable.Companion companion = PlatformBlurDrawable.Companion;
            if (!cachePlatformStaticBlurDrawable.changeBlurColor(platformMixConfig, false)) {
                VolumeBgBlurChainLog.debug(TAG, "changeBlurColor failed mix=" + blurConfig.getPlatformMixConfig().getClass().getSimpleName() + ", keep Static");
                return;
            }
            int iPlatformBlurRadiusForAmount = blurConfig.platformBlurRadiusForAmount(1.0f);
            BlurDrawable blurDrawable = cachePlatformStaticBlurDrawable.getBlurDrawable();
            BlurParam blurParams = blurDrawable.getBlurParams();
            if (blurParams.getBlurRadius() != iPlatformBlurRadiusForAmount) {
                blurDrawable.setBlurParams(BlurParam.copy$default(blurParams, null, iPlatformBlurRadiusForAmount, 59));
            }
            hotUpdateStaticPlatformLightAndStroke(cachePlatformStaticBlurDrawable, blurConfig);
            cachePlatformStaticBlurDrawable.invalidateSelf();
        }
    }

    public static final void applySettingsButtonMixColors(View view) {
        AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable;
        if (view != null && isVolumePlatformBlurEnabled(view.getContext())) {
            INSTANCE.getClass();
            if ((barPanelBottomAmount <= 0.0f || barPanelBottomAmount >= 1.0f) && (autoBlurDrawableFindPlatformAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(view.getBackground())) != null) {
                ViewBlurProxy viewBlurProxy = autoBlurDrawableFindPlatformAutoBlurDrawable.getViewBlurProxy();
                if (Intrinsics.areEqual(viewBlurProxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
                    VolumeBlurConfigWriter volumeBlurConfigWriter = VolumeBlurConfigWriter.INSTANCE;
                    volumeBlurConfigWriter.writeSettingsPlatform(viewBlurProxy.getBlurConfig(), view.getContext(), volumeBlurConfigWriter.cornerFromConfig(viewBlurProxy.getBlurConfig()), view);
                    viewBlurProxy.setBlurAmount(1.0f);
                    viewBlurProxy.applyBlurConfig();
                    PlatformBlurDrawable cachePlatformStaticBlurDrawable = viewBlurProxy.getCachePlatformStaticBlurDrawable();
                    if (cachePlatformStaticBlurDrawable != null) {
                        cachePlatformStaticBlurDrawable.invalidateSelf();
                    }
                    view.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void applyVolumeBarPanelBottomAmount(android.view.View r8, float r9, boolean r10) {
        /*
            if (r8 != 0) goto L3
            goto L4a
        L3:
            android.content.Context r0 = r8.getContext()
            boolean r0 = isVolumePlatformBlurEnabled(r0)
            if (r0 != 0) goto Le
            goto L4a
        Le:
            boolean r0 = r8 instanceof com.oplus.systemui.volume.view.OplusVolumeSettingsButton
            if (r0 == 0) goto L16
            applySettingsButtonMixColors(r8)
            return
        L16:
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r6 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r9, r0, r1)
            if (r10 != 0) goto L4b
            int r9 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r9 != 0) goto L4b
            com.oplus.systemui.volume.utils.material.VolumeBlurManager r9 = com.oplus.systemui.volume.utils.material.VolumeBlurManager.INSTANCE
            android.graphics.drawable.Drawable r0 = r8.getBackground()
            r9.getClass()
            com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable r9 = com.oplus.systemui.volume.utils.material.OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(r0)
            if (r9 == 0) goto L4b
            com.oplusos.systemui.common.blurability.ViewBlurProxy r9 = r9.getViewBlurProxy()
            if (r9 == 0) goto L4b
            com.oplusos.systemui.common.blurability.ViewBlurProxy$BlurType r0 = r9.getBlurType()
            com.oplusos.systemui.common.blurability.ViewBlurProxy$BlurType$BlurTypePlatformStatic r1 = com.oplusos.systemui.common.blurability.ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4b
            com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable r9 = r9.getCachePlatformStaticBlurDrawable()
            if (r9 == 0) goto L4b
        L4a:
            return
        L4b:
            android.graphics.drawable.Drawable r9 = r8.getBackground()
            com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable r9 = com.oplus.systemui.volume.utils.material.OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(r9)
            if (r9 == 0) goto L90
            com.oplusos.systemui.common.blurability.ViewBlurProxy r9 = r9.getViewBlurProxy()
            com.oplusos.systemui.common.blurability.ViewBlurProxy$BlurType r0 = r9.getBlurType()
            com.oplusos.systemui.common.blurability.ViewBlurProxy$BlurType$BlurTypePlatformStatic r1 = com.oplusos.systemui.common.blurability.ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L90
            com.oplusos.systemui.common.blurability.BlurConfig r3 = r9.getBlurConfig()
            com.oplus.systemui.volume.utils.material.VolumeBlurConfigWriter r2 = com.oplus.systemui.volume.utils.material.VolumeBlurConfigWriter.INSTANCE
            com.oplus.systemui.volume.utils.material.VolumeCornerSpec r5 = r2.cornerFromConfig(r3)
            boolean r0 = r8 instanceof com.oplus.systemui.volume.view.OplusVolumeSideAccessoryButton
            if (r0 == 0) goto L7f
            r0 = r8
            com.oplus.systemui.volume.view.OplusVolumeSideAccessoryButton r0 = (com.oplus.systemui.volume.view.OplusVolumeSideAccessoryButton) r0
            android.content.Context r4 = r0.getContext()
            r7 = r8
            r2.writeSideAccessoryPlatform(r3, r4, r5, r6, r7)
            goto L87
        L7f:
            r7 = r8
            android.content.Context r4 = r7.getContext()
            r2.writeBarPlatform(r3, r4, r5, r6, r7)
        L87:
            com.oplus.systemui.volume.utils.material.VolumeBlurManager r8 = com.oplus.systemui.volume.utils.material.VolumeBlurManager.INSTANCE
            r8.getClass()
            applyPlatformBlurMixAfterConfigWrite(r9, r10)
            goto L91
        L90:
            r7 = r8
        L91:
            boolean r8 = r7 instanceof com.oplus.systemui.volume.OplusVolumeSeekBar
            if (r8 == 0) goto L99
            r8 = r7
            com.oplus.systemui.volume.OplusVolumeSeekBar r8 = (com.oplus.systemui.volume.OplusVolumeSeekBar) r8
            goto L9a
        L99:
            r8 = 0
        L9a:
            if (r8 == 0) goto La6
            com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable r9 = r8.mProgressBlurDrawable
            android.content.Context r0 = r8.mContext
            applyVolumeBarProgressMixColors(r9, r0, r10)
            r8.invalidate()
        La6:
            r7.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.utils.material.VolumeBlurManager.applyVolumeBarPanelBottomAmount(android.view.View, float, boolean):void");
    }

    public static final void applyVolumeBarProgressMixColors(AutoBlurDrawable autoBlurDrawable, Context context, boolean z) {
        if (autoBlurDrawable != null && isVolumePlatformBlurEnabled(context)) {
            ViewBlurProxy viewBlurProxy = autoBlurDrawable.getViewBlurProxy();
            if (Intrinsics.areEqual(viewBlurProxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
                if (z || barPanelBottomAmount != 0.0f || viewBlurProxy.getCachePlatformStaticBlurDrawable() == null) {
                    Rect bounds = autoBlurDrawable.getBounds();
                    int iWidth = bounds.width() > 0 ? bounds.width() : viewBlurProxy.getView().getWidth();
                    int iHeight = bounds.height() > 0 ? bounds.height() : viewBlurProxy.getView().getHeight();
                    VolumeBlurConfigWriter volumeBlurConfigWriter = VolumeBlurConfigWriter.INSTANCE;
                    BlurConfig blurConfig = viewBlurProxy.getBlurConfig();
                    VolumeCornerSpec volumeCornerSpecCornerFromConfig = volumeBlurConfigWriter.cornerFromConfig(viewBlurProxy.getBlurConfig());
                    float f = barPanelBottomAmount;
                    View view = viewBlurProxy.getView();
                    OplusVolumeSeekBar oplusVolumeSeekBar = view instanceof OplusVolumeSeekBar ? (OplusVolumeSeekBar) view : null;
                    volumeBlurConfigWriter.writeProgressPlatform(blurConfig, context, volumeCornerSpecCornerFromConfig, f, iWidth, iHeight, oplusVolumeSeekBar != null ? oplusVolumeSeekBar.getPlatformBlurStrokeWidthScale() : 1.0f);
                    INSTANCE.getClass();
                    applyPlatformBlurMixAfterConfigWrite(viewBlurProxy, z);
                }
            }
        }
    }

    public static final int getVolumeBarBlurStrengthMaxPx(Context context) {
        return GlobalActionsUtils.dp2px(context, 120.0f);
    }

    public static final int getVolumeBarBlurStrengthMinPx(Context context) {
        return GlobalActionsUtils.dp2px(context, 20.0f);
    }

    public static final float getVolumeBarPanelBottomAmount() {
        return barPanelBottomAmount;
    }

    public static final AutoBlurDrawable getVolumeBarProgressDrawable(Context context, View view, float f, Float f2) {
        if (!isVolumePlatformBlurEnabled(context)) {
            return null;
        }
        VolumeMaterialCapability volumeMaterialCapabilityResolve = VolumeMaterialCapability.Companion.resolve(context, true);
        Drawable drawableCreateContent = VolumeSurfaceFactory.INSTANCE.createContent(new VolumeSurfaceFactory.CreateRequest(VolumeSurfaceKind.BAR_PROGRESS, volumeMaterialCapabilityResolve, context, view, null, new VolumeCornerSpec(f, f2), barPanelBottomAmount, 16));
        AutoBlurDrawable autoBlurDrawable = drawableCreateContent instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawableCreateContent : null;
        VolumeBgBlurChainLog.Phase phase = VolumeBgBlurChainLog.Phase.CREATE;
        boolean z = autoBlurDrawable != null;
        VolumeBgBlurChainLog.log(phase, "VolumeBlurManager.getVolumeBarProgressDrawable", view, VolumeBgBlurChainLog.SURFACE_BAR_PROGRESS, "created=" + z + " backend=" + volumeMaterialCapabilityResolve.getPaintBackend() + " corner=" + f, autoBlurDrawable);
        return autoBlurDrawable;
    }

    public static final boolean hasPlatformBlurScreenshot(Drawable drawable) {
        ViewBlurProxy viewBlurProxy;
        AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(drawable);
        return ((autoBlurDrawableFindPlatformAutoBlurDrawable == null || (viewBlurProxy = autoBlurDrawableFindPlatformAutoBlurDrawable.getViewBlurProxy()) == null) ? null : viewBlurProxy.getCachePlatformStaticBlurDrawable()) != null;
    }

    public static void hotUpdateStaticPlatformLightAndStroke(PlatformBlurDrawable platformBlurDrawable, BlurConfig blurConfig) {
        try {
            BlurDrawable blurDrawable = platformBlurDrawable.getBlurDrawable();
            blurDrawable.setInnerShadowParams(blurConfig.getInnerShadowParams());
            blurDrawable.setOpticsParams(blurConfig.getOpticsParams());
            blurDrawable.setGradientStrokeLineParams(blurConfig.getGradientStrokeLineParam());
            if (blurConfig.getGradientStrokeLineParam() != null) {
                blurDrawable.setCornerParams(blurConfig.getGradientStrokeCornerParam());
                return;
            }
            Float radiusWeight = blurConfig.getRadiusWeight();
            if (radiusWeight != null) {
                blurDrawable.setSmoothCorner(blurConfig.cornerRadiusFloatArray(), radiusWeight.floatValue(), true);
            } else if (blurConfig.getEnableStaticBlurCorner()) {
                blurDrawable.setCornerRadius(blurConfig.cornerRadiusFloatArray());
            }
        } catch (Throwable th) {
            VolumeBgBlurChainLog.debug(TAG, "hotUpdateStaticPlatformLightAndStroke failed: " + th);
        }
    }

    public static final boolean isVolumeMotionPlatformBlur(Context context) {
        return VolumeMaterialCapability.Companion.resolveMotionPlatform(context);
    }

    public static final boolean isVolumePlatformBlurEnabled(Context context) {
        return VolumeMaterialCapability.Companion.resolvePlatformBlurEnabled(context);
    }

    public static final float mapBarBlurRadiusToAmount(int i, Context context) {
        int volumeBarBlurStrengthMaxPx = getVolumeBarBlurStrengthMaxPx(context);
        if (volumeBarBlurStrengthMaxPx <= 0) {
            return 1.0f;
        }
        return RangesKt___RangesKt.coerceIn(i / volumeBarBlurStrengthMaxPx, 0.0f, 1.0f);
    }

    public static PlatformBlurManager platformBlurManagerOrNull() {
        try {
            return (PlatformBlurManager) DependencyEx.sDependency.getDependency(PlatformBlurManager.class);
        } catch (Throwable th) {
            VolumeBgBlurChainLog.debug(TAG, "PlatformBlurManager unavailable: " + th);
            return null;
        }
    }

    public static final void refreshVolumePlatformMixColors(View view, Iterable<? extends View> iterable) {
        AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable;
        float f = barPanelBottomAmount;
        for (View view2 : iterable) {
            applyVolumeBarPanelBottomAmount(view2, f, true);
            OplusVolumeSeekBar oplusVolumeSeekBar = view2 instanceof OplusVolumeSeekBar ? (OplusVolumeSeekBar) view2 : null;
            if (oplusVolumeSeekBar != null) {
                applyVolumeBarProgressMixColors(oplusVolumeSeekBar.mProgressBlurDrawable, oplusVolumeSeekBar.mContext, true);
                oplusVolumeSeekBar.invalidate();
            }
        }
        if (view == null || !isVolumePlatformBlurEnabled(view.getContext()) || (autoBlurDrawableFindPlatformAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(view.getBackground())) == null) {
            return;
        }
        ViewBlurProxy viewBlurProxy = autoBlurDrawableFindPlatformAutoBlurDrawable.getViewBlurProxy();
        if (Intrinsics.areEqual(viewBlurProxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
            float blurAmount = viewBlurProxy.getBlurAmount();
            VolumeBlurConfigWriter volumeBlurConfigWriter = VolumeBlurConfigWriter.INSTANCE;
            volumeBlurConfigWriter.writePanelPlatform(viewBlurProxy.getBlurConfig(), view.getContext(), volumeBlurConfigWriter.cornerFromConfig(viewBlurProxy.getBlurConfig()), isVolumeMotionPlatformBlur(view.getContext()));
            viewBlurProxy.setBlurAmount(blurAmount);
            viewBlurProxy.applyBlurConfig();
            PlatformBlurDrawable cachePlatformStaticBlurDrawable = viewBlurProxy.getCachePlatformStaticBlurDrawable();
            if (cachePlatformStaticBlurDrawable != null) {
                cachePlatformStaticBlurDrawable.invalidateSelf();
            }
            view.invalidate();
        }
    }

    public static final void releaseVolumeBarProgressBlur(AutoBlurDrawable autoBlurDrawable) {
        if (autoBlurDrawable == null) {
            return;
        }
        ViewBlurProxy viewBlurProxy = autoBlurDrawable.getViewBlurProxy();
        VolumeBgBlurChainLog.log(VolumeBgBlurChainLog.Phase.RELEASE, "VolumeBlurManager.releaseVolumeBarProgressBlur", viewBlurProxy.getView(), VolumeBgBlurChainLog.SURFACE_BAR_PROGRESS, "postDisable proxyType=" + viewBlurProxy.getBlurType(), autoBlurDrawable);
        View view = viewBlurProxy.getView();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$proxy = viewBlurProxy;
        VarHandle.storeStoreFence();
        view.post(anonymousClass1);
    }

    public static final void releaseVolumePlatformAutoBlur(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof OplusVolumeSeekBar) {
            ((OplusVolumeSeekBar) view).releaseProgressPlatformBlur();
        }
        AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(view.getBackground());
        if (autoBlurDrawableFindPlatformAutoBlurDrawable == null) {
            return;
        }
        ViewBlurProxy viewBlurProxy = autoBlurDrawableFindPlatformAutoBlurDrawable.getViewBlurProxy();
        VolumeBgBlurChainLog.log(VolumeBgBlurChainLog.Phase.RELEASE, "VolumeBlurManager.releaseVolumePlatformAutoBlur", view, VolumeBgBlurChainLog.surfaceOf(view), "clearBackground then postDisable type=" + viewBlurProxy.getBlurType(), autoBlurDrawableFindPlatformAutoBlurDrawable);
        view.setBackground(null);
        RunnableC23011 runnableC23011 = new RunnableC23011();
        runnableC23011.$view = view;
        runnableC23011.$proxy = viewBlurProxy;
        VarHandle.storeStoreFence();
        view.post(runnableC23011);
    }

    public static final void setVolumeBarPanelBottomAmount(float f) {
        barPanelBottomAmount = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
    }

    public static final void setVolumePlatformBlurActive(boolean z) {
        INSTANCE.getClass();
        PlatformBlurManager platformBlurManagerPlatformBlurManagerOrNull = platformBlurManagerOrNull();
        if (platformBlurManagerPlatformBlurManagerOrNull != null) {
            platformBlurManagerPlatformBlurManagerOrNull.setVolumeBlurActive(z);
        }
    }

    public static final void setVolumeSideIdleBlur(boolean z) {
        INSTANCE.getClass();
        PlatformBlurManager platformBlurManagerPlatformBlurManagerOrNull = platformBlurManagerOrNull();
        if (platformBlurManagerPlatformBlurManagerOrNull != null) {
            platformBlurManagerPlatformBlurManagerOrNull.setVolumeSideIdleBlur(z);
        }
    }

    public static final void setVolumeSliderBlurWanted(boolean z) {
        volumeSliderBlurWanted = z;
    }

    public static final void syncSideAccessoryElevationAndOutline(View view, boolean z, final float f) {
        if (!z || f <= 0.0f) {
            return;
        }
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.volume.utils.material.VolumeBlurManager.syncSideAccessoryElevationAndOutline.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                if (view2.getWidth() <= 0 || view2.getHeight() <= 0) {
                    outline.setEmpty();
                } else {
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            }
        });
        view.setClipToOutline(false);
        view.invalidateOutline();
    }

    public static final void syncVolumeBarPlatformLightBounds(View view, int i, int i2, float f, Float f2) {
        AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable;
        if (view == null || !isVolumePlatformBlurEnabled(view.getContext()) || (autoBlurDrawableFindPlatformAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(view.getBackground())) == null) {
            return;
        }
        ViewBlurProxy viewBlurProxy = autoBlurDrawableFindPlatformAutoBlurDrawable.getViewBlurProxy();
        if (Intrinsics.areEqual(viewBlurProxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
            VolumeBlurConfigWriter volumeBlurConfigWriter = VolumeBlurConfigWriter.INSTANCE;
            BlurConfig blurConfig = viewBlurProxy.getBlurConfig();
            Context context = view.getContext();
            VolumeCornerSpec volumeCornerSpec = new VolumeCornerSpec(f, f2);
            float f3 = barPanelBottomAmount;
            OplusVolumeSeekBar oplusVolumeSeekBar = view instanceof OplusVolumeSeekBar ? (OplusVolumeSeekBar) view : null;
            volumeBlurConfigWriter.writeBarPlatform(blurConfig, context, volumeCornerSpec, f3, i, i2, oplusVolumeSeekBar != null ? oplusVolumeSeekBar.getPlatformBlurStrokeWidthScale() : 1.0f);
            PlatformBlurDrawable cachePlatformStaticBlurDrawable = viewBlurProxy.getCachePlatformStaticBlurDrawable();
            if (cachePlatformStaticBlurDrawable == null) {
                viewBlurProxy.applyBlurConfig();
                return;
            }
            INSTANCE.getClass();
            if (barPanelBottomAmount > 0.0f) {
                BlurMixConfig platformMixConfig = viewBlurProxy.getBlurConfig().getPlatformMixConfig();
                PlatformBlurDrawable.Companion companion = PlatformBlurDrawable.Companion;
                cachePlatformStaticBlurDrawable.changeBlurColor(platformMixConfig, false);
            }
            hotUpdateStaticPlatformLightAndStroke(cachePlatformStaticBlurDrawable, viewBlurProxy.getBlurConfig());
            cachePlatformStaticBlurDrawable.invalidateSelf();
        }
    }

    public static final void syncVolumeBarProgressCorner(AutoBlurDrawable autoBlurDrawable, float f, Float f2) {
        if (autoBlurDrawable == null) {
            return;
        }
        ViewBlurProxy viewBlurProxy = autoBlurDrawable.getViewBlurProxy();
        Rect bounds = autoBlurDrawable.getBounds();
        int iWidth = bounds.width() > 0 ? bounds.width() : viewBlurProxy.getView().getWidth();
        int iHeight = bounds.height() > 0 ? bounds.height() : viewBlurProxy.getView().getHeight();
        VolumeBlurConfigWriter.INSTANCE.writeCorner(viewBlurProxy.getBlurConfig(), new VolumeCornerSpec(f, f2));
        if (viewBlurProxy.getBlurConfig().getGradientStrokeLineParam() != null) {
            VolumeBlurLightParams.INSTANCE.adaptVolumeStrokeCorner(viewBlurProxy.getBlurConfig(), f, f2, iWidth, iHeight, false);
        }
        PlatformBlurDrawable cachePlatformStaticBlurDrawable = viewBlurProxy.getCachePlatformStaticBlurDrawable();
        if (cachePlatformStaticBlurDrawable == null) {
            viewBlurProxy.applyBlurConfig();
            return;
        }
        VolumeBlurManager volumeBlurManager = INSTANCE;
        BlurConfig blurConfig = viewBlurProxy.getBlurConfig();
        volumeBlurManager.getClass();
        hotUpdateStaticPlatformLightAndStroke(cachePlatformStaticBlurDrawable, blurConfig);
        cachePlatformStaticBlurDrawable.invalidateSelf();
    }

    public static void updatePlatformStrokeWidthScale(AutoBlurDrawable autoBlurDrawable, Context context, float f, boolean z) {
        if (autoBlurDrawable == null) {
            return;
        }
        ViewBlurProxy viewBlurProxy = autoBlurDrawable.getViewBlurProxy();
        if (Intrinsics.areEqual(viewBlurProxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
            if (z) {
                VolumeBlurLightParams.INSTANCE.applyProgressStrokeWidthScale(viewBlurProxy.getBlurConfig(), context, barPanelBottomAmount, f, true);
            } else {
                VolumeBlurLightParams.INSTANCE.applyBarStrokeWidthScale(viewBlurProxy.getBlurConfig(), context, barPanelBottomAmount, f, true);
            }
            PlatformBlurDrawable cachePlatformStaticBlurDrawable = viewBlurProxy.getCachePlatformStaticBlurDrawable();
            if (cachePlatformStaticBlurDrawable == null) {
                return;
            }
            try {
                cachePlatformStaticBlurDrawable.getBlurDrawable().setGradientStrokeLineParams(viewBlurProxy.getBlurConfig().getGradientStrokeLineParam());
            } catch (Throwable th) {
                VolumeBgBlurChainLog.debug(TAG, "hotUpdateStaticPlatformStrokeWidth failed: " + th);
            }
            cachePlatformStaticBlurDrawable.invalidateSelf();
        }
    }

    public static final void updateVolumeBarPlatformStrokeWidthScale(OplusVolumeSeekBar oplusVolumeSeekBar, float f) {
        if (isVolumePlatformBlurEnabled(oplusVolumeSeekBar.getContext())) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.01f, 1.0f);
            VolumeBlurManager volumeBlurManager = INSTANCE;
            AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(oplusVolumeSeekBar.getBackground());
            Context context = oplusVolumeSeekBar.getContext();
            volumeBlurManager.getClass();
            updatePlatformStrokeWidthScale(autoBlurDrawableFindPlatformAutoBlurDrawable, context, fCoerceIn, false);
            updatePlatformStrokeWidthScale(oplusVolumeSeekBar.mProgressBlurDrawable, oplusVolumeSeekBar.getContext(), fCoerceIn, true);
        }
    }

    public static final void warmPlatformBlurConfigOnly(AutoBlurDrawable autoBlurDrawable) {
        if (autoBlurDrawable == null) {
            return;
        }
        ViewBlurProxy viewBlurProxy = autoBlurDrawable.getViewBlurProxy();
        ViewBlurProxy.BlurType blurType = viewBlurProxy.getBlurType();
        ViewBlurProxy.BlurType.BlurTypePlatformStatic blurTypePlatformStatic = ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE;
        if (!Intrinsics.areEqual(blurType, blurTypePlatformStatic)) {
            viewBlurProxy.setBlurType(blurTypePlatformStatic);
        }
        if (viewBlurProxy.getCachePlatformStaticBlurDrawable() != null) {
            return;
        }
        viewBlurProxy.applyBlurConfig();
    }

    public final Drawable getVolumeBarBackground(Context context, View view, View view2, float f, boolean z) {
        VolumeMaterialCapability volumeMaterialCapabilityResolve = VolumeMaterialCapability.Companion.resolve(context, z);
        Drawable drawableCreateBackground = VolumeSurfaceFactory.INSTANCE.createBackground(new VolumeSurfaceFactory.CreateRequest(VolumeSurfaceKind.BAR_BACKGROUND, volumeMaterialCapabilityResolve, context, view2, view, VolumeCornerSpec.Companion.bar(context, f, view2), barPanelBottomAmount));
        VolumeBgBlurChainLog.log(VolumeBgBlurChainLog.Phase.CREATE, "VolumeBlurManager.getVolumeBarBackground", view2, VolumeBgBlurChainLog.SURFACE_BAR, "themeDefault=" + z + " backend=" + volumeMaterialCapabilityResolve.getPaintBackend() + " corner=" + f + " parent=" + view.getClass().getSimpleName(), drawableCreateBackground);
        return drawableCreateBackground;
    }

    public final Drawable getVolumePanelBackground(Context context, boolean z, View view, float f) {
        View view2;
        Drawable autoBlurDrawable;
        VolumeMaterialCapability volumeMaterialCapabilityResolve = VolumeMaterialCapability.Companion.resolve(context, z);
        if (volumeMaterialCapabilityResolve.getUsesSolidPaint()) {
            Drawable drawable = context.getDrawable(z ? R.color.oplus_volume_dialog_fullscreen_background : R.drawable.systemui_panel_volume_bg);
            drawable.getClass();
            view2 = view;
            autoBlurDrawable = drawable;
        } else {
            MixColor mixColor = new MixColor(4, context.getColor(R.color.oplus_volume_plane_bg_mixed_color_top_layer), context.getColor(R.color.oplus_volume_plane_bg_mixed_color_bottom_layer));
            boolean usesPlatformPaint = volumeMaterialCapabilityResolve.getUsesPlatformPaint();
            ViewBlurProxy.BlurType blurType = usesPlatformPaint ? ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE : ViewBlurProxy.BlurType.BlurTypeMotion.INSTANCE;
            VolumePlatformBlurParams.INSTANCE.getClass();
            BlurConfig blurConfig = new BlurConfig(250, usesPlatformPaint ? 0 : context.getColor(R.color.oplus_volume_panel_background), null, null, null, null, false, null, null, 0, null, 33521660);
            blurConfig.setCaptureRegion(new Rect());
            VolumeCornerSpec volumeCornerSpecPanel = VolumeCornerSpec.Companion.panel(f);
            if (usesPlatformPaint) {
                VolumeBlurConfigWriter.INSTANCE.writePanelPlatform(blurConfig, context, volumeCornerSpecPanel, volumeMaterialCapabilityResolve.getMotionPlatform());
            } else {
                VolumeBlurConfigWriter.INSTANCE.writeCorner(blurConfig, volumeCornerSpecPanel);
                blurConfig.setMotionBlurMixConfig(new BlurMixConfig.BlurMixSingle(mixColor));
            }
            view2 = view;
            ViewBlurProxy viewBlurProxy = new ViewBlurProxy(view2, blurConfig, null, 28);
            viewBlurProxy.setBlurType(blurType);
            viewBlurProxy.setBlurAmount(0.0f);
            autoBlurDrawable = new AutoBlurDrawable(viewBlurProxy, usesPlatformPaint ? new MaskDrawable(blurConfig) : context.getDrawable(R.color.oplus_volume_panel_background_default));
        }
        VolumeBgBlurChainLog.log(VolumeBgBlurChainLog.Phase.CREATE, "VolumeBlurManager.getVolumePanelBackground", view2, VolumeBgBlurChainLog.SURFACE_PANEL, "themeDefault=" + z + " backend=" + volumeMaterialCapabilityResolve.getPaintBackend() + " solid=" + volumeMaterialCapabilityResolve.getUsesSolidPaint(), autoBlurDrawable);
        return autoBlurDrawable;
    }

    public final Drawable getVolumeSettingsButtonBackground(Context context, View view, View view2, boolean z) {
        VolumeMaterialCapability volumeMaterialCapabilityResolve = VolumeMaterialCapability.Companion.resolve(context, z);
        Drawable drawableCreateBackground = VolumeSurfaceFactory.INSTANCE.createBackground(new VolumeSurfaceFactory.CreateRequest(VolumeSurfaceKind.SETTINGS_BUTTON, volumeMaterialCapabilityResolve, context, view2, view, VolumeCornerSpec.Companion.settingsButton(context), 0.0f, 64));
        VolumeBgBlurChainLog.log(VolumeBgBlurChainLog.Phase.CREATE, "VolumeBlurManager.getVolumeSettingsButtonBackground", view2, VolumeBgBlurChainLog.SURFACE_SETTINGS, "themeDefault=" + z + " backend=" + volumeMaterialCapabilityResolve.getPaintBackend(), drawableCreateBackground);
        return drawableCreateBackground;
    }

    public final Drawable getVolumeSideAccessoryBackground(Context context, View view, View view2, boolean z) {
        VolumeMaterialCapability volumeMaterialCapabilityResolve = VolumeMaterialCapability.Companion.resolve(context, z);
        Drawable drawableCreateBackground = VolumeSurfaceFactory.INSTANCE.createBackground(new VolumeSurfaceFactory.CreateRequest(VolumeSurfaceKind.SIDE_ACCESSORY, volumeMaterialCapabilityResolve, context, view2, view, VolumeCornerSpec.Companion.sideAccessory(context), barPanelBottomAmount));
        VolumeBgBlurChainLog.log(VolumeBgBlurChainLog.Phase.CREATE, "VolumeBlurManager.getVolumeSideAccessoryBackground", view2, VolumeBgBlurChainLog.SURFACE_ACCESSORY, "themeDefault=" + z + " backend=" + volumeMaterialCapabilityResolve.getPaintBackend(), drawableCreateBackground);
        return drawableCreateBackground;
    }

    public final boolean isGaussianBlurDisable(Context context) {
        return VolumeMaterialCapability.Companion.resolveBlurDisabled(context);
    }

    public final void setOutlineRect(Outline outline, Rect rect, float f, float f2) {
        OplusVolumeShapePathHelper.applyToOutline(outline, rect, f, f2, f2 > 0.0f);
    }

    public static final void warmPlatformBlurConfigOnly(View view) {
        warmPlatformBlurConfigOnly(OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(view.getBackground()));
    }

    public static final AutoBlurDrawable getVolumeBarProgressDrawable(Context context, View view, float f) {
        return getVolumeBarProgressDrawable(context, view, f, null);
    }

    public static final void applyVolumeBarProgressMixColors(AutoBlurDrawable autoBlurDrawable, Context context) {
        applyVolumeBarProgressMixColors(autoBlurDrawable, context, false);
    }

    public static final void applyVolumeBarPanelBottomAmount(View view, float f) {
        applyVolumeBarPanelBottomAmount(view, f, false);
    }
}
