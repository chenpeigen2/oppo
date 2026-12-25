package com.oplus.systemui.shutdown;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.View;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.wallpaperblur.WallpaperBlurDrawable;
import com.oplus.systemui.wallpaperblur.WallpaperBlurManager;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColor;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownBlurManager {
    private static final String ROTATE_TAG = "shutdown_landscape_fix";
    private static final String SCREENSHOT_TAG = "tryTakeScreenshotForShutdownBlur";
    private static final String TAG = "ShutdownBlurManager";
    private static final Lazy mainHandler$delegate;
    private static final Lazy shutdownStaticBlurManager$delegate;
    private static final Lazy wallpaperBlurManager$delegate;
    public static final ShutdownBlurManager INSTANCE = new ShutdownBlurManager();
    public static boolean blurManagerIsEmpty = true;

    public static Unit $r8$lambda$Y4mCZatzvvGVPAv0gIQVCDVGp0I(int i, StaticBlurManager staticBlurManager, ShutdownBlurManager$$ExternalSyntheticLambda3 shutdownBlurManager$$ExternalSyntheticLambda3) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "screenshot finished, post rotateBlurBitmap degree=", "ShutdownBlurManager-->", "SystemUi--Common");
        }
        Handler mainHandler = INSTANCE.getMainHandler();
        ShutdownBlurManager$tryTakeScreenshotForShutdownBlur$1$2$2 shutdownBlurManager$tryTakeScreenshotForShutdownBlur$1$2$2 = new ShutdownBlurManager$tryTakeScreenshotForShutdownBlur$1$2$2();
        shutdownBlurManager$tryTakeScreenshotForShutdownBlur$1$2$2.$this_apply = staticBlurManager;
        shutdownBlurManager$tryTakeScreenshotForShutdownBlur$1$2$2.$degree = i;
        shutdownBlurManager$tryTakeScreenshotForShutdownBlur$1$2$2.$defaultDrawableProvider = shutdownBlurManager$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        mainHandler.post(shutdownBlurManager$tryTakeScreenshotForShutdownBlur$1$2$2);
        return Unit.INSTANCE;
    }

    static {
        final int i = 0;
        mainHandler$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.shutdown.ShutdownBlurManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new Handler(Looper.getMainLooper());
                    case 1:
                        return new StaticBlurManager(((Context) DependencyEx.sDependency.getDependency(Context.class)).getApplicationContext(), new StaticBlurManager.StaticBlurParams(0.05f, 540));
                    default:
                        return (WallpaperBlurManager) DependencyEx.sDependency.getDependency(WallpaperBlurManager.class);
                }
            }
        });
        final int i2 = 1;
        shutdownStaticBlurManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.shutdown.ShutdownBlurManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new Handler(Looper.getMainLooper());
                    case 1:
                        return new StaticBlurManager(((Context) DependencyEx.sDependency.getDependency(Context.class)).getApplicationContext(), new StaticBlurManager.StaticBlurParams(0.05f, 540));
                    default:
                        return (WallpaperBlurManager) DependencyEx.sDependency.getDependency(WallpaperBlurManager.class);
                }
            }
        });
        final int i3 = 2;
        wallpaperBlurManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.shutdown.ShutdownBlurManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new Handler(Looper.getMainLooper());
                    case 1:
                        return new StaticBlurManager(((Context) DependencyEx.sDependency.getDependency(Context.class)).getApplicationContext(), new StaticBlurManager.StaticBlurParams(0.05f, 540));
                    default:
                        return (WallpaperBlurManager) DependencyEx.sDependency.getDependency(WallpaperBlurManager.class);
                }
            }
        });
    }

    public static ScrimDrawable getBackgroundByResource(Context context) {
        ScrimDrawable scrimDrawable = new ScrimDrawable();
        scrimDrawable.setColor(context.getResources().getColor(R.color.oplus_actions_dialog_background_color), false);
        return scrimDrawable;
    }

    private final Handler getMainHandler() {
        return (Handler) mainHandler$delegate.getValue();
    }

    private final StaticBlurManager getShutdownStaticBlurManager() {
        return (StaticBlurManager) shutdownStaticBlurManager$delegate.getValue();
    }

    private final WallpaperBlurManager getWallpaperBlurManager() {
        return (WallpaperBlurManager) wallpaperBlurManager$delegate.getValue();
    }

    public static boolean isGaussianBlurDisable() {
        boolean zIsWallpaperBlurDisable = ScrimUtil.isWallpaperBlurDisable();
        boolean z = SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isSuperPowerSaveState: ", "ShutdownBlurManager-->", "SystemUi--Common", z);
        }
        return zIsWallpaperBlurDisable || z;
    }

    public final Drawable getShutdownBackground(Context context, View view, Handler handler) {
        ViewBlurProxy.BlurType blurType;
        if (isGaussianBlurDisable()) {
            return getBackgroundByResource(context);
        }
        if (ScrimUtil.isBAnimLevel(false)) {
            WallpaperBlurDrawable wallpaperBlurDrawableRequireWallpaperBlurDrawableForView = getWallpaperBlurManager().requireWallpaperBlurDrawableForView(view, true);
            if (wallpaperBlurDrawableRequireWallpaperBlurDrawableForView == null) {
                return getBackgroundByResource(context);
            }
            wallpaperBlurDrawableRequireWallpaperBlurDrawableForView.setAlpha(0);
            return wallpaperBlurDrawableRequireWallpaperBlurDrawableForView;
        }
        BlurConfig blurConfig = new BlurConfig(720, context.getColor(R.color.oplus_shutdown_dialog_blur_color), null, null, null, null, true, null, new BlurMixConfig.BlurMixSingle(new MixColor(3, context.getColor(R.color.oplus_shutdown_dialog_motion_layer_top_color), context.getColor(R.color.oplus_shutdown_dialog_motion_layer_bottom_color))), 0, null, 32989180);
        blurConfig.setLeftTopCornerRadius(0.0f);
        blurConfig.setLeftBottomCornerRadius(0.0f);
        blurConfig.setRightTopCornerRadius(0.0f);
        blurConfig.setRightBottomCornerRadius(0.0f);
        ViewBlurProxy viewBlurProxy = new ViewBlurProxy(view, blurConfig, null, 28);
        if (ScrimUtil.isMiddleGaussianLevel(view.getContext()) || ScrimUtil.isBPAnimLevel(false)) {
            blurManagerIsEmpty = false;
            viewBlurProxy.setStaticBlurManager(INSTANCE.getShutdownStaticBlurManager());
            blurType = ViewBlurProxy.BlurType.BlurTypeStatic.INSTANCE;
        } else {
            blurType = ViewBlurProxy.BlurType.BlurTypeMotion.INSTANCE;
        }
        viewBlurProxy.setBlurType(blurType);
        viewBlurProxy.setBlurAmount(0.0f);
        return new AutoBlurDrawable(viewBlurProxy, null);
    }

    public final void tryTakeScreenshotForShutdownBlur(Context context, boolean z) {
        if (isGaussianBlurDisable() || blurManagerIsEmpty) {
            return;
        }
        ShutdownBlurManager$$ExternalSyntheticLambda3 shutdownBlurManager$$ExternalSyntheticLambda3 = new ShutdownBlurManager$$ExternalSyntheticLambda3();
        shutdownBlurManager$$ExternalSyntheticLambda3.f$0 = context;
        VarHandle.storeStoreFence();
        StaticBlurManager shutdownStaticBlurManager = getShutdownStaticBlurManager();
        if (!z) {
            shutdownStaticBlurManager.stopScreenShotBlur();
            return;
        }
        if (ScrimUtil.isMiddleGaussianLevel(context) || ScrimUtil.isBPAnimLevel(false)) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet()) {
                Display display = context.getDisplay();
                int rotation = display != null ? display.getRotation() : 0;
                boolean z2 = rotation != 0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", MobileInputLogger$$ExternalSyntheticOutline0.m("tryTakeScreenshotForShutdownBlur rotationAtCapture=", rotation, " needRotate=", "ShutdownBlurManager-->", z2));
                }
                if (!z2) {
                    StaticBlurManager.startScreenShotBlur$default(shutdownStaticBlurManager, SCREENSHOT_TAG, null, shutdownBlurManager$$ExternalSyntheticLambda3, null, 22);
                    return;
                }
                int i = rotation == 1 ? 90 : 270;
                ShutdownBlurManager$$ExternalSyntheticLambda4 shutdownBlurManager$$ExternalSyntheticLambda4 = new ShutdownBlurManager$$ExternalSyntheticLambda4();
                shutdownBlurManager$$ExternalSyntheticLambda4.f$0 = i;
                shutdownBlurManager$$ExternalSyntheticLambda4.f$1 = shutdownStaticBlurManager;
                shutdownBlurManager$$ExternalSyntheticLambda4.f$2 = shutdownBlurManager$$ExternalSyntheticLambda3;
                VarHandle.storeStoreFence();
                StaticBlurManager.startScreenShotBlur$default(shutdownStaticBlurManager, SCREENSHOT_TAG, null, shutdownBlurManager$$ExternalSyntheticLambda3, shutdownBlurManager$$ExternalSyntheticLambda4, 6);
                return;
            }
        }
        StaticBlurManager.startScreenShotBlur$default(shutdownStaticBlurManager, SCREENSHOT_TAG, null, shutdownBlurManager$$ExternalSyntheticLambda3, null, 22);
    }
}
