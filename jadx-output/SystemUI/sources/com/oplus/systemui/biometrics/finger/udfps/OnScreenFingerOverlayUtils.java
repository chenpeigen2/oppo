package com.oplus.systemui.biometrics.finger.udfps;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.om.OverlayInfo;
import android.content.om.OverlayManager;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Bundle;
import android.os.UserHandle;
import android.text.TextUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenFingerOverlayUtils implements OnScreenFpSwitchHelper.OnScreenFingerprintSwitchUpdateListener {
    public static final Companion Companion = new Companion();
    private static final String SYSTEMUI_PACKAGE_NAME = "com.android.systemui";
    private static final String TAG = "OnScreenFingerOverlayUtils";
    private final Context context;
    public volatile boolean isSupportDarkResValue;
    public volatile boolean isThirdThemeWithFP;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private AudioManager mAudioManager;
    private ConcurrentHashMap<String, String> mOpticalAnimType = new ConcurrentHashMap<>();
    public volatile int mOpticalTouchSound = -1;
    private OverlayManager mOverlayManager;
    private final BroadcastReceiver mOverlayReceiver;
    private SoundPool mSoundPool;
    private OnScreenFpSwitchHelper mSwitchHelper;
    private final OnScreenFingerprintUiMech uiMech;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerOverlayUtils$enableOrCheckOverlayAnim$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $isEnabledOverlay;
        public /* synthetic */ String $key;
        public /* synthetic */ String $settings;
        public /* synthetic */ OnScreenFingerOverlayUtils this$0;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            UserHandle userHandle;
            OverlayInfo overlayInfo;
            OverlayManager overlayManager;
            OnScreenFpSwitchHelper onScreenFpSwitchHelper;
            if (TextUtils.equals(this.$key, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON) && (onScreenFpSwitchHelper = this.this$0.mSwitchHelper) != null && onScreenFpSwitchHelper.shouldSkipDefaultIconOverlay(this.$settings)) {
                OnScreenFpSwitchHelper onScreenFpSwitchHelper2 = this.this$0.mSwitchHelper;
                KeyguardVFXController$$ExternalSyntheticOutline0.m("enableOrCheckOverlayAnim skip default icon, mapped=", onScreenFpSwitchHelper2 != null ? onScreenFpSwitchHelper2.persistLegacyCustomIconStyleIfNeeded(this.$settings) : null, OnScreenFingerOverlayUtils.TAG);
                this.this$0.loadOpticalAnim();
                return;
            }
            if (TextUtils.isEmpty(this.$settings)) {
                KeyguardUtils.Companion.putOnScreenFingerprintAnimStyle(this.this$0.context, this.$key, "anim_199");
                this.this$0.loadOpticalAnim();
                return;
            }
            try {
                List listAccess$getOverlayInfoList = OnScreenFingerOverlayUtils.access$getOverlayInfoList(this.this$0, this.$key);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listAccess$getOverlayInfoList) {
                    if (((OverlayInfo) obj).isEnabled()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(((OverlayInfo) obj2).packageName);
                }
                Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) arrayList2);
                boolean z = this.$isEnabledOverlay;
                OnScreenFingerOverlayUtils onScreenFingerOverlayUtils = this.this$0;
                String str = this.$settings;
                String str2 = this.$key;
                String str3 = (String) objFirst;
                if (z) {
                    String strAccess$getOverlayPackageByName = OnScreenFingerOverlayUtils.access$getOverlayPackageByName(onScreenFingerOverlayUtils, listAccess$getOverlayInfoList, str, str2);
                    boolean zEquals = TextUtils.equals(str, "anim_199");
                    boolean zIsEmpty = TextUtils.isEmpty(str3);
                    StringBuilder sb = new StringBuilder();
                    sb.append("enableOverlayAnimSetting , currentPackageName= ");
                    sb.append(str3);
                    sb.append(", settings:");
                    sb.append(str);
                    sb.append(", isDefaultStyle:");
                    sb.append(zEquals);
                    sb.append(", hasEnabledOverlay:");
                    sb.append(!zIsEmpty);
                    KgdLogUtil.i(OnScreenFingerOverlayUtils.TAG, sb.toString());
                    KeyguardUtils.Companion companion = KeyguardUtils.Companion;
                    companion.putEnableFingerprintAnimPkg(str3, str2);
                    if (zEquals && !zIsEmpty) {
                        KgdLogUtil.i(OnScreenFingerOverlayUtils.TAG, "enableOverlayAnimSetting , set anim_6 for default");
                    } else if (zEquals) {
                        KgdLogUtil.i(OnScreenFingerOverlayUtils.TAG, "enableOverlayAnimSetting , nothing match");
                    } else if (strAccess$getOverlayPackageByName != null) {
                        KgdLogUtil.i(OnScreenFingerOverlayUtils.TAG, "enableOverlayAnimSetting , setEnabled " + strAccess$getOverlayPackageByName);
                        OverlayManager overlayManager2 = onScreenFingerOverlayUtils.mOverlayManager;
                        if (overlayManager2 != null && (overlayInfo = overlayManager2.getOverlayInfo(strAccess$getOverlayPackageByName, (userHandle = UserHandle.CURRENT))) != null && !overlayInfo.isEnabled() && (overlayManager = onScreenFingerOverlayUtils.mOverlayManager) != null) {
                            overlayManager.setEnabledExclusiveInCategory(strAccess$getOverlayPackageByName, userHandle);
                        }
                        companion.putEnableFingerprintAnimPkg(strAccess$getOverlayPackageByName, str2);
                    }
                } else {
                    String strAccess$getOverlayPackageByName2 = OnScreenFingerOverlayUtils.access$getOverlayPackageByName(onScreenFingerOverlayUtils, listAccess$getOverlayInfoList, (String) onScreenFingerOverlayUtils.mOpticalAnimType.get(str2), str2);
                    KgdLogUtil.i(OnScreenFingerOverlayUtils.TAG, "checkOverlayCorrect , key:" + str2 + ", currentPackageName= " + str3 + ", style:" + onScreenFingerOverlayUtils.mOpticalAnimType.get(str2) + " : " + strAccess$getOverlayPackageByName2);
                    if (!TextUtils.equals(str3, strAccess$getOverlayPackageByName2)) {
                        onScreenFingerOverlayUtils.enableOrCheckOverlayAnim(true, str2);
                        return;
                    }
                    KgdLogUtil.i(OnScreenFingerOverlayUtils.TAG, "checkOverlayCorrect to load");
                }
            } catch (Exception e) {
                KgdLogUtil.e(OnScreenFingerOverlayUtils.TAG, "checkAndEnableOverlayAnim , " + e);
            }
            this.this$0.loadOpticalAnim();
        }
    }

    public OnScreenFingerOverlayUtils(Context context, OnScreenFingerprintUiMech onScreenFingerprintUiMech, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.context = context;
        this.uiMech = onScreenFingerprintUiMech;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerOverlayUtils$mOverlayReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                KgdLogUtil.i("OnScreenFingerOverlayUtils", "onReceive ACTION_OVERLAY_CHANGED");
                OnScreenFingerOverlayUtils onScreenFingerOverlayUtils = this.this$0;
                OnScreenFingerOverlayUtils$playSound$2 onScreenFingerOverlayUtils$playSound$2 = new OnScreenFingerOverlayUtils$playSound$2(1);
                onScreenFingerOverlayUtils$playSound$2.this$0 = onScreenFingerOverlayUtils;
                VarHandle.storeStoreFence();
                KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerOverlayUtils$playSound$2);
            }
        };
        this.mOverlayReceiver = broadcastReceiver;
        this.mOverlayManager = (OverlayManager) context.getSystemService(OverlayManager.class);
        this.mSoundPool = new SoundPool(1, 1, 0);
        this.mSwitchHelper = OnScreenFpSwitchHelper.Companion.getInstance(context);
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.mSwitchHelper;
        if (onScreenFpSwitchHelper != null) {
            onScreenFpSwitchHelper.registerListener(this);
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.OVERLAY_CHANGED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart("com.android.systemui", 0);
        context.registerReceiverAsUser(broadcastReceiver, UserHandle.ALL, intentFilter, null, null, 2);
        if (keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.isFingerprintUnlockPossible(KeyguardUpdateMonitor.getCurrentUser())) {
            OnScreenFpSwitchHelper onScreenFpSwitchHelper2 = this.mSwitchHelper;
            if (onScreenFpSwitchHelper2 == null || !onScreenFpSwitchHelper2.isNewStyle) {
                enableOrCheckOverlayAnim(true, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE);
            } else {
                enableOrCheckOverlayAnim(true, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON);
                enableOrCheckOverlayAnim(true, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_PRESS);
            }
        }
    }

    public static final List access$getOverlayInfoList(OnScreenFingerOverlayUtils onScreenFingerOverlayUtils, String str) {
        String str2 = KeyguardUtils.Companion.getMAP_FINGERPRINT_ANIM_KEY_TO_CATEGORY().get(str);
        ArrayList arrayList = new ArrayList();
        if (str2 != null && str2.length() != 0) {
            OverlayManager overlayManager = onScreenFingerOverlayUtils.mOverlayManager;
            List overlayInfosForTarget = overlayManager != null ? overlayManager.getOverlayInfosForTarget("com.android.systemui", UserHandle.CURRENT) : null;
            if (overlayInfosForTarget != null) {
                List<OverlayInfo> list = overlayInfosForTarget;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (OverlayInfo overlayInfo : list) {
                    if (str2.equals(overlayInfo.category)) {
                        arrayList.add(overlayInfo);
                    }
                    arrayList2.add(Unit.INSTANCE);
                }
            }
        }
        return arrayList;
    }

    public static final String access$getOverlayPackageByName(OnScreenFingerOverlayUtils onScreenFingerOverlayUtils, List list, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OverlayInfo overlayInfo = (OverlayInfo) it.next();
            Bundle bundle = onScreenFingerOverlayUtils.context.getPackageManager().getApplicationInfo(overlayInfo.packageName, 128).metaData;
            String string = bundle.getString(KeyguardUtils.FINGERPRINT_NAME, "anim_199");
            if (KeyguardUtils.Companion.getSET_FINGERPRINT_ANIM_KEY_WITH_ICON().contains(str2)) {
                onScreenFingerOverlayUtils.isSupportDarkResValue = bundle.getBoolean("support_dark_res");
            }
            KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("getOverlayPackageByName , name= ", string, ",packageName:", overlayInfo.packageName, TAG);
            if (TextUtils.equals(str, string)) {
                return overlayInfo.packageName;
            }
        }
        return null;
    }

    public final void enableOrCheckOverlayAnim(boolean z, String str) {
        String onScreenFingerprintAnimStyle = KeyguardUtils.Companion.getOnScreenFingerprintAnimStyle(this.context, str);
        KgdLogUtil.i(TAG, "enableOrCheckOverlayAnim, key:" + str + ", settings:" + onScreenFingerprintAnimStyle);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$key = str;
        anonymousClass1.this$0 = this;
        anonymousClass1.$settings = onScreenFingerprintAnimStyle;
        anonymousClass1.$isEnabledOverlay = z;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
    }

    public final boolean isSupportDarkRes() {
        return (!this.isSupportDarkResValue || this.isThirdThemeWithFP || KeyguardUtils.Companion.getKeyguardUtils(this.context).isFpGlobalThemeEnable) ? false : true;
    }

    public final void loadOpticalAnim() throws Resources.NotFoundException {
        this.uiMech.loadAnimDrawables();
        try {
            SoundPool soundPool = this.mSoundPool;
            this.mOpticalTouchSound = soundPool != null ? soundPool.load(this.context.createContextAsUser(UserHandle.of(this.keyguardUpdateMonitor.getUserId()), 0), R.raw.front_finger_sound, 1) : -1;
        } catch (Exception e) {
            this.mOpticalTouchSound = -1;
            KgdLogUtil.e(TAG, "loadOpticalAnim , " + e);
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper.OnScreenFingerprintSwitchUpdateListener
    public void onOsFingerprintAnimSwitchChange(String str, String str2, boolean z, boolean z2) {
        if (!TextUtils.equals(this.mOpticalAnimType.get(str), str2) || z) {
            if (str2 != null) {
                this.mOpticalAnimType.put(str, str2);
            }
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
            if (keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.isFingerprintUnlockPossible(KeyguardUpdateMonitor.getCurrentUser()) || this.uiMech.getHasInitFp()) {
                enableOrCheckOverlayAnim(z2, str);
            }
        }
    }

    public final void setIsOverlayReplacing(boolean z) {
        OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.mSwitchHelper;
        onScreenFpSwitchHelper.getClass();
        onScreenFpSwitchHelper.setIsOverlayReplacing(z);
    }

    public final void setSupportDarkResValue(boolean z) {
        this.isSupportDarkResValue = z;
    }

    public final void setThirdThemeWithFP(boolean z) {
        this.isThirdThemeWithFP = z;
    }
}
