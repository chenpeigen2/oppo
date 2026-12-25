package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.keyguard.oneshot.OneShotObserver;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusLockscreenWallpaperDimmingHelper implements OplusWallpaperColorManagerCallback {
    private static final String DUMP_CMD_DIMMING_FORCE_BITMAP_EMPTY = "dimming_force_bitmap_empty";
    private static final String DUMP_CMD_IGNORE_LOCAL_HBM_FP_SUPPORT = "ignore_local_hbm_fp_support";
    private static final String KEY_BRIGHTNESS_PERCENT_PRIMARY = "brightness_percent_primary";
    private static final String KEY_BRIGHTNESS_PERCENT_SECONDARY = "brightness_percent_secondary";
    private static final String KEY_SATURATION_PERCENT_PRIMARY = "saturation_percent_primary";
    private static final String KEY_SATURATION_PERCENT_SECONDARY = "saturation_percent_secondary";
    private static final String PREFS_NAME = "lockscreen_wallpaper_dimming";
    private static final String TAG = "OplusLockscreenWallpaperDimmingHelper";
    public static boolean attached;
    public static boolean forceBitmapEmptyDimming;
    public static boolean ignoreLocalHbmFpSupport;
    private static volatile WallpaperDimmingSnapshot lastSnapshotPrimary;
    private static volatile WallpaperDimmingSnapshot lastSnapshotSecondary;
    private static volatile WeakReference<WallpaperDimmingSnapshotListener> snapshotListenerRef;
    private static Context storageContext;
    public static final OplusLockscreenWallpaperDimmingHelper INSTANCE = new OplusLockscreenWallpaperDimmingHelper();
    private static final Object lock = new Object();
    private static final Lazy oplusLockScreenWallpaperController$delegate = LazyKt__LazyJVMKt.lazy(new OplusLockscreenWallpaperDimmingHelper$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DimmingDumpState {
        public final boolean forceBitmapEmptyDimming;
        public final boolean ignoreLocalHbmFpSupport;
        private final WallpaperDimmingSnapshot snapPrimary;
        private final WallpaperDimmingSnapshot snapSecondary;

        public DimmingDumpState(WallpaperDimmingSnapshot wallpaperDimmingSnapshot, WallpaperDimmingSnapshot wallpaperDimmingSnapshot2, boolean z, boolean z2) {
            this.snapPrimary = wallpaperDimmingSnapshot;
            this.snapSecondary = wallpaperDimmingSnapshot2;
            this.forceBitmapEmptyDimming = z;
            this.ignoreLocalHbmFpSupport = z2;
        }

        public final WallpaperDimmingSnapshot component1() {
            return this.snapPrimary;
        }

        public final WallpaperDimmingSnapshot component2() {
            return this.snapSecondary;
        }

        public final DimmingDumpState copy(WallpaperDimmingSnapshot wallpaperDimmingSnapshot, WallpaperDimmingSnapshot wallpaperDimmingSnapshot2, boolean z, boolean z2) {
            return new DimmingDumpState(wallpaperDimmingSnapshot, wallpaperDimmingSnapshot2, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DimmingDumpState)) {
                return false;
            }
            DimmingDumpState dimmingDumpState = (DimmingDumpState) obj;
            return Intrinsics.areEqual(this.snapPrimary, dimmingDumpState.snapPrimary) && Intrinsics.areEqual(this.snapSecondary, dimmingDumpState.snapSecondary) && this.forceBitmapEmptyDimming == dimmingDumpState.forceBitmapEmptyDimming && this.ignoreLocalHbmFpSupport == dimmingDumpState.ignoreLocalHbmFpSupport;
        }

        public final boolean getForceBitmapEmptyDimming() {
            return this.forceBitmapEmptyDimming;
        }

        public final boolean getIgnoreLocalHbmFpSupport() {
            return this.ignoreLocalHbmFpSupport;
        }

        public final WallpaperDimmingSnapshot getSnapPrimary() {
            return this.snapPrimary;
        }

        public final WallpaperDimmingSnapshot getSnapSecondary() {
            return this.snapSecondary;
        }

        public final int hashCode() {
            WallpaperDimmingSnapshot wallpaperDimmingSnapshot = this.snapPrimary;
            int iHashCode = (wallpaperDimmingSnapshot == null ? 0 : wallpaperDimmingSnapshot.hashCode()) * 31;
            WallpaperDimmingSnapshot wallpaperDimmingSnapshot2 = this.snapSecondary;
            return Boolean.hashCode(this.ignoreLocalHbmFpSupport) + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (wallpaperDimmingSnapshot2 != null ? wallpaperDimmingSnapshot2.hashCode() : 0)) * 31, 31, this.forceBitmapEmptyDimming);
        }

        public String toString() {
            WallpaperDimmingSnapshot wallpaperDimmingSnapshot = this.snapPrimary;
            WallpaperDimmingSnapshot wallpaperDimmingSnapshot2 = this.snapSecondary;
            StringBuilder sb = new StringBuilder("DimmingDumpState(snapPrimary=");
            sb.append(wallpaperDimmingSnapshot);
            sb.append(", snapSecondary=");
            sb.append(wallpaperDimmingSnapshot2);
            sb.append(", forceBitmapEmptyDimming=");
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", ignoreLocalHbmFpSupport=", ")", sb, this.forceBitmapEmptyDimming, this.ignoreLocalHbmFpSupport);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class WallpaperDimmingSnapshot {
        public final int bitmapHeight;
        public final int bitmapWidth;
        public final float brightnessPercent;
        public final float dimmingCoefficientExpanded;
        public final float dimmingCoefficientStacked;
        public final boolean isSecondaryDisplay;
        public final boolean restoredFromPersistence;
        private final Rect sampleRect;
        public final float saturationPercent;
        private final WallpaperHsbRegion wallpaperHsbRegion;

        public WallpaperDimmingSnapshot(boolean z, int i, int i2, Rect rect, float f, float f2, WallpaperHsbRegion wallpaperHsbRegion, float f3, float f4, boolean z2) {
            this.isSecondaryDisplay = z;
            this.bitmapWidth = i;
            this.bitmapHeight = i2;
            this.sampleRect = rect;
            this.saturationPercent = f;
            this.brightnessPercent = f2;
            this.wallpaperHsbRegion = wallpaperHsbRegion;
            this.dimmingCoefficientExpanded = f3;
            this.dimmingCoefficientStacked = f4;
            this.restoredFromPersistence = z2;
        }

        public final Rect component4() {
            return this.sampleRect;
        }

        public final WallpaperHsbRegion component7() {
            return this.wallpaperHsbRegion;
        }

        public final WallpaperDimmingSnapshot copy(boolean z, int i, int i2, Rect rect, float f, float f2, WallpaperHsbRegion wallpaperHsbRegion, float f3, float f4, boolean z2) {
            return new WallpaperDimmingSnapshot(z, i, i2, rect, f, f2, wallpaperHsbRegion, f3, f4, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WallpaperDimmingSnapshot)) {
                return false;
            }
            WallpaperDimmingSnapshot wallpaperDimmingSnapshot = (WallpaperDimmingSnapshot) obj;
            return this.isSecondaryDisplay == wallpaperDimmingSnapshot.isSecondaryDisplay && this.bitmapWidth == wallpaperDimmingSnapshot.bitmapWidth && this.bitmapHeight == wallpaperDimmingSnapshot.bitmapHeight && Intrinsics.areEqual(this.sampleRect, wallpaperDimmingSnapshot.sampleRect) && Float.compare(this.saturationPercent, wallpaperDimmingSnapshot.saturationPercent) == 0 && Float.compare(this.brightnessPercent, wallpaperDimmingSnapshot.brightnessPercent) == 0 && this.wallpaperHsbRegion == wallpaperDimmingSnapshot.wallpaperHsbRegion && Float.compare(this.dimmingCoefficientExpanded, wallpaperDimmingSnapshot.dimmingCoefficientExpanded) == 0 && Float.compare(this.dimmingCoefficientStacked, wallpaperDimmingSnapshot.dimmingCoefficientStacked) == 0 && this.restoredFromPersistence == wallpaperDimmingSnapshot.restoredFromPersistence;
        }

        public final int getBitmapHeight() {
            return this.bitmapHeight;
        }

        public final int getBitmapWidth() {
            return this.bitmapWidth;
        }

        public final float getBrightnessPercent() {
            return this.brightnessPercent;
        }

        public final float getDimmingCoefficientExpanded() {
            return this.dimmingCoefficientExpanded;
        }

        public final float getDimmingCoefficientStacked() {
            return this.dimmingCoefficientStacked;
        }

        public final boolean getRestoredFromPersistence() {
            return this.restoredFromPersistence;
        }

        public final Rect getSampleRect() {
            return this.sampleRect;
        }

        public final float getSaturationPercent() {
            return this.saturationPercent;
        }

        public final WallpaperHsbRegion getWallpaperHsbRegion() {
            return this.wallpaperHsbRegion;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.restoredFromPersistence) + ChangeSize$$ExternalSyntheticOutline0.m(this.dimmingCoefficientStacked, ChangeSize$$ExternalSyntheticOutline0.m(this.dimmingCoefficientExpanded, (this.wallpaperHsbRegion.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.brightnessPercent, ChangeSize$$ExternalSyntheticOutline0.m(this.saturationPercent, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.sampleRect, MonoSpline$$ExternalSyntheticOutline0.m(this.bitmapHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.bitmapWidth, Boolean.hashCode(this.isSecondaryDisplay) * 31, 31), 31), 31), 31), 31)) * 31, 31), 31);
        }

        public String toString() {
            Rect rect = this.sampleRect;
            WallpaperHsbRegion wallpaperHsbRegion = this.wallpaperHsbRegion;
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("WallpaperDimmingSnapshot(isSecondaryDisplay=", this.bitmapWidth, ", bitmapWidth=", ", bitmapHeight=", this.isSecondaryDisplay);
            sbM.append(this.bitmapHeight);
            sbM.append(", sampleRect=");
            sbM.append(rect);
            sbM.append(", saturationPercent=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.saturationPercent, ", brightnessPercent=", this.brightnessPercent, ", wallpaperHsbRegion=");
            sbM.append(wallpaperHsbRegion);
            sbM.append(", dimmingCoefficientExpanded=");
            sbM.append(this.dimmingCoefficientExpanded);
            sbM.append(", dimmingCoefficientStacked=");
            sbM.append(this.dimmingCoefficientStacked);
            sbM.append(", restoredFromPersistence=");
            sbM.append(this.restoredFromPersistence);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface WallpaperDimmingSnapshotListener {
        void onSnapshotUpdated(WallpaperDimmingSnapshot wallpaperDimmingSnapshot, String str);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class WallpaperHsbRegion {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WallpaperHsbRegion[] $VALUES;
        public static final Companion Companion;
        public static final WallpaperHsbRegion REGION_A;
        public static final WallpaperHsbRegion REGION_B;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final WallpaperHsbRegion fromSaturationBrightnessPercent(float f, float f2) {
                boolean z = false;
                boolean z2 = f >= 0.0f && f <= 20.0f;
                if (f2 > 85.0f && f2 <= 100.0f) {
                    z = true;
                }
                return (z2 && z) ? WallpaperHsbRegion.REGION_A : WallpaperHsbRegion.REGION_B;
            }
        }

        static {
            WallpaperHsbRegion wallpaperHsbRegion = new WallpaperHsbRegion("REGION_A", 0);
            REGION_A = wallpaperHsbRegion;
            WallpaperHsbRegion wallpaperHsbRegion2 = new WallpaperHsbRegion("REGION_B", 1);
            REGION_B = wallpaperHsbRegion2;
            WallpaperHsbRegion[] wallpaperHsbRegionArr = {wallpaperHsbRegion, wallpaperHsbRegion2, new WallpaperHsbRegion("REGION_C", 2)};
            $VALUES = wallpaperHsbRegionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(wallpaperHsbRegionArr);
            Companion = new Companion();
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static WallpaperHsbRegion valueOf(String str) {
            return (WallpaperHsbRegion) Enum.valueOf(WallpaperHsbRegion.class, str);
        }

        public static WallpaperHsbRegion[] values() {
            return (WallpaperHsbRegion[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper$attach$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.lang.Runnable
        public final void run() {
            OplusLockscreenWallpaperDimmingHelper.access$restorePrefsSnapshotIfNeeded(OplusLockscreenWallpaperDimmingHelper.INSTANCE, OplusLockscreenWallpaperDimmingHelper.storageContext);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper$setSnapshotListener$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC20812 implements Runnable {
        public static final RunnableC20812 INSTANCE = new RunnableC20812();

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference weakReference;
            WallpaperDimmingSnapshotListener wallpaperDimmingSnapshotListener;
            WeakReference weakReference2;
            WallpaperDimmingSnapshotListener wallpaperDimmingSnapshotListener2;
            WallpaperDimmingSnapshot wallpaperDimmingSnapshot = OplusLockscreenWallpaperDimmingHelper.lastSnapshotPrimary;
            if (wallpaperDimmingSnapshot != null && (weakReference2 = OplusLockscreenWallpaperDimmingHelper.snapshotListenerRef) != null && (wallpaperDimmingSnapshotListener2 = (WallpaperDimmingSnapshotListener) weakReference2.get()) != null) {
                NotificationMaterialColorModeController.access$updateReverseColorState(((NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1) wallpaperDimmingSnapshotListener2).this$0, wallpaperDimmingSnapshot.getWallpaperHsbRegion(), "setSnapshotListener");
            }
            WallpaperDimmingSnapshot wallpaperDimmingSnapshot2 = OplusLockscreenWallpaperDimmingHelper.lastSnapshotSecondary;
            if (wallpaperDimmingSnapshot2 == null || (weakReference = OplusLockscreenWallpaperDimmingHelper.snapshotListenerRef) == null || (wallpaperDimmingSnapshotListener = (WallpaperDimmingSnapshotListener) weakReference.get()) == null) {
                return;
            }
            NotificationMaterialColorModeController.access$updateReverseColorState(((NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1) wallpaperDimmingSnapshotListener).this$0, wallpaperDimmingSnapshot2.getWallpaperHsbRegion(), "setSnapshotListener");
        }
    }

    public static final void access$restorePrefsSnapshotIfNeeded(OplusLockscreenWallpaperDimmingHelper oplusLockscreenWallpaperDimmingHelper, Context context) {
        Context applicationContext;
        WallpaperDimmingSnapshot wallpaperDimmingSnapshotSnapshotRestoredFromSb;
        WallpaperDimmingSnapshot wallpaperDimmingSnapshotSnapshotRestoredFromSb2;
        String str;
        WeakReference<WallpaperDimmingSnapshotListener> weakReference;
        WallpaperDimmingSnapshotListener wallpaperDimmingSnapshotListener;
        WeakReference<WallpaperDimmingSnapshotListener> weakReference2;
        WallpaperDimmingSnapshotListener wallpaperDimmingSnapshotListener2;
        oplusLockscreenWallpaperDimmingHelper.getClass();
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding()) {
            if (lastSnapshotPrimary != null && lastSnapshotSecondary != null) {
                return;
            }
        } else if (lastSnapshotPrimary != null) {
            return;
        }
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        if (ScrimUtil.isMiddleOrHighAnimLevel(applicationContext, false)) {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PREFS_NAME, 0);
            sharedPreferences.getClass();
            Pair sbFromPrefs = readSbFromPrefs(sharedPreferences, false);
            String str2 = null;
            if (sbFromPrefs != null) {
                float fFloatValue = ((Number) sbFromPrefs.component1()).floatValue();
                float fFloatValue2 = ((Number) sbFromPrefs.component2()).floatValue();
                INSTANCE.getClass();
                wallpaperDimmingSnapshotSnapshotRestoredFromSb = snapshotRestoredFromSb(fFloatValue, fFloatValue2, false);
            } else {
                wallpaperDimmingSnapshotSnapshotRestoredFromSb = null;
            }
            Pair sbFromPrefs2 = readSbFromPrefs(sharedPreferences, true);
            if (sbFromPrefs2 != null) {
                float fFloatValue3 = ((Number) sbFromPrefs2.component1()).floatValue();
                float fFloatValue4 = ((Number) sbFromPrefs2.component2()).floatValue();
                INSTANCE.getClass();
                wallpaperDimmingSnapshotSnapshotRestoredFromSb2 = snapshotRestoredFromSb(fFloatValue3, fFloatValue4, true);
            } else {
                wallpaperDimmingSnapshotSnapshotRestoredFromSb2 = null;
            }
            if (wallpaperDimmingSnapshotSnapshotRestoredFromSb == null && wallpaperDimmingSnapshotSnapshotRestoredFromSb2 == null) {
                return;
            }
            synchronized (lock) {
                try {
                    if (lastSnapshotPrimary != null || wallpaperDimmingSnapshotSnapshotRestoredFromSb == null) {
                        wallpaperDimmingSnapshotSnapshotRestoredFromSb = null;
                    } else {
                        lastSnapshotPrimary = wallpaperDimmingSnapshotSnapshotRestoredFromSb;
                    }
                    if (lastSnapshotSecondary != null || wallpaperDimmingSnapshotSnapshotRestoredFromSb2 == null) {
                        wallpaperDimmingSnapshotSnapshotRestoredFromSb2 = null;
                    } else {
                        lastSnapshotSecondary = wallpaperDimmingSnapshotSnapshotRestoredFromSb2;
                    }
                    if ((wallpaperDimmingSnapshotSnapshotRestoredFromSb != null || wallpaperDimmingSnapshotSnapshotRestoredFromSb2 != null) && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        StringBuilder sb = new StringBuilder("OplusLockscreenWallpaperDimmingHelper-->");
                        boolean z = wallpaperDimmingSnapshotSnapshotRestoredFromSb != null;
                        boolean z2 = wallpaperDimmingSnapshotSnapshotRestoredFromSb2 != null;
                        if (wallpaperDimmingSnapshotSnapshotRestoredFromSb != null) {
                            str = wallpaperDimmingSnapshotSnapshotRestoredFromSb.getSaturationPercent() + "," + wallpaperDimmingSnapshotSnapshotRestoredFromSb.getBrightnessPercent();
                        } else {
                            str = null;
                        }
                        if (wallpaperDimmingSnapshotSnapshotRestoredFromSb2 != null) {
                            str2 = wallpaperDimmingSnapshotSnapshotRestoredFromSb2.getSaturationPercent() + "," + wallpaperDimmingSnapshotSnapshotRestoredFromSb2.getBrightnessPercent();
                        }
                        sb.append("restorePrefsSnapshotIfNeeded restoredPrimary=" + z + " restoredSecondary=" + z2 + " primaryS/B=" + str + " secondaryS/B=" + str2);
                        Log.d("SystemUi--Keyguard", sb.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (wallpaperDimmingSnapshotSnapshotRestoredFromSb != null && (weakReference2 = snapshotListenerRef) != null && (wallpaperDimmingSnapshotListener2 = weakReference2.get()) != null) {
                NotificationMaterialColorModeController.access$updateReverseColorState(((NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1) wallpaperDimmingSnapshotListener2).this$0, wallpaperDimmingSnapshotSnapshotRestoredFromSb.getWallpaperHsbRegion(), "restorePrefsSnapshotIfNeeded");
            }
            if (wallpaperDimmingSnapshotSnapshotRestoredFromSb2 == null || (weakReference = snapshotListenerRef) == null || (wallpaperDimmingSnapshotListener = weakReference.get()) == null) {
                return;
            }
            NotificationMaterialColorModeController.access$updateReverseColorState(((NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1) wallpaperDimmingSnapshotListener).this$0, wallpaperDimmingSnapshotSnapshotRestoredFromSb2.getWallpaperHsbRegion(), "restorePrefsSnapshotIfNeeded");
        }
    }

    public static void applyDumpCommandIfNeededLocked(PrintWriter printWriter, String[] strArr) {
        Pair pair;
        final int i = 0;
        for (String str : strArr) {
            boolean z = true;
            char c = 1;
            if (StringsKt__StringsJVMKt.startsWith(str, "dimming_force_bitmap_empty=", true)) {
                pair = TuplesKt.to(DUMP_CMD_DIMMING_FORCE_BITMAP_EMPTY, new Function1() { // from class: com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Boolean bool = (Boolean) obj;
                        switch (i) {
                            case 0:
                                OplusLockscreenWallpaperDimmingHelper.forceBitmapEmptyDimming = bool.booleanValue();
                                break;
                            default:
                                OplusLockscreenWallpaperDimmingHelper.ignoreLocalHbmFpSupport = bool.booleanValue();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else if (StringsKt__StringsJVMKt.startsWith(str, "ignore_local_hbm_fp_support=", true)) {
                final char c2 = c == true ? 1 : 0;
                pair = TuplesKt.to(DUMP_CMD_IGNORE_LOCAL_HBM_FP_SUPPORT, new Function1() { // from class: com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Boolean bool = (Boolean) obj;
                        switch (c2) {
                            case 0:
                                OplusLockscreenWallpaperDimmingHelper.forceBitmapEmptyDimming = bool.booleanValue();
                                break;
                            default:
                                OplusLockscreenWallpaperDimmingHelper.ignoreLocalHbmFpSupport = bool.booleanValue();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            String str2 = (String) pair.component1();
            Function1 function1 = (Function1) pair.component2();
            String lowerCase = StringsKt__StringsKt.trim(StringsKt__StringsKt.substringAfter(str, '=', str)).toString().toLowerCase(Locale.ROOT);
            if (Intrinsics.areEqual(lowerCase, "true")) {
                function1.invoke(Boolean.valueOf(z));
                StringBuilder sb = new StringBuilder("  commandApplied: ");
                sb.append(str2);
                sb.append("=");
                OplusLockIconView$$ExternalSyntheticOutline0.m(sb, z, printWriter);
            } else if (Intrinsics.areEqual(lowerCase, "false")) {
                z = false;
                function1.invoke(Boolean.valueOf(z));
                StringBuilder sb2 = new StringBuilder("  commandApplied: ");
                sb2.append(str2);
                sb2.append("=");
                OplusLockIconView$$ExternalSyntheticOutline0.m(sb2, z, printWriter);
            }
        }
    }

    public static Pair dimmingCoefficientsForRegion(WallpaperHsbRegion wallpaperHsbRegion) {
        Float fValueOf = Float.valueOf(0.15f);
        int iOrdinal = wallpaperHsbRegion.ordinal();
        if (iOrdinal == 0) {
            return TuplesKt.to(fValueOf, Float.valueOf(0.1f));
        }
        if (iOrdinal == 1) {
            return TuplesKt.to(Float.valueOf(0.4f), Float.valueOf(0.3f));
        }
        if (iOrdinal == 2) {
            return TuplesKt.to(fValueOf, fValueOf);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final void dump$printOne(PrintWriter printWriter, String str, WallpaperDimmingSnapshot wallpaperDimmingSnapshot) {
        printWriter.println("  [" + str + "]");
        printWriter.println("    bitmapWidth: " + wallpaperDimmingSnapshot.getBitmapWidth() + ", bitmapHeight: " + wallpaperDimmingSnapshot.getBitmapHeight());
        String shortString = wallpaperDimmingSnapshot.getSampleRect().toShortString();
        StringBuilder sb = new StringBuilder("    sampleRect: ");
        sb.append(shortString);
        printWriter.println(sb.toString());
        printWriter.println("    saturationPercent: " + String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(wallpaperDimmingSnapshot.getSaturationPercent())}, 1)) + ", brightnessPercent: " + String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(wallpaperDimmingSnapshot.getBrightnessPercent())}, 1)));
        WallpaperHsbRegion wallpaperHsbRegion = wallpaperDimmingSnapshot.getWallpaperHsbRegion();
        StringBuilder sb2 = new StringBuilder("    wallpaperHsbRegion: ");
        sb2.append(wallpaperHsbRegion);
        printWriter.println(sb2.toString());
        printWriter.println("    dimmingCoefficientExpanded: " + wallpaperDimmingSnapshot.getDimmingCoefficientExpanded());
        printWriter.println("    dimmingCoefficientStacked: " + wallpaperDimmingSnapshot.getDimmingCoefficientStacked());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "    restoredFromPersistence: ", wallpaperDimmingSnapshot.getRestoredFromPersistence());
    }

    private final OplusLockScreenWallpaperController getOplusLockScreenWallpaperController() {
        return (OplusLockScreenWallpaperController) oplusLockScreenWallpaperController$delegate.getValue();
    }

    public static /* synthetic */ float getWallpaperDimmingFactor$default(OplusLockscreenWallpaperDimmingHelper oplusLockscreenWallpaperDimmingHelper, int i) {
        return oplusLockscreenWallpaperDimmingHelper.getWallpaperDimmingFactor((i & 1) == 0, (i & 2) == 0);
    }

    public static Pair readSbFromPrefs(SharedPreferences sharedPreferences, boolean z) {
        String str = z ? KEY_SATURATION_PERCENT_SECONDARY : KEY_SATURATION_PERCENT_PRIMARY;
        String str2 = z ? KEY_BRIGHTNESS_PERCENT_SECONDARY : KEY_BRIGHTNESS_PERCENT_PRIMARY;
        float f = sharedPreferences.getFloat(str, Float.NaN);
        float f2 = sharedPreferences.getFloat(str2, Float.NaN);
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return null;
        }
        return TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
    }

    public static WallpaperDimmingSnapshot snapshotRestoredFromSb(float f, float f2, boolean z) {
        WallpaperHsbRegion wallpaperHsbRegionFromSaturationBrightnessPercent = WallpaperHsbRegion.Companion.fromSaturationBrightnessPercent(f, f2);
        Pair pairDimmingCoefficientsForRegion = dimmingCoefficientsForRegion(wallpaperHsbRegionFromSaturationBrightnessPercent);
        return new WallpaperDimmingSnapshot(z, 0, 0, new Rect(), f, f2, wallpaperHsbRegionFromSaturationBrightnessPercent, ((Number) pairDimmingCoefficientsForRegion.component1()).floatValue(), ((Number) pairDimmingCoefficientsForRegion.component2()).floatValue(), true);
    }

    public final void attach(Context context) {
        synchronized (lock) {
            if (attached) {
                return;
            }
            storageContext = context.getApplicationContext();
            OplusWallpaperColorManager.INSTANCE.addCallback(context.getApplicationContext(), INSTANCE);
            attached = true;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusLockscreenWallpaperDimmingHelper-->attach");
            }
            KeyguardThreadUtil.Companion.runOnIOThread(AnonymousClass2.INSTANCE);
        }
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockscreenWallpaperDimmingHelper oplusLockscreenWallpaperDimmingHelper;
        synchronized (lock) {
            oplusLockscreenWallpaperDimmingHelper = INSTANCE;
            oplusLockscreenWallpaperDimmingHelper.getClass();
            applyDumpCommandIfNeededLocked(printWriter, strArr);
        }
        DimmingDumpState dimmingDumpState = new DimmingDumpState(lastSnapshotPrimary, lastSnapshotSecondary, forceBitmapEmptyDimming, ignoreLocalHbmFpSupport);
        printWriter.println("--- LockscreenWallpaperDimming ---");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  ScrimUtil.getAnimLevel: ", ScrimUtil.getAnimLevel(), printWriter);
        KeyguardFeatureOption.INSTANCE.getClass();
        printWriter.println("  KeyguardFeatureOption.isLocalHBM: " + KeyguardFeatureOption.isLocalHBM());
        printWriter.println("  isNonLocalHbmSupportOpticalFp: " + KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp());
        printWriter.println("  forceBitmapEmptyDimming: " + dimmingDumpState.getForceBitmapEmptyDimming());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  ignoreLocalHbmFpSupport: ", dimmingDumpState.getIgnoreLocalHbmFpSupport());
        Context context = storageContext;
        printWriter.println("  isWallpaperDimmingSupported: " + (context != null ? Boolean.valueOf(oplusLockscreenWallpaperDimmingHelper.isWallpaperDimmingSupported(context)) : null));
        if (dimmingDumpState.getSnapPrimary() == null && dimmingDumpState.getSnapSecondary() == null) {
            printWriter.println("  snapshot: absent");
            printWriter.println("--- End LockscreenWallpaperDimming ---");
            return;
        }
        WallpaperDimmingSnapshot snapPrimary = dimmingDumpState.getSnapPrimary();
        if (snapPrimary != null) {
            dump$printOne(printWriter, "primarySnap", snapPrimary);
        }
        WallpaperDimmingSnapshot snapSecondary = dimmingDumpState.getSnapSecondary();
        if (snapSecondary != null) {
            dump$printOne(printWriter, "secondarySnap", snapSecondary);
        }
        float wallpaperDimmingFactor$default = getWallpaperDimmingFactor$default(this, 3);
        float wallpaperDimmingFactor$default2 = getWallpaperDimmingFactor$default(this, 2);
        String strM = dimmingDumpState.getSnapSecondary() != null ? ListPopupWindow$$ExternalSyntheticOutline0.m(", secondary(expanded=", getWallpaperDimmingFactor$default(oplusLockscreenWallpaperDimmingHelper, 1), ", stacked=", oplusLockscreenWallpaperDimmingHelper.getWallpaperDimmingFactor(true, true), ")") : null;
        if (strM == null) {
            strM = "";
        }
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("  getWallpaperDimmingFactor: primary(expanded=", wallpaperDimmingFactor$default, ", stacked=", wallpaperDimmingFactor$default2, ")");
        sbM.append(strM);
        printWriter.println(sbM.toString());
        printWriter.println("--- End LockscreenWallpaperDimming ---");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ Rect getColorRect() {
        return super.getColorRect();
    }

    public final Pair<Float, Float> getSaturationBrightness(boolean z) {
        if (storageContext == null) {
            return null;
        }
        WallpaperDimmingSnapshot wallpaperDimmingSnapshot = z ? lastSnapshotSecondary : lastSnapshotPrimary;
        if (wallpaperDimmingSnapshot == null) {
            return null;
        }
        return TuplesKt.to(Float.valueOf(wallpaperDimmingSnapshot.getSaturationPercent()), Float.valueOf(wallpaperDimmingSnapshot.getBrightnessPercent()));
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
        return super.getWallpaperColorScene();
    }

    public final float getWallpaperDimmingFactor(boolean z, boolean z2) {
        Context context = storageContext;
        if (context == null || !isWallpaperDimmingSupported(context)) {
            return 0.0f;
        }
        WallpaperDimmingSnapshot wallpaperDimmingSnapshot = z2 ? lastSnapshotSecondary : lastSnapshotPrimary;
        if (wallpaperDimmingSnapshot == null) {
            return 0.0f;
        }
        return z ? wallpaperDimmingSnapshot.getDimmingCoefficientStacked() : wallpaperDimmingSnapshot.getDimmingCoefficientExpanded();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isWallpaperDimmingSupported(android.content.Context r3) {
        /*
            r2 = this;
            boolean r2 = com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper.ignoreLocalHbmFpSupport
            r0 = 1
            r1 = 0
            if (r2 != 0) goto L14
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r2 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()
            if (r2 != 0) goto L12
            goto L14
        L12:
            r2 = r1
            goto L15
        L14:
            r2 = r0
        L15:
            boolean r3 = com.oplusos.systemui.common.util.ScrimUtil.isMiddleOrHighAnimLevel(r3, r1)
            if (r3 == 0) goto L1e
            if (r2 == 0) goto L1e
            return r0
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper.isWallpaperDimmingSupported(android.content.Context):boolean");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        Object objM10817constructorimpl;
        WallpaperDimmingSnapshotListener wallpaperDimmingSnapshotListener;
        Context context = storageContext;
        boolean z2 = false;
        boolean zIsFoldDeviceFoldingSetting = context != null ? OplusWallpaperColorManager.INSTANCE.isFoldDeviceFoldingSetting(context) : false;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            String str = "null";
            String strM = bitmap != null ? FileProvider$$ExternalSyntheticOutline0.m("0x", Integer.toHexString(System.identityHashCode(bitmap))) : "null";
            if (bitmap != null) {
                str = bitmap.getWidth() + SurfaceAnimValueHolder.PROPERTY_X + bitmap.getHeight();
            }
            int wallpaperType = INSTANCE.getOplusLockScreenWallpaperController().getWallpaperType();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("onColorBitmapChanged bitmapRef=", strM, " size=", str, ", type：");
            sbM.append(wallpaperType);
            sbM.append(" isSecondaryDisplay:");
            sbM.append(zIsFoldDeviceFoldingSetting);
            Log.d("SystemUi--Keyguard", "OplusLockscreenWallpaperDimmingHelper-->".concat(sbM.toString()));
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding()) {
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(getOplusLockScreenWallpaperController().getWallpaperType()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.w(TAG, "wallpaperType err=" + thM10818exceptionOrNullimpl.getMessage());
                objM10817constructorimpl = -1;
            }
            int iIntValue = ((Number) objM10817constructorimpl).intValue();
            boolean z3 = iIntValue == 1 || iIntValue == 11;
            Context context2 = storageContext;
            if (context2 != null && MultiUserContentHelper.Companion.getSystemIntValue(context2, OneShotObserver.KEY_PICTORIAL_AUTO_PLAY, 0) == 1) {
                z2 = true;
            }
            if (!z3 || !z2) {
                WallpaperDimmingSnapshot wallpaperDimmingSnapshot = zIsFoldDeviceFoldingSetting ? lastSnapshotSecondary : lastSnapshotPrimary;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusLockscreenWallpaperDimmingHelper-->".concat("onSnapshotUpdated,snap=" + wallpaperDimmingSnapshot));
                }
                if (wallpaperDimmingSnapshot != null) {
                    WeakReference<WallpaperDimmingSnapshotListener> weakReference = snapshotListenerRef;
                    if (weakReference == null || (wallpaperDimmingSnapshotListener = weakReference.get()) == null) {
                        return;
                    }
                    NotificationMaterialColorModeController.access$updateReverseColorState(((NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1) wallpaperDimmingSnapshotListener).this$0, wallpaperDimmingSnapshot.getWallpaperHsbRegion(), "onColorBitmapChanged");
                    return;
                }
            }
        }
        refreshSnapshotFromBitmap(bitmap, "onColorBitmapChanged", storageContext, zIsFoldDeviceFoldingSetting);
    }

    public final void refreshDimmingSnapshotFromThumbPath(String str, Context context, boolean z) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        if (bitmapDecodeFile == null || bitmapDecodeFile.isRecycled()) {
            KgdLogUtil.w(TAG, "refreshDimmingSnapshotFromThumbPath decode null path=" + str);
            return;
        }
        try {
            refreshSnapshotFromBitmap(bitmapDecodeFile, "saveWallpaperThumbImage", context, z);
        } finally {
            if (!bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0170 A[PHI: r0
  0x0170: PHI (r0v48 kotlin.Pair) = (r0v39 kotlin.Pair), (r0v61 kotlin.Pair), (r0v62 kotlin.Pair) binds: [B:71:0x01bd, B:66:0x01b0, B:60:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshSnapshotFromBitmap(android.graphics.Bitmap r21, java.lang.String r22, android.content.Context r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper.refreshSnapshotFromBitmap(android.graphics.Bitmap, java.lang.String, android.content.Context, boolean):void");
    }

    public final void setSnapshotListener(WallpaperDimmingSnapshotListener wallpaperDimmingSnapshotListener) {
        snapshotListenerRef = wallpaperDimmingSnapshotListener != null ? new WeakReference<>(wallpaperDimmingSnapshotListener) : null;
        KeyguardThreadUtil.Companion.runOnIOThread(RunnableC20812.INSTANCE);
    }
}
