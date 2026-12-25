package com.coui.appcompat;

import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.wrapper.os.UserHandle;
import com.oplus.wrapper.provider.Settings;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIMaterialStateManager {
    public static boolean IS_LOW_POWER_MODE = false;
    public static boolean IS_SUPER_POWER_SAVE_MODE = false;
    public static boolean IS_THEME_ENABLE = false;
    public static boolean IS_WINDOW_BLUR_DISABLED = false;
    private static final String LOW_POWER_MODE = "low_power";
    public static boolean MATERIAL_BLUR_ENABLE = false;
    private static final String MATERIAL_FEATURE = "com.oplus.appcompat.texture_effect.Enable";
    public static boolean MATERIAL_FEATURE_ENABLE = false;
    private static final String MATERIAL_STROKE = "system_material_stroke_enable";
    public static boolean MATERIAL_STROKE_ENABLE = false;
    private static final String SUPER_POWER_SAVE_MODE = "super_powersave_mode_state";
    private static final String TAG = "MaterialStateManager";
    public static boolean WINDOW_BACKGROUND_BLUR_ENABLE;
    private static Context globalContext;
    public static int registeredFlags;
    public static final COUIMaterialStateManager INSTANCE = new COUIMaterialStateManager();
    public static final boolean DEBUG = Log.isLoggable(COUIMaterialEffect.TAG, 3);
    public static final Uri STROKE_URI = Settings.System.getUriFor("system_material_stroke_enable");
    private static final String MATERIAL_BLUR = "system_material_blur_enable";
    public static final Uri BLUR_URI = Settings.System.getUriFor(MATERIAL_BLUR);
    public static final Uri LOW_POWER_MODE_URI = Settings.Global.getUriFor("low_power");
    public static final Uri SUPER_POWER_SAVE_MODE_URI = Settings.System.getUriFor("super_powersave_mode_state");
    private static final String DISABLE_WINDOW_BLURS = "disable_window_blurs";
    public static final Uri DISABLE_WINDOW_BLURS_URI = Settings.Global.getUriFor(DISABLE_WINDOW_BLURS);
    private static final MaterialStateContentObserver blurObserver = new MaterialStateContentObserver(new Handler(Looper.getMainLooper()));
    private static final MaterialStateContentObserver strokeObserver = new MaterialStateContentObserver(new Handler(Looper.getMainLooper()));
    private static final SystemPowerStateContentObserver lowPowerObserver = new SystemPowerStateContentObserver(new Handler(Looper.getMainLooper()));
    private static final SystemPowerStateContentObserver superPowerSaveObserver = new SystemPowerStateContentObserver(new Handler(Looper.getMainLooper()));
    private static final DisableWindowBlursContentObserver disableWindowBlursObserver = new DisableWindowBlursContentObserver(new Handler(Looper.getMainLooper()));
    private static final CopyOnWriteArrayList<WeakReference<OnMaterialStateChangeListener>> materialStateListeners = new CopyOnWriteArrayList<>();
    private static final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.COUIMaterialStateManager$handler$2
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });
    public static int sCurrentAnimLevel = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class DisableWindowBlursContentObserver extends ContentObserver {
        public DisableWindowBlursContentObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            Context context = COUIMaterialStateManager.globalContext;
            if (context == null || (COUIMaterialStateManager.registeredFlags & 16) != 16) {
                return;
            }
            COUIMaterialStateManager.INSTANCE.updateState$coui_support_effect_release(context, 16);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MaterialStateContentObserver extends ContentObserver {
        public MaterialStateContentObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            Context context = COUIMaterialStateManager.globalContext;
            if (context != null) {
                if (COUIMaterialStateManager.STROKE_URI.equals(uri)) {
                    COUIMaterialStateManager.INSTANCE.updateState$coui_support_effect_release(context, 1);
                } else if (COUIMaterialStateManager.BLUR_URI.equals(uri)) {
                    COUIMaterialStateManager.INSTANCE.updateState$coui_support_effect_release(context, COUIMaterialStateManager.registeredFlags & 18);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SystemPowerStateContentObserver extends ContentObserver {
        public SystemPowerStateContentObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            Context context = COUIMaterialStateManager.globalContext;
            if (context != null) {
                if (COUIMaterialStateManager.SUPER_POWER_SAVE_MODE_URI.equals(uri)) {
                    COUIMaterialStateManager.INSTANCE.getClass();
                    COUIMaterialStateManager.updatePowerState(512);
                } else if (COUIMaterialStateManager.LOW_POWER_MODE_URI.equals(uri)) {
                    COUIMaterialStateManager.INSTANCE.getClass();
                    COUIMaterialStateManager.updatePowerState(256);
                }
                COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
                cOUIMaterialStateManager.updateState$coui_support_effect_release(context, 1);
                cOUIMaterialStateManager.updateState$coui_support_effect_release(context, COUIMaterialStateManager.registeredFlags & 18);
            }
        }
    }

    private final int getAnimLevelVersion() {
        try {
            String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            return Integer.parseInt(str.subSequence(i, length + 1).toString());
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getAnimLevelVersion e: ", TAG, e);
            return Integer.MIN_VALUE;
        }
    }

    public static boolean getBooleanCompat(Context context, String str, int i, boolean z) {
        Resources resources = context.getResources();
        try {
            return resources.getBoolean(i);
        } catch (Resources.NotFoundException e) {
            Log.w(TAG, "Invalid compiled resource ID: " + i, e);
            int identifier = resources.getIdentifier(str, "bool", context.getPackageName());
            if (identifier == 0) {
                ChildHelper$$ExternalSyntheticOutline0.m(i, "Resource ID: ", " not found!", TAG);
                return z;
            }
            try {
                return resources.getBoolean(identifier);
            } catch (Resources.NotFoundException e2) {
                Log.w(TAG, "Invalid runtime resource: ".concat(str), e2);
                return z;
            }
        }
    }

    private final Handler getHandler() {
        return (Handler) handler$delegate.getValue();
    }

    public static boolean materialVersionCheck() {
        return COUIEffectVersionUtil.checkOPlusViewSubSDK(40, 2);
    }

    public static void updatePowerState(int i) {
        Context context = globalContext;
        if (context != null) {
            if ((i & 512) == 512) {
                IS_SUPER_POWER_SAVE_MODE = false;
                if (COUIEffectVersionUtil.checkOPlusViewSubSDK(27, 11)) {
                    int iMyUserId = UserHandle.myUserId();
                    int i2 = UserHandle.USER_SYSTEM;
                    if (iMyUserId == i2) {
                        try {
                            IS_SUPER_POWER_SAVE_MODE = Settings.System.getIntForUser(context.getContentResolver(), "super_powersave_mode_state", 0, i2) == 1;
                        } catch (SecurityException e) {
                            Log.e(TAG, "updatePowerState: permission denied for current user, fallback to default state.", e);
                        }
                    }
                }
            }
            if ((i & 256) == 256) {
                IS_LOW_POWER_MODE = Settings.Global.getInt(context.getContentResolver(), "low_power", 0) == 1;
            }
        }
    }

    public final void addOnMaterialStateChangedListener(OnMaterialStateChangeListener onMaterialStateChangeListener) {
        CopyOnWriteArrayList<WeakReference<OnMaterialStateChangeListener>> copyOnWriteArrayList = materialStateListeners;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == onMaterialStateChangeListener) {
                    return;
                }
            }
        }
        CopyOnWriteArrayList<WeakReference<OnMaterialStateChangeListener>> copyOnWriteArrayList2 = materialStateListeners;
        copyOnWriteArrayList2.add(new WeakReference<>(onMaterialStateChangeListener));
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Handler handler = getHandler();
            COUIMaterialStateManager$addOnMaterialStateChangedListener$$inlined$dispatchOnMainThread$1 cOUIMaterialStateManager$addOnMaterialStateChangedListener$$inlined$dispatchOnMainThread$1 = new COUIMaterialStateManager$addOnMaterialStateChangedListener$$inlined$dispatchOnMainThread$1();
            cOUIMaterialStateManager$addOnMaterialStateChangedListener$$inlined$dispatchOnMainThread$1.$listener$inlined = onMaterialStateChangeListener;
            VarHandle.storeStoreFence();
            handler.post(cOUIMaterialStateManager$addOnMaterialStateChangedListener$$inlined$dispatchOnMainThread$1);
            return;
        }
        if (copyOnWriteArrayList2.isEmpty()) {
            return;
        }
        Iterator<T> it2 = copyOnWriteArrayList2.iterator();
        while (it2.hasNext()) {
            if (((WeakReference) it2.next()).get() == onMaterialStateChangeListener) {
                int i = registeredFlags;
                if ((i & 15) == 0) {
                    onMaterialStateChangeListener.onMaterialStateChange(1, MATERIAL_STROKE_ENABLE);
                    onMaterialStateChangeListener.onMaterialStateChange(2, MATERIAL_BLUR_ENABLE);
                    COUIMaterialStateManager cOUIMaterialStateManager = INSTANCE;
                    onMaterialStateChangeListener.onMaterialStateChange(4, cOUIMaterialStateManager.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release());
                    onMaterialStateChangeListener.onMaterialStateChange(8, cOUIMaterialStateManager.getMATERIAL_CAUSTIC_SHADOW_ENABLE$coui_support_effect_release());
                } else {
                    if ((i & 1) == 1) {
                        onMaterialStateChangeListener.onMaterialStateChange(1, MATERIAL_STROKE_ENABLE);
                        onMaterialStateChangeListener.onMaterialStateChange(8, INSTANCE.getMATERIAL_CAUSTIC_SHADOW_ENABLE$coui_support_effect_release());
                    }
                    if ((registeredFlags & 2) == 2) {
                        onMaterialStateChangeListener.onMaterialStateChange(2, MATERIAL_BLUR_ENABLE);
                        onMaterialStateChangeListener.onMaterialStateChange(4, INSTANCE.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release());
                    }
                }
                int i2 = registeredFlags;
                if (i2 == 0 || (i2 & 16) == 16) {
                    onMaterialStateChangeListener.onMaterialStateChange(16, WINDOW_BACKGROUND_BLUR_ENABLE);
                    return;
                }
                return;
            }
        }
    }

    public final boolean checkThemeEnable(Context context) {
        boolean z = getBooleanCompat(context, "coui_blur_enable", R.bool.coui_blur_enable, true) && !getBooleanCompat(context, "is_immersive_theme", R.bool.is_immersive_theme, false);
        IS_THEME_ENABLE = z;
        return z;
    }

    public final int getAnimationLevel() {
        if (sCurrentAnimLevel == -1) {
            sCurrentAnimLevel = getAnimLevelVersion();
        }
        return sCurrentAnimLevel;
    }

    public final boolean getMATERIAL_CAUSTIC_SHADOW_ENABLE$coui_support_effect_release() {
        return MATERIAL_STROKE_ENABLE && MATERIAL_FEATURE_ENABLE;
    }

    public final boolean getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release() {
        return MATERIAL_BLUR_ENABLE && MATERIAL_FEATURE_ENABLE;
    }

    public final boolean isLowAnimationLevel() {
        int animationLevel = getAnimationLevel();
        boolean z = false;
        if (1 <= animationLevel && animationLevel < 3) {
            z = true;
        }
        return !z;
    }

    public final void onConfigurationChange(Context context) {
        Context applicationContext = context.getApplicationContext();
        globalContext = applicationContext;
        if (applicationContext != null) {
            INSTANCE.updateState$coui_support_effect_release(context, registeredFlags);
        }
    }

    public final void registerMaterialStateObserver(Context context, int i) {
        if (isLowAnimationLevel()) {
            Log.e(TAG, "Animate level " + getAnimationLevel() + " lower than MID END. Material effect disabled.");
            return;
        }
        int i2 = materialVersionCheck() ? i : ((i & 16) == 16 && COUIEffectVersionUtil.checkOPlusViewSubSDK(34, 2)) ? 16 : 0;
        if (i2 == 0) {
            Log.w(TAG, "Version check failed for flags=" + i + '.');
            return;
        }
        Context applicationContext = context.getApplicationContext();
        globalContext = applicationContext;
        if (applicationContext != null) {
            MATERIAL_FEATURE_ENABLE = AppFeatureProviderUtils.getBoolean(applicationContext.getContentResolver(), MATERIAL_FEATURE, false);
        }
        if ((registeredFlags & 256) != 256) {
            context.getContentResolver().registerContentObserver(LOW_POWER_MODE_URI, false, lowPowerObserver);
            updatePowerState(256);
            registeredFlags |= 256;
        }
        if ((registeredFlags & 512) != 512) {
            context.getContentResolver().registerContentObserver(SUPER_POWER_SAVE_MODE_URI, false, superPowerSaveObserver);
            updatePowerState(512);
            registeredFlags |= 512;
        }
        if ((i2 & 1) == 1 && (registeredFlags & 1) == 0) {
            context.getContentResolver().registerContentObserver(STROKE_URI, false, strokeObserver);
            updateState$coui_support_effect_release(context, 1);
            registeredFlags |= 1;
        }
        int i3 = i2 & 18;
        int i4 = registeredFlags;
        int i5 = i3 & (~i4);
        if (i5 != 0) {
            if ((i4 & 18) == 0) {
                context.getContentResolver().registerContentObserver(BLUR_URI, false, blurObserver);
            }
            if ((i5 & 16) == 16 && (registeredFlags & 1024) != 1024) {
                context.getContentResolver().registerContentObserver(DISABLE_WINDOW_BLURS_URI, false, disableWindowBlursObserver);
                registeredFlags |= 1024;
            }
            updateState$coui_support_effect_release(context, i5);
            registeredFlags |= i5;
        }
    }

    public final void removeOnMaterialStateChangedListener(final OnMaterialStateChangeListener onMaterialStateChangeListener) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) materialStateListeners, new Function1() { // from class: com.coui.appcompat.COUIMaterialStateManager.removeOnMaterialStateChangedListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(WeakReference<OnMaterialStateChangeListener> weakReference) {
                return Boolean.valueOf(weakReference.get() == null || weakReference.get() == onMaterialStateChangeListener);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateState$coui_support_effect_release(android.content.Context r13, int r14) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.COUIMaterialStateManager.updateState$coui_support_effect_release(android.content.Context, int):void");
    }
}
