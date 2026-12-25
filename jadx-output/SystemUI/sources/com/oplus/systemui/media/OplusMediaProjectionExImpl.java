package com.oplus.systemui.media;

import android.app.Activity;
import android.content.Intent;
import android.content.OplusBaseIntentAddon;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.media.projection.IMediaProjection;
import android.os.UserHandle;
import android.os.customize.OplusCustomizeRestrictionManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.OplusMediaProjectionEx;
import com.android.systemui.mediaprojection.MediaProjectionServiceHelper;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.media.projection.OplusMediaProjectionManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaProjectionExImpl extends OplusMediaProjectionEx {
    public static final Companion Companion = new Companion();
    private static final String KEY_DEVICE_POLICY_THIRD_PARTY_FORBID = "persist.sys.oplus.customize.thirdparty.forbcap";
    private static final String KEY_DEVICE_POLICY_THIRD_PARTY_WHITE_LIST = "persist.sys.oplus.customize.thirdparty.exception.list";
    private static final String NAME_METHOD_VOIP_RECORD_LIST = "isAppInCustomVoipRecordList";
    private static final String TAG = "MediaProjectionPermissionActivityEx";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Intent getMediaProjectionIntent(int i, String str) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(MediaProjectionServiceHelper.Companion.createOrReuseProjection(i, str, false, 0, 0));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e(LogUtil.TAG_COMMON, TAG, "Error granting projection permission for system record, " + thM10818exceptionOrNullimpl.getMessage(), thM10818exceptionOrNullimpl);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        IMediaProjection iMediaProjection = (IMediaProjection) objM10817constructorimpl;
        if (iMediaProjection != null) {
            return new Intent().putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", iMediaProjection.asBinder());
        }
        return null;
    }

    @Override // com.android.systemui.media.OplusMediaProjectionEx
    public boolean checkIsSystemScreenRecord(Activity activity, String str, PackageManager packageManager, int i) throws Resources.NotFoundException {
        if (packageManager.checkPermission("oplus.permission.OPLUS_COMPONENT_SAFE", str) == 0) {
            for (String str2 : activity.getResources().getStringArray(R.array.media_projection_permission_white_list)) {
                if (Intrinsics.areEqual(str2, str)) {
                    Intent mediaProjectionIntent = getMediaProjectionIntent(i, str);
                    if (mediaProjectionIntent != null) {
                        activity.setResult(-1, mediaProjectionIntent);
                    }
                    activity.finish();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    @Override // com.android.systemui.media.OplusMediaProjectionEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean forbidRecordScreenState(android.app.Activity r4, java.lang.String r5) {
        /*
            r3 = this;
            android.os.customize.OplusCustomizeRestrictionManager r3 = android.os.customize.OplusCustomizeRestrictionManager.getInstance(r4)
            boolean r3 = r3.getForbidRecordScreenState()
            r0 = 0
            r1 = 1
            if (r3 == 0) goto Le
        Lc:
            r3 = r1
            goto L32
        Le:
            android.os.oplusdevicepolicy.OplusDevicepolicyManager r3 = android.os.oplusdevicepolicy.OplusDevicepolicyManager.getInstance()
            java.lang.String r2 = "persist.sys.oplus.customize.thirdparty.forbcap"
            boolean r2 = r3.getBoolean(r2, r1, r0)
            if (r2 == 0) goto L31
            java.lang.String r2 = "persist.sys.oplus.customize.thirdparty.exception.list"
            java.util.List r3 = r3.getList(r2, r1)
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 != 0) goto Lc
            if (r3 != 0) goto L2b
            goto Lc
        L2b:
            boolean r3 = r3.contains(r5)
            r3 = r3 ^ r1
            goto L32
        L31:
            r3 = r0
        L32:
            if (r3 == 0) goto L49
            r3 = 2131954545(0x7f130b71, float:1.9545592E38)
            java.lang.String r3 = r4.getString(r3)
            android.widget.Toast r3 = android.widget.Toast.makeText(r4, r3, r0)
            r3.show()
            r4.setResult(r0)
            r4.finish()
            return r1
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.OplusMediaProjectionExImpl.forbidRecordScreenState(android.app.Activity, java.lang.String):boolean");
    }

    @Override // com.android.systemui.media.OplusMediaProjectionEx
    public int getUid(int i, Intent intent) {
        int callingUid = OplusBaseIntentAddon.getCallingUid(intent);
        int i2 = OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(UserHandle.getUserId(callingUid))) ? callingUid : i;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(callingUid, "MediaProjectionPermissionActivityEx-->", "SystemUi--Common", FloatList$$ExternalSyntheticOutline0.m("getUid: uid = ", i2, i, ", applicationInfoUid = ", ", callingUid = "));
        }
        return i2;
    }

    @Override // com.android.systemui.media.OplusMediaProjectionEx
    public boolean isAppInCustomVoIPRecordList(Activity activity, String str, int i) {
        Object objM10817constructorimpl;
        Boolean bool;
        OplusCustomizeRestrictionManager oplusCustomizeRestrictionManager = OplusCustomizeRestrictionManager.getInstance(activity.getApplicationContext());
        boolean zBooleanValue = false;
        if (oplusCustomizeRestrictionManager != null) {
            try {
                Method method = oplusCustomizeRestrictionManager.getClass().getMethod(NAME_METHOD_VOIP_RECORD_LIST, String.class);
                if (method != null) {
                    Object objInvoke = method.invoke(oplusCustomizeRestrictionManager, str);
                    bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                } else {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                        Log.d("SystemUi--Common", "MediaProjectionPermissionActivityEx-->isAppInCustomVoipRecordList(), method = null ");
                    }
                    bool = Boolean.FALSE;
                }
                objM10817constructorimpl = Result.m10817constructorimpl(bool);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.e$default(LogUtil.TAG_COMMON, TAG, FileProvider$$ExternalSyntheticOutline0.m("isAppInCustomVoipRecordList(), invoke, exception = ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
            }
            Boolean bool2 = Boolean.FALSE;
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = bool2;
            }
            Boolean bool3 = (Boolean) objM10817constructorimpl;
            if (bool3 != null) {
                zBooleanValue = bool3.booleanValue();
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isAppInCustomVoipRecordList(), result = ", "MediaProjectionPermissionActivityEx-->", "SystemUi--Common", zBooleanValue);
        }
        if (zBooleanValue) {
            activity.setResult(-1, getMediaProjectionIntent(i, str));
            activity.finish();
        }
        return zBooleanValue;
    }

    @Override // com.android.systemui.media.OplusMediaProjectionEx
    public void stopMediaProjection(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            OplusMediaProjectionManager.class.getDeclaredMethod("stopMediaProjection", String.class).invoke(OplusMediaProjectionManager.getInstance(), str);
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, FileProvider$$ExternalSyntheticOutline0.m("stopMediaProjection by package error msg ", e.getMessage()), null, 8);
        }
    }
}
