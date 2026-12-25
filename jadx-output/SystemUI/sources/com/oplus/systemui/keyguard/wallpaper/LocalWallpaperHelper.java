package com.oplus.systemui.keyguard.wallpaper;

import android.annotation.SuppressLint;
import android.app.OplusWallpaperManager;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.OplusBaseEnvironment;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.graphics.drawable.DrawableKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import dagger.Lazy;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocalWallpaperHelper extends BaseWallpaperHelper {
    private static final String COMMON_TAG = "common";
    private static final String CUSTOM_PARTITION_WALLPAPER_FILE_DIR = "/my_company/decouping_wallpaper";
    private static final String CUSTOM_TAG = "custom";
    public static final Companion Companion = new Companion();
    private static final String PRODUCT_PARTITION_WALLPAPER_FILE_DIR = "/my_product/decouping_wallpaper";
    private static final String TAG = "LocalWallpaperHelper";
    private static final String TAG_DEFAULT_LOCK_WALLPAPER_NAME = "default_lock_wallpaper_name";
    private static final String WALLPAPER_FILE_DIR = "/decouping_wallpaper";
    private static final String WALLPAPER_XML_FILE = "wallpaper_info.xml";
    private final LocalWallpaperHelper$colorChangeListener$1 colorChangeListener;
    private volatile DefaultWallpaperState defaultWallpaperState;
    private final HashMap<Integer, Boolean> displayCacheLive;
    private final HashMap<Integer, Boolean> displayCacheSystemLive;
    private final HashMap<Integer, Boolean> displayCacheThirdPartyOneshot;
    private final DeviceStateController.StateChangedListener foldStateListener;
    public boolean hasReceivedFoldState;
    public boolean isFirstEnable;
    private final KeyguardStateController keyguardStateController;
    private Lazy keyguardUpdateMonitor;
    public volatile boolean liveForWallpaper;
    private final String mCustomWallpaperFileDir;
    public boolean mDisable;
    public boolean mForceUpdate;
    private AtomicBoolean mHasCallWallpaperChange;
    public boolean mIsDeviceStateFold;
    public boolean mIsSetWallpaper;
    private final OplusLockScreenWallpaperController mOplusLockScreenWallpaperController;
    private final String mProductWallpaperFileDir;
    private WallpaperManager mWallpaperManager;
    private final LocalKeyguardWallpaperInfo wallpaperInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class DefaultWallpaperState {
        public final boolean isDefault;
        public final int userId;
        public final int which;

        public DefaultWallpaperState(int i, int i2, boolean z) {
            this.userId = i;
            this.which = i2;
            this.isDefault = z;
        }

        public final DefaultWallpaperState copy(int i, int i2, boolean z) {
            return new DefaultWallpaperState(i, i2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DefaultWallpaperState)) {
                return false;
            }
            DefaultWallpaperState defaultWallpaperState = (DefaultWallpaperState) obj;
            return this.userId == defaultWallpaperState.userId && this.which == defaultWallpaperState.which && this.isDefault == defaultWallpaperState.isDefault;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int getWhich() {
            return this.which;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isDefault) + MonoSpline$$ExternalSyntheticOutline0.m(this.which, Integer.hashCode(this.userId) * 31, 31);
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", FloatList$$ExternalSyntheticOutline0.m("DefaultWallpaperState(userId=", this.userId, this.which, ", which=", ", isDefault="), this.isDefault);
        }
    }

    public LocalWallpaperHelper(Context context, KeyguardStateController keyguardStateController, OplusLockScreenWallpaperController oplusLockScreenWallpaperController, Lazy lazy) {
        super(context);
        this.keyguardStateController = keyguardStateController;
        this.mOplusLockScreenWallpaperController = oplusLockScreenWallpaperController;
        this.displayCacheLive = new HashMap<>();
        this.displayCacheSystemLive = new HashMap<>();
        this.displayCacheThirdPartyOneshot = new HashMap<>();
        this.mDisable = true;
        this.mHasCallWallpaperChange = new AtomicBoolean(false);
        this.isFirstEnable = true;
        LocalWallpaperHelper$foldStateListener$1 localWallpaperHelper$foldStateListener$1 = new LocalWallpaperHelper$foldStateListener$1();
        localWallpaperHelper$foldStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.foldStateListener = localWallpaperHelper$foldStateListener$1;
        LocalWallpaperHelper$colorChangeListener$1 localWallpaperHelper$colorChangeListener$1 = new LocalWallpaperHelper$colorChangeListener$1();
        localWallpaperHelper$colorChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.colorChangeListener = localWallpaperHelper$colorChangeListener$1;
        Object systemService = context.getSystemService(LauncherMessenger.KEY_WALLPAPER);
        WallpaperManager wallpaperManager = systemService instanceof WallpaperManager ? (WallpaperManager) systemService : null;
        this.mWallpaperManager = wallpaperManager;
        if (wallpaperManager != null) {
            wallpaperManager.addOnColorsChangedListener(localWallpaperHelper$colorChangeListener$1, getMHandler(), -1);
        }
        this.mProductWallpaperFileDir = OplusBaseEnvironment.getOplusProductDirectory() != null ? Bundler$$ExternalSyntheticOutline0.m(OplusBaseEnvironment.getOplusProductDirectory().getAbsolutePath(), WALLPAPER_FILE_DIR) : PRODUCT_PARTITION_WALLPAPER_FILE_DIR;
        this.mCustomWallpaperFileDir = OplusBaseEnvironment.getOplusCustomDirectory() != null ? Bundler$$ExternalSyntheticOutline0.m(OplusBaseEnvironment.getOplusProductDirectory().getAbsolutePath(), WALLPAPER_FILE_DIR) : CUSTOM_PARTITION_WALLPAPER_FILE_DIR;
        this.mIsDeviceStateFold = DeviceStateController.getInstance().isFolding();
        this.keyguardUpdateMonitor = lazy;
        this.wallpaperInfo = new LocalKeyguardWallpaperInfo();
    }

    public static final void access$handleFoldWallpaperChange(LocalWallpaperHelper localWallpaperHelper) {
        boolean zIsFolding = DeviceStateController.getInstance().isFolding();
        OlockStateUtil$$ExternalSyntheticOutline0.m("handleFoldWallpaperChange, isDeviceStateFold : ", " , mIsDeviceStateFold : ", TAG, zIsFolding, localWallpaperHelper.mIsDeviceStateFold);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldRemapDisabled() && zIsFolding) {
            return;
        }
        localWallpaperHelper.mHasCallWallpaperChange.set(true);
        if (localWallpaperHelper.mIsDeviceStateFold != zIsFolding) {
            localWallpaperHelper.mIsDeviceStateFold = zIsFolding;
            if ((zIsFolding && Intrinsics.areEqual(localWallpaperHelper.displayCacheLive.get(34), Boolean.TRUE)) || (!zIsFolding && Intrinsics.areEqual(localWallpaperHelper.displayCacheLive.get(18), Boolean.TRUE))) {
                LocalWallpaperHelper$handleFoldWallpaperChange$1 localWallpaperHelper$handleFoldWallpaperChange$1 = new LocalWallpaperHelper$handleFoldWallpaperChange$1();
                localWallpaperHelper$handleFoldWallpaperChange$1.this$0 = localWallpaperHelper;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThreadAtFront(localWallpaperHelper$handleFoldWallpaperChange$1);
                return;
            }
        }
        localWallpaperHelper.updateAndSetWallpaper();
    }

    @SuppressLint({"WrongConstant"})
    private final Bitmap getBuiltInDrawableFromWps() {
        Drawable builtInDrawable;
        int i = 2;
        if (getWallpaperFlag() == 2 && OplusMultiUserManager.getInstance().isMultiSystemUserId(KeyguardUpdateMonitor.getCurrentUser())) {
            i = 1;
        }
        boolean z = this.mForceUpdate;
        WallpaperManager wallpaperManager = this.mWallpaperManager;
        if (z) {
            builtInDrawable = wallpaperManager != null ? wallpaperManager.getBuiltInDrawable(131072 | i) : null;
            this.mForceUpdate = false;
        } else {
            builtInDrawable = wallpaperManager != null ? wallpaperManager.getBuiltInDrawable(i) : null;
        }
        if (!(builtInDrawable instanceof BitmapDrawable)) {
            return null;
        }
        KgdLogUtil.i(TAG, "getBuiltInDrawableFromWps success");
        return ((BitmapDrawable) builtInDrawable).getBitmap();
    }

    private final int getWallpaperFlag() {
        if (isNotNeedSeparateWallpaperDevice()) {
            return 2;
        }
        FeatureOption.INSTANCE.getClass();
        return (FeatureOption.isFoldRemapDisabled() || !DeviceStateController.getInstance().isFolding()) ? 18 : 34;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0128 A[Catch: Exception -> 0x0124, TryCatch #10 {Exception -> 0x0124, blocks: (B:59:0x0120, B:63:0x0128, B:65:0x012d), top: B:76:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012d A[Catch: Exception -> 0x0124, TRY_LEAVE, TryCatch #10 {Exception -> 0x0124, blocks: (B:59:0x0120, B:63:0x0128, B:65:0x012d), top: B:76:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getWallpaperResource(java.lang.String r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.LocalWallpaperHelper.getWallpaperResource(java.lang.String):java.lang.String");
    }

    public static boolean isNotNeedSeparateWallpaperDevice() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isFoldDevice()) {
            return true;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        return !KeyguardFeatureOption.isSupportSeparateWallpaper();
    }

    public static void traversWallpaperFile(File file, HashMap map) {
        int iLastIndexOf$default;
        if (!file.exists()) {
            KgdLogUtil.i(TAG, "traversWallpaperFile target not exist");
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            KgdLogUtil.i(TAG, "traversWallpaperFile target is empty");
            return;
        }
        Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
        while (it.hasNext()) {
            File file2 = (File) it.next();
            String name = file2.getName();
            if (!TextUtils.isEmpty(name) && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(name, '.')) > -1 && iLastIndexOf$default < name.length()) {
                name = name.substring(0, iLastIndexOf$default);
            }
            map.put(name, file2.getAbsolutePath());
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public Bitmap copyWallpaperBitmapSafely() {
        Bitmap bitmapCopy;
        Bitmap bitmapOrNull;
        synchronized (this.wallpaperLock) {
            Drawable wallpaper = getWallpaper();
            bitmapCopy = null;
            if (wallpaper != null && (bitmapOrNull = DrawableKt.toBitmapOrNull(wallpaper, wallpaper.getIntrinsicWidth(), wallpaper.getIntrinsicHeight(), null)) != null) {
                if (bitmapOrNull.isRecycled()) {
                    bitmapOrNull = null;
                }
                if (bitmapOrNull != null) {
                    Bitmap.Config config = bitmapOrNull.getConfig();
                    config.getClass();
                    bitmapCopy = bitmapOrNull.copy(config, bitmapOrNull.isMutable());
                }
            }
        }
        return bitmapCopy;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public void disable(BaseWallpaperHelper baseWallpaperHelper) {
        super.disable(baseWallpaperHelper);
        KgdLogUtil.i(TAG, "disable");
        this.mDisable = true;
        this.defaultWallpaperState = null;
        unregisterFoldStateListener();
        this.mOplusLockScreenWallpaperController.setLiveWallpaper(false);
        this.mOplusLockScreenWallpaperController.setSystemLiveWallpaper(false);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public void enable(BaseWallpaperHelper baseWallpaperHelper) {
        super.enable(baseWallpaperHelper);
        KgdLogUtil.i(TAG, "enable");
        if (this.isFirstEnable) {
            this.isFirstEnable = false;
            updateAndSetWallpaper();
        } else {
            KgdLogUtil.i(TAG, "postUpdateNotSetWallpaper start");
            this.mIsSetWallpaper = false;
            setDisplayCacheAndUpdateWallpaperState();
        }
        this.mDisable = false;
        if (DeviceStateController.getInstance().getState() != -1) {
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportSeparateWallpaper()) {
                DeviceStateController.getInstance().addCallback(this.foldStateListener);
                KgdLogUtil.i(TAG, "registerFoldStateListener, wait fold state ready");
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public Drawable getWallpaper() {
        WallpaperManager wallpaperManager;
        int wallpaperFlag = getWallpaperFlag();
        synchronized (this) {
            WallpaperManager wallpaperManager2 = this.mWallpaperManager;
            BitmapDrawable bitmapDrawable = null;
            if (wallpaperManager2 == null || !wallpaperManager2.isWallpaperSupported()) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
                KeyguardUtils.Companion companion = KeyguardUtils.Companion;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(companion.getRealScreenWidth(), companion.getRealScreenHeight(), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.eraseColor(Color.parseColor("#000000"));
                HashMap<Integer, Boolean> map = this.displayCacheLive;
                Integer numValueOf = Integer.valueOf(wallpaperFlag);
                Boolean bool = Boolean.FALSE;
                map.put(numValueOf, bool);
                this.displayCacheSystemLive.put(Integer.valueOf(wallpaperFlag), bool);
                this.displayCacheThirdPartyOneshot.put(Integer.valueOf(wallpaperFlag), bool);
                KgdLogUtil.i(TAG, "is SuperPowerSaveMode wallpaper, bitmap: " + bitmapCreateBitmap);
                return new BitmapDrawable(this.mContext.getResources(), bitmapCreateBitmap);
            }
            OplusWallpaperAnimControllerImpl.Companion.CheckStates checkStatesIsLiveWallpaperShownForLockScreen = isLiveWallpaperShownForLockScreen(wallpaperFlag);
            KgdLogUtil.i(TAG, "is live wallpaper=" + checkStatesIsLiveWallpaperShownForLockScreen + ",wallpaperFlag=" + wallpaperFlag + ",isAutoPlaySwitchOn=" + ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn());
            if (checkStatesIsLiveWallpaperShownForLockScreen.isLiveWallpaper) {
                this.displayCacheLive.put(Integer.valueOf(wallpaperFlag), Boolean.TRUE);
                this.displayCacheSystemLive.put(Integer.valueOf(wallpaperFlag), Boolean.valueOf(checkStatesIsLiveWallpaperShownForLockScreen.isSystemLiveWallpaper));
                this.displayCacheThirdPartyOneshot.put(Integer.valueOf(wallpaperFlag), Boolean.valueOf(checkStatesIsLiveWallpaperShownForLockScreen.isThirdPartyOneshot));
                return null;
            }
            if (((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn()) {
                FeatureOption.INSTANCE.getClass();
                int i = FeatureOption.isTablet() ? wallpaperFlag | 64 : wallpaperFlag;
                try {
                    wallpaperManager = this.mWallpaperManager;
                } catch (Exception e) {
                    KgdLogUtil.w(TAG, "loadWallpaperDrawable default wallpaper failed: " + e.getMessage());
                }
                Bitmap bitmapAsUser = wallpaperManager != null ? wallpaperManager.getBitmapAsUser(KeyguardUpdateMonitor.getCurrentUser(), false, i, true) : null;
                if (bitmapAsUser != null) {
                    HashMap<Integer, Boolean> map2 = this.displayCacheLive;
                    Integer numValueOf2 = Integer.valueOf(wallpaperFlag);
                    Boolean bool2 = Boolean.FALSE;
                    map2.put(numValueOf2, bool2);
                    this.displayCacheSystemLive.put(Integer.valueOf(wallpaperFlag), bool2);
                    this.displayCacheThirdPartyOneshot.put(Integer.valueOf(wallpaperFlag), bool2);
                    bitmapDrawable = new BitmapDrawable(this.mContext.getResources(), bitmapAsUser);
                }
                return bitmapDrawable;
            }
            Drawable drawableLoadWallpaperFromWps = loadWallpaperFromWps(wallpaperFlag);
            if (drawableLoadWallpaperFromWps != null) {
                HashMap<Integer, Boolean> map3 = this.displayCacheLive;
                Integer numValueOf3 = Integer.valueOf(wallpaperFlag);
                Boolean bool3 = Boolean.FALSE;
                map3.put(numValueOf3, bool3);
                this.displayCacheSystemLive.put(Integer.valueOf(wallpaperFlag), bool3);
                this.displayCacheThirdPartyOneshot.put(Integer.valueOf(wallpaperFlag), bool3);
                KgdLogUtil.i(TAG, "loadWallpaperDrawable return wps cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return drawableLoadWallpaperFromWps;
            }
            HashMap<Integer, Boolean> map4 = this.displayCacheLive;
            Integer numValueOf4 = Integer.valueOf(wallpaperFlag);
            Boolean bool4 = Boolean.FALSE;
            map4.put(numValueOf4, bool4);
            this.displayCacheSystemLive.put(Integer.valueOf(wallpaperFlag), bool4);
            Bitmap builtInDrawableFromWps = getBuiltInDrawableFromWps();
            if (builtInDrawableFromWps == null) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "LocalWallpaperHelper-->loadWallpaperDrawable from WS is null, need load from project");
                }
                String wallpaperResource = getWallpaperResource();
                if (TextUtils.isEmpty(wallpaperResource)) {
                    builtInDrawableFromWps = null;
                } else {
                    KeyguardVFXController$$ExternalSyntheticOutline0.m("getWallpaperFromProject path ", wallpaperResource, TAG);
                    try {
                        builtInDrawableFromWps = BitmapFactory.decodeFile(wallpaperResource, options);
                    } catch (Exception e2) {
                        KgdLogUtil.w(TAG, "getWallpaperFromProject e:" + e2);
                    }
                }
                return bitmapDrawable;
            }
            if (builtInDrawableFromWps != null) {
                bitmapDrawable = new BitmapDrawable(this.mContext.getResources(), builtInDrawableFromWps);
                KgdLogUtil.i(TAG, "loadWallpaperDrawable success w:" + bitmapDrawable.getIntrinsicWidth() + ",h:" + bitmapDrawable.getIntrinsicHeight() + ",cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            return bitmapDrawable;
        }
    }

    public final boolean isDefaultStaticWallpaper() {
        DefaultWallpaperState defaultWallpaperState = this.defaultWallpaperState;
        return defaultWallpaperState != null && defaultWallpaperState.getUserId() == KeyguardUpdateMonitor.getCurrentUser() && defaultWallpaperState.getWhich() == getWallpaperFlag() && defaultWallpaperState.isDefault;
    }

    public final OplusWallpaperAnimControllerImpl.Companion.CheckStates isLiveWallpaperShownForLockScreen(int i) {
        if (isNotNeedSeparateWallpaperDevice()) {
            return OplusWallpaperAnimControllerImpl.Companion.isLiveWallpaperShowForLockScreen(this.mContext);
        }
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        WallpaperManager wallpaperManager = this.mWallpaperManager;
        boolean z = wallpaperManager != null && wallpaperManager.getWallpaperIdForUser(i | 2, currentUser) == -1;
        boolean z2 = !z;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isLiveWallpaperShownForLockScreen lockWallpaperEnable=", "LocalWallpaperHelper-->", "SystemUi--Keyguard", z2);
        }
        int i2 = 34;
        if (z) {
            i2 = i == 34 ? 32 : 16;
        } else if (i != 34) {
            i2 = 18;
        }
        WallpaperInfo wallpaperInfo = OplusWallpaperManager.getWallpaperInfo(currentUser, i2);
        if (wallpaperInfo == null) {
            return new OplusWallpaperAnimControllerImpl.Companion.CheckStates(false, false, false);
        }
        OplusWallpaperAnimControllerImpl.Companion companion = OplusWallpaperAnimControllerImpl.Companion;
        boolean zIsUsingThirdPartyOneshotService = companion.isUsingThirdPartyOneshotService(wallpaperInfo);
        return (Intrinsics.areEqual(wallpaperInfo.getPackageName(), OplusWallpaperAnimControllerImpl.LIVEPICKER_PKG_NAME) || companion.isWorkShopSystemLiveWallpaper(wallpaperInfo)) ? new OplusWallpaperAnimControllerImpl.Companion.CheckStates(true, true, zIsUsingThirdPartyOneshotService) : new OplusWallpaperAnimControllerImpl.Companion.CheckStates(true, false, zIsUsingThirdPartyOneshotService);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable loadWallpaperFromWps(int r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.LocalWallpaperHelper.loadWallpaperFromWps(int):android.graphics.drawable.Drawable");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDisplayCache() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.LocalWallpaperHelper.setDisplayCache():void");
    }

    public final synchronized void setDisplayCacheAndUpdateWallpaperState() {
        setDisplayCache();
        this.mHasCallWallpaperChange.set(false);
        updateWallPaperState();
    }

    public final void setIsSetWallpaper(boolean z) {
        this.mIsSetWallpaper = z;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final int type() {
        return 0;
    }

    public final void unregisterFoldStateListener() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportSeparateWallpaper()) {
                DeviceStateController.getInstance().removeCallback(this.foldStateListener);
            }
        }
    }

    public final void updateAndSetWallpaper() {
        this.mIsSetWallpaper = true;
        setDisplayCacheAndUpdateWallpaperState();
    }

    public final void updateWallPaperState() {
        int wallpaperFlag = getWallpaperFlag();
        Boolean bool = this.displayCacheLive.get(Integer.valueOf(wallpaperFlag));
        Boolean bool2 = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(bool, bool2);
        this.mOplusLockScreenWallpaperController.setLiveWallpaper(zAreEqual);
        this.mOplusLockScreenWallpaperController.setSystemLiveWallpaper(Intrinsics.areEqual(this.displayCacheSystemLive.get(Integer.valueOf(wallpaperFlag)), bool2));
        OplusLockScreenWallpaperController.Companion.setThirdPartyOneshotService(Intrinsics.areEqual(this.displayCacheThirdPartyOneshot.get(Integer.valueOf(wallpaperFlag)), bool2));
        this.liveForWallpaper = zAreEqual;
        KgdLogUtil.i(TAG, "setIsLive isLiveWallpaper=" + zAreEqual + ", wallpaperFlag=" + wallpaperFlag);
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("updateWallpaperResult-mIsSetWallpaper=", TAG, this.mIsSetWallpaper);
        if (this.mIsSetWallpaper) {
            onWallpaperChange(0);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public LocalKeyguardWallpaperInfo getWallpaperInfo() {
        return this.wallpaperInfo;
    }

    private final String getWallpaperResource() {
        if (new File(this.mCustomWallpaperFileDir, WALLPAPER_XML_FILE).exists()) {
            return getWallpaperResource(this.mCustomWallpaperFileDir);
        }
        if (new File(this.mProductWallpaperFileDir, WALLPAPER_XML_FILE).exists()) {
            return getWallpaperResource(this.mProductWallpaperFileDir);
        }
        KgdLogUtil.i(TAG, "parseWallpaperFile no wallpaper file exist");
        return null;
    }
}
