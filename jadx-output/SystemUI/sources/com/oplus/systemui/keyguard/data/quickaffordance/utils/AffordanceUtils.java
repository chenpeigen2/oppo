package com.oplus.systemui.keyguard.data.quickaffordance.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AffordanceUtils {
    public static final AffordanceUtils INSTANCE = new AffordanceUtils();
    private static final String TAG = "AffordanceUtils";
    public static boolean isNeedMultiAppChooser;

    public static final CharSequence getApplicationLabel(Context context, String str, int i) {
        Object objM10817constructorimpl;
        try {
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            return packageManager.getApplicationInfoAsUser(str, 0, UserHandle.getUserId(i)).loadLabel(packageManager);
        }
        objM10817constructorimpl = Result.m10817constructorimpl(null);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.e(TAG, "getApplicationLabel failed", thM10818exceptionOrNullimpl);
        }
        return "";
    }

    public static final boolean isAppInstalled(Context context, String str, boolean z) {
        Object objM10817constructorimpl;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z) {
            return OplusMultiAppManager.getInstance().getMultiAppList(0).contains(str);
        }
        try {
            z = context.getPackageManager().getPackageInfoAsUser(str, 0, OsBinderCacheUtils.getCurrentUserId()) != null;
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.e(TAG, "isAppInstalled", thM10818exceptionOrNullimpl);
        }
        return z;
    }

    public static final boolean isAppUnavailable(Context context, String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            if (!isAppInstalled(context, str, z)) {
                KgdLogUtil.i(TAG, "app uninstall, pkg=" + str + ", isCloned=" + z);
                return true;
            }
            if (isComponentDisabled(context, str, str2)) {
                KgdLogUtil.i(TAG, CarZone$$ExternalSyntheticOutline0.m("app is , pkg=", str, ", className=", str2, "  is disable"));
                return true;
            }
            if (ProtectAppHelper.Companion.getInstance(context).isHidden(str, z, 0)) {
                KgdLogUtil.i(TAG, "app is hidden, pkg=" + str + ", isCloned=" + z);
                return true;
            }
        }
        return false;
    }

    public static final boolean isComponentDisabled(Context context, String str, String str2) {
        Object objM10817constructorimpl;
        int componentEnabledSetting;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                componentEnabledSetting = context.getApplicationContext().getPackageManager().getComponentEnabledSetting(new ComponentName(str, str2));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (componentEnabledSetting == 2 || componentEnabledSetting == 3 || componentEnabledSetting == 4) {
                return true;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.e(TAG, "isAppDisabled:Failed", thM10818exceptionOrNullimpl);
            }
        }
        return false;
    }

    public static final boolean isIntentAvailable(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, 1).size() > 0;
    }

    public static final void startActivityDirectly(Context context, Intent intent, int i, boolean z, String str) {
        Object objM10817constructorimpl;
        if (intent == null) {
            return;
        }
        KgdLogUtil.i(TAG, "startActivityDirectly action=" + intent.getAction() + ", userId=" + i);
        try {
            context.startActivityAsUser(intent, intent.getExtras(), new UserHandle(i));
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.e(TAG, "startActivityDirectly failed ", thM10818exceptionOrNullimpl);
        }
    }

    public static final void startActivityUnlocked(Context context, ActivityStarter activityStarter, Intent intent, int i) {
        AffordanceUtils$startActivityUnlocked$postKeyguardAction$1 affordanceUtils$startActivityUnlocked$postKeyguardAction$1 = new AffordanceUtils$startActivityUnlocked$postKeyguardAction$1();
        affordanceUtils$startActivityUnlocked$postKeyguardAction$1.$userId = i;
        affordanceUtils$startActivityUnlocked$postKeyguardAction$1.$context = context;
        affordanceUtils$startActivityUnlocked$postKeyguardAction$1.$intent = intent;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(affordanceUtils$startActivityUnlocked$postKeyguardAction$1, null, true);
    }

    public final void setNeedMultiAppChooser(boolean z) {
        isNeedMultiAppChooser = z;
    }
}
