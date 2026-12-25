package com.android.systemui.theme;

import android.app.IActivityManager;
import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.content.res.Resources;
import android.content.theming.ThemeStyle;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.systemui.util.settings.SecureSettings;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.materialsdk.uxcolor.UxWallpaperColors;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.transition.OplusAnimationController;
import com.oplus.util.OplusContextUtil;
import com.oplus.uxicon.helper.IconConfig;
import com.oplus.uxicon.helper.IconConfigParser;
import com.oplus.uxicon.ui.res.ConfigurationNative;
import com.oplus.wrapper.os.ServiceManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorZeroFeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import oplus.content.res.OplusExtraConfiguration;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ThemeOverlayControllerExImpl extends ThemeOverlayControllerEx {
    private static final String COLOR_SOURCE_HOME = "home_wallpaper";
    public static final Companion Companion = new Companion();
    private static final String OVERLAY_CATEGORY_ACCENT_COLOR = "android.theme.customization.accent_color";
    private static final String OVERLAY_CATEGORY_SYSTEM_PALETTE = "android.theme.customization.system_palette";
    private static final String OVERLAY_CATEGORY_THEME_STYLE = "android.theme.customization.theme_style";
    private static final String OVERLAY_COLOR_BOTH = "android.theme.customization.color_both";
    private static final String OVERLAY_COLOR_INDEX = "android.theme.customization.color_index";
    private static final String OVERLAY_COLOR_SOURCE = "android.theme.customization.color_source";
    private static final String TAG = "ThemeOverlayControllerExImpl";
    private static final String WALLPAPER_COLOR_OVERLAY_ENABLE = "wallpaper_color_overlay_enable";
    private final Lazy context;
    private Consumer<Boolean> debouncedApply;
    private final Runnable debouncedReevaluateRunnable;
    public boolean isDelayHandleWallpaperColorInCurScreenOff;
    private final Lazy keyguardUpdateMonitor;
    private ApplyWallpaperColorsTask mAsyncTask;
    public boolean pendingForceReload;
    private final Lazy screenLifecycle;
    private Runnable wallpaperColorHandler;
    public int mLastFoldState = -1;
    private Map<Integer, Integer> mLastWallpaperId = new LinkedHashMap();
    private final Object reevaluateLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.theme.ThemeOverlayControllerExImpl$initStart$1, reason: invalid class name */
    public final class AnonymousClass1 implements ScreenLifecycle.Observer {
        public /* synthetic */ ThemeOverlayControllerExImpl this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
            ThemeOverlayControllerExImpl themeOverlayControllerExImpl = this.this$0;
            if (themeOverlayControllerExImpl.wallpaperColorHandler != null) {
                LogUtil.i$default(LogUtil.TAG_COMMON, ThemeOverlayControllerExImpl.TAG, "handle delay wallpaper color change handler", null, 8);
                Runnable runnable = themeOverlayControllerExImpl.wallpaperColorHandler;
                if (runnable != null) {
                    runnable.run();
                }
                themeOverlayControllerExImpl.wallpaperColorHandler = null;
            }
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            this.this$0.isDelayHandleWallpaperColorInCurScreenOff = false;
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurningOn() {
            this.this$0.isDelayHandleWallpaperColorInCurScreenOff = false;
        }
    }

    public ThemeOverlayControllerExImpl(Lazy lazy, Lazy lazy2, Lazy lazy3) {
        this.context = lazy;
        this.keyguardUpdateMonitor = lazy2;
        this.screenLifecycle = lazy3;
        ThemeOverlayControllerExImpl$debouncedReevaluateRunnable$1 themeOverlayControllerExImpl$debouncedReevaluateRunnable$1 = new ThemeOverlayControllerExImpl$debouncedReevaluateRunnable$1();
        themeOverlayControllerExImpl$debouncedReevaluateRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.debouncedReevaluateRunnable = themeOverlayControllerExImpl$debouncedReevaluateRunnable$1;
    }

    public static boolean allowWallpaperColorChange(Context context) {
        Configuration configuration;
        OplusExtraConfiguration oplusExtraConfiguration;
        Resources resources = context.getResources();
        return (resources == null || (configuration = resources.getConfiguration()) == null || (oplusExtraConfiguration = OplusBaseConfigurationAddon.getOplusExtraConfiguration(configuration)) == null || (oplusExtraConfiguration.mMaterialColor & 262144) == 0) ? false : true;
    }

    public static ArrayList calculateGoogleColors(WallpaperColors wallpaperColors, int i) {
        ArrayList arrayList = new ArrayList();
        ColorScheme colorScheme = new ColorScheme(wallpaperColors, false, i);
        arrayList.add(Integer.valueOf(colorScheme.getNeutral1().getS400()));
        arrayList.add(Integer.valueOf(colorScheme.getAccent2().getS400()));
        arrayList.add(Integer.valueOf(colorScheme.getAccent3().getS400()));
        arrayList.add(Integer.valueOf(colorScheme.getAccent1().getS400()));
        arrayList.add(Integer.valueOf(colorScheme.getNeutral2().getS400()));
        return arrayList;
    }

    public static JSONObject createPrimaryBlueJson(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int attrColor = OplusContextUtil.getAttrColor(context, R.attr.couiColorPrimary);
        if (attrColor == 0) {
            attrColor = context.getColor(R.color.coui_color_primary_blue);
        }
        String hexString = Integer.toHexString(attrColor);
        jSONObject.put(OVERLAY_COLOR_BOTH, System.currentTimeMillis());
        jSONObject.put(OVERLAY_COLOR_SOURCE, COLOR_SOURCE_HOME);
        jSONObject.put(OVERLAY_CATEGORY_THEME_STYLE, ThemeStyle.name(1));
        jSONObject.put(OVERLAY_COLOR_INDEX, 0);
        jSONObject.put(OVERLAY_CATEGORY_SYSTEM_PALETTE, hexString);
        jSONObject.put(OVERLAY_CATEGORY_ACCENT_COLOR, hexString);
        return jSONObject;
    }

    private final int getBrandCode() {
        return FlavorZeroFeatureOption.isFlavorZeroDevice() ? 0 : 2;
    }

    public static void putWallpaperColorOverlayEnableForUserInner(int i, int i2, Context context) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(Settings.System.putIntForUser(context.getContentResolver(), WALLPAPER_COLOR_OVERLAY_ENABLE, i2, i)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("putWallpaperColorOverlayEnableForUserInner userId=", i, ",error:", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public final void initStart() {
        ScreenLifecycle screenLifecycle = (ScreenLifecycle) this.screenLifecycle.get();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        screenLifecycle.mObservers.add(anonymousClass1);
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public boolean isNeedDelayWallpaperHandle(Runnable runnable) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLargeScreenFolding() || !((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing || !SmoothTransitionController.Companion.isPanoramicAodEnable((Context) this.context.get()) || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mDeviceInteractive) {
            return false;
        }
        this.wallpaperColorHandler = runnable;
        this.isDelayHandleWallpaperColorInCurScreenOff = true;
        return true;
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public boolean monoIcon(Context context) {
        Configuration configuration;
        try {
            configuration = IActivityManager.Stub.asInterface(ServiceManager.getService("activity")).getConfiguration();
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("getConfiguration exception: ", e.getMessage(), "ThemeOverlayControllerExImpl-->", "SystemUi--Common");
            }
            configuration = new Configuration();
        }
        IconConfig iconConfig = IconConfigParser.parserConfig(context.getResources(), Long.valueOf(ConfigurationNative.getUxIconConfig(configuration)));
        return iconConfig.getTheme() == 3 && iconConfig.isMonoFollowWallpaper();
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public void notifyUxDesignMono(Context context, WallpaperColors wallpaperColors, int i, int i2) {
        Context contextCreateContextAsUser = context.createContextAsUser(UserHandle.of(i2), 0);
        if (wallpaperColors == null || (i & 1) == 0) {
            return;
        }
        try {
            ApplyWallpaperColorsTask applyWallpaperColorsTask = this.mAsyncTask;
            if (applyWallpaperColorsTask != null) {
                applyWallpaperColorsTask.cancel(true);
            }
            ApplyWallpaperColorsTask applyWallpaperColorsTask2 = new ApplyWallpaperColorsTask(contextCreateContextAsUser, null, false, true);
            this.mAsyncTask = applyWallpaperColorsTask2;
            applyWallpaperColorsTask2.execute(new Void[0]);
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("notifyUxDesignMono catch exception ", e), null, 8);
        }
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public boolean onUserChanged(Context context, SecureSettings secureSettings, int i) {
        String stringForUser;
        if (allowWallpaperColorChange(context) || !((stringForUser = secureSettings.getStringForUser("theme_customization_overlay_packages", i)) == null || stringForUser.length() == 0)) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                return false;
            }
            Log.d("SystemUi--Common", "ThemeOverlayControllerExImpl-->onUserChanged allowWallpaperColorChange or (THEME_CUSTOMIZATION_OVERLAY_PACKAGES not null or empty)");
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "ThemeOverlayControllerExImpl-->onUserChanged THEME_CUSTOMIZATION_OVERLAY_PACKAGES is null");
        }
        secureSettings.putStringForUser("theme_customization_overlay_packages", createPrimaryBlueJson(context).toString(), i);
        return true;
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public boolean scheduleReevaluate(Handler handler, boolean z, Consumer<Boolean> consumer) {
        synchronized (this.reevaluateLock) {
            this.pendingForceReload = this.pendingForceReload || z;
            this.debouncedApply = consumer;
        }
        handler.removeCallbacks(this.debouncedReevaluateRunnable);
        if (!handler.postDelayed(this.debouncedReevaluateRunnable, 400L)) {
            this.debouncedReevaluateRunnable.run();
        }
        return true;
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public boolean start(Context context, SecureSettings secureSettings, int i, Function1 function1) {
        if (!allowWallpaperColorChange(context)) {
            String stringForUser = secureSettings.getStringForUser("theme_customization_overlay_packages", i);
            if (stringForUser != null && stringForUser.length() != 0) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "ThemeOverlayControllerExImpl-->start THEME_CUSTOMIZATION_OVERLAY_PACKAGES not null or empty");
                }
                function1.invoke(Boolean.TRUE);
                return true;
            }
            secureSettings.putStringForUser("theme_customization_overlay_packages", createPrimaryBlueJson(context).toString(), i);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "ThemeOverlayControllerExImpl-->start THEME_CUSTOMIZATION_OVERLAY_PACKAGES is null");
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "ThemeOverlayControllerExImpl-->start allowWallpaperColorChange");
            return false;
        }
        return false;
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public boolean updateColorConfig(Context context, WallpaperColors wallpaperColors, int i, int i2, boolean z, int i3) {
        ArrayList arrayList;
        Configuration configuration;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        Integer num;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("ThemeOverlayControllerExImpl-->", "SystemUi--Common", FloatList$$ExternalSyntheticOutline0.m("updateColorConfig  which = ", i, i2, " userId =", " isStaticWallpaper="), z);
        }
        Context contextCreateContextAsUser = context.createContextAsUser(UserHandle.of(i2), 0);
        Uri uri = Util.ROM_UPDATE_CONTENT_URI;
        int i6 = AbsSettingsValueProxy.getGlobalIntValue(contextCreateContextAsUser, "oplus_system_folding_mode", -1) == 1 ? 1 : 0;
        int wallpaperIdForUser = WallpaperManager.getInstance(context).getWallpaperIdForUser(1, i2);
        if (wallpaperColors == null || (i & 1) == 0) {
            return true;
        }
        try {
            Configuration configuration2 = contextCreateContextAsUser.getResources().getConfiguration();
            COUIThemeOverlay.getInstance().getClass();
            long cOUITheme = COUIThemeOverlay.getCOUITheme(configuration2);
            arrayList = new ArrayList();
            try {
                configuration = IActivityManager.Stub.asInterface(ServiceManager.getService("activity")).getConfiguration();
            } catch (Exception e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "ThemeOverlayControllerExImpl-->".concat("getConfiguration exception: " + e.getMessage()));
                }
                configuration = new Configuration();
            }
            IconConfig iconConfig = IconConfigParser.parserConfig(context.getResources(), Long.valueOf(ConfigurationNative.getUxIconConfig(configuration)));
            z2 = iconConfig.getTheme() == 3 && iconConfig.isMonoFollowWallpaper();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "ThemeOverlayControllerExImpl-->".concat("monoColor: " + z2));
            }
            i4 = (int) cOUITheme;
            i5 = i4 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION;
        } catch (Exception e2) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("catch exception ", e2), null, 8);
        }
        if (!(i5 == 262144)) {
            if (z2) {
                ApplyWallpaperColorsTask applyWallpaperColorsTask = this.mAsyncTask;
                if (applyWallpaperColorsTask != null) {
                    applyWallpaperColorsTask.cancel(true);
                }
                ApplyWallpaperColorsTask applyWallpaperColorsTask2 = new ApplyWallpaperColorsTask(contextCreateContextAsUser, arrayList, false, z2);
                this.mAsyncTask = applyWallpaperColorsTask2;
                applyWallpaperColorsTask2.execute(new Void[0]);
            }
            return true;
        }
        if ((i5 == 262144) && (i4 & 65535) != 0) {
            arrayList = calculateGoogleColors(wallpaperColors, i3);
        } else if (z) {
            arrayList = UxWallpaperColors.getTargetColors(wallpaperColors, getBrandCode());
            int size = arrayList.size();
            int i7 = 5 - size;
            float[] fArr = new float[3];
            ColorUtils.colorToHSL(((Integer) arrayList.get(0)).intValue(), fArr);
            int i8 = 4 - size;
            while (i8 >= 0) {
                float f = (i8 > 1 ? i7 > 3 ? i8 - 4 : 1 - i8 : 2 - i8) * 10.0f;
                float f2 = fArr[0];
                float f3 = f + f2;
                if (f3 > 360.0f) {
                    fArr[0] = f3 - 360.0f;
                } else if (f3 < 0.0f) {
                    fArr[0] = f3 + 360.0f;
                } else {
                    fArr[0] = f3;
                }
                int iHSLToColor = ColorUtils.HSLToColor(fArr);
                fArr[0] = f2;
                arrayList.add(Integer.valueOf(iHSLToColor));
                i8--;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            String str = LogUtil.TAG + LogUtil.TAG_COMMON;
            StringBuilder sb = new StringBuilder();
            sb.append(TAG);
            sb.append(LogUtil.SEPARATOR);
            FeatureOption.INSTANCE.getClass();
            sb.append("updateColorConfig  isFoldDevice = " + FeatureOption.isFoldDevice() + " isFoldRemapDisabled =" + FeatureOption.isFoldRemapDisabled() + " mLastFoldState=" + this.mLastFoldState + " newFoldState = " + i6 + " wallpaperId=" + wallpaperIdForUser + " mLastWallpaperId=" + this.mLastWallpaperId.get(Integer.valueOf(i2)));
            Log.d(str, sb.toString());
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isFoldDevice() || ((!FeatureOption.isFoldRemapDisabled() && this.mLastFoldState == i6) || (FeatureOption.isFoldRemapDisabled() && ((num = this.mLastWallpaperId.get(Integer.valueOf(i2))) == null || wallpaperIdForUser != num.intValue())))) {
            ApplyWallpaperColorsTask applyWallpaperColorsTask3 = this.mAsyncTask;
            if (applyWallpaperColorsTask3 != null) {
                z3 = true;
                applyWallpaperColorsTask3.cancel(true);
            } else {
                z3 = true;
            }
            ApplyWallpaperColorsTask applyWallpaperColorsTask4 = new ApplyWallpaperColorsTask(contextCreateContextAsUser, arrayList, z3, z2);
            this.mAsyncTask = applyWallpaperColorsTask4;
            applyWallpaperColorsTask4.execute(new Void[0]);
        } else if (z2) {
            ApplyWallpaperColorsTask applyWallpaperColorsTask5 = this.mAsyncTask;
            if (applyWallpaperColorsTask5 != null) {
                applyWallpaperColorsTask5.cancel(true);
            }
            ApplyWallpaperColorsTask applyWallpaperColorsTask6 = new ApplyWallpaperColorsTask(contextCreateContextAsUser, arrayList, false, z2);
            this.mAsyncTask = applyWallpaperColorsTask6;
            applyWallpaperColorsTask6.execute(new Void[0]);
        }
        this.mLastWallpaperId.put(Integer.valueOf(i2), Integer.valueOf(wallpaperIdForUser));
        this.mLastFoldState = i6;
        return false;
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public boolean updateCurrentColorsIfNeed(Context context, int i, int i2, WallpaperColors wallpaperColors, SparseArray<WallpaperColors> sparseArray, int i3) {
        super.updateCurrentColorsIfNeed(context, i, i2, wallpaperColors, sparseArray, i3);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "updateCurrentColorsIfNeed: which = ", "ThemeOverlayControllerExImpl-->", "SystemUi--Common");
        }
        if (allowWallpaperColorChange(context.createContextAsUser(UserHandle.of(i2), 0))) {
            putWallpaperColorOverlayEnableForUserInner(i2, 0, context);
            return false;
        }
        if ((i & i3) != 0) {
            sparseArray.put(i2, wallpaperColors);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "ThemeOverlayControllerExImpl-->".concat("not allow wallpaper color immediate overlay: " + wallpaperColors));
        }
        putWallpaperColorOverlayEnableForUserInner(i2, 1, context);
        return true;
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public final void updateFoldState(int i) {
        this.mLastFoldState = i;
    }

    @Override // com.android.systemui.theme.ThemeOverlayControllerEx
    public final void updateWallpaperId(int i, int i2) {
        this.mLastWallpaperId.put(Integer.valueOf(i), Integer.valueOf(i2));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i2, "updateWallpaperId ", "ThemeOverlayControllerExImpl-->", "SystemUi--Common");
        }
    }
}
