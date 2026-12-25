package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.posteffect.Blur;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardWallpaperLayerCaptureController {
    public static final Companion Companion = new Companion();
    private static final String LOG_LIMIT_LAYOUT = "WallpaperLayerCaptureLayout";
    private static final String REASON_LAYOUT = "blurSurfaceLayout";
    private static final String TAG = "KeyguardWallpaperLayerCaptureController";
    private static final String WINDOW_NAME_NOTIFICATION_SHADE = "NotificationShade";
    private final ViewTreeObserver.OnGlobalLayoutListener blurSurfaceLayoutObserver;
    private WallpaperCaptureSession captureSession;
    private final Context context;
    private final Function0 getBlurHostView;
    private final Function0 getBlurSurface;
    private final Function0 getWallpaperCaptureSource;
    private final LinkedHashSet<String> holders = new LinkedHashSet<>();
    private final Function0 isMixColorEnabled;
    private View observedHostView;
    public boolean pendingForceApply;
    private final Function0 shouldBlockCapture;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class WallpaperCaptureSession {
        private final SurfaceControl blurSurface;
        private final Rect crop;
        private final SurfaceControl targetLayer;

        public WallpaperCaptureSession(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Rect rect) {
            this.blurSurface = surfaceControl;
            this.targetLayer = surfaceControl2;
            this.crop = rect;
        }

        public final SurfaceControl component1() {
            return this.blurSurface;
        }

        public final SurfaceControl component2() {
            return this.targetLayer;
        }

        public final Rect component3() {
            return this.crop;
        }

        public final WallpaperCaptureSession copy(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Rect rect) {
            return new WallpaperCaptureSession(surfaceControl, surfaceControl2, rect);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WallpaperCaptureSession)) {
                return false;
            }
            WallpaperCaptureSession wallpaperCaptureSession = (WallpaperCaptureSession) obj;
            return Intrinsics.areEqual(this.blurSurface, wallpaperCaptureSession.blurSurface) && Intrinsics.areEqual(this.targetLayer, wallpaperCaptureSession.targetLayer) && Intrinsics.areEqual(this.crop, wallpaperCaptureSession.crop);
        }

        public final SurfaceControl getBlurSurface() {
            return this.blurSurface;
        }

        public final Rect getCrop() {
            return this.crop;
        }

        public final SurfaceControl getTargetLayer() {
            return this.targetLayer;
        }

        public final int hashCode() {
            return this.crop.hashCode() + ((this.targetLayer.hashCode() + (this.blurSurface.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "WallpaperCaptureSession(blurSurface=" + this.blurSurface + ", targetLayer=" + this.targetLayer + ", crop=" + this.crop + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class WallpaperCaptureSource {
        public final int height;
        private final SurfaceControl targetLayer;
        public final int width;

        public WallpaperCaptureSource(SurfaceControl surfaceControl, int i, int i2) {
            this.targetLayer = surfaceControl;
            this.width = i;
            this.height = i2;
        }

        public final SurfaceControl component1() {
            return this.targetLayer;
        }

        public final WallpaperCaptureSource copy(SurfaceControl surfaceControl, int i, int i2) {
            return new WallpaperCaptureSource(surfaceControl, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WallpaperCaptureSource)) {
                return false;
            }
            WallpaperCaptureSource wallpaperCaptureSource = (WallpaperCaptureSource) obj;
            return Intrinsics.areEqual(this.targetLayer, wallpaperCaptureSource.targetLayer) && this.width == wallpaperCaptureSource.width && this.height == wallpaperCaptureSource.height;
        }

        public final int getHeight() {
            return this.height;
        }

        public final SurfaceControl getTargetLayer() {
            return this.targetLayer;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            SurfaceControl surfaceControl = this.targetLayer;
            return Integer.hashCode(this.height) + MonoSpline$$ExternalSyntheticOutline0.m(this.width, (surfaceControl == null ? 0 : surfaceControl.hashCode()) * 31, 31);
        }

        public String toString() {
            SurfaceControl surfaceControl = this.targetLayer;
            StringBuilder sb = new StringBuilder("WallpaperCaptureSource(targetLayer=");
            sb.append(surfaceControl);
            sb.append(", width=");
            sb.append(this.width);
            sb.append(", height=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.height, ")", sb);
        }
    }

    public static String $r8$lambda$lXGGp6HzGSSVLvwRNI3XZg9NWwY(KeyguardWallpaperLayerCaptureController keyguardWallpaperLayerCaptureController, String str) {
        return "syncCapture: shade surface invalid, holders=" + keyguardWallpaperLayerCaptureController.holders + ", reason=" + str;
    }

    public KeyguardWallpaperLayerCaptureController(Context context, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
        this.context = context;
        this.getBlurHostView = function0;
        this.getBlurSurface = function02;
        this.getWallpaperCaptureSource = function03;
        this.isMixColorEnabled = function04;
        this.shouldBlockCapture = function05;
        KeyguardWallpaperLayerCaptureController$blurSurfaceLayoutObserver$1 keyguardWallpaperLayerCaptureController$blurSurfaceLayoutObserver$1 = new KeyguardWallpaperLayerCaptureController$blurSurfaceLayoutObserver$1();
        keyguardWallpaperLayerCaptureController$blurSurfaceLayoutObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.blurSurfaceLayoutObserver = keyguardWallpaperLayerCaptureController$blurSurfaceLayoutObserver$1;
    }

    public static boolean isSameSurface(SurfaceControl surfaceControl, SurfaceControl surfaceControl2) {
        if (surfaceControl == null) {
            return false;
        }
        if (surfaceControl != surfaceControl2) {
            return surfaceControl.isValid() && surfaceControl2.isValid() && surfaceControl.isSameSurface(surfaceControl2);
        }
        return true;
    }

    public final void acquire(String str, String str2) {
        this.holders.add(str);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            LinkedHashSet<String> linkedHashSet = this.holders;
            StringBuilder sb = new StringBuilder("acquire holder=");
            sb.append(str);
            sb.append(", holders=");
            sb.append(linkedHashSet);
            sb.append(", reason=");
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str2, "KeyguardWallpaperLayerCaptureController-->", "SystemUi--Keyguard", sb);
        }
        syncCapture(str2, true);
    }

    public final void onWallpaperCaptureSourceChanged() {
        if (this.holders.isEmpty() && this.captureSession == null) {
            return;
        }
        syncCapture("wallpaperWindowInfoChanged", true);
    }

    public final void release(String str, String str2) {
        this.holders.remove(str);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            LinkedHashSet<String> linkedHashSet = this.holders;
            StringBuilder sb = new StringBuilder("release holder=");
            sb.append(str);
            sb.append(", holders=");
            sb.append(linkedHashSet);
            sb.append(", reason=");
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str2, "KeyguardWallpaperLayerCaptureController-->", "SystemUi--Keyguard", sb);
        }
        syncCapture(str2, true);
    }

    public final void restoreBlurShot(String str) {
        if (this.captureSession == null) {
            this.pendingForceApply = false;
            return;
        }
        try {
            Blur.setCaptureTarget$default(this.context, "NotificationShade", null, new Rect(), false, 48);
            this.captureSession = null;
            this.pendingForceApply = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("restoreBlurShot: restored, reason=", str, "KeyguardWallpaperLayerCaptureController-->", "SystemUi--Keyguard");
            }
        } catch (IllegalArgumentException e) {
            this.pendingForceApply = true;
            KgdLogUtil.e(TAG, "restoreBlurShot: failed, keep session, reason=" + str, e);
        }
    }

    public final void syncCapture(String str, boolean z) {
        try {
            if (!this.holders.isEmpty() && ((Boolean) this.isMixColorEnabled.invoke()).booleanValue() && !((Boolean) this.shouldBlockCapture.invoke()).booleanValue()) {
                SurfaceControl surfaceControl = (SurfaceControl) this.getBlurSurface.invoke();
                if (surfaceControl == null || !surfaceControl.isValid()) {
                    surfaceControl = null;
                }
                if (surfaceControl == null) {
                    KeyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda0 keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda0 = new KeyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda0();
                    keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda0.f$0 = this;
                    keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda0.f$1 = str;
                    VarHandle.storeStoreFence();
                    KgdLogUtil.d$default(TAG, LOG_LIMIT_LAYOUT, 0, z, keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda0, 4);
                    this.pendingForceApply = true;
                    updateLayoutObserver();
                    return;
                }
                WallpaperCaptureSource wallpaperCaptureSource = (WallpaperCaptureSource) this.getWallpaperCaptureSource.invoke();
                SurfaceControl targetLayer = wallpaperCaptureSource.getTargetLayer();
                SurfaceControl surfaceControl2 = (targetLayer == null || !targetLayer.isValid()) ? null : targetLayer;
                int width = wallpaperCaptureSource.getWidth();
                int height = wallpaperCaptureSource.getHeight();
                if (width > 0 && height > 0) {
                    if (surfaceControl2 == null) {
                        this.pendingForceApply = true;
                        KeyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda2 keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda2 = new KeyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda2();
                        keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda2.f$0 = str;
                        VarHandle.storeStoreFence();
                        KgdLogUtil.d$default(TAG, LOG_LIMIT_LAYOUT, 0, z, keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda2, 4);
                        updateLayoutObserver();
                        return;
                    }
                    Rect rect = new Rect(0, 0, width, height);
                    WallpaperCaptureSession wallpaperCaptureSession = this.captureSession;
                    if (!this.pendingForceApply && wallpaperCaptureSession != null && isSameSurface(wallpaperCaptureSession.getBlurSurface(), surfaceControl) && isSameSurface(wallpaperCaptureSession.getTargetLayer(), surfaceControl2) && Intrinsics.areEqual(wallpaperCaptureSession.getCrop(), rect)) {
                        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "KeyguardWallpaperLayerCaptureController-->".concat("syncCapture: skip unchanged, reason=" + str));
                        }
                        updateLayoutObserver();
                        return;
                    }
                    if (wallpaperCaptureSession != null && !isSameSurface(wallpaperCaptureSession.getBlurSurface(), surfaceControl)) {
                        restoreBlurShot(str);
                        if (this.captureSession != null) {
                            updateLayoutObserver();
                            return;
                        }
                    }
                    try {
                        Blur.setCaptureTarget(this.context, "NotificationShade", surfaceControl2, rect, false, 2);
                        this.captureSession = new WallpaperCaptureSession(surfaceControl, surfaceControl2, new Rect(rect));
                        this.pendingForceApply = false;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "KeyguardWallpaperLayerCaptureController-->".concat("syncCapture: apply crop=" + rect.width() + SurfaceAnimValueHolder.PROPERTY_X + rect.height() + ", reason=" + str));
                        }
                        updateLayoutObserver();
                        return;
                    } catch (IllegalArgumentException e) {
                        this.pendingForceApply = true;
                        KgdLogUtil.e(TAG, "syncCapture: illegal args, reason=" + str, e);
                        updateLayoutObserver();
                        return;
                    }
                }
                this.pendingForceApply = true;
                KeyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda1 keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda1 = new KeyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda1();
                keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda1.f$0 = width;
                keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda1.f$1 = height;
                keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda1.f$2 = str;
                VarHandle.storeStoreFence();
                KgdLogUtil.d$default(TAG, LOG_LIMIT_LAYOUT, 0, z, keyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda1, 4);
                updateLayoutObserver();
                return;
            }
            restoreBlurShot(str);
            updateLayoutObserver();
        } catch (Throwable th) {
            updateLayoutObserver();
            throw th;
        }
    }

    public final void updateLayoutObserver() {
        if (this.captureSession == null && !this.pendingForceApply) {
            View view = this.observedHostView;
            if (view == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.blurSurfaceLayoutObserver);
            }
            this.observedHostView = null;
            return;
        }
        View view2 = (View) this.getBlurHostView.invoke();
        if (view2 == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardWallpaperLayerCaptureController-->addLayoutObserver: shade host null");
                return;
            }
            return;
        }
        View view3 = this.observedHostView;
        if (view3 == view2) {
            return;
        }
        if (view3 != null) {
            ViewTreeObserver viewTreeObserver2 = view3.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.blurSurfaceLayoutObserver);
            }
            this.observedHostView = null;
        }
        ViewTreeObserver viewTreeObserver3 = view2.getViewTreeObserver();
        if (viewTreeObserver3.isAlive()) {
            viewTreeObserver3.addOnGlobalLayoutListener(this.blurSurfaceLayoutObserver);
            this.observedHostView = view2;
        }
    }
}
