package com.android.systemui.theme;

import android.R;
import android.app.ActivityManager;
import android.app.UiModeManager;
import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.om.FabricatedOverlay;
import android.content.om.OverlayIdentifier;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.content.theming.ThemeStyle;
import android.database.ContentObserver;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.monet.DynamicColors;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.SecureSettings;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec2026;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.SafeSparseArray;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import com.oplusos.systemui.common.utils.Util;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ThemeOverlayController implements CoreStartable, Dumpable {
    public FabricatedOverlay mAccentOverlay;
    public final ActivityManager mActivityManager;
    public final Executor mBgExecutor;
    public final Handler mBgHandler;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass4 mBroadcastReceiver;
    protected ColorScheme mColorScheme;
    public final Context mContext;
    public final ThemeOverlayController$$ExternalSyntheticLambda0 mContrastChangeListener;
    public ColorScheme mDarkColorScheme;
    public boolean mDeferredThemeEvaluation;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final AnonymousClass1 mDeviceProvisionedListener;
    public FabricatedOverlay mDynamicOverlay;
    public final boolean mIsMonetEnabled;
    public ColorScheme mLightColorScheme;
    public final Executor mMainExecutor;
    public boolean mNeedsOverlayCreation;
    public FabricatedOverlay mNeutralOverlay;
    public final AnonymousClass2 mOnColorsChangedListener;
    public final Resources mResources;
    public final SecureSettings mSecureSettings;
    public boolean mSkipSettingChange;
    public final SystemPropertiesHelper mSystemPropertiesHelper;
    public final ThemeOverlayApplier mThemeManager;
    public final ThemeOverlayControllerEx mThemeOverlayControllerEx;
    public final UserScopedService mUiModeManagerProvider;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public final UserTracker.Callback mUserTrackerCallback;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final WallpaperManager mWallpaperManager;
    private final SafeSparseArray mCurrentColors = new SafeSparseArray();
    public int mMainWallpaperColor = 0;
    public double mContrast = 0.0d;
    protected int mThemeStyle = 1;
    public boolean mAcceptColorEvents = true;
    public final SparseArray mDeferredWallpaperColors = new SparseArray();
    public final SparseIntArray mDeferredWallpaperColorsFlags = new SparseIntArray();
    public final Object mLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.theme.ThemeOverlayController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements DeviceProvisionedController.DeviceProvisionedListener {
        public /* synthetic */ ThemeOverlayController this$0;

        @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
        public final void onUserSetupChanged() throws JSONException, Resources.NotFoundException {
            ThemeOverlayController themeOverlayController = this.this$0;
            UserTracker userTracker = themeOverlayController.mUserTracker;
            if (((DeviceProvisionedControllerImpl) themeOverlayController.mDeviceProvisionedController).isCurrentUserSetup() && themeOverlayController.mDeferredThemeEvaluation) {
                Log.i("ThemeOverlayController", "Applying deferred theme");
                themeOverlayController.mDeferredThemeEvaluation = false;
                if (themeOverlayController.mThemeOverlayControllerEx != null && themeOverlayController.mContext != null && themeOverlayController.mWallpaperManager != null) {
                    themeOverlayController.mThemeOverlayControllerEx.updateColorConfig(themeOverlayController.mContext, (WallpaperColors) themeOverlayController.mCurrentColors.get(userTracker.getUserId()), 1, userTracker.getUserId(), themeOverlayController.mWallpaperManager.getWallpaperInfo() == null, themeOverlayController.fetchThemeStyleFromSetting());
                }
                themeOverlayController.reevaluateSystemTheme(true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.theme.ThemeOverlayController$6, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass6 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ ThemeOverlayController this$0;
        public /* synthetic */ ThemeOverlayController$$ExternalSyntheticLambda3 val$whenAsleepHandler;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            ThemeOverlayController$$ExternalSyntheticLambda3 themeOverlayController$$ExternalSyntheticLambda3 = this.val$whenAsleepHandler;
            ThemeOverlayControllerEx themeOverlayControllerEx = this.this$0.mThemeOverlayControllerEx;
            if (themeOverlayControllerEx == null || !themeOverlayControllerEx.isNeedDelayWallpaperHandle(themeOverlayController$$ExternalSyntheticLambda3)) {
                themeOverlayController$$ExternalSyntheticLambda3.run();
            } else {
                Log.i("ThemeOverlayController", "delay wallpaper color handle");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class HardwareDefaultSetting extends Record {
        public final String colorSource;
        public final Color seedColor;
        public final int style;

        public HardwareDefaultSetting(Color color, int i, String str) {
            this.seedColor = color;
            this.style = i;
            this.colorSource = str;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof HardwareDefaultSetting)) {
                return false;
            }
            HardwareDefaultSetting hardwareDefaultSetting = (HardwareDefaultSetting) obj;
            return this.style == hardwareDefaultSetting.style && Objects.equals(this.seedColor, hardwareDefaultSetting.seedColor) && this.colorSource.equals(hardwareDefaultSetting.colorSource);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i = this.style;
            Color color = this.seedColor;
            String str = this.colorSource;
            int iHashCode = Objects.hashCode(color);
            return str.hashCode() + ((iHashCode + (i * 31)) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {this.seedColor, Integer.valueOf(this.style), this.colorSource};
            String[] strArrSplit = "seedColor;style;colorSource".length() == 0 ? new String[0] : "seedColor;style;colorSource".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(HardwareDefaultSetting.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public static void $r8$lambda$BUQ7xx1UoSvO5G5xCsD1AUbRO5k(ThemeOverlayController themeOverlayController, WallpaperColors wallpaperColors) throws JSONException, Resources.NotFoundException {
        ThemeOverlayControllerEx themeOverlayControllerEx = themeOverlayController.mThemeOverlayControllerEx;
        Context context = themeOverlayController.mContext;
        SecureSettings secureSettings = themeOverlayController.mSecureSettings;
        UserTracker userTracker = themeOverlayController.mUserTracker;
        int userId = userTracker.getUserId();
        ThemeOverlayController$$ExternalSyntheticLambda7 themeOverlayController$$ExternalSyntheticLambda7 = new ThemeOverlayController$$ExternalSyntheticLambda7();
        themeOverlayController$$ExternalSyntheticLambda7.f$0 = themeOverlayController;
        VarHandle.storeStoreFence();
        if (themeOverlayControllerEx.start(context, secureSettings, userId, themeOverlayController$$ExternalSyntheticLambda7)) {
            return;
        }
        themeOverlayController.mCurrentColors.put(userTracker.getUserId(), wallpaperColors);
        String string = Settings.Global.getString(themeOverlayController.mContext.getContentResolver(), "global_color_palette_version");
        String str = themeOverlayController.mSystemPropertiesHelper.get("ro.build.date.utc", null);
        boolean z = true;
        if (TextUtils.isEmpty(str)) {
            Log.i("ThemeOverlayController", "Palette version missing. Refreshing overlays");
        } else if (string == null || !string.equals(str)) {
            Log.i("ThemeOverlayController", "Palette version bumped from " + string + " to " + str);
            Settings.Global.putString(themeOverlayController.mContext.getContentResolver(), "global_color_palette_version", str);
        } else {
            z = false;
        }
        themeOverlayController.reevaluateSystemTheme(z);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.android.systemui.theme.ThemeOverlayController$4] */
    public ThemeOverlayController(Context context, BroadcastDispatcher broadcastDispatcher, Handler handler, Executor executor, Executor executor2, ThemeOverlayApplier themeOverlayApplier, SecureSettings secureSettings, WallpaperManager wallpaperManager, UserManager userManager, DeviceProvisionedController deviceProvisionedController, UserTracker userTracker, DumpManager dumpManager, FeatureFlags featureFlags, Resources resources, WakefulnessLifecycle wakefulnessLifecycle, JavaAdapter javaAdapter, KeyguardTransitionInteractor keyguardTransitionInteractor, UiModeManager uiModeManager, UserScopedService userScopedService, ActivityManager activityManager, SystemPropertiesHelper systemPropertiesHelper, ThemeOverlayControllerEx themeOverlayControllerEx) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceProvisionedListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnColorsChangedListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserTrackerCallback = anonymousClass3;
        ThemeOverlayController$$ExternalSyntheticLambda0 themeOverlayController$$ExternalSyntheticLambda0 = new ThemeOverlayController$$ExternalSyntheticLambda0();
        themeOverlayController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mContrastChangeListener = themeOverlayController$$ExternalSyntheticLambda0;
        this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.theme.ThemeOverlayController.4
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) throws JSONException, Resources.NotFoundException {
                if (!"android.intent.action.PROFILE_ADDED".equals(intent.getAction())) {
                    if ("android.intent.action.WALLPAPER_CHANGED".equals(intent.getAction())) {
                        boolean booleanExtra = intent.getBooleanExtra("android.service.wallpaper.extra.FROM_FOREGROUND_APP", false);
                        ThemeOverlayController themeOverlayController = ThemeOverlayController.this;
                        if (booleanExtra) {
                            themeOverlayController.mAcceptColorEvents = true;
                            Log.i("ThemeOverlayController", "Wallpaper changed, allowing color events again");
                            return;
                        } else {
                            Log.i("ThemeOverlayController", "Wallpaper changed from background app, keep deferring color events. Accepting: " + themeOverlayController.mAcceptColorEvents);
                            return;
                        }
                    }
                    return;
                }
                UserHandle userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER", UserHandle.class);
                boolean zIsManagedProfile = ThemeOverlayController.this.mUserManager.isManagedProfile(userHandle.getIdentifier());
                if (!((DeviceProvisionedControllerImpl) ThemeOverlayController.this.mDeviceProvisionedController).isUserSetup(userHandle.getIdentifier()) && zIsManagedProfile) {
                    Log.i("ThemeOverlayController", "User setup not finished when " + intent.getAction() + " was received. Deferring... Managed profile? " + zIsManagedProfile);
                    return;
                }
                boolean zIsPrivateProfile = ThemeOverlayController.this.isPrivateProfile(userHandle);
                ThemeOverlayController themeOverlayController2 = ThemeOverlayController.this;
                if (!zIsPrivateProfile) {
                    themeOverlayController2.reevaluateSystemTheme(true);
                } else {
                    themeOverlayController2.mDeferredThemeEvaluation = true;
                    Log.i("ThemeOverlayController", "Deferring theme for private profile till user setup is complete");
                }
            }
        };
        this.mContext = context;
        this.mIsMonetEnabled = featureFlags.isEnabled(Flags.MONET);
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mUserManager = userManager;
        this.mBgExecutor = executor2;
        this.mMainExecutor = executor;
        this.mBgHandler = handler;
        this.mThemeManager = themeOverlayApplier;
        this.mSecureSettings = secureSettings;
        this.mWallpaperManager = wallpaperManager;
        this.mUserTracker = userTracker;
        this.mResources = resources;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mUiModeManagerProvider = userScopedService;
        this.mActivityManager = activityManager;
        this.mSystemPropertiesHelper = systemPropertiesHelper;
        dumpManager.registerDumpable("ThemeOverlayController", this);
        this.mThemeOverlayControllerEx = themeOverlayControllerEx;
        KeyguardState.Companion companion = KeyguardState.Companion;
        Objects.requireNonNull(companion);
        ThemeOverlayController$$ExternalSyntheticLambda1 themeOverlayController$$ExternalSyntheticLambda1 = new ThemeOverlayController$$ExternalSyntheticLambda1();
        themeOverlayController$$ExternalSyntheticLambda1.f$0 = companion;
        VarHandle.storeStoreFence();
        javaAdapter.stateInApp(keyguardTransitionInteractor.isFinishedInStateWhereWithScene(themeOverlayController$$ExternalSyntheticLambda1), Boolean.FALSE);
    }

    private WallpaperColors getWallpaperColors() {
        return this.mWallpaperManager.getWallpaperColors(1);
    }

    public final void assignColorsToOverlay(FabricatedOverlay fabricatedOverlay, List list) {
        ThemeOverlayController$$ExternalSyntheticLambda4 themeOverlayController$$ExternalSyntheticLambda4 = new ThemeOverlayController$$ExternalSyntheticLambda4();
        themeOverlayController$$ExternalSyntheticLambda4.f$0 = this;
        themeOverlayController$$ExternalSyntheticLambda4.f$1 = fabricatedOverlay;
        VarHandle.storeStoreFence();
        list.forEach(themeOverlayController$$ExternalSyntheticLambda4);
    }

    public final void createOverlays(int i) {
        this.mDarkColorScheme = new ColorScheme(i, true, this.mThemeStyle, this.mContrast);
        this.mLightColorScheme = new ColorScheme(i, false, this.mThemeStyle, this.mContrast);
        this.mColorScheme = isNightMode() ? this.mDarkColorScheme : this.mLightColorScheme;
        FabricatedOverlay fabricatedOverlayNewFabricatedOverlay = newFabricatedOverlay("accent");
        this.mAccentOverlay = fabricatedOverlayNewFabricatedOverlay;
        assignColorsToOverlay(fabricatedOverlayNewFabricatedOverlay, DynamicColors.getAllAccentPalette());
        FabricatedOverlay fabricatedOverlayNewFabricatedOverlay2 = newFabricatedOverlay("neutral");
        this.mNeutralOverlay = fabricatedOverlayNewFabricatedOverlay2;
        assignColorsToOverlay(fabricatedOverlayNewFabricatedOverlay2, DynamicColors.getAllNeutralPalette());
        FabricatedOverlay fabricatedOverlayNewFabricatedOverlay3 = newFabricatedOverlay("dynamic");
        this.mDynamicOverlay = fabricatedOverlayNewFabricatedOverlay3;
        assignColorsToOverlay(fabricatedOverlayNewFabricatedOverlay3, DynamicColors.getAllDynamicColorsMapped());
        assignColorsToOverlay(this.mDynamicOverlay, DynamicColors.getFixedColorsMapped());
        assignColorsToOverlay(this.mDynamicOverlay, DynamicColors.getCustomColorsMapped());
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("mSystemColors=" + this.mCurrentColors);
        printWriter.println("mMainWallpaperColor=" + Integer.toHexString(this.mMainWallpaperColor));
        printWriter.println("mContrast=" + this.mContrast);
        printWriter.println("mAccentOverlay=" + this.mAccentOverlay);
        printWriter.println("mNeutralOverlay=" + this.mNeutralOverlay);
        printWriter.println("mDynamicOverlay=" + this.mDynamicOverlay);
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mIsMonetEnabled="), this.mIsMonetEnabled, printWriter, "mColorScheme=");
        sbM.append(this.mColorScheme);
        printWriter.println(sbM.toString());
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mNeedsOverlayCreation="), this.mNeedsOverlayCreation, printWriter, "mAcceptColorEvents="), this.mAcceptColorEvents, printWriter, "mDeferredThemeEvaluation="), this.mDeferredThemeEvaluation, printWriter, "mThemeStyle="), this.mThemeStyle, printWriter);
    }

    public final int fetchThemeStyleFromSetting() throws JSONException {
        ArrayList arrayList = new ArrayList(Arrays.asList(3, 0, 1, 5, 4, 2, 7));
        int i = this.mThemeStyle;
        String stringForUser = this.mSecureSettings.getStringForUser("theme_customization_overlay_packages", this.mUserTracker.getUserId());
        if (TextUtils.isEmpty(stringForUser)) {
            return i;
        }
        try {
            int iValueOf = ThemeStyle.valueOf(new JSONObject(stringForUser).getString("android.theme.customization.theme_style"));
            if (arrayList.contains(Integer.valueOf(iValueOf))) {
                return iValueOf;
            }
            return 1;
        } catch (IllegalArgumentException | JSONException e) {
            Log.i("ThemeOverlayController", "Failed to parse THEME_CUSTOMIZATION_OVERLAY_PACKAGES.", e);
            return 1;
        }
    }

    public Pair<Integer, String> getHardwareColorSetting() throws Resources.NotFoundException {
        String[] stringArray = this.mResources.getStringArray(17236275);
        HashMap map = new HashMap();
        for (String str : stringArray) {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length == 3) {
                map.put(strArrSplit[0], new Pair(Integer.valueOf(ThemeStyle.valueOf(strArrSplit[1])), strArrSplit[2]));
            }
        }
        Pair<Integer, String> pair = (Pair) map.get("*");
        if (pair == null) {
            Log.d("ThemeOverlayController", "Theming wildcard not found. Fallback to TONAL_SPOT|home_wallpaper");
            pair = new Pair<>(1, "home_wallpaper");
        }
        String str2 = this.mSystemPropertiesHelper.get("ro.boot.hardware.color");
        Pair<Integer, String> pair2 = (Pair) map.get(str2);
        if (pair2 != null) {
            return pair2;
        }
        ExifInterface$$ExternalSyntheticOutline1.m(ActivityResultRegistry$$ExternalSyntheticOutline0.m("Sysprop `ro.boot.hardware.color` of value '", str2, "' not found in theming_defaults: "), Arrays.toString(stringArray), "ThemeOverlayController");
        return pair;
    }

    public HardwareDefaultSetting getThemeSettingsDefaults() throws Resources.NotFoundException {
        Pair<Integer, String> hardwareColorSetting = getHardwareColorSetting();
        Color colorValueOf = Color.valueOf(-14979341);
        boolean zEquals = ((String) hardwareColorSetting.second).equals("home_wallpaper");
        if (zEquals) {
            WallpaperColors wallpaperColors = getWallpaperColors();
            if (wallpaperColors != null) {
                colorValueOf = wallpaperColors.getPrimaryColor();
            }
            Log.d("ThemeOverlayController", "Default seed color read from home wallpaper: " + Integer.toHexString(colorValueOf.toArgb()));
        } else {
            try {
                colorValueOf = Color.valueOf(Color.parseColor((String) hardwareColorSetting.second));
                Log.d("ThemeOverlayController", "Default seed color read from resource: " + Integer.toHexString(colorValueOf.toArgb()));
            } catch (IllegalArgumentException e) {
                Log.e("ThemeOverlayController", "Error parsing color: " + ((String) hardwareColorSetting.second), e);
            }
        }
        return new HardwareDefaultSetting(colorValueOf, ((Integer) hardwareColorSetting.first).intValue(), zEquals ? "home_wallpaper" : "preset");
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleWallpaperColors(android.app.WallpaperColors r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.theme.ThemeOverlayController.handleWallpaperColors(android.app.WallpaperColors, int, int):void");
    }

    public boolean isNightMode() {
        return (this.mResources.getConfiguration().uiMode & 48) == 32;
    }

    public boolean isPrivateProfile(UserHandle userHandle) {
        return ((UserManager) this.mContext.createContextAsUser(userHandle, 0).getSystemService(UserManager.class)).isPrivateProfile();
    }

    public FabricatedOverlay newFabricatedOverlay(String str) {
        return new FabricatedOverlay.Builder("com.android.systemui", str, "android").build();
    }

    public final void reevaluateSystemTheme(boolean z) throws JSONException, Resources.NotFoundException {
        ThemeOverlayControllerEx themeOverlayControllerEx = this.mThemeOverlayControllerEx;
        if (themeOverlayControllerEx != null) {
            ThemeOverlayController$$ExternalSyntheticLambda2 themeOverlayController$$ExternalSyntheticLambda2 = new ThemeOverlayController$$ExternalSyntheticLambda2();
            themeOverlayController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            if (themeOverlayControllerEx.scheduleReevaluate(this.mBgHandler, z, themeOverlayController$$ExternalSyntheticLambda2)) {
                return;
            }
        }
        reevaluateSystemThemeImmediate(z);
    }

    public final void reevaluateSystemThemeImmediate(boolean z) throws JSONException, Resources.NotFoundException {
        FabricatedOverlay[] fabricatedOverlayArr;
        FabricatedOverlay fabricatedOverlay;
        FabricatedOverlay fabricatedOverlay2;
        FabricatedOverlay fabricatedOverlay3;
        SafeSparseArray safeSparseArray = this.mCurrentColors;
        UserTracker userTracker = this.mUserTracker;
        WallpaperColors wallpaperColors = (WallpaperColors) safeSparseArray.get(userTracker.getUserId());
        int iIntValue = wallpaperColors == null ? 0 : ((Integer) ColorScheme.getSeedColors(wallpaperColors, true).get(0)).intValue();
        if (this.mMainWallpaperColor != iIntValue || z) {
            this.mMainWallpaperColor = iIntValue;
            boolean z2 = this.mIsMonetEnabled;
            if (z2) {
                this.mThemeStyle = fetchThemeStyleFromSetting();
                createOverlays(this.mMainWallpaperColor);
                this.mNeedsOverlayCreation = true;
            }
            int userId = userTracker.getUserId();
            String stringForUser = this.mSecureSettings.getStringForUser("theme_customization_overlay_packages", userId);
            ArrayMap arrayMap = new ArrayMap();
            if (!TextUtils.isEmpty(stringForUser)) {
                try {
                    JSONObject jSONObject = new JSONObject(stringForUser);
                    for (String str : ThemeOverlayApplier.THEME_CATEGORIES) {
                        if (jSONObject.has(str)) {
                            arrayMap.put(str, new OverlayIdentifier(jSONObject.getString(str)));
                        }
                    }
                } catch (JSONException e) {
                    Log.i("ThemeOverlayController", "Failed to parse THEME_CUSTOMIZATION_OVERLAY_PACKAGES.", e);
                }
            }
            OverlayIdentifier overlayIdentifier = (OverlayIdentifier) arrayMap.get("android.theme.customization.system_palette");
            if (z2 && overlayIdentifier != null && overlayIdentifier.getPackageName() != null) {
                try {
                    String lowerCase = overlayIdentifier.getPackageName().toLowerCase();
                    if (!lowerCase.startsWith("#")) {
                        lowerCase = "#" + lowerCase;
                    }
                    createOverlays(Color.parseColor(lowerCase));
                    this.mNeedsOverlayCreation = true;
                    arrayMap.remove("android.theme.customization.system_palette");
                    arrayMap.remove("android.theme.customization.accent_color");
                    arrayMap.remove("android.theme.customization.dynamic_color");
                } catch (Exception e2) {
                    Log.w("ThemeOverlayController", "Invalid color definition: " + overlayIdentifier.getPackageName(), e2);
                }
            } else if (!z2 && overlayIdentifier != null) {
                try {
                    arrayMap.remove("android.theme.customization.system_palette");
                    arrayMap.remove("android.theme.customization.accent_color");
                    arrayMap.remove("android.theme.customization.dynamic_color");
                } catch (NumberFormatException unused) {
                }
            }
            if (!arrayMap.containsKey("android.theme.customization.system_palette") && (fabricatedOverlay3 = this.mNeutralOverlay) != null) {
                arrayMap.put("android.theme.customization.system_palette", fabricatedOverlay3.getIdentifier());
            }
            if (!arrayMap.containsKey("android.theme.customization.accent_color") && (fabricatedOverlay2 = this.mAccentOverlay) != null) {
                arrayMap.put("android.theme.customization.accent_color", fabricatedOverlay2.getIdentifier());
            }
            if (!arrayMap.containsKey("android.theme.customization.dynamic_color") && (fabricatedOverlay = this.mDynamicOverlay) != null) {
                arrayMap.put("android.theme.customization.dynamic_color", fabricatedOverlay.getIdentifier());
            }
            HashSet hashSet = new HashSet();
            for (UserInfo userInfo : this.mUserManager.getEnabledProfiles(userId)) {
                if (userInfo.isProfile() && !OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(userInfo.id))) {
                    hashSet.add(userInfo.getUserHandle());
                }
            }
            ThemeOverlayController$$ExternalSyntheticLambda3 themeOverlayController$$ExternalSyntheticLambda3 = new ThemeOverlayController$$ExternalSyntheticLambda3(0);
            themeOverlayController$$ExternalSyntheticLambda3.f$0 = this;
            themeOverlayController$$ExternalSyntheticLambda3.f$1 = userId;
            VarHandle.storeStoreFence();
            if (this.mColorScheme != null && this.mDarkColorScheme != null && this.mLightColorScheme != null) {
                ArraySet arraySet = new ArraySet(hashSet);
                arraySet.add(UserHandle.SYSTEM);
                Iterator it = arraySet.iterator();
                while (it.hasNext()) {
                    UserHandle userHandle = (UserHandle) it.next();
                    Resources resources = userHandle.isSystem() ? this.mResources : this.mContext.createContextAsUser(userHandle, 0).getResources();
                    Resources.Theme theme = this.mContext.getTheme();
                    if (resources.getColor(R.color.system_accent1_500, theme) == this.mColorScheme.getAccent1().getS500() && resources.getColor(R.color.system_accent2_500, theme) == this.mColorScheme.getAccent2().getS500() && resources.getColor(R.color.system_accent3_500, theme) == this.mColorScheme.getAccent3().getS500() && resources.getColor(R.color.system_neutral1_500, theme) == this.mColorScheme.getNeutral1().getS500() && resources.getColor(R.color.system_neutral2_500, theme) == this.mColorScheme.getNeutral2().getS500()) {
                        int color = resources.getColor(R.color.system_outline_variant_dark, theme);
                        ColorSpec2026 colorSpec2026 = MaterialDynamicColors.colorSpec;
                        if (color != colorSpec2026.outlineVariant().getArgb(this.mDarkColorScheme.getMaterialScheme()) || resources.getColor(R.color.system_outline_variant_light, theme) != colorSpec2026.outlineVariant().getArgb(this.mLightColorScheme.getMaterialScheme()) || resources.getColor(R.color.system_primary_container_dark, theme) != colorSpec2026.primaryContainer().getArgb(this.mDarkColorScheme.getMaterialScheme()) || resources.getColor(R.color.system_primary_container_light, theme) != colorSpec2026.primaryContainer().getArgb(this.mLightColorScheme.getMaterialScheme()) || resources.getColor(R.color.system_primary_fixed, theme) != colorSpec2026.primaryFixed().getArgb(this.mLightColorScheme.getMaterialScheme())) {
                        }
                    }
                }
                Log.d("ThemeOverlayController", "Skipping overlay creation. Theme was already: " + this.mColorScheme);
                themeOverlayController$$ExternalSyntheticLambda3.run();
                return;
            }
            if (this.mNeedsOverlayCreation) {
                this.mNeedsOverlayCreation = false;
                fabricatedOverlayArr = new FabricatedOverlay[]{this.mAccentOverlay, this.mNeutralOverlay, this.mDynamicOverlay};
            } else {
                fabricatedOverlayArr = null;
            }
            ThemeOverlayApplier themeOverlayApplier = this.mThemeManager;
            Executor executor = themeOverlayApplier.mBgExecutor;
            ThemeOverlayApplier$$ExternalSyntheticLambda0 themeOverlayApplier$$ExternalSyntheticLambda0 = new ThemeOverlayApplier$$ExternalSyntheticLambda0();
            themeOverlayApplier$$ExternalSyntheticLambda0.f$0 = themeOverlayApplier;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$1 = arrayMap;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$2 = fabricatedOverlayArr;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$3 = userId;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$4 = hashSet;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$5 = themeOverlayController$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            executor.execute(themeOverlayApplier$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PROFILE_ADDED");
        intentFilter.addAction("android.intent.action.WALLPAPER_CHANGED");
        ThemeOverlayControllerEx themeOverlayControllerEx = this.mThemeOverlayControllerEx;
        themeOverlayControllerEx.initStart();
        Context context = this.mContext;
        Uri uri = Util.ROM_UPDATE_CONTENT_URI;
        themeOverlayControllerEx.updateFoldState(AbsSettingsValueProxy.getGlobalIntValue(context, "oplus_system_folding_mode", -1) == 1 ? 1 : 0);
        UserTracker userTracker = this.mUserTracker;
        themeOverlayControllerEx.updateWallpaperId(userTracker.getUserId(), WallpaperManager.getInstance(this.mContext).getWallpaperId(1));
        this.mBroadcastDispatcher.registerReceiver(this.mBroadcastReceiver, intentFilter, this.mMainExecutor, UserHandle.ALL);
        this.mSecureSettings.registerContentObserverForUserSync("theme_customization_overlay_packages", false, new ContentObserver(this.mBgHandler) { // from class: com.android.systemui.theme.ThemeOverlayController.5
            public final void onChange(boolean z, Collection collection, int i, int i2) throws JSONException, Resources.NotFoundException {
                if (ThemeOverlayController.this.mUserTracker.getUserId() != i2) {
                    return;
                }
                if (!((DeviceProvisionedControllerImpl) ThemeOverlayController.this.mDeviceProvisionedController).isUserSetup(i2)) {
                    Log.i("ThemeOverlayController", "Theme application deferred when setting changed.");
                    ThemeOverlayController.this.mDeferredThemeEvaluation = true;
                    return;
                }
                ThemeOverlayController themeOverlayController = ThemeOverlayController.this;
                if (themeOverlayController.mSkipSettingChange) {
                    themeOverlayController.mSkipSettingChange = false;
                } else {
                    themeOverlayController.reevaluateSystemTheme(true);
                }
            }
        }, -1);
        int userId = userTracker.getUserId();
        ((UiModeManager) this.mUiModeManagerProvider.forUser(UserHandle.of(userId))).addContrastChangeListener(this.mMainExecutor, this.mContrastChangeListener);
        this.mContrast = r1.getContrast();
        if (this.mIsMonetEnabled) {
            userTracker.addCallback(this.mUserTrackerCallback, this.mMainExecutor);
            DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) this.mDeviceProvisionedController;
            deviceProvisionedControllerImpl.getClass();
            deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) this.mDeviceProvisionedListener);
            WallpaperColors wallpaperColors = getWallpaperColors();
            ThemeOverlayController$$ExternalSyntheticLambda5 themeOverlayController$$ExternalSyntheticLambda5 = new ThemeOverlayController$$ExternalSyntheticLambda5();
            themeOverlayController$$ExternalSyntheticLambda5.f$0 = this;
            themeOverlayController$$ExternalSyntheticLambda5.f$1 = wallpaperColors;
            VarHandle.storeStoreFence();
            if (deviceProvisionedControllerImpl.isCurrentUserSetup()) {
                this.mBgExecutor.execute(themeOverlayController$$ExternalSyntheticLambda5);
            } else {
                this.mMainExecutor.execute(themeOverlayController$$ExternalSyntheticLambda5);
            }
            this.mWallpaperManager.addOnColorsChangedListener(this.mOnColorsChangedListener, null, -1);
            ThemeOverlayController$$ExternalSyntheticLambda3 themeOverlayController$$ExternalSyntheticLambda3 = new ThemeOverlayController$$ExternalSyntheticLambda3(1);
            themeOverlayController$$ExternalSyntheticLambda3.f$0 = this;
            themeOverlayController$$ExternalSyntheticLambda3.f$1 = userId;
            VarHandle.storeStoreFence();
            AnonymousClass6 anonymousClass6 = new AnonymousClass6();
            anonymousClass6.this$0 = this;
            anonymousClass6.val$whenAsleepHandler = themeOverlayController$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            this.mWakefulnessLifecycle.mObservers.add(anonymousClass6);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.theme.ThemeOverlayController$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements UserTracker.Callback {
        public /* synthetic */ ThemeOverlayController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) throws JSONException, Resources.NotFoundException {
            ThemeOverlayController themeOverlayController = this.this$0;
            UiModeManager uiModeManager = (UiModeManager) themeOverlayController.mUiModeManagerProvider.forUser(UserHandle.of(i));
            ThemeOverlayController$$ExternalSyntheticLambda0 themeOverlayController$$ExternalSyntheticLambda0 = themeOverlayController.mContrastChangeListener;
            uiModeManager.removeContrastChangeListener(themeOverlayController$$ExternalSyntheticLambda0);
            uiModeManager.addContrastChangeListener(themeOverlayController.mMainExecutor, themeOverlayController$$ExternalSyntheticLambda0);
            themeOverlayController.mContrast = uiModeManager.getContrast();
            boolean zIsManagedProfile = themeOverlayController.mUserManager.isManagedProfile(i);
            if (((DeviceProvisionedControllerImpl) themeOverlayController.mDeviceProvisionedController).isCurrentUserSetup() || !zIsManagedProfile) {
                if (themeOverlayController.mThemeOverlayControllerEx.onUserChanged(themeOverlayController.mContext, themeOverlayController.mSecureSettings, i)) {
                    return;
                }
                themeOverlayController.reevaluateSystemTheme(true);
            } else {
                Log.i("ThemeOverlayController", "User setup not finished when new user event was received. Deferring... Managed profile? " + zIsManagedProfile);
            }
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.theme.ThemeOverlayController$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements WallpaperManager.OnColorsChangedListener {
        public /* synthetic */ ThemeOverlayController this$0;

        public final void onColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "onColorsChanged:", "ThemeOverlayController");
            int i3 = i & 1;
            if (i3 == 0 || wallpaperColors == null) {
                ChildHelper$$ExternalSyntheticOutline0.m("ThemeOverlayController", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onColorsChanged:", " not system flag and wallpaperColors is null: "), wallpaperColors == null);
                return;
            }
            if (i3 != 0) {
                ThemeOverlayController$2$$ExternalSyntheticLambda0 themeOverlayController$2$$ExternalSyntheticLambda0 = new ThemeOverlayController$2$$ExternalSyntheticLambda0();
                themeOverlayController$2$$ExternalSyntheticLambda0.f$0 = this;
                themeOverlayController$2$$ExternalSyntheticLambda0.f$1 = i2;
                themeOverlayController$2$$ExternalSyntheticLambda0.f$2 = wallpaperColors;
                themeOverlayController$2$$ExternalSyntheticLambda0.f$3 = i;
                VarHandle.storeStoreFence();
                KeyguardThreadUtil.postOnBackgroundThread(themeOverlayController$2$$ExternalSyntheticLambda0);
            }
        }

        @Override // android.app.WallpaperManager.OnColorsChangedListener
        public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
            throw new IllegalStateException("This should never be invoked, all messages should arrive on the overload that has a user id");
        }
    }
}
