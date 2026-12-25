package com.oplus.systemui.keyguard.data.personalise;

import android.content.ContentProvider;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusSystemUiCrashAvoidDependencyEx;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.application.ContentProviderContextAvailableCallback;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserFileManager;
import com.android.wm.shell.transition.Transitions;
import com.google.gson.GsonBuilder;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.config.BaseUiStyleConfig;
import com.oplus.keyguard.config.BaseUiStyleConfigTypeAdapter;
import com.oplus.keyguard.config.ClockStyleConfig;
import com.oplus.keyguard.config.ClockStyleConfigTypeAdapter;
import com.oplus.keyguard.config.ConfigKt;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.keyguard.config.KeyguardStyleConfigTypeAdapter;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.avoidcrash.StyleWidgetRemoveCrashAvoid;
import com.oplus.systemui.keyguard.data.personalise.observer.ClockDirectionObserver;
import com.oplus.systemui.keyguard.data.personalise.observer.LockScreenWallpaperColorObserver;
import com.oplus.systemui.keyguard.data.personalise.observer.LunarSwitchObserver;
import com.oplus.systemui.keyguard.data.personalise.observer.PersonalityDataSettingsObserver;
import com.oplus.systemui.keyguard.data.personalise.observer.PersonalityDataSettingsSecondaryDislayObserver;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.util.SettingsStyleDataUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.BrandUtils;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PersonalityDataProvider extends ContentProvider implements ContentProviderContextInitializer {
    private static final String AI_UNIT_CORE_WALLPAPER_KEY = "aiUnitCoreWallpaper";
    private static final int CALL_FAIL = -1;
    private static final String CALL_RESULT_KEY = "result";
    private static final int CALL_SUCCESS = 1;
    private static final String CUR_SCREEN_STATE_KEY = "curScreenState";
    public static final Companion Companion = new Companion();
    private static final String DEEP_SCENERY_IMAGE_NAME = "deep_scenery_image";
    private static final String DEEP_SCENERY_IMAGE_NAME_SECONDARY_DISPLAY = "deep_scenery_image_secondaryDisplay";
    private static final String DISPLAY_ID_KEY = "displayId";
    private static final String GET_PERSONALITY_DATA = "getPersonalityData";
    private static final String INSTANT_ENGIN_PKG_NAME = "com.nearme.instant.platform";
    private static final int INVALID_VALUE = -1;
    private static final String ISHORIZONTAL_SHOW_DETH_ID_KEY = "isHorizontalShowDepth";
    private static final String ISVERTICAL_SHOW_DEPTH_KEY = "isVerticalShowDepth";
    private static final String IS_HANDLE_SUB_USER_CALL = "isHandleSubUserCall";
    private static final String IS_VIDEO_DEPTH_ON = "isVideoDepthOn";
    private static final String KEYGUARD_SAFE_PERMISSION = "com.oplus.permission.safe.KEYGUARD";
    private static final String LAND_MATERIAL_IMAGE_NAME = "land_material_image";
    private static final String LAND_MATERIAL_IMAGE_NAME_SECONDARY_DISPLAY = "land_material_image_secondaryDisplay";
    private static final String LAND_MATERIAL_WALLPAPER_KEY = "landStickyUri";
    private static final String LIVE_CLOCK_TYPE = "liveClockType";
    private static final String LOCK_WALLPAPER_MATRIX_KEY = "lockWallpaperMatrix";
    private static final String MATERIAL_BITMAP_SCALABLE = "materialScalable";
    private static final String MATERIAL_IMAGE_NAME = "material_image";
    private static final String MATERIAL_IMAGE_NAME_SECONDARY_DISPLAY = "material_image_secondaryDisplay";
    private static final String MATERIAL_WALLPAPER_KEY = "stickyUri";
    private static final String OTHER_LOCK_WALLPAPER_MATRIX_KEY = "otherLockWallpaperMatrix";
    private static final String OTHER_WALLPAPER_COLOR_INFO_KEY = "otherWallpaperColorInfo";
    public static final String OTHER_WALLPAPER_THUMBNAIL_IMAGE_KEY = "otherLockWallpaper";
    public static final String OTHER_WALLPAPER_THUMBNAIL_IMAGE_NAME = "other_wallpaper_thumb_image.png";
    public static final String OTHER_WALLPAPER_THUMBNAIL_IMAGE_RAW_KEY = "otherLockWallpaperRaw";
    public static final String OTHER_WALLPAPER_THUMBNAIL_SETTINGS_KEY = "systemui_other_lockWallpaper";
    private static final String PERSONALITY_DATA_KEY = "personality_data";
    private static final String PICTORIAL_SWITCH_ON = "lehua_switch_on";
    private static final int PRIMARY_DISPLAY = 0;
    private static final String REMOVE_DEPTH_SCENERY = "removeDepthScenery";
    private static final String SAVE_PERSONALITY_DATA = "savePersonalityData";
    private static final String SAVE_PERSONALITY_DATA_TO_FILE = "savePersonalityDataToFile";
    private static final int SECONDARY_DISPLAY = 1;
    private static final String SECONDARY_DISPLAY_PERSONALITY_DATA_KEY = "secondary_display_personality_data";
    private static final int STREAM_BUFF_SIZE = 1024;
    private static final String STYLE_DATA_KEY = "styleData";
    private static final int SUPPORTED_WIDGET = 1;
    private static int SYSTEM_FOLDING_MODE_CLOSE = 0;
    private static String SYSTEM_FOLDING_MODE_KEYS = "oplus_system_folding_mode";
    private static final String TAG = "PersonaliseDataProvider";
    private static final int UNKNOWN_SUPPORTED_STATE = 0;
    private static final int UNSUPPORTED_WIDGET = -1;
    private static final String USER_ID_KEY = "userId";
    private static final String WALLPAPER_COLOR_COLOR_SEED = "wallpaperColorSeed";
    private static final String WALLPAPER_COLOR_DARK = "wallpaperColorDark";
    private static final String WALLPAPER_COLOR_INFO_KEY = "wallpaperColorInfo";
    private static final String WALLPAPER_COLOR_LIGHT = "wallpaperColorLight";
    private static final String WALLPAPER_IS_BLUR_OR_FILTERED_KEY = "isBlurOrFiltered";
    private static final String WALLPAPER_IS_DARK = "isWallpaperDark";
    public static final String WALLPAPER_THUMBNAIL_IMAGE_KEY = "lockWallpaper";
    public static final String WALLPAPER_THUMBNAIL_IMAGE_NAME = "wallpaper_thumb_image.png";
    public static final String WALLPAPER_THUMBNAIL_IMAGE_NAME_SECONDARY_DISPLAY = "wallpaper_thumb_image_secondaryDisplay.png";
    public static final String WALLPAPER_THUMBNAIL_IMAGE_RAW_KEY = "lockWallpaperRaw";
    public static final String WALLPAPER_THUMBNAIL_SETTINGS_KEY = "systemui_lockWallpaper";
    private ContentProviderContextAvailableCallback contextAvailableCallback;
    public Lazy oplusLockScreenWallpaperController;
    public Lazy userFileManagerImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void clearDeepSceneryImageFile(Context context, int i) {
            Object objM10817constructorimpl;
            Object objM10817constructorimpl2;
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "clearDeepSceneryImageFile userId=", PersonalityDataProvider.TAG);
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(new File(getDeepSceneryImagePath(context, i, 0)).delete()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear deep scenery image err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl);
            }
            try {
                objM10817constructorimpl2 = Result.m10817constructorimpl(Boolean.valueOf(new File(getDeepSceneryImagePath(context, i, 1)).delete()));
            } catch (Throwable th2) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl2 != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear secondary display deep scenery image err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl2);
            }
        }

        public final void clearLandMaterialImageFile(Context context, int i) {
            Object objM10817constructorimpl;
            Object objM10817constructorimpl2;
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "clearLandMaterialImageFile userId=", PersonalityDataProvider.TAG);
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(new File(getLandMaterialImagePath(context, i, 0)).delete()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear land material image err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl);
            }
            try {
                objM10817constructorimpl2 = Result.m10817constructorimpl(Boolean.valueOf(new File(getLandMaterialImagePath(context, i, 1)).delete()));
            } catch (Throwable th2) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl2 != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear secondary display land material image err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl2);
            }
        }

        public final void clearLegacyLockscreenWallpaperPreviewFile(int i, Context context) {
            Object objM10817constructorimpl;
            Object objM10817constructorimpl2;
            Object objM10817constructorimpl3;
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "clearLegacyLockscreenWallpaperPreviewFile userId=", PersonalityDataProvider.TAG);
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(new File(getLockscreenWallpaperPreviewSavePath(context, i, 0)).delete()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear legacy lockscreen wallpaper preview err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl);
            }
            try {
                objM10817constructorimpl2 = Result.m10817constructorimpl(Boolean.valueOf(new File(getLockscreenWallpaperPreviewSavePath(context, i, 1)).delete()));
            } catch (Throwable th2) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl2 != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear legacy secondary display lockscreen wallpaper preview err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl2);
            }
            try {
                objM10817constructorimpl3 = Result.m10817constructorimpl(Boolean.valueOf(new File(getOtherLockscreenWallpaperPreviewSavePath(context, i)).delete()));
            } catch (Throwable th3) {
                objM10817constructorimpl3 = Result.m10817constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable thM10818exceptionOrNullimpl3 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl3);
            if (thM10818exceptionOrNullimpl3 != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear legacy other lockscreen wallpaper preview err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl3);
            }
        }

        public final void clearMaterialImageFile(Context context, int i) {
            Object objM10817constructorimpl;
            Object objM10817constructorimpl2;
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "clearMaterialImageFile userId=", PersonalityDataProvider.TAG);
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(new File(getMaterialImagePath(context, i, 0)).delete()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear material image err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl);
            }
            try {
                objM10817constructorimpl2 = Result.m10817constructorimpl(Boolean.valueOf(new File(getMaterialImagePath(context, i, 1)).delete()));
            } catch (Throwable th2) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl2 != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear secondary display material image err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl2);
            }
        }

        public final void clearOplusLockscreenWallpaperPreviewFile(Context context, int i) {
            Object objM10817constructorimpl;
            Object objM10817constructorimpl2;
            Object objM10817constructorimpl3;
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "clearOplusLockscreenWallpaperPreviewFile userId=", PersonalityDataProvider.TAG);
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(new File(getOplusLockscreenWallpaperPreviewSavePath(i, 0)).delete()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear lockscreen wallpaper preview err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl);
            }
            try {
                objM10817constructorimpl2 = Result.m10817constructorimpl(Boolean.valueOf(new File(getOplusLockscreenWallpaperPreviewSavePath(i, 1)).delete()));
            } catch (Throwable th2) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl2 != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear secondary display lockscreen wallpaper preview err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl2);
            }
            try {
                objM10817constructorimpl3 = Result.m10817constructorimpl(Boolean.valueOf(new File(getOplusOtherLockscreenWallpaperPreviewSavePath(i)).delete()));
            } catch (Throwable th3) {
                objM10817constructorimpl3 = Result.m10817constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable thM10818exceptionOrNullimpl3 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl3);
            if (thM10818exceptionOrNullimpl3 != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clear other lockscreen wallpaper preview err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl3);
            }
            clearLegacyLockscreenWallpaperPreviewFile(i, context);
        }

        public final String getDeepSceneryImagePath(Context context, int i, int i2) {
            return i2 == 1 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/deep_scenery_image_secondaryDisplay") : ListPopupWindow$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/deep_scenery_image");
        }

        public final String getLandMaterialImagePath(Context context, int i, int i2) {
            return i2 == 1 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/land_material_image_secondaryDisplay") : ListPopupWindow$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/land_material_image");
        }

        public final String getLockscreenWallpaperPreviewSavePath(Context context, int i, int i2) {
            if (i2 == 1) {
                return context.getFilesDir().getPath() + File.separator + i + "_wallpaper_thumb_image_secondaryDisplay.png";
            }
            return context.getFilesDir().getPath() + File.separator + i + "_wallpaper_thumb_image.png";
        }

        public final String getMaterialImagePath(Context context, int i, int i2) {
            return i2 == 1 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/material_image_secondaryDisplay") : ListPopupWindow$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/material_image");
        }

        public final String getOplusLockscreenWallpaperPreviewSavePath(int i, int i2) {
            return i2 == 1 ? ActionsConstraints$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/", "_wallpaper_thumb_image_secondaryDisplay.png") : ActionsConstraints$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/", "_wallpaper_thumb_image.png");
        }

        public final String getOplusOtherLockscreenWallpaperPreviewSavePath(int i) {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "/data/oplus/os/", "_other_wallpaper_thumb_image.png");
        }

        public final String getOtherLockscreenWallpaperPreviewSavePath(Context context, int i) {
            return context.getFilesDir().getPath() + File.separator + i + "_other_wallpaper_thumb_image.png";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider$saveWallpaperThumbImage$6, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ int $displayId;
        public /* synthetic */ String $wallpaperThumbImagePath;

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            String str = this.$wallpaperThumbImagePath;
            Context context = this.$context;
            int i = this.$displayId;
            try {
                OplusLockscreenWallpaperDimmingHelper oplusLockscreenWallpaperDimmingHelper = OplusLockscreenWallpaperDimmingHelper.INSTANCE;
                Context applicationContext = context.getApplicationContext();
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                oplusLockscreenWallpaperDimmingHelper.refreshDimmingSnapshotFromThumbPath(str, applicationContext, z);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("saveWallpaperThumbImage refreshDimmingSnapshot err=", PersonalityDataProvider.TAG, thM10818exceptionOrNullimpl);
            }
        }
    }

    private final Bundle createFailureBundle() {
        return CommunalWidgetHost$$ExternalSyntheticOutline0.m(-1, "result");
    }

    private final KeyguardStyleConfig deleteStyleWidgetConfigIfNeed(Context context, KeyguardStyleConfig keyguardStyleConfig) throws PackageManager.NameNotFoundException {
        boolean zHasPackage;
        Object objM10817constructorimpl;
        Unit unit = null;
        if (keyguardStyleConfig == null || context == null) {
            return null;
        }
        String widgetStyleConfig = keyguardStyleConfig.getWidgetStyleConfig();
        if (widgetStyleConfig != null && widgetStyleConfig.length() != 0) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion()) {
                BrandUtils.INSTANCE.getClass();
                if (BrandUtils.isOneplus) {
                    KgdLogUtil.i(TAG, "check widget support state");
                    try {
                        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://com.nearme.instant.setting"));
                        KgdLogUtil.i(TAG, "check widget clientObject:" + contentProviderClientAcquireUnstableContentProviderClient);
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            try {
                                Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("isRegionAllowed", null, null);
                                zHasPackage = bundleCall != null ? bundleCall.getBoolean("result", false) : false;
                                KgdLogUtil.i(TAG, "check widget bundle:" + bundleCall + ", isRegionAllowed:" + zHasPackage);
                                AutoCloseableKt.closeFinally(contentProviderClientAcquireUnstableContentProviderClient, null);
                                unit = Unit.INSTANCE;
                            } finally {
                            }
                        }
                        objM10817constructorimpl = Result.m10817constructorimpl(unit);
                    } catch (Throwable th) {
                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
                        KgdLogUtil.i(TAG, "check widget support state fail ");
                    }
                } else {
                    zHasPackage = KeyguardUtils.Companion.hasPackage(context, "com.nearme.instant.platform");
                }
                if (zHasPackage) {
                    return keyguardStyleConfig;
                }
                KgdLogUtil.i(TAG, "delete style widget config");
                return KeyguardStyleConfig.copy$default(keyguardStyleConfig, null, null, "", null, 11, null);
            }
        }
        return keyguardStyleConfig;
    }

    private final void enableStyleWidget() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        StyleWidgetRemoveCrashAvoid.Companion companion = StyleWidgetRemoveCrashAvoid.Companion;
        if (companion.isStyleWidgetDisable(context)) {
            companion.setStyleWidgetDisableState(context, false);
            ((OplusSystemUiCrashAvoidDependencyEx) DependencyEx.sDependency.getDependency(OplusSystemUiCrashAvoidDependencyEx.class)).getSysUiCrashHandler().clear(context, -1L);
            KgdLogUtil.i(TAG, "enable style widget");
        }
    }

    private final Pair<String, String> extractWallpaperColorInfo(JSONObject jSONObject, int i, String str) {
        ClockStyleConfig clockStyleConfig;
        WallpaperColorInfo wallpaperColorInfo;
        JSONObject jSONObject2 = jSONObject.has(OTHER_WALLPAPER_COLOR_INFO_KEY) ? jSONObject.getJSONObject(OTHER_WALLPAPER_COLOR_INFO_KEY) : null;
        JSONObject jSONObject3 = jSONObject.has(WALLPAPER_COLOR_INFO_KEY) ? jSONObject.getJSONObject(WALLPAPER_COLOR_INFO_KEY) : null;
        KgdLogUtil.e(TAG, "extractWallpaperColorInfo: originOtherWallpaperColorInfo = " + jSONObject2 + " originWallpaperColorInfo = " + jSONObject3);
        KeyguardStyleConfig keyguardStyleConfig = (KeyguardStyleConfig) ConfigKt.fromJsonString(KeyguardStyleConfig.class, str, new PersonalityDataProvider$$ExternalSyntheticLambda0(0));
        if (keyguardStyleConfig == null || (clockStyleConfig = (ClockStyleConfig) ConfigKt.fromJsonString(ClockStyleConfig.class, keyguardStyleConfig.getClockStyleConfig(), new PersonalityDataProvider$$ExternalSyntheticLambda0(6))) == null) {
            clockStyleConfig = new ClockStyleConfig(0, null, 0, 0, 0, 0, 0, 0, null, 0, Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY, null);
        }
        WallpaperColorInfo wallpaperColorInfo2 = new WallpaperColorInfo(clockStyleConfig.getPrimaryColor(), clockStyleConfig.getDarkWallpaperColor(), clockStyleConfig.getLightWallpaperColor(), Integer.MIN_VALUE);
        if (jSONObject2 != null) {
            int iOptInt = jSONObject2.optInt(WALLPAPER_COLOR_DARK, clockStyleConfig.getPrimaryColor());
            int iOptInt2 = jSONObject2.optInt(WALLPAPER_COLOR_LIGHT, clockStyleConfig.getPrimaryColor());
            wallpaperColorInfo = new WallpaperColorInfo(jSONObject2.optBoolean(WALLPAPER_IS_DARK, true) ? iOptInt2 : iOptInt, iOptInt, iOptInt2, jSONObject2.optInt(WALLPAPER_COLOR_COLOR_SEED, Integer.MIN_VALUE));
        } else {
            wallpaperColorInfo = wallpaperColorInfo2;
        }
        String jsonString = ConfigKt.toJsonString(wallpaperColorInfo, new PersonalityDataProvider$$ExternalSyntheticLambda0(7));
        if (jsonString == null) {
            jsonString = "";
        }
        if (jSONObject3 != null) {
            int iOptInt3 = jSONObject3.optInt(WALLPAPER_COLOR_DARK, clockStyleConfig.getPrimaryColor());
            int iOptInt4 = jSONObject3.optInt(WALLPAPER_COLOR_LIGHT, clockStyleConfig.getPrimaryColor());
            wallpaperColorInfo2 = new WallpaperColorInfo(jSONObject3.optBoolean(WALLPAPER_IS_DARK, true) ? iOptInt4 : iOptInt3, iOptInt3, iOptInt4, jSONObject3.optInt(WALLPAPER_COLOR_COLOR_SEED, Integer.MIN_VALUE));
        }
        String jsonString2 = ConfigKt.toJsonString(wallpaperColorInfo2, new PersonalityDataProvider$$ExternalSyntheticLambda0(8));
        String str2 = jsonString2 != null ? jsonString2 : "";
        return i == 1 ? new Pair<>(jsonString, str2) : new Pair<>(str2, jsonString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit extractWallpaperColorInfo$lambda$23(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), KeyguardStyleConfig.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit extractWallpaperColorInfo$lambda$25$lambda$24(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new ClockStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), ClockStyleConfig.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit extractWallpaperColorInfo$lambda$27(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new WallpaperColorInfoTypeAdapter(), WallpaperColorInfo.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit extractWallpaperColorInfo$lambda$29(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new WallpaperColorInfoTypeAdapter(), WallpaperColorInfo.class);
        return Unit.INSTANCE;
    }

    private final int getDisplayId(Context context) {
        return isFoldDeviceFolding(context) ? 1 : 0;
    }

    private final Bundle getPersonalityData(Context context, Bundle bundle) {
        return FlowControlConfig$$ExternalSyntheticOutline0.m(PERSONALITY_DATA_KEY, SettingsStyleDataUtil.loadStyleDataFile((UserFileManager) getUserFileManagerImpl().get(), (bundle != null ? bundle.getInt(SECONDARY_DISPLAY_PERSONALITY_DATA_KEY, 0) : 0) != 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getStyleData(java.lang.String r7, com.oplus.keyguard.config.KeyguardStyleConfig r8) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider.getStyleData(java.lang.String, com.oplus.keyguard.config.KeyguardStyleConfig):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStyleData$lambda$35$lambda$34(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStyleData$lambda$40$lambda$39(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit getStyleData$lambda$43$lambda$42(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), KeyguardStyleConfig.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStyleData$lambda$45$lambda$44(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStyleData$lambda$46(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit getStyleData$lambda$48(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), KeyguardStyleConfig.class);
        return Unit.INSTANCE;
    }

    private final Pair<ParcelFileDescriptor, String> getWallpaperThumbImageFD(Context context, String str, String str2) {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        if (str.length() > 0) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(str), "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    parcelFileDescriptorOpenFileDescriptor = null;
                } else if (parcelFileDescriptorOpenFileDescriptor.getFileDescriptor().valid()) {
                    KgdLogUtil.i(TAG, "will save raw image data uri:" + str);
                    return new Pair<>(parcelFileDescriptorOpenFileDescriptor, str);
                }
                objM10817constructorimpl2 = Result.m10817constructorimpl(parcelFileDescriptorOpenFileDescriptor);
            } catch (Throwable th) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("get raw image data fail: ", TAG, thM10818exceptionOrNullimpl);
            }
        }
        if (str2.length() > 0) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = context.getContentResolver().openFileDescriptor(Uri.parse(str2), "r");
                if (parcelFileDescriptorOpenFileDescriptor2 == null) {
                    parcelFileDescriptorOpenFileDescriptor2 = null;
                } else if (parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor().valid()) {
                    KgdLogUtil.i(TAG, "will save image uri:" + str2);
                    return new Pair<>(parcelFileDescriptorOpenFileDescriptor2, str2);
                }
                objM10817constructorimpl = Result.m10817constructorimpl(parcelFileDescriptorOpenFileDescriptor2);
            } catch (Throwable th2) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl2 != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("get image fail: ", TAG, thM10818exceptionOrNullimpl2);
            }
        }
        return new Pair<>(null, null);
    }

    private final Bundle handleMainUserCall(String str, Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("call: context is null for method=", str, TAG);
            return createFailureBundle();
        }
        if (Intrinsics.areEqual(str, SAVE_PERSONALITY_DATA)) {
            return savePersonalityData(context, bundle);
        }
        if (Intrinsics.areEqual(str, SAVE_PERSONALITY_DATA_TO_FILE)) {
            return savePersonalityDataToFile(context, bundle);
        }
        if (Intrinsics.areEqual(str, REMOVE_DEPTH_SCENERY)) {
            return removeDepthScenery(context, bundle);
        }
        if (Intrinsics.areEqual(str, GET_PERSONALITY_DATA)) {
            return getPersonalityData(context, bundle);
        }
        KeyguardVFXController$$ExternalSyntheticOutline0.m("call: Unknown method=", str, TAG);
        return createFailureBundle();
    }

    private final Bundle handleSubUserCall(String str, String str2, Bundle bundle) {
        ContentResolver contentResolver;
        Bundle bundleCall;
        Context context = getContext();
        Context contextCreateContextAsUser = context != null ? context.createContextAsUser(UserHandle.SYSTEM, 0) : null;
        if (bundle != null) {
            bundle.putBoolean(IS_HANDLE_SUB_USER_CALL, true);
        }
        return (contextCreateContextAsUser == null || (contentResolver = contextCreateContextAsUser.getContentResolver()) == null || (bundleCall = contentResolver.call("com.oplus.systemui.keyguard.data.personalise.PersonaliseDataProvider", str, str2, bundle)) == null) ? createFailureBundle() : bundleCall;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void insertSelection(android.content.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            r3 = 0
            if (r5 == 0) goto L1d
            int r0 = r5.length()
            if (r0 <= 0) goto La
            goto Lb
        La:
            r5 = r3
        Lb:
            if (r5 == 0) goto L1d
            com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider$$ExternalSyntheticLambda0
            r1 = 12
            r0.<init>(r1)
            java.lang.Class<com.oplus.keyguard.config.KeyguardStyleConfig> r1 = com.oplus.keyguard.config.KeyguardStyleConfig.class
            com.oplus.keyguard.config.Config r5 = com.oplus.keyguard.config.ConfigKt.fromJsonString(r1, r5, r0)
            com.oplus.keyguard.config.KeyguardStyleConfig r5 = (com.oplus.keyguard.config.KeyguardStyleConfig) r5
            goto L1e
        L1d:
            r5 = r3
        L1e:
            if (r5 == 0) goto L33
            java.lang.String r3 = r5.getBaseUiStyleConfig()
            com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider$$ExternalSyntheticLambda0 r5 = new com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider$$ExternalSyntheticLambda0
            r0 = 13
            r5.<init>(r0)
            java.lang.Class<com.oplus.keyguard.config.BaseUiStyleConfig> r0 = com.oplus.keyguard.config.BaseUiStyleConfig.class
            com.oplus.keyguard.config.Config r3 = com.oplus.keyguard.config.ConfigKt.fromJsonString(r0, r3, r5)
            com.oplus.keyguard.config.BaseUiStyleConfig r3 = (com.oplus.keyguard.config.BaseUiStyleConfig) r3
        L33:
            if (r3 == 0) goto L85
            com.oplus.keyguard.config.AffordanceConfig r5 = r3.getSlotStartAffordanceConfig()
            java.lang.String r0 = "PersonaliseDataProvider"
            if (r5 == 0) goto L5e
            com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$Companion r1 = com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper.Companion
            java.lang.String r2 = r5.getAffordanceId()
            boolean r2 = r1.isDeviceNotSupportFlashlight(r2)
            if (r2 != 0) goto L55
            com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper r1 = r1.getInstance()
            java.lang.String r5 = r5.getAffordanceId()
            r1.insertStartSelection(r4, r5)
            goto L5e
        L55:
            java.lang.String r5 = r5.getAffordanceId()
            java.lang.String r1 = "insertSelection skip unsupported start: "
            com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0.m(r1, r5, r0)
        L5e:
            com.oplus.keyguard.config.AffordanceConfig r3 = r3.getSlotEndAffordanceConfig()
            if (r3 == 0) goto L85
            com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$Companion r5 = com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper.Companion
            java.lang.String r1 = r3.getAffordanceId()
            boolean r1 = r5.isDeviceNotSupportFlashlight(r1)
            if (r1 != 0) goto L7c
            com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper r5 = r5.getInstance()
            java.lang.String r3 = r3.getAffordanceId()
            r5.insertEndSelection(r4, r3)
            return
        L7c:
            java.lang.String r3 = r3.getAffordanceId()
            java.lang.String r4 = "insertSelection skip unsupported end: "
            com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0.m(r4, r3, r0)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider.insertSelection(android.content.Context, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit insertSelection$lambda$54$lambda$53(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), KeyguardStyleConfig.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertSelection$lambda$56$lambda$55(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
        return Unit.INSTANCE;
    }

    private final boolean isFoldDeviceFolding(Context context) {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isFoldDevice() && AbsSettingsValueProxy.Companion.getGlobalIntValue(context, SYSTEM_FOLDING_MODE_KEYS, -1) == SYSTEM_FOLDING_MODE_CLOSE;
    }

    private final Bundle removeDepthScenery(Context context, Bundle bundle) {
        KgdLogUtil.i(TAG, "removeDepthScenery: " + bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("result", 1);
        int i = bundle != null ? bundle.getInt(DISPLAY_ID_KEY, 0) : 0;
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "removeDepthScenery: get origin data for display ", TAG);
        String strLoadStyleDataFile = i == 0 ? SettingsStyleDataUtil.loadStyleDataFile((UserFileManager) getUserFileManagerImpl().get(), false) : SettingsStyleDataUtil.loadStyleDataFile((UserFileManager) getUserFileManagerImpl().get(), true);
        if (strLoadStyleDataFile != null) {
            KgdLogUtil.i(TAG, "removeDepthScenery: parse origin data");
            PersonalityData personalityData = (PersonalityData) ConfigKt.fromJsonString(PersonalityData.class, strLoadStyleDataFile, new PersonalityDataProvider$$ExternalSyntheticLambda0(11));
            if (personalityData != null) {
                OplusLockIconView$$ExternalSyntheticOutline0.m(i, "removeDepthScenery: create new data for display ", TAG);
                String jsonString$default = ConfigKt.toJsonString$default(personalityData.copy((65534 & 1) != 0 ? personalityData.styleData : null, (65534 & 2) != 0 ? personalityData.deepSceneryState : 0, personalityData.materialState, personalityData.landMaterialState, personalityData.lastModifyTime, personalityData.isDefaultConfig, personalityData.isVerticalShowDepth, personalityData.isHorizontalShowDepth, personalityData.curScreenState, personalityData.lockWallpaperMatrix, personalityData.otherLockWallpaperMatrix, personalityData.verticalWallpaperColorInfo, personalityData.horizontalWallpaperColorInfo, personalityData.isBlurOrFiltered, personalityData.isMaterialNeedScalable, personalityData.liveClockType), null, 1, null);
                if (i == 0) {
                    PersonalityDataSettingsObserver.Companion.savePersonalityData(context, jsonString$default, (UserFileManager) getUserFileManagerImpl().get(), null);
                    return bundle2;
                }
                PersonalityDataSettingsSecondaryDislayObserver.Companion.savePersonalityDataSecondaryDisplay(context, jsonString$default, (UserFileManager) getUserFileManagerImpl().get(), null);
                return bundle2;
            }
        }
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeDepthScenery$lambda$2(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new PersonalityDataTypeAdapter(), PersonalityData.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void saveAllData(android.content.Context r39, org.json.JSONObject r40) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider.saveAllData(android.content.Context, org.json.JSONObject):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int saveDeepSceneryImage(android.content.Context r9, java.lang.String r10, int r11, java.lang.Integer r12) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider.saveDeepSceneryImage(android.content.Context, java.lang.String, int, java.lang.Integer):int");
    }

    private final int saveLandMaterialImage(Context context, String str, int i, Integer num) {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        String landMaterialImagePath = Companion.getLandMaterialImagePath(context, num != null ? num.intValue() : SettingsStyleDataUtil.getUserId(), i);
        if (str != null && str.length() != 0) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(str), "r");
                Unit unit = null;
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(landMaterialImagePath);
                            try {
                                long jCopyTo = ByteStreamsKt.copyTo(fileInputStream, fileOutputStream, 1024);
                                KgdLogUtil.i(TAG, "saveLandMaterialImage: bytesCopied=" + jCopyTo);
                                i = jCopyTo > 0 ? 5 : 4;
                                CloseableKt.closeFinally(fileOutputStream, null);
                                CloseableKt.closeFinally(fileInputStream, null);
                                CloseableKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, null);
                                unit = Unit.INSTANCE;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                }
                objM10817constructorimpl2 = Result.m10817constructorimpl(unit);
            } catch (Throwable th) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.e(TAG, "saveLandMaterialImage: Save fail", thM10818exceptionOrNullimpl);
            }
        }
        if (i == 5) {
            File file = new File(landMaterialImagePath);
            file.setExecutable(true, false);
            file.setWritable(true, false);
            file.setReadable(true, false);
        } else {
            try {
                File file2 = new File(landMaterialImagePath);
                if (file2.exists()) {
                    file2.delete();
                }
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl2 != null) {
                KgdLogUtil.e(TAG, "saveLandMaterialImage: Delete fail", thM10818exceptionOrNullimpl2);
            }
        }
        return i;
    }

    private final int saveMaterialImage(Context context, String str, int i, Integer num) {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        String materialImagePath = Companion.getMaterialImagePath(context, num != null ? num.intValue() : SettingsStyleDataUtil.getUserId(), i);
        if (str != null && str.length() != 0) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(str), "r");
                Unit unit = null;
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(materialImagePath);
                            try {
                                long jCopyTo = ByteStreamsKt.copyTo(fileInputStream, fileOutputStream, 1024);
                                KgdLogUtil.i(TAG, "saveMasterialImage: bytesCopied=" + jCopyTo);
                                i = jCopyTo > 0 ? 5 : 4;
                                CloseableKt.closeFinally(fileOutputStream, null);
                                CloseableKt.closeFinally(fileInputStream, null);
                                CloseableKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, null);
                                unit = Unit.INSTANCE;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                }
                objM10817constructorimpl2 = Result.m10817constructorimpl(unit);
            } catch (Throwable th) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.e(TAG, "saveMaterialImage: Save fail", thM10818exceptionOrNullimpl);
            }
        }
        if (i == 5) {
            File file = new File(materialImagePath);
            file.setExecutable(true, false);
            file.setWritable(true, false);
            file.setReadable(true, false);
        } else {
            try {
                File file2 = new File(materialImagePath);
                if (file2.exists()) {
                    file2.delete();
                }
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl2 != null) {
                KgdLogUtil.e(TAG, "saveMaterialImage: Delete fail", thM10818exceptionOrNullimpl2);
            }
        }
        return i;
    }

    private final Bundle savePersonalityData(Context context, Bundle bundle) {
        String string;
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        KgdLogUtil.i(TAG, "savePersonalityData: Start save personality data");
        if (bundle == null || (string = bundle.getString(PERSONALITY_DATA_KEY)) == null) {
            KgdLogUtil.w(TAG, "savePersonalityData: personalityData is null");
        } else if (string.length() > 0) {
            try {
                KgdLogUtil.i(TAG, "savePersonalityData: data = ".concat(string));
                if (SettingsStyleDataUtil.getUserId() != 0) {
                    LockScreenWallpaperColorObserver.Companion.resetRefreshState(context);
                }
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isLargeScreenFolding()) {
                    try {
                        JSONArray jSONArray = new JSONArray(string);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            jSONObject.getClass();
                            saveAllData(context, jSONObject);
                        }
                        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                    if (thM10818exceptionOrNullimpl != null) {
                        KgdLogUtil.e(TAG, "savePersonalityData: largeScreenFolding exception=" + thM10818exceptionOrNullimpl.getMessage());
                        saveAllData(context, new JSONObject(string));
                    }
                } else {
                    saveAllData(context, new JSONObject(string));
                }
                enableStyleWidget();
                LunarSwitchObserver.Companion.resetLunarSwitch(context);
                ClockDirectionObserver.Companion.resetClockDirection(context);
                if (bundle.containsKey(PICTORIAL_SWITCH_ON)) {
                    boolean z = bundle.getBoolean(PICTORIAL_SWITCH_ON, false);
                    KgdLogUtil.i(TAG, "savePersonalityData : pictorialSwitchOn = " + z);
                    if (!z) {
                        try {
                            ((OplusLockScreenWallpaperController) getOplusLockScreenWallpaperController().get()).mRestoreUiEngineAfterPictorial = false;
                            objM10817constructorimpl2 = Result.m10817constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
                        if (thM10818exceptionOrNullimpl2 != null) {
                            KgdLogUtil.w(TAG, "clearRestoreUiEngineAfterPictorial failed: " + thM10818exceptionOrNullimpl2.getMessage());
                        }
                        ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).closePictorialAutoSwitch();
                    }
                }
                Handler.getMain().post(PersonalityDataProvider$savePersonalityData$1$1$5.INSTANCE);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("result", 1);
                return bundle2;
            } catch (Throwable th3) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th3);
                if (thM != null) {
                    OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("savePersonalityData: exception=", thM.getMessage(), TAG);
                }
            }
        } else {
            KgdLogUtil.w(TAG, "savePersonalityData: personalityData is empty");
        }
        return CommunalWidgetHost$$ExternalSyntheticOutline0.m(-1, "result");
    }

    private final Bundle savePersonalityDataToFile(Context context, Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString(PERSONALITY_DATA_KEY)) == null) {
            KgdLogUtil.w(TAG, "savePersonalityDataToFile: personalityData is null");
        } else if (string.length() > 0) {
            try {
                int i = bundle.getInt(DISPLAY_ID_KEY, 0);
                Integer numValueOf = bundle.containsKey("userId") ? Integer.valueOf(bundle.getInt("userId", 0)) : null;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "PersonaliseDataProvider-->".concat("savePersonalityData: data = " + string + ", displayId:" + i + ",userId=" + numValueOf));
                }
                if (i == 1) {
                    PersonalityDataSettingsSecondaryDislayObserver.Companion.savePersonalityDataSecondaryDisplay(context, string, (UserFileManager) getUserFileManagerImpl().get(), numValueOf);
                } else {
                    PersonalityDataSettingsObserver.Companion.savePersonalityData(context, string, (UserFileManager) getUserFileManagerImpl().get(), numValueOf);
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("result", 1);
                return bundle2;
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM != null) {
                    OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("savePersonalityDataToFile: exception=", thM.getMessage(), TAG);
                }
            }
        } else {
            KgdLogUtil.w(TAG, "savePersonalityDataToFile: personalityData is empty");
        }
        return CommunalWidgetHost$$ExternalSyntheticOutline0.m(-1, "result");
    }

    private final void saveSelection(Context context, String str) {
        KgdLogUtil.i(TAG, "saveSelection");
        insertSelection(context, str);
    }

    private final void saveWallpaperFile(Context context, JSONObject jSONObject, int i, Integer num) {
        String strOptString = jSONObject.optString(WALLPAPER_THUMBNAIL_IMAGE_RAW_KEY);
        String strOptString2 = jSONObject.optString("lockWallpaper");
        String strOptString3 = jSONObject.optString(OTHER_WALLPAPER_THUMBNAIL_IMAGE_RAW_KEY);
        String strOptString4 = jSONObject.optString(OTHER_WALLPAPER_THUMBNAIL_IMAGE_KEY);
        strOptString.getClass();
        strOptString2.getClass();
        Pair<ParcelFileDescriptor, String> wallpaperThumbImageFD = getWallpaperThumbImageFD(context, strOptString, strOptString2);
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) wallpaperThumbImageFD.component1();
        String str = (String) wallpaperThumbImageFD.component2();
        strOptString3.getClass();
        strOptString4.getClass();
        Pair<ParcelFileDescriptor, String> wallpaperThumbImageFD2 = getWallpaperThumbImageFD(context, strOptString3, strOptString4);
        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) wallpaperThumbImageFD2.component1();
        String str2 = (String) wallpaperThumbImageFD2.component2();
        if (saveWallpaperThumbImage(context, parcelFileDescriptor, i, num, false)) {
            Settings.System.putStringForUser(context.getContentResolver(), WALLPAPER_THUMBNAIL_SETTINGS_KEY, str, num != null ? num.intValue() : SettingsStyleDataUtil.getUserId());
        }
        if (parcelFileDescriptor2 == null || !saveWallpaperThumbImage(context, parcelFileDescriptor2, 0, num, true)) {
            return;
        }
        Settings.System.putStringForUser(context.getContentResolver(), OTHER_WALLPAPER_THUMBNAIL_SETTINGS_KEY, str2, num != null ? num.intValue() : SettingsStyleDataUtil.getUserId());
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6 A[Catch: all -> 0x00d7, TRY_ENTER, TryCatch #1 {all -> 0x00d7, blocks: (B:49:0x00c6, B:57:0x00ee, B:53:0x00dc, B:56:0x00e9), top: B:72:0x00c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean saveWallpaperThumbImage(android.content.Context r14, android.os.ParcelFileDescriptor r15, int r16, java.lang.Integer r17, boolean r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider.saveWallpaperThumbImage(android.content.Context, android.os.ParcelFileDescriptor, int, java.lang.Integer, boolean):boolean");
    }

    private final String updateStyleDataIfNeed(String str) {
        String jsonString;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = str.length() > 0 ? str : null;
        KeyguardStyleConfig keyguardStyleConfigDeleteStyleWidgetConfigIfNeed = str2 != null ? deleteStyleWidgetConfigIfNeed(getContext(), (KeyguardStyleConfig) ConfigKt.fromJsonString(KeyguardStyleConfig.class, str2, new PersonalityDataProvider$$ExternalSyntheticLambda0(9))) : null;
        if (keyguardStyleConfigDeleteStyleWidgetConfigIfNeed != null && (jsonString = ConfigKt.toJsonString(keyguardStyleConfigDeleteStyleWidgetConfigIfNeed, new PersonalityDataProvider$$ExternalSyntheticLambda0(10))) != null) {
            str = jsonString;
        }
        return getStyleData(str, keyguardStyleConfigDeleteStyleWidgetConfigIfNeed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit updateStyleDataIfNeed$lambda$32$lambda$31(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), KeyguardStyleConfig.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit updateStyleDataIfNeed$lambda$33(GsonBuilder gsonBuilder) {
        gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), KeyguardStyleConfig.class);
        return Unit.INSTANCE;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (Intrinsics.areEqual(Process.myUserHandle(), UserHandle.SYSTEM)) {
            ContentProviderContextAvailableCallback contentProviderContextAvailableCallback = this.contextAvailableCallback;
            if (contentProviderContextAvailableCallback == null) {
                contentProviderContextAvailableCallback = null;
            }
            if (context == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
            ((SystemUIAppComponentFactoryBase.C11771) contentProviderContextAvailableCallback).onContextAvailable(context);
        }
        super.attachInfo(context, providerInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle call(java.lang.String r5, java.lang.String r6, android.os.Bundle r7) {
        /*
            r4 = this;
            java.lang.String r0 = "receive a method-called : "
            java.lang.String r1 = "PersonaliseDataProvider"
            com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0.m(r0, r5, r1)
            r0 = 0
            if (r7 == 0) goto L11
            java.lang.String r2 = "isHandleSubUserCall"
            boolean r0 = r7.getBoolean(r2, r0)
        L11:
            android.content.Context r2 = r4.getContext()
            r3 = 0
            if (r2 == 0) goto L1d
            java.lang.String r2 = r2.getPackageName()
            goto L1e
        L1d:
            r2 = r3
        L1e:
            if (r2 == 0) goto L35
            android.content.Context r2 = r4.getContext()
            if (r2 == 0) goto L2a
            java.lang.String r3 = r2.getPackageName()
        L2a:
            java.lang.String r2 = r4.getCallingPackage()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r2 == 0) goto L35
            goto L65
        L35:
            android.content.Context r2 = r4.getContext()
            if (r2 == 0) goto L44
            java.lang.String r3 = "com.oplus.permission.safe.KEYGUARD"
            int r2 = r2.checkCallingPermission(r3)
            if (r2 != 0) goto L44
            goto L65
        L44:
            if (r0 != 0) goto L65
            java.lang.String r5 = r4.getCallingPackage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "call: Calling package("
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = ") doesn't have safe permission"
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r5)
            android.os.Bundle r4 = r4.createFailureBundle()
            return r4
        L65:
            int r0 = android.os.UserHandle.myUserId()
            if (r0 == 0) goto L79
            java.lang.String r0 = "savePersonalityData"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L79
            android.os.Bundle r4 = r4.handleSubUserCall(r5, r6, r7)
            return r4
        L79:
            android.os.Bundle r4 = r4.handleMainUserCall(r5, r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider.call(java.lang.String, java.lang.String, android.os.Bundle):android.os.Bundle");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        KgdLogUtil.i(TAG, "not support delete");
        return -1;
    }

    public final Lazy getOplusLockScreenWallpaperController() {
        Lazy lazy = this.oplusLockScreenWallpaperController;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        KgdLogUtil.i(TAG, "not support getType");
        return null;
    }

    public final Lazy getUserFileManagerImpl() {
        Lazy lazy = this.userFileManagerImpl;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        KgdLogUtil.i(TAG, "not support insert");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        KgdLogUtil.i(TAG, "create current provider");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        KgdLogUtil.i(TAG, "not support query");
        return null;
    }

    @Override // com.android.systemui.application.ContentProviderContextInitializer
    public void setContextAvailableCallback(ContentProviderContextAvailableCallback contentProviderContextAvailableCallback) {
        this.contextAvailableCallback = contentProviderContextAvailableCallback;
    }

    public final void setOplusLockScreenWallpaperController(Lazy lazy) {
        this.oplusLockScreenWallpaperController = lazy;
    }

    public final void setUserFileManagerImpl(Lazy lazy) {
        this.userFileManagerImpl = lazy;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        KgdLogUtil.i(TAG, "not support update");
        return -1;
    }
}
