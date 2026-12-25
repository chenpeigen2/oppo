package com.oplus.systemui.keyguard.lockdead;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.OplusKgdLockdeadMsgViewController;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockDeadUtil {
    private static final String ACTION_LOCK_DEAD_SCREEN_ON = "oplus.find.intent.action.LOCK_DEAD_SCREEN_ON";
    private static final String ACTION_LOCK_DEAD_UNLOCK = "oplus.find.intent.action.LOCK_DEAD_UNLOCK";
    private static final String ACTION_POWER_OFF_TO_FIND_PHONE = "oplus.find.intent.action.POWER_OFF_TO_FIND_PHONE";
    private static final String EXTRA_CALL_PACKAGE = "call_package";
    public static final LockDeadUtil INSTANCE = new LockDeadUtil();
    public static final String LOCK_DEAD_STATE = "lock_dead_state";
    private static final String PERMISSION_COMPONENT_SAFE = "oplus.permission.OPLUS_COMPONENT_SAFE";
    private static final String SETTINGS_FIND_PHONE_LEAVE_NUM = "find_phone_leave_num";
    private static final String SETTINGS_FIND_PHONE_SWITCH = "findmyphone_switch";
    private static final String SUPPORT_METADATA = "find.support.DecoupleLock";
    private static final String TAG = "LockDeadUtil";
    public static boolean isLockDeadState = false;
    public static int sFindPhoneOccludedViewState = -1;
    public static int sFindPhonePkgExsitState = -1;
    private static String sFindPhonePkgName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.lockdead.LockDeadUtil$sendUnlockBroadcast$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ Context $context;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    try {
                        Intent intent = new Intent(LockDeadUtil.ACTION_LOCK_DEAD_UNLOCK);
                        intent.setPackage(LockDeadUtil.getFindPhonePkgName(this.$context));
                        intent.putExtra(LockDeadUtil.EXTRA_CALL_PACKAGE, this.$context.getPackageName());
                        this.$context.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
                        LockDeadUtil.closeLockDeadState(this.$context);
                        break;
                    } catch (Exception e) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "LockDeadUtil-->".concat("sendUnlockBroadcast() e: " + e));
                            return;
                        }
                        return;
                    }
                case 1:
                    try {
                        Intent intent2 = new Intent(LockDeadUtil.ACTION_LOCK_DEAD_SCREEN_ON);
                        intent2.putExtra(LockDeadUtil.EXTRA_CALL_PACKAGE, this.$context.getPackageName());
                        intent2.setPackage(LockDeadUtil.getFindPhonePkgName(this.$context));
                        this.$context.sendBroadcast(intent2, "oplus.permission.OPLUS_COMPONENT_SAFE");
                        break;
                    } catch (Exception e2) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "LockDeadUtil-->".concat("sendScreenOnBroadcast() e: " + e2));
                        }
                        return;
                    }
                default:
                    try {
                        Intent intent3 = new Intent(LockDeadUtil.ACTION_POWER_OFF_TO_FIND_PHONE);
                        intent3.setPackage(LockDeadUtil.getFindPhonePkgName(this.$context));
                        this.$context.sendBroadcast(intent3, "oplus.permission.OPLUS_COMPONENT_SAFE");
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "LockDeadUtil-->sendShutDownBroadcast() ACTION_POWER_OFF_TO_FIND_PHONE oplus.find.intent.action.POWER_OFF_TO_FIND_PHONE");
                            break;
                        }
                    } catch (Exception e3) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "LockDeadUtil-->".concat("sendShutDownBroadcast() e: " + e3));
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
    }

    public static final void closeLockDeadState(Context context) {
        Settings.Secure.putInt(context.getContentResolver(), LOCK_DEAD_STATE, 0);
        OplusKgdLockdeadMsgViewController.Companion.getInstance(context).unbindCustomizedLockDeadViewService();
        isLockDeadState = false;
    }

    public static final String getFindPhonePkgName(Context context) {
        if (TextUtils.isEmpty(sFindPhonePkgName)) {
            sFindPhonePkgName = context.getString(R.string.findphone_package);
        }
        return sFindPhonePkgName;
    }

    public static final String getLockDeadPhoneMsg(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), SETTINGS_FIND_PHONE_LEAVE_NUM);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String getPhoneNumber(String str) {
        if (str == null || str.length() == 0) {
            return " ";
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '\n', 0, false, 6);
        return iIndexOf$default == -1 ? str : str.substring(0, iIndexOf$default);
    }

    public static final boolean isUseKeyguardLockDeadView(Context context) {
        if (INSTANCE.isSupportFindPhoneOccludedView(context)) {
            return false;
        }
        return isLockDeadState;
    }

    public static final void sendScreenOnBroadcast(Context context) {
        if (!INSTANCE.isSupportFindPhoneOccludedView(context)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockDeadUtil-->sendScreenOnBroadcast() not support find phone occluded view!");
                return;
            }
            return;
        }
        if (!isLockDeadState) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockDeadUtil-->sendScreenOnBroadcast() not in lock dead state.");
                return;
            }
            return;
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(1);
        anonymousClass3.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass3);
    }

    public static final void sendShutDownBroadcast(Context context) {
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), SETTINGS_FIND_PHONE_SWITCH) == 1) {
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(2);
                anonymousClass3.$context = context;
                VarHandle.storeStoreFence();
                companion.runOnWorkThread(anonymousClass3);
                return;
            }
        } catch (Exception e) {
            KgdLogUtil.w(TAG, "isFindPhoneEnable e: " + e);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "LockDeadUtil-->sendShutDownBroadcast() isFindPhoneEnable false ");
        }
    }

    public static final void sendUnlockBroadcast(Context context) {
        if (!INSTANCE.isSupportFindPhoneOccludedView(context)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockDeadUtil-->sendUnlockBroadcast() not support find phone occluded view!");
                return;
            }
            return;
        }
        if (!isLockDeadState) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockDeadUtil-->sendUnlockBroadcast() not in lock dead state.");
                return;
            }
            return;
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
        anonymousClass3.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass3);
    }

    public static final void updateLockDeadState(Context context) {
        try {
            boolean z = true;
            if (1 != Settings.Secure.getInt(context.getContentResolver(), LOCK_DEAD_STATE, 0)) {
                z = false;
            }
            isLockDeadState = z;
            if (z) {
                OplusKgdLockdeadMsgViewController.Companion.getInstance(context).bindCustomizedLockDeadViewService();
            }
        } catch (Exception unused) {
            isLockDeadState = false;
        }
    }

    public final boolean isSupportFindPhoneOccludedView(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        int i = sFindPhoneOccludedViewState;
        if (i != -1) {
            return i == 1;
        }
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return false;
        }
        int i2 = sFindPhonePkgExsitState;
        if (i2 == -1) {
            boolean zHasPackage = KeyguardUtils.Companion.hasPackage(context, getFindPhonePkgName(context));
            sFindPhonePkgExsitState = zHasPackage ? 1 : 0;
            if (!zHasPackage) {
                return false;
            }
        } else if (i2 != 1) {
            return false;
        }
        try {
            String findPhonePkgName = getFindPhonePkgName(context);
            ApplicationInfo applicationInfo = findPhonePkgName != null ? packageManager.getApplicationInfo(findPhonePkgName, 128) : null;
            if (applicationInfo == null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "LockDeadUtil-->isSupportFindPhoneOccludedView() appInfo is null.");
                }
                return false;
            }
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                boolean z = bundle.getBoolean(SUPPORT_METADATA);
                sFindPhoneOccludedViewState = z ? 1 : 0;
                return z;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LockDeadUtil-->isSupportFindPhoneOccludedView() metaData is null.");
            }
            return false;
        } catch (Exception e) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                return false;
            }
            Log.d("SystemUi--Keyguard", "LockDeadUtil-->".concat("isSupportFindPhoneOccludedView() e: " + e));
            return false;
        }
    }
}
