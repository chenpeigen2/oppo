package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.config.ClockStyleConfig;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.posteffect.BlurBitmapFactory;
import com.oplus.posteffect.BlurParam;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.SpeechAssistAccessProvider;
import com.oplus.systemui.keyguard.clockstyle.PreviewBitmapManager;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardWallpaperDeliveryController {
    public static final Companion Companion = new Companion();
    private static final String REASON_CREATE_LIVE_WALLPAPER_BITMAP_FACTORY = "createLiveWallpaperBitmapFactory";
    private static final String REASON_RELEASE_BLUR_FACTORY = "release";
    private static final String TAG = "KeyguardWallpaperDeliveryController";
    private final Context context;
    public int currentSurfaceControlLayerID;
    public volatile boolean dealingWithWallpaper;
    private final Function0 getBlurHostView;
    private final Function0 getBlurSurface;
    private final Function0 getDisplayId;
    public volatile boolean hasPendingBitmapRequest;
    public volatile boolean isLiveWallpaperObserverRegistered;
    private final KeyguardPlugin keyguardPlugin;
    private final Lazy keyguardUpdateMonitor;
    public volatile long lastBitmapInvalidTime;
    private final BlurParam liveWallpaperBitmapBlurParams;
    private BlurBitmapFactory liveWallpaperBitmapFactory;
    private final KeyguardWallpaperDeliveryController$liveWallpaperBitmapFactoryObserver$1 liveWallpaperBitmapFactoryObserver;
    private View liveWallpaperObservedHostView;
    private final KeyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1 liveWallpaperRealTimeBitmapListener;
    private final Handler mainHandler;
    public volatile boolean needReSendWallpaper;
    private Function0 onBlurCompleteListener;
    private final Lazy oneShotAnimState;
    private final Lazy oplusLockScreenWallpaperController;
    private final Lazy oplusPreventMode;
    private final ArrayList<BlurBitmapFactory> retainedLiveWallpaperBitmapFactories;
    private final Function1 sendLiveWallpaperToSystemUiIfNeeded;
    public volatile boolean shadeKeyguardOccluded;
    private final Runnable updateLiveWallpaperObserverRunnable;
    private final KeyguardWallpaperDeliveryController$wallpaperChangeCallback$1 wallpaperChangeCallback;
    private Function1 stopOneShotWallpaperLayerCapture = new KeyguardWallpaperDeliveryController$$ExternalSyntheticLambda0(0);
    private Function1 startOneShotWallpaperLayerCapture = new KeyguardWallpaperDeliveryController$$ExternalSyntheticLambda0(1);
    private volatile ClockSize currentClockSize = ClockSize.SMALL;
    public volatile int lastDeliveredDisplayId = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ColorEntry {
        public final int color;
        public final int colorSeed;
        public final int darkColor;
        public final boolean isWallpaperDark;
        public final int lightColor;

        public ColorEntry(int i, int i2, int i3, int i4, boolean z) {
            this.colorSeed = i;
            this.isWallpaperDark = z;
            this.color = i2;
            this.lightColor = i3;
            this.darkColor = i4;
        }

        public final ColorEntry copy(int i, boolean z, int i2, int i3, int i4) {
            return new ColorEntry(i, i2, i3, i4, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ColorEntry)) {
                return false;
            }
            ColorEntry colorEntry = (ColorEntry) obj;
            return this.colorSeed == colorEntry.colorSeed && this.isWallpaperDark == colorEntry.isWallpaperDark && this.color == colorEntry.color && this.lightColor == colorEntry.lightColor && this.darkColor == colorEntry.darkColor;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getColorSeed() {
            return this.colorSeed;
        }

        public final int getDarkColor() {
            return this.darkColor;
        }

        public final int getLightColor() {
            return this.lightColor;
        }

        public final int hashCode() {
            return Integer.hashCode(this.darkColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.lightColor, MonoSpline$$ExternalSyntheticOutline0.m(this.color, ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.colorSeed) * 31, 31, this.isWallpaperDark), 31), 31);
        }

        public String toString() {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("ColorEntry(colorSeed=", this.colorSeed, ", isWallpaperDark=", ", color=", this.isWallpaperDark);
            RectList$$ExternalSyntheticOutline0.m(this.color, this.lightColor, ", lightColor=", ", darkColor=", sbM);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.darkColor, ")", sbM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final LiveWallpaperMixColorDecision shouldEnableLiveWallpaperMixColorCore(boolean z, String str) {
            KeyguardUtils.Companion companion = KeyguardUtils.Companion;
            if (companion.getANIM_LEVEL() != 2 && companion.getANIM_LEVEL() != 1) {
                return new LiveWallpaperMixColorDecision(false, ListPopupWindow$$ExternalSyntheticOutline0.m(companion.getANIM_LEVEL(), "skip:unsupportedAnimLevel="));
            }
            KeyguardStyleClockConfigRecord keyguardStyleClockConfigRecord = KeyguardStyleClockConfigRecord.INSTANCE;
            ClockStyleConfig clockStyleConfig = keyguardStyleClockConfigRecord.getClockStyleConfig();
            Integer numValueOf = clockStyleConfig != null ? Integer.valueOf(clockStyleConfig.getColoringType()) : null;
            if (numValueOf == null || numValueOf.intValue() != 1) {
                return new LiveWallpaperMixColorDecision(false, "skip:notMixColor(coloringType=" + numValueOf + ")");
            }
            if (!z) {
                return new LiveWallpaperMixColorDecision(false, "skip:notLiveWallpaper");
            }
            if (str == null || str.length() == 0 || Intrinsics.areEqual(str, SmoothTransitionController.KEYGUARD_GALLERY_CLOCK) || Intrinsics.areEqual(str, SmoothTransitionController.KEYGUARD_GRAFFITI_CLOCK)) {
                return new LiveWallpaperMixColorDecision(false, FileProvider$$ExternalSyntheticOutline0.m("skip:unsupportedClock=", str));
            }
            PersonalityData personalityData = keyguardStyleClockConfigRecord.getPersonalityData();
            return personalityData != null ? personalityData.isBlurOrFiltered : false ? new LiveWallpaperMixColorDecision(false, "skip:wallpaperBlurOrFiltered") : new LiveWallpaperMixColorDecision(true, SpeechAssistAccessProvider.MESSAGE_OK);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class LiveWallpaperMixColorDecision {
        public final boolean enabled;
        private final String reason;

        public LiveWallpaperMixColorDecision(boolean z, String str) {
            this.enabled = z;
            this.reason = str;
        }

        public final String component2() {
            return this.reason;
        }

        public final LiveWallpaperMixColorDecision copy(boolean z, String str) {
            return new LiveWallpaperMixColorDecision(z, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveWallpaperMixColorDecision)) {
                return false;
            }
            LiveWallpaperMixColorDecision liveWallpaperMixColorDecision = (LiveWallpaperMixColorDecision) obj;
            return this.enabled == liveWallpaperMixColorDecision.enabled && Intrinsics.areEqual(this.reason, liveWallpaperMixColorDecision.reason);
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final String getReason() {
            return this.reason;
        }

        public final int hashCode() {
            return this.reason.hashCode() + (Boolean.hashCode(this.enabled) * 31);
        }

        public String toString() {
            return DozeLogger$$ExternalSyntheticOutline0.m("enabled=", ", reason=", this.reason, this.enabled);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController$sendBlurBitmapToClock$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $forceSend;
        public /* synthetic */ boolean $isLiveWallpaper;
        public /* synthetic */ String $reason;
        public /* synthetic */ BlurBitmapFactory $sourceFactory;
        public /* synthetic */ KeyguardWallpaperDeliveryController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.currentClockSize == ClockSize.IMMERSED && !this.$forceSend && !this.$isLiveWallpaper) {
                this.this$0.needReSendWallpaper = true;
                String str = this.$reason;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->".concat(str + "->sendBlurBitmapToClock: skip read wallpaper in IMMERSED state"));
                    return;
                }
                return;
            }
            Bitmap bitmap$default = OplusWallpaperBitmapUtil.readBitmap$default(this.this$0.context, ((Number) this.this$0.getDisplayId.invoke()).intValue(), false, null, 252);
            KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController = this.this$0;
            if (bitmap$default != null) {
                keyguardWallpaperDeliveryController.sendBlurBitmapToClock(bitmap$default, this.$isLiveWallpaper, this.$forceSend, this.$reason, this.$sourceFactory);
                return;
            }
            String str2 = this.$reason;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->".concat(str2 + "->sendBlurBitmapToClock: readBitmap is null"));
            }
        }
    }

    public KeyguardWallpaperDeliveryController(Context context, Handler handler, KeyguardPlugin keyguardPlugin, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Function0 function0, Function1 function1, Function0 function02, Function0 function03) {
        this.context = context;
        this.mainHandler = handler;
        this.keyguardPlugin = keyguardPlugin;
        this.oplusLockScreenWallpaperController = lazy;
        this.oplusPreventMode = lazy2;
        this.keyguardUpdateMonitor = lazy3;
        this.oneShotAnimState = lazy4;
        this.getDisplayId = function0;
        this.sendLiveWallpaperToSystemUiIfNeeded = function1;
        this.getBlurHostView = function02;
        this.getBlurSurface = function03;
        KeyguardWallpaperDeliveryController$wallpaperChangeCallback$1 keyguardWallpaperDeliveryController$wallpaperChangeCallback$1 = new KeyguardWallpaperDeliveryController$wallpaperChangeCallback$1();
        keyguardWallpaperDeliveryController$wallpaperChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperChangeCallback = keyguardWallpaperDeliveryController$wallpaperChangeCallback$1;
        this.retainedLiveWallpaperBitmapFactories = new ArrayList<>();
        BlurParam blurParam = new BlurParam(0, 63);
        blurParam.setBlurRadius(180);
        this.liveWallpaperBitmapBlurParams = blurParam;
        KeyguardWallpaperDeliveryController$updateLiveWallpaperObserverRunnable$1 keyguardWallpaperDeliveryController$updateLiveWallpaperObserverRunnable$1 = new KeyguardWallpaperDeliveryController$updateLiveWallpaperObserverRunnable$1();
        keyguardWallpaperDeliveryController$updateLiveWallpaperObserverRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateLiveWallpaperObserverRunnable = keyguardWallpaperDeliveryController$updateLiveWallpaperObserverRunnable$1;
        KeyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1 keyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1 = new KeyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1();
        keyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.liveWallpaperRealTimeBitmapListener = keyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1;
        KeyguardWallpaperDeliveryController$liveWallpaperBitmapFactoryObserver$1 keyguardWallpaperDeliveryController$liveWallpaperBitmapFactoryObserver$1 = new KeyguardWallpaperDeliveryController$liveWallpaperBitmapFactoryObserver$1();
        keyguardWallpaperDeliveryController$liveWallpaperBitmapFactoryObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.liveWallpaperBitmapFactoryObserver = keyguardWallpaperDeliveryController$liveWallpaperBitmapFactoryObserver$1;
    }

    public static final void access$createLiveWallpaperBitmapFactory(KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController, SurfaceControl surfaceControl) {
        keyguardWallpaperDeliveryController.releaseOrRetainLiveWallpaperBitmapFactory();
        if (((OneShotAnimState) keyguardWallpaperDeliveryController.oneShotAnimState.get()).isInOneShotAnimScene()) {
            keyguardWallpaperDeliveryController.startOneShotWallpaperLayerCapture.invoke(REASON_CREATE_LIVE_WALLPAPER_BITMAP_FACTORY);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->createLiveWallpaperBitmapFactory");
        }
        BlurBitmapFactory blurBitmapFactory = new BlurBitmapFactory(keyguardWallpaperDeliveryController.context, surfaceControl);
        blurBitmapFactory.setBlurParams(keyguardWallpaperDeliveryController.liveWallpaperBitmapBlurParams);
        blurBitmapFactory.addBlurBitmapListener(keyguardWallpaperDeliveryController.liveWallpaperRealTimeBitmapListener);
        keyguardWallpaperDeliveryController.liveWallpaperBitmapFactory = blurBitmapFactory;
    }

    public static final void access$deliverWallpaperBitmapToClock(KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController, Bitmap bitmap, Bundle bundle, boolean z, BlurBitmapFactory blurBitmapFactory) {
        if (z && blurBitmapFactory != null && blurBitmapFactory != keyguardWallpaperDeliveryController.liveWallpaperBitmapFactory && !keyguardWallpaperDeliveryController.retainedLiveWallpaperBitmapFactories.contains(blurBitmapFactory)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->deliverWallpaperBitmapToClock: skip stale live wallpaper");
                return;
            }
            return;
        }
        keyguardWallpaperDeliveryController.keyguardPlugin.setWallpaperBitmap(bitmap, bundle);
        keyguardWallpaperDeliveryController.lastDeliveredDisplayId = ((Number) keyguardWallpaperDeliveryController.getDisplayId.invoke()).intValue();
        if (!z) {
            keyguardWallpaperDeliveryController.needReSendWallpaper = false;
            return;
        }
        if (blurBitmapFactory == keyguardWallpaperDeliveryController.liveWallpaperBitmapFactory || !CollectionsKt___CollectionsKt.contains(keyguardWallpaperDeliveryController.retainedLiveWallpaperBitmapFactories, blurBitmapFactory)) {
            blurBitmapFactory = null;
        }
        keyguardWallpaperDeliveryController.releaseRetainedLiveWallpaperBitmapFactories(blurBitmapFactory);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.os.Bundle access$getWallpaperColorInfo(com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController r4, boolean r5) {
        /*
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "withBlurOption"
            r2 = 0
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "isLiveWallpaper"
            r0.putBoolean(r1, r5)
            java.lang.String r1 = "isLiveWallpaperObserverRegistered"
            boolean r2 = r4.isLiveWallpaperObserverRegistered
            r0.putBoolean(r1, r2)
            if (r5 == 0) goto L1b
            return r0
        L1b:
            java.lang.String r4 = r4.getOriginWallpaperColorInfoJson()
            com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController$$ExternalSyntheticLambda0 r5 = new com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController$$ExternalSyntheticLambda0
            r1 = 2
            r5.<init>(r1)
            java.lang.Class<com.oplus.systemui.keyguard.data.personalise.WallpaperColorInfo> r1 = com.oplus.systemui.keyguard.data.personalise.WallpaperColorInfo.class
            com.oplus.keyguard.config.Config r4 = com.oplus.keyguard.config.ConfigKt.fromJsonString(r1, r4, r5)
            com.oplus.systemui.keyguard.data.personalise.WallpaperColorInfo r4 = (com.oplus.systemui.keyguard.data.personalise.WallpaperColorInfo) r4
            if (r4 == 0) goto L45
            int r5 = r4.getLightWallpaperColor()
            if (r5 == 0) goto L42
            int r5 = r4.getDarkWallpaperColor()
            if (r5 == 0) goto L42
            int r5 = r4.getWallpaperColor()
            if (r5 == 0) goto L42
            goto L43
        L42:
            r4 = 0
        L43:
            if (r4 != 0) goto L6a
        L45:
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord r4 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.INSTANCE
            com.oplus.keyguard.config.ClockStyleConfig r4 = r4.getClockStyleConfig()
            com.oplus.systemui.keyguard.data.personalise.WallpaperColorInfo r5 = new com.oplus.systemui.keyguard.data.personalise.WallpaperColorInfo
            r1 = -1
            if (r4 == 0) goto L55
            int r2 = r4.getPrimaryColor()
            goto L56
        L55:
            r2 = r1
        L56:
            if (r4 == 0) goto L5d
            int r3 = r4.getDarkWallpaperColor()
            goto L5e
        L5d:
            r3 = r1
        L5e:
            if (r4 == 0) goto L64
            int r1 = r4.getLightWallpaperColor()
        L64:
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5.<init>(r2, r3, r1, r4)
            r4 = r5
        L6a:
            java.lang.String r5 = "wallpaperColor"
            int r1 = r4.getWallpaperColor()
            r0.putInt(r5, r1)
            java.lang.String r5 = "lightWallpaperColor"
            int r1 = r4.getLightWallpaperColor()
            r0.putInt(r5, r1)
            java.lang.String r5 = "wallpaperScene"
            r1 = 3
            r0.putInt(r5, r1)
            java.lang.String r5 = "darkWallpaperColor"
            int r1 = r4.getDarkWallpaperColor()
            r0.putInt(r5, r1)
            java.lang.String r5 = "colorSeed"
            int r4 = r4.getColorSeed()
            r0.putInt(r5, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController.access$getWallpaperColorInfo(com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController, boolean):android.os.Bundle");
    }

    public static ColorEntry computeColorEntry(Context context, Bitmap bitmap, Rect rect, AtomicBoolean atomicBoolean) {
        PreviewBitmapManager previewBitmapManager = PreviewBitmapManager.INSTANCE;
        KeyguardWallpaperDeliveryController$$ExternalSyntheticLambda3 keyguardWallpaperDeliveryController$$ExternalSyntheticLambda3 = new KeyguardWallpaperDeliveryController$$ExternalSyntheticLambda3();
        keyguardWallpaperDeliveryController$$ExternalSyntheticLambda3.f$0 = atomicBoolean;
        VarHandle.storeStoreFence();
        PreviewBitmapManager.ColorMetrics colorMetricsCalculateBrightnessAndDominantColor = previewBitmapManager.calculateBrightnessAndDominantColor(bitmap, rect, keyguardWallpaperDeliveryController$$ExternalSyntheticLambda3);
        boolean z = colorMetricsCalculateBrightnessAndDominantColor.getBrightness() < 196;
        int dominantColor = colorMetricsCalculateBrightnessAndDominantColor.getDominantColor();
        WidgetColorEntity materialColorEntity = ColorUtil.INSTANCE.getMaterialColorEntity(context, dominantColor, z);
        return new ColorEntry(dominantColor, materialColorEntity.getColor(), materialColorEntity.getLightColor(), materialColorEntity.getDarkColor(), z);
    }

    private final Rect getClockSamplingRect() {
        Rect clockVisibleRect = this.keyguardPlugin.getClockPlugin().getClockVisibleRect(null);
        if (clockVisibleRect == null || clockVisibleRect.isEmpty()) {
            return null;
        }
        return clockVisibleRect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getMaterialSamplingRect() {
        Rect rect;
        Bundle bundleSendCommand = this.keyguardPlugin.getClockPlugin().sendCommand("getMaterialVisibleRect", null);
        if (bundleSendCommand == null || (rect = (Rect) bundleSendCommand.getParcelable("visibleRect", Rect.class)) == null || rect.isEmpty()) {
            return null;
        }
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getOriginWallpaperColorInfoJson() {
        /*
            r3 = this;
            android.content.Context r0 = r3.context
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.orientation
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L11
            goto L32
        L11:
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isWhiteSwanFoldDevice()
            if (r0 == 0) goto L3f
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r0 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()
            boolean r0 = r0.isFolding()
            if (r0 != 0) goto L3f
            android.content.Context r3 = r3.context
            com.oplus.systemui.aod.common.AodManager r3 = com.oplus.systemui.aod.common.AodManager.getInstance(r3)
            boolean r3 = r3.isPortrait()
            if (r3 == 0) goto L3f
        L32:
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.INSTANCE
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r3 = r3.getPersonalityData()
            if (r3 == 0) goto L4b
            java.lang.String r2 = r3.getVerticalWallpaperColorInfo()
            goto L4b
        L3f:
            com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord r3 = com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord.INSTANCE
            com.oplus.systemui.keyguard.data.personalise.PersonalityData r3 = r3.getPersonalityData()
            if (r3 == 0) goto L4b
            java.lang.String r2 = r3.getHorizontalWallpaperColorInfo()
        L4b:
            if (r2 != 0) goto L50
            java.lang.String r3 = ""
            return r3
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController.getOriginWallpaperColorInfoJson():java.lang.String");
    }

    public static /* synthetic */ void sendBlurBitmapToClock$default(KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController, Bitmap bitmap, boolean z, String str, BlurBitmapFactory blurBitmapFactory, int i) {
        if ((i & 1) != 0) {
            bitmap = null;
        }
        boolean z2 = (i & 2) == 0;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        keyguardWallpaperDeliveryController.sendBlurBitmapToClock(bitmap, z2, z, str, (i & 16) != 0 ? null : blurBitmapFactory);
    }

    public static final LiveWallpaperMixColorDecision shouldEnableLiveWallpaperMixColorCore(boolean z, String str) {
        return Companion.shouldEnableLiveWallpaperMixColorCore(z, str);
    }

    public final void ensureLiveWallpaperLayoutObserverRegistered() {
        View view = (View) this.getBlurHostView.invoke();
        if (view == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->ensureLiveWallpaperLayoutObserverRegistered: shade host null");
                return;
            }
            return;
        }
        if (this.liveWallpaperObservedHostView == view && view.getViewTreeObserver().isAlive()) {
            return;
        }
        ensureLiveWallpaperLayoutObserverUnregistered();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(this.liveWallpaperBitmapFactoryObserver);
            this.liveWallpaperObservedHostView = view;
        }
    }

    public final void ensureLiveWallpaperLayoutObserverUnregistered() {
        View view = this.liveWallpaperObservedHostView;
        if (view == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.liveWallpaperBitmapFactoryObserver);
        }
        this.liveWallpaperObservedHostView = null;
    }

    public final void handleWallpaperBitmapRequest() {
        if (this.dealingWithWallpaper) {
            this.hasPendingBitmapRequest = true;
            if (this.lastDeliveredDisplayId == -1 || ((Number) this.getDisplayId.invoke()).intValue() == this.lastDeliveredDisplayId) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->handleWallpaperBitmapRequest: there is a wallpaper in process, waiting for it");
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("handleWallpaperBitmapRequest: display switched, deliver for displayId=", this.getDisplayId.invoke(), "KeyguardWallpaperDeliveryController-->", "SystemUi--Keyguard");
            }
        }
        sendBlurBitmapToClock$default(this, null, true, "handleWallpaperBitmapRequest", null, 19);
    }

    public final boolean isShadeLockScreenVisible() {
        return ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing && !this.shadeKeyguardOccluded;
    }

    public final void onOneShotAnimSceneChanged() {
        this.mainHandler.removeCallbacks(this.updateLiveWallpaperObserverRunnable);
        this.mainHandler.postDelayed(this.updateLiveWallpaperObserverRunnable, 30L);
    }

    public final void onShadeKeyguardOccludedChanged(boolean z) {
        if (this.shadeKeyguardOccluded == z) {
            return;
        }
        this.shadeKeyguardOccluded = z;
        setLiveWallpaperBitmapFactoryObserver(((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isKeyguardVisible$1());
    }

    public final void registerWallpaperChangeCallback() {
        OplusWallpaperColorManager.INSTANCE.addCallback(this.context, this.wallpaperChangeCallback);
        if (this.isLiveWallpaperObserverRegistered) {
            ensureLiveWallpaperLayoutObserverRegistered();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->registerWallpaperChangeCallback");
        }
    }

    public final void releaseOrRetainLiveWallpaperBitmapFactory() {
        boolean zIsInOneShotAnimScene = ((OneShotAnimState) this.oneShotAnimState.get()).isInOneShotAnimScene();
        BlurBitmapFactory blurBitmapFactory = this.liveWallpaperBitmapFactory;
        if (zIsInOneShotAnimScene) {
            if (blurBitmapFactory == null) {
                return;
            }
            blurBitmapFactory.removeBlurBitmapListener(this.liveWallpaperRealTimeBitmapListener);
            blurBitmapFactory.release(false);
            this.stopOneShotWallpaperLayerCapture.invoke("release");
            this.liveWallpaperBitmapFactory = null;
            if (!this.retainedLiveWallpaperBitmapFactories.contains(blurBitmapFactory)) {
                this.retainedLiveWallpaperBitmapFactories.add(blurBitmapFactory);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(this.retainedLiveWallpaperBitmapFactories.size(), "retainCurrentLiveWallpaperBitmapFactory: size=", "KeyguardWallpaperDeliveryController-->", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        if (blurBitmapFactory == null && this.retainedLiveWallpaperBitmapFactories.isEmpty()) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->releaseAllLiveWallpaperBitmapFactories");
        }
        BlurBitmapFactory blurBitmapFactory2 = this.liveWallpaperBitmapFactory;
        if (blurBitmapFactory2 != null) {
            blurBitmapFactory2.removeBlurBitmapListener(this.liveWallpaperRealTimeBitmapListener);
        }
        BlurBitmapFactory blurBitmapFactory3 = this.liveWallpaperBitmapFactory;
        if (blurBitmapFactory3 != null) {
            blurBitmapFactory3.release(true);
            this.stopOneShotWallpaperLayerCapture.invoke("release");
        }
        this.liveWallpaperBitmapFactory = null;
        releaseRetainedLiveWallpaperBitmapFactories(null);
    }

    public final void releaseRetainedLiveWallpaperBitmapFactories(BlurBitmapFactory blurBitmapFactory) {
        if (this.retainedLiveWallpaperBitmapFactories.isEmpty()) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", MobileInputLogger$$ExternalSyntheticOutline0.m("releaseRetainedLiveWallpaperBitmapFactories: size=", this.retainedLiveWallpaperBitmapFactories.size(), ", keep=", "KeyguardWallpaperDeliveryController-->", blurBitmapFactory != null));
        }
        Iterator<BlurBitmapFactory> it = this.retainedLiveWallpaperBitmapFactories.iterator();
        while (it.hasNext()) {
            BlurBitmapFactory next = it.next();
            if (next != blurBitmapFactory) {
                next.removeBlurBitmapListener(this.liveWallpaperRealTimeBitmapListener);
                next.release(true);
                it.remove();
            }
        }
    }

    public final void sendBlurBitmapToClock(Bitmap bitmap, boolean z, boolean z2, String str, BlurBitmapFactory blurBitmapFactory) {
        if (bitmap == null) {
            if (z) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->".concat(str + "->sendBlurBitmapToClock: live wallpaper bitmap is null"));
                    return;
                }
                return;
            }
            int iIntValue = ((Number) this.getDisplayId.invoke()).intValue();
            OplusWallpaperColorManager oplusWallpaperColorManager = OplusWallpaperColorManager.INSTANCE;
            oplusWallpaperColorManager.getClass();
            bitmap = OplusWallpaperColorManager.isWallPaperCacheDisplayValid(iIntValue) ? oplusWallpaperColorManager.getDisplayCache(iIntValue) : null;
        }
        if (bitmap == null) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$forceSend = z2;
            anonymousClass1.$isLiveWallpaper = z;
            anonymousClass1.$reason = str;
            anonymousClass1.$sourceFactory = blurBitmapFactory;
            VarHandle.storeStoreFence();
            companion.runOnIOThread(anonymousClass1);
            return;
        }
        Handler handler = this.mainHandler;
        KeyguardWallpaperDeliveryController$handleTargetBitmap$1 keyguardWallpaperDeliveryController$handleTargetBitmap$1 = new KeyguardWallpaperDeliveryController$handleTargetBitmap$1();
        keyguardWallpaperDeliveryController$handleTargetBitmap$1.this$0 = this;
        keyguardWallpaperDeliveryController$handleTargetBitmap$1.$forceSend = z2;
        keyguardWallpaperDeliveryController$handleTargetBitmap$1.$isLiveWallpaper = z;
        keyguardWallpaperDeliveryController$handleTargetBitmap$1.$targetBitmap = bitmap;
        keyguardWallpaperDeliveryController$handleTargetBitmap$1.$reason = str;
        keyguardWallpaperDeliveryController$handleTargetBitmap$1.$sourceFactory = blurBitmapFactory;
        VarHandle.storeStoreFence();
        handler.post(keyguardWallpaperDeliveryController$handleTargetBitmap$1);
    }

    public final void setLiveWallpaperBitmapFactoryObserver(boolean z) {
        LiveWallpaperMixColorDecision liveWallpaperMixColorDecisionShouldEnableLiveWallpaperMixColor = shouldEnableLiveWallpaperMixColor(Boolean.valueOf(z));
        if (liveWallpaperMixColorDecisionShouldEnableLiveWallpaperMixColor.getEnabled() != this.isLiveWallpaperObserverRegistered) {
            if (liveWallpaperMixColorDecisionShouldEnableLiveWallpaperMixColor.getEnabled()) {
                ensureLiveWallpaperLayoutObserverRegistered();
            } else {
                ensureLiveWallpaperLayoutObserverUnregistered();
            }
        } else if (liveWallpaperMixColorDecisionShouldEnableLiveWallpaperMixColor.getEnabled()) {
            ensureLiveWallpaperLayoutObserverRegistered();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            boolean z2 = this.isLiveWallpaperObserverRegistered;
            boolean zIsShadeLockScreenVisible = isShadeLockScreenVisible();
            boolean z3 = this.shadeKeyguardOccluded;
            OneShotState oneShotState = ((OneShotAnimState) this.oneShotAnimState.get()).getOneShotState();
            StringBuilder sb = new StringBuilder("setLiveWallpaperBitmapFactoryObserver: ");
            sb.append(liveWallpaperMixColorDecisionShouldEnableLiveWallpaperMixColor);
            sb.append(", lastRegistered=");
            sb.append(z2);
            sb.append(", keyguardVisible=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", shadeLockScreenVisible=", ", shadeKeyguardOccluded=", sb, z, zIsShadeLockScreenVisible);
            sb.append(z3);
            sb.append(", oneShotState=");
            sb.append(oneShotState);
            Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->".concat(sb.toString()));
        }
        this.isLiveWallpaperObserverRegistered = liveWallpaperMixColorDecisionShouldEnableLiveWallpaperMixColor.getEnabled();
        if (liveWallpaperMixColorDecisionShouldEnableLiveWallpaperMixColor.getEnabled()) {
            return;
        }
        releaseOrRetainLiveWallpaperBitmapFactory();
    }

    public final void setLiveWallpaperBlurRadius(int i) {
        this.liveWallpaperBitmapBlurParams.setBlurRadius(i);
        BlurBitmapFactory blurBitmapFactory = this.liveWallpaperBitmapFactory;
        if (blurBitmapFactory != null) {
            blurBitmapFactory.setBlurParams(this.liveWallpaperBitmapBlurParams);
        }
        ArrayList<BlurBitmapFactory> arrayList = this.retainedLiveWallpaperBitmapFactories;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            BlurBitmapFactory blurBitmapFactory2 = arrayList.get(i2);
            i2++;
            blurBitmapFactory2.setBlurParams(this.liveWallpaperBitmapBlurParams);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "setLiveWallpaperBlurRadius: ", "KeyguardWallpaperDeliveryController-->", "SystemUi--Keyguard");
        }
    }

    public final void setOnBlurCompleteListener(Function0 function0) {
        this.onBlurCompleteListener = function0;
    }

    public final void setStartOneShotWallpaperLayerCapture(Function1 function1) {
        this.startOneShotWallpaperLayerCapture = function1;
    }

    public final void setStopOneShotWallpaperLayerCapture(Function1 function1) {
        this.stopOneShotWallpaperLayerCapture = function1;
    }

    public final LiveWallpaperMixColorDecision shouldEnableLiveWallpaperMixColor(Boolean bool) {
        return (bool == null || bool.booleanValue() || ((OneShotAnimState) this.oneShotAnimState.get()).isInOneShotAnimScene() || isShadeLockScreenVisible()) ? Companion.shouldEnableLiveWallpaperMixColorCore(((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).isLiveWallpaper, this.keyguardPlugin.getStyleDescriptor().getConfigPackageName()) : new LiveWallpaperMixColorDecision(false, "skip:keyguardInvisible");
    }

    public final void unregisterWallpaperChangeCallback() {
        OplusWallpaperColorManager.INSTANCE.removeCallback(this.wallpaperChangeCallback);
        ensureLiveWallpaperLayoutObserverUnregistered();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->unregisterWallpaperChangeCallback");
        }
    }

    public final void updateClockSize(ClockSize clockSize) {
        this.currentClockSize = clockSize;
        if (!this.needReSendWallpaper || this.currentClockSize == ClockSize.IMMERSED) {
            return;
        }
        sendBlurBitmapToClock$default(this, null, false, "exit IMMERSED reSendWallpaper", null, 23);
    }
}
