package com.oplus.systemui.keyguard.customize.provider;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.customize.OplusCustomizeControlerManager;
import android.os.customize.OplusCustomizeSecurityManager;
import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import android.provider.Settings;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomizeSettingsProvider {
    public static final Companion Companion = new Companion();
    public static final String KEY_DISABLE_KEYGUARD_CAMERA = "disable_keyguard_camera";
    public static final String KEY_DISABLE_KEYGUARD_FLASHLIGHT_PICTORIAL = "disable_keyguard_flashlight_pictorial";
    private static final String KEY_DISABLE_KEYGUARD_FORGET_PASSWORD = "disable_keyguard_forget_password";
    public static final String KEY_DISABLE_KEYGUARD_NONE = "disable_keyguard_none";
    private static final String KEY_DISABLE_KEYGUARD_NOTIFICATION = "disable_keyguard_notification";
    public static final String KEY_HIDE_KEYGUARD_BY_MDM = "hide_keyguard_by_mdm";
    public static final String KEY_PICTORIAL_CHANGE_DISABLE = "persist.sys.mdm_pictorial_change_disable";
    private static final String TAG = "CustomizeSettingsProvider";
    private Context mContext;
    private Class<?> mDeviceRestrictionManagerClass;
    private Method mGetInstanceMethod;
    private Method mIsChangePictorialDisableMethod;
    public boolean mNeedDisableCamera;
    public boolean mNeedDisableFlashlightPictorial;
    public boolean mNeedDisableForgetPassword;
    public boolean mNeedDisableNone;
    public boolean mNeedDisableNotification;
    public boolean mNeedDisablePictorial;
    private final HashMap<String, KeyguardCustomizeManager.OnChangeListener> mListenerHashMap = new HashMap<>();
    private final String[] mNewArchitectureKeys = {KEY_HIDE_KEYGUARD_BY_MDM, KEY_DISABLE_KEYGUARD_FORGET_PASSWORD, KEY_DISABLE_KEYGUARD_NOTIFICATION, KEY_DISABLE_KEYGUARD_CAMERA, KEY_DISABLE_KEYGUARD_NONE, KEY_DISABLE_KEYGUARD_FLASHLIGHT_PICTORIAL, KEY_PICTORIAL_CHANGE_DISABLE};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void addOnChangeListener(String str, KeyguardCustomizeManager.OnChangeListener onChangeListener) {
        HashMap<String, KeyguardCustomizeManager.OnChangeListener> map = this.mListenerHashMap;
        if (map != null) {
            map.put(str, onChangeListener);
        }
    }

    public final void init(Context context) {
        Log.d(TAG, "CustomizeSettingsProvider init start");
        this.mContext = context;
        isNeedHideKeyguardByMdm();
        Context context2 = this.mContext;
        if (context2 != null) {
            this.mNeedDisableCamera = OplusCustomizeControlerManager.getInstance(context2).isDisabledKeyguardPolicy(KEY_DISABLE_KEYGUARD_CAMERA);
            this.mNeedDisableNone = OplusCustomizeControlerManager.getInstance(context2).isDisabledKeyguardPolicy(KEY_DISABLE_KEYGUARD_NONE);
            this.mNeedDisableFlashlightPictorial = OplusCustomizeControlerManager.getInstance(context2).isDisabledKeyguardPolicy(KEY_DISABLE_KEYGUARD_FLASHLIGHT_PICTORIAL);
            this.mNeedDisableNotification = OplusCustomizeControlerManager.getInstance(context2).isDisabledKeyguardPolicy(KEY_DISABLE_KEYGUARD_NOTIFICATION);
            this.mNeedDisableForgetPassword = OplusCustomizeControlerManager.getInstance(context2).isDisableKeyguardForgetPassword();
        }
        this.mNeedDisablePictorial = isNeedDisablePictorial();
        Context context3 = this.mContext;
        if (context3 != null) {
            for (String str : this.mNewArchitectureKeys) {
                OplusDevicepolicyManager oplusDevicepolicyManager = OplusDevicepolicyManager.getInstance();
                CustomizeSettingsProvider$init$1$1 customizeSettingsProvider$init$1$1 = new CustomizeSettingsProvider$init$1$1();
                customizeSettingsProvider$init$1$1.this$0 = this;
                customizeSettingsProvider$init$1$1.$it = context3;
                VarHandle.storeStoreFence();
                oplusDevicepolicyManager.registerOplusDevicepolicyObserver(str, customizeSettingsProvider$init$1$1);
            }
            final String string = context3.getString(R.string.key_user_password_policy);
            ContentResolver contentResolver = context3.getContentResolver();
            Uri uriFor = Settings.Secure.getUriFor(string);
            final Handler handler = new Handler();
            contentResolver.registerContentObserver(uriFor, true, new ContentObserver(handler) { // from class: com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider$init$1$2
                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    super.onChange(z);
                    HashMap map = this.this$0.mListenerHashMap;
                    map.getClass();
                    if (map.get(string) != null) {
                        Object obj = this.this$0.mListenerHashMap.get(string);
                        obj.getClass();
                        ((KeyguardCustomizeManager.OnChangeListener) obj).onChange();
                    }
                }
            }, KeyguardUpdateMonitor.getCurrentUser());
        }
        Log.d(TAG, "CustomizeSettingsProvider init end");
    }

    public final boolean isNeedDisablePictorial() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("android.os.customize.OplusCustomizeRestrictionManager");
            this.mDeviceRestrictionManagerClass = cls;
            this.mGetInstanceMethod = cls.getDeclaredMethod("getInstance", Context.class);
            Class<?> cls2 = this.mDeviceRestrictionManagerClass;
            Method declaredMethod = cls2 != null ? cls2.getDeclaredMethod("isChangePictorialDisabled", ComponentName.class) : null;
            this.mIsChangePictorialDisableMethod = declaredMethod;
            if (declaredMethod != null) {
                Method method = this.mGetInstanceMethod;
                objInvoke = declaredMethod.invoke(method != null ? method.invoke(null, this.mContext) : null, new ComponentName("com.android.systemui", ""));
            }
            return ((Boolean) objInvoke).booleanValue();
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "is need disable pictorial error: ClassNotFoundException");
            return false;
        } catch (IllegalAccessException unused2) {
            Log.w(TAG, "is need disable pictorial error: IllegalAccessException");
            return false;
        } catch (IllegalArgumentException unused3) {
            Log.w(TAG, "is need disable pictorial error: IllegalArgumentException");
            return false;
        } catch (NoSuchMethodException unused4) {
            Log.w(TAG, "is need disable pictorial error: NoSuchMethodException");
            return false;
        } catch (SecurityException unused5) {
            Log.w(TAG, "is need disable pictorial error: SecurityException");
            return false;
        } catch (InvocationTargetException unused6) {
            Log.w(TAG, "is need disable pictorial error: InvocationTargetException");
            return false;
        } catch (Exception unused7) {
            Log.w(TAG, "is need disable pictorial error: Exception");
            return false;
        }
    }

    public final boolean isNeedHideKeyguardByMdm() {
        OplusCustomizeSecurityManager oplusCustomizeSecurityManager;
        try {
            Context context = this.mContext;
            if (context != null && (oplusCustomizeSecurityManager = OplusCustomizeSecurityManager.getInstance(context)) != null) {
                Object objMethodInvoke = ReflectionUtils.methodInvoke(oplusCustomizeSecurityManager, "needHideKeyguardByMdm");
                Boolean bool = objMethodInvoke instanceof Boolean ? (Boolean) objMethodInvoke : null;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }
        } catch (Exception unused) {
            Log.w(TAG, "is need hide keyguard by mdm error: Exception");
        }
        return false;
    }
}
