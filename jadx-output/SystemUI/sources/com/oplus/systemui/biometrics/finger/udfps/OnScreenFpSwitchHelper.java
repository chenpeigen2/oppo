package com.oplus.systemui.biometrics.finger.udfps;

import android.content.ContentResolver;
import android.content.Context;
import android.content.om.OverlayInfo;
import android.content.om.OverlayManager;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.CustomFingerprintStyleUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenFpSwitchHelper {
    private static final String CUSTOM_FP_OVERLAY_PATH_MARK = "com.android.systemui.overlay.fingerprint.anim";
    public static final Companion Companion = new Companion();
    private static final String ICON_OVERLAY_PACKAGE_SUFFIX = ".icon";
    private static final String KEY_CONTINUE_USING_FP = "continue_using_fp_while_screen_off";
    private static final String KEY_DISABLE_FRONT_FINGER_SOUND = "disable_front_finger_sound";
    public static final String KEY_FINGERPRINT_OVERLAY_NOTIFICATION = "fingerprint_overlay_notification";
    private static final String KEY_FINGER_STYLE_CUSTOM_IMAGE_SELECTION = "custom_image_selection";
    private static final String KEY_FINGER_STYLE_NAME_CHAR = "_isChar";
    private static final String KEY_FINGER_STYLE_NAME_PREFIX = "def_";
    private static final String KEY_FINGER_STYLE_PATH_NAME = "finger_style_patch_file_name";
    public static final String KEY_SHOW_FINGERPRINT_IN_SCREEN_OFF = "show_fingerprint_when_screen_off";
    private static final String LEGACY_DEF_ICON_SUFFIX = ".png";
    private static final String LEGACY_NONE_ANIM_STYLE_NAME = "anim_108";
    private static final String TAG = "OnScreenFpSwitchHelper";
    private static volatile OnScreenFpSwitchHelper instance;
    private final Context context;
    public boolean continueUsingFp;
    private String fingerStyleName;
    public boolean fpOverlayNotification;
    public boolean isCustomFpIcon;
    public boolean isCustomFpIconChar;
    public final boolean isNewStyle;
    public boolean showInScreenOff;
    public boolean soundEnable;
    private Handler workerHandler;
    private final ArrayList<OnScreenFingerprintSwitchUpdateListener> listeners = new ArrayList<>();
    private AtomicInteger isOverlayReplacing = new AtomicInteger(0);
    private ConcurrentHashMap<String, String> opticalAnimType = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Integer> currentUserId = new ConcurrentHashMap<>(MapsKt__MapsKt.hashMapOf(TuplesKt.to(KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE, -1), TuplesKt.to(KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON, -1), TuplesKt.to(KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_PRESS, -1)));
    private ConcurrentHashMap<String, Runnable> pendingSetEnabledRunnable = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OnScreenFpSwitchHelper getInstance(Context context) {
            OnScreenFpSwitchHelper onScreenFpSwitchHelper;
            OnScreenFpSwitchHelper onScreenFpSwitchHelper2 = OnScreenFpSwitchHelper.instance;
            if (onScreenFpSwitchHelper2 != null) {
                return onScreenFpSwitchHelper2;
            }
            synchronized (OnScreenFpSwitchHelper.class) {
                onScreenFpSwitchHelper = OnScreenFpSwitchHelper.instance;
                if (onScreenFpSwitchHelper == null) {
                    onScreenFpSwitchHelper = new OnScreenFpSwitchHelper(context);
                    OnScreenFpSwitchHelper.instance = onScreenFpSwitchHelper;
                }
            }
            return onScreenFpSwitchHelper;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnScreenFingerprintSwitchUpdateListener {
        void onOsFingerprintAnimSwitchChange(String str, String str2, boolean z, boolean z2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper$updateIsSupportDarkResValue$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $key;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Unit unit;
            Object objM10817constructorimpl;
            switch (this.$r8$classId) {
                case 0:
                    String enableFingerprintAnimPkg = KeyguardUtils.Companion.getEnableFingerprintAnimPkg((String) this.$key);
                    if (enableFingerprintAnimPkg != null) {
                        try {
                            Bundle bundle = ((OnScreenFpSwitchHelper) this.this$0).getContext().getPackageManager().getApplicationInfo(enableFingerprintAnimPkg, 128).metaData;
                            if (bundle == null) {
                                KgdLogUtil.w(OnScreenFpSwitchHelper.TAG, "enableOverlayPackage meta is null");
                            } else {
                                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setIsSupportDarkResValue(bundle.getBoolean("support_dark_res"));
                            }
                            break;
                        } catch (PackageManager.NameNotFoundException e) {
                            KgdLogUtil.e(OnScreenFpSwitchHelper.TAG, "Package not found: ".concat(enableFingerprintAnimPkg), e);
                            return;
                        }
                    }
                    break;
                default:
                    OverlayManager overlayManager = (OverlayManager) this.$key;
                    Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.this$0;
                    if (overlayManager != null) {
                        try {
                            overlayManager.setEnabledExclusiveInCategory((String) ref$ObjectRef.element, UserHandle.CURRENT);
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                        }
                    } else {
                        unit = null;
                    }
                    objM10817constructorimpl = Result.m10817constructorimpl(unit);
                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                    if (thM10818exceptionOrNullimpl != null && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("setEnabledExclusiveInCategory err: ", thM10818exceptionOrNullimpl.getMessage(), "OnScreenFpSwitchHelper-->", "SystemUi--Keyguard");
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OnScreenFpSwitchHelper(android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper.<init>(android.content.Context):void");
    }

    public static final void access$handleFpOverlayNotificationSwitchChange(OnScreenFpSwitchHelper onScreenFpSwitchHelper) {
        ContentResolver contentResolver = onScreenFpSwitchHelper.context.getContentResolver();
        FeatureOption.INSTANCE.getClass();
        int intForUser = Settings.Secure.getIntForUser(contentResolver, KEY_FINGERPRINT_OVERLAY_NOTIFICATION, (FeatureOption.isFirstApiLevelLessThanB() || ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().getFpType(true) != 2) ? 0 : 1, -2);
        boolean z = intForUser == 1;
        onScreenFpSwitchHelper.fpOverlayNotification = z;
        KgdLogUtil.i(TAG, "handleFpOverlayNotificationSwitchChange val=" + intForUser + ", fpOverlayNotification=" + z);
    }

    public static final void access$handleOSCustomFPSwitchChage(OnScreenFpSwitchHelper onScreenFpSwitchHelper) {
        synchronized (onScreenFpSwitchHelper) {
            try {
                boolean z = false;
                onScreenFpSwitchHelper.isCustomFpIcon = Settings.System.getIntForUser(onScreenFpSwitchHelper.context.getContentResolver(), KEY_FINGER_STYLE_CUSTOM_IMAGE_SELECTION, 0, -2) == 1;
                onScreenFpSwitchHelper.fingerStyleName = Settings.System.getStringForUser(onScreenFpSwitchHelper.context.getContentResolver(), KEY_FINGER_STYLE_PATH_NAME, -2);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OnScreenFpSwitchHelper-->".concat("isCustomFingerIcon: " + onScreenFpSwitchHelper.isCustomFpIcon + " ,fingerStyleName: " + onScreenFpSwitchHelper.fingerStyleName));
                }
                if (onScreenFpSwitchHelper.fingerStyleName == null || !(!StringsKt__StringsKt.isBlank(r1))) {
                    KgdLogUtil.w(TAG, "Invalid fingerStyleName: " + onScreenFpSwitchHelper.fingerStyleName);
                    onScreenFpSwitchHelper.isCustomFpIconChar = false;
                } else {
                    CustomFingerprintStyleUtils.Companion companion = CustomFingerprintStyleUtils.Companion;
                    Context contextCreateContextAsUser = onScreenFpSwitchHelper.context;
                    if (contextCreateContextAsUser.getUserId() != KeyguardUpdateMonitor.getCurrentUser()) {
                        contextCreateContextAsUser = contextCreateContextAsUser.createContextAsUser(UserHandle.of(KeyguardUpdateMonitor.getCurrentUser()), 0);
                    }
                    companion.saveCustomFingerprintIcon(contextCreateContextAsUser, onScreenFpSwitchHelper.fingerStyleName);
                    String str = onScreenFpSwitchHelper.fingerStyleName;
                    if (str != null && StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) KEY_FINGER_STYLE_NAME_CHAR, false)) {
                        z = true;
                    }
                    onScreenFpSwitchHelper.isCustomFpIconChar = z;
                }
                Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
                if (opticalUiUpdateHandler != null) {
                    opticalUiUpdateHandler.post(OnScreenFpSwitchHelper$handleOSCustomFPSwitchChage$1$2.INSTANCE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void access$handleOSFPSoundDisableSwitchChange(OnScreenFpSwitchHelper onScreenFpSwitchHelper) {
        int intForUser = Settings.Secure.getIntForUser(onScreenFpSwitchHelper.context.getContentResolver(), KEY_DISABLE_FRONT_FINGER_SOUND, 1, -2);
        boolean z = intForUser == 0;
        onScreenFpSwitchHelper.soundEnable = z;
        KgdLogUtil.i(TAG, "FPSoundEnableChange, disableVal=" + intForUser + ", mSoundEnable=" + z);
    }

    public static final void access$handleOsFingerprintAnimSwitchChange(OnScreenFpSwitchHelper onScreenFpSwitchHelper, String str) {
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        String onScreenFingerprintAnimStyle = companion.getOnScreenFingerprintAnimStyle(onScreenFpSwitchHelper.context, str);
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        Integer num = onScreenFpSwitchHelper.currentUserId.get(str);
        int i = 0;
        boolean z = num == null || num.intValue() != currentUser;
        if (TextUtils.isEmpty(onScreenFingerprintAnimStyle) || z) {
            onScreenFpSwitchHelper.enableDefaultFingerResApk(onScreenFingerprintAnimStyle, str, false);
        }
        String onScreenFingerprintAnimStyle2 = companion.getOnScreenFingerprintAnimStyle(onScreenFpSwitchHelper.context, str);
        if (onScreenFingerprintAnimStyle2 == null) {
            return;
        }
        if (!TextUtils.equals(onScreenFpSwitchHelper.opticalAnimType.get(str), onScreenFingerprintAnimStyle2) && !z) {
            onScreenFpSwitchHelper.setIsOverlayReplacing(true);
            System.currentTimeMillis();
        }
        String str2 = onScreenFpSwitchHelper.opticalAnimType.get(str);
        boolean z2 = onScreenFpSwitchHelper.isOverlayReplacing.get() > 0;
        Integer num2 = onScreenFpSwitchHelper.currentUserId.get(str);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("AnimSwitchChange key= ", str, ", newStyle= ", onScreenFingerprintAnimStyle2, ", oldStyle: ");
        sbM.append((Object) str2);
        sbM.append(", isOverlayReplacing: ");
        sbM.append(z2);
        sbM.append(", switchUserId = ");
        sbM.append(currentUser);
        sbM.append(", currentUserId = ");
        sbM.append(num2);
        KgdLogUtil.i(TAG, sbM.toString());
        onScreenFpSwitchHelper.opticalAnimType.put(str, onScreenFingerprintAnimStyle2);
        onScreenFpSwitchHelper.currentUserId.put(str, Integer.valueOf(currentUser));
        boolean z3 = !z;
        synchronized (onScreenFpSwitchHelper.listeners) {
            ArrayList<OnScreenFingerprintSwitchUpdateListener> arrayList = onScreenFpSwitchHelper.listeners;
            int size = arrayList.size();
            while (i < size) {
                OnScreenFingerprintSwitchUpdateListener onScreenFingerprintSwitchUpdateListener = arrayList.get(i);
                i++;
                onScreenFingerprintSwitchUpdateListener.onOsFingerprintAnimSwitchChange(str, onScreenFingerprintAnimStyle2, z, z3);
            }
        }
    }

    public static final void access$handleShowInScreenOffSwitchChange(OnScreenFpSwitchHelper onScreenFpSwitchHelper) {
        int intForUser = Settings.Secure.getIntForUser(onScreenFpSwitchHelper.context.getContentResolver(), KEY_SHOW_FINGERPRINT_IN_SCREEN_OFF, 0, -2);
        boolean z = intForUser == 1;
        onScreenFpSwitchHelper.showInScreenOff = z;
        KgdLogUtil.i(TAG, "handleShowInScreenOffSwitchChange val=" + intForUser + ", showInScreenOff=" + z);
    }

    public static boolean matchesLegacyOverlayPackage(String str, String str2) {
        if (str != null && str.length() != 0) {
            if (TextUtils.equals(str, str2) || TextUtils.equals(str, str2.concat(ICON_OVERLAY_PACKAGE_SUFFIX)) || StringsKt__StringsJVMKt.startsWith(str, str2.concat("."), false)) {
                return true;
            }
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(str2, '.');
            if (iLastIndexOf$default >= 0 && iLastIndexOf$default < str2.length() - 1) {
                return StringsKt__StringsJVMKt.endsWith(str, "." + str2.substring(iLastIndexOf$default + 1) + ICON_OVERLAY_PACKAGE_SUFFIX, false);
            }
        }
        return false;
    }

    public final void clearLegacyCustomFpIconForRecovery() {
        if (hasLegacyCustomOverlayFpIcon()) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("clearLegacyCustomFpIconForRecovery file=", this.fingerStyleName, TAG);
            Settings.System.putIntForUser(this.context.getContentResolver(), KEY_FINGER_STYLE_CUSTOM_IMAGE_SELECTION, 0, -2);
            Settings.System.putStringForUser(this.context.getContentResolver(), KEY_FINGER_STYLE_PATH_NAME, null, -2);
            this.isCustomFpIcon = false;
            this.isCustomFpIconChar = false;
            this.fingerStyleName = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Type inference failed for: r5v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v13, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void enableDefaultFingerResApk(java.lang.String r19, java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper.enableDefaultFingerResApk(java.lang.String, java.lang.String, boolean):void");
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean hasLegacyCustomOverlayFpIcon() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            boolean z = Settings.System.getIntForUser(this.context.getContentResolver(), KEY_FINGER_STYLE_CUSTOM_IMAGE_SELECTION, 0, -2) == 1;
            String stringForUser = Settings.System.getStringForUser(this.context.getContentResolver(), KEY_FINGER_STYLE_PATH_NAME, -2);
            if (z && stringForUser != null && stringForUser.length() != 0 && StringsKt__StringsJVMKt.startsWith(stringForUser, KEY_FINGER_STYLE_NAME_PREFIX, false) && StringsKt__StringsKt.contains((CharSequence) stringForUser, (CharSequence) CUSTOM_FP_OVERLAY_PATH_MARK, false)) {
                return true;
            }
        }
        return false;
    }

    public final Boolean isCustomCharFpIcon() {
        String str = this.fingerStyleName;
        return (str == null || str.length() == 0) ? Boolean.FALSE : Boolean.valueOf(this.isCustomFpIconChar);
    }

    public final Boolean isCustomSystemFpIcon() {
        String str = this.fingerStyleName;
        if (str == null || str.length() == 0) {
            return Boolean.FALSE;
        }
        String str2 = this.fingerStyleName;
        if (str2 != null) {
            return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(str2, KEY_FINGER_STYLE_NAME_PREFIX, false));
        }
        return null;
    }

    public final boolean needEnterDozeForBlindUnlock(Context context) {
        if (context != null) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isFpBlindUnlockEnabled) {
                return FingerSwitchHelper.Companion.getInstance(context).isFingerprintUnlockEnable();
            }
            if (FingerSwitchHelper.Companion.getInstance(context).isFingerprintUnlockEnable() && this.showInScreenOff) {
                return true;
            }
        }
        return false;
    }

    public final String persistLegacyCustomIconStyleIfNeeded(String str) {
        String strResolveLegacyCustomIconStyleName = resolveLegacyCustomIconStyleName();
        if (strResolveLegacyCustomIconStyleName == null || strResolveLegacyCustomIconStyleName.length() == 0) {
            return null;
        }
        if (!TextUtils.equals(str, strResolveLegacyCustomIconStyleName)) {
            KeyguardUtils.Companion.putOnScreenFingerprintAnimStyle(this.context, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON, strResolveLegacyCustomIconStyleName);
            KgdLogUtil.i(TAG, "persistLegacyCustomIconStyle " + str + " -> " + strResolveLegacyCustomIconStyleName);
        }
        return strResolveLegacyCustomIconStyleName;
    }

    public final void registerListener(OnScreenFingerprintSwitchUpdateListener onScreenFingerprintSwitchUpdateListener) {
        if (onScreenFingerprintSwitchUpdateListener == null) {
            return;
        }
        synchronized (this.listeners) {
            Iterator<OnScreenFingerprintSwitchUpdateListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                if (it.next() == onScreenFingerprintSwitchUpdateListener) {
                    return;
                }
            }
            this.listeners.add(onScreenFingerprintSwitchUpdateListener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resetFpOverlayNotificationSwitch() {
        /*
            r3 = this;
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isFirstApiLevelLessThanB()
            if (r0 != 0) goto L21
            java.lang.Class<com.android.keyguard.OplusKeyguardDependencyEx> r0 = com.android.keyguard.OplusKeyguardDependencyEx.class
            com.android.systemui.DependencyEx r1 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r1.getDependency(r0)
            com.android.keyguard.OplusKeyguardDependencyEx r0 = (com.android.keyguard.OplusKeyguardDependencyEx) r0
            com.android.systemui.biometrics.OplusBiometricAuthControllerEx r0 = r0.getOplusBiometricAuthController()
            r1 = 1
            int r0 = r0.getFpType(r1)
            r2 = 2
            if (r0 == r2) goto L22
        L21:
            r1 = 0
        L22:
            android.content.Context r3 = r3.context
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r0 = "fingerprint_overlay_notification"
            r2 = -2
            android.provider.Settings.Secure.putIntForUser(r3, r0, r1, r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "resetFpOverlayNotificationSwitch val="
            r3.<init>(r0)
            java.lang.String r0 = "OnScreenFpSwitchHelper"
            com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(r1, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper.resetFpOverlayNotificationSwitch():void");
    }

    public final String resolveLegacyCustomIconStyleName() {
        Object objM10817constructorimpl;
        String string;
        List<OverlayInfo> overlayInfosForTarget;
        if (hasLegacyCustomOverlayFpIcon()) {
            String stringForUser = Settings.System.getStringForUser(this.context.getContentResolver(), KEY_FINGER_STYLE_PATH_NAME, -2);
            String strM = (stringForUser == null || stringForUser.length() == 0 || !StringsKt__StringsJVMKt.startsWith(stringForUser, KEY_FINGER_STYLE_NAME_PREFIX, false) || !StringsKt__StringsJVMKt.endsWith(stringForUser, LEGACY_DEF_ICON_SUFFIX, false)) ? null : LayoutNode$$ExternalSyntheticOutline0.m(4, 4, stringForUser);
            if (strM != null) {
                try {
                    OverlayManager overlayManager = (OverlayManager) this.context.getSystemService(OverlayManager.class);
                    if (overlayManager == null || (overlayInfosForTarget = overlayManager.getOverlayInfosForTarget("com.android.systemui", UserHandle.CURRENT)) == null) {
                        string = null;
                        objM10817constructorimpl = Result.m10817constructorimpl(string);
                    } else {
                        for (OverlayInfo overlayInfo : overlayInfosForTarget) {
                            if (Intrinsics.areEqual(overlayInfo.category, KeyguardUtils.CATEGORY_FINGERPRINT_ANIM_ICON) && matchesLegacyOverlayPackage(overlayInfo.packageName, strM)) {
                                Bundle bundle = this.context.getPackageManager().getApplicationInfo(overlayInfo.packageName, 128).metaData;
                                string = bundle != null ? bundle.getString(KeyguardUtils.FINGERPRINT_NAME) : null;
                                if (string != null && string.length() != 0) {
                                    KgdLogUtil.i(TAG, "resolveLegacyCustomIconStyleName file=" + stringForUser + ", pkg=" + overlayInfo.packageName + ", name=" + string);
                                    break;
                                }
                            }
                        }
                        string = null;
                        objM10817constructorimpl = Result.m10817constructorimpl(string);
                    }
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    KgdLogUtil.w(TAG, "resolveLegacyCustomIconStyleName err " + thM10818exceptionOrNullimpl.getMessage());
                }
                return (String) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
            }
        }
        return null;
    }

    public final void setIsOverlayReplacing(boolean z) {
        AtomicInteger atomicInteger = this.isOverlayReplacing;
        int iIncrementAndGet = z ? atomicInteger.incrementAndGet() : atomicInteger.updateAndGet(OnScreenFpSwitchHelper$setIsOverlayReplacing$value$1.INSTANCE);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(iIncrementAndGet, "setIsOverlayReplacing ", "OnScreenFpSwitchHelper-->", "SystemUi--Keyguard");
        }
    }

    public final void setIsOverlayReplacingValue(int i) {
        this.isOverlayReplacing.set(i);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.isOverlayReplacing.get(), "setIsOverlayReplacingValue ", "OnScreenFpSwitchHelper-->", "SystemUi--Keyguard");
        }
    }

    public final boolean shouldSkipDefaultIconOverlay(String str) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.isFlavorOneDevice()) {
            return false;
        }
        boolean zHasLegacyCustomOverlayFpIcon = hasLegacyCustomOverlayFpIcon();
        if (zHasLegacyCustomOverlayFpIcon) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("shouldSkipDefaultIconOverlay iconStyle=", str, TAG);
        }
        return zHasLegacyCustomOverlayFpIcon;
    }

    public final void unregisterListener(OnScreenFingerprintSwitchUpdateListener onScreenFingerprintSwitchUpdateListener) {
        if (onScreenFingerprintSwitchUpdateListener == null) {
            return;
        }
        synchronized (this.listeners) {
            this.listeners.remove(onScreenFingerprintSwitchUpdateListener);
        }
    }

    public final void updateIsSupportDarkResValue(String str) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$key = str;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
    }
}
