package com.oplus.keyguard.security.verify;

import android.text.TextUtils;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplus.keyguard.security.verify.OplusPasswordChangedCallbackImpl;
import com.oplus.keyguard.security.verify.RpmbResultParser;
import com.oplus.keyguard.security.view.OplusKeyguardInputViewController$setResetButtonVisible$1$1;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RpmbChecker {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface OnCheckPasswordCallback {
        void onChecked(String str, boolean z);
    }

    public static void checkOldPassword(OplusKeyguardInputViewController$setResetButtonVisible$1$1 oplusKeyguardInputViewController$setResetButtonVisible$1$1) {
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        String currentTime = getCurrentTime();
        MethodType methodType = MethodType.CE_CMD_PASSWORD_RETRIEVE_VALIDITY;
        MethodBuffer methodBuffer = new MethodBuffer(methodType);
        methodBuffer.appendIntParam(MethodParamType.PMS_TYPE_USER_ID, currentUser);
        if (!TextUtils.isEmpty(currentTime)) {
            methodBuffer.appendBytes(MethodBuffer.getParamBuffer(MethodParamType.PMS_TYPE_TIME, KeyguardUtils.getUTF8Bytes(currentTime)));
        }
        byte[] bArrBuildBuffer = methodBuffer.buildBuffer();
        try {
            RpmbChannel.getInstance().getClass();
            RpmbResultParser.ResultSummary resultSummary = RpmbResultParser.parse(RpmbChannel.processCmdV2(bArrBuildBuffer));
            if (!isMethodExecuteSuccess(resultSummary, methodType)) {
                KgdLogUtil.e("RpmbChecker", "checkOldPassword methodExecute failed");
                oplusKeyguardInputViewController$setResetButtonVisible$1$1.onChecked(false);
                return;
            }
            RpmbResultParser.ResultParam resultParam = resultSummary.getResultParam(MethodParamType.PMS_TYPE_DATA_VALIDITY);
            if (resultParam == null) {
                KgdLogUtil.e("RpmbChecker", "checkOldPassword resultParam null");
                oplusKeyguardInputViewController$setResetButtonVisible$1$1.onChecked(false);
                return;
            }
            byte[] buffer = resultParam.getBuffer();
            if (KeyguardUtils.isArrayEmpty(buffer)) {
                KgdLogUtil.e("RpmbChecker", "checkOldPassword resultParamBuffer empty");
                oplusKeyguardInputViewController$setResetButtonVisible$1$1.onChecked(false);
                return;
            }
            int iByteArrayToInt = KeyguardUtils.byteArrayToInt(buffer);
            if (iByteArrayToInt == 0) {
                KgdLogUtil.i("RpmbChecker", "checkOldPassword succeed-result=" + iByteArrayToInt);
                oplusKeyguardInputViewController$setResetButtonVisible$1$1.onChecked(true);
                return;
            }
            KgdLogUtil.i("RpmbChecker", "checkOldPassword fail,result=" + iByteArrayToInt);
            oplusKeyguardInputViewController$setResetButtonVisible$1$1.onChecked(false);
        } catch (Exception e) {
            KgdLogUtil.e("RpmbChecker", "checkOldPassword exception: " + e.getMessage());
            oplusKeyguardInputViewController$setResetButtonVisible$1$1.onChecked(false);
        }
    }

    public static void checkPassword(byte[] bArr, boolean z, OnCheckPasswordCallback onCheckPasswordCallback) {
        int i;
        if (z) {
            bArr = new byte[10];
            i = 9;
        } else {
            i = 8;
        }
        if (bArr == null) {
            KgdLogUtil.w("RpmbChecker", "checkPassword Illegal");
        }
        MethodType methodType = MethodType.CE_CMD_PMS_VERIFY;
        MethodBuffer methodBuffer = new MethodBuffer(methodType);
        methodBuffer.appendIntParam(MethodParamType.PMS_TYPE_T, 2);
        methodBuffer.appendIntParam(MethodParamType.PMS_VERIFY_TYPE_T, i);
        methodBuffer.appendBytes(MethodBuffer.getParamBuffer(MethodParamType.PMS_VERIFY_BUFFER_T, bArr));
        byte[] bArrBuildBuffer = methodBuffer.buildBuffer();
        try {
            RpmbChannel.getInstance().getClass();
            RpmbResultParser.ResultSummary resultSummary = RpmbResultParser.parse(RpmbChannel.processCmdV2(bArrBuildBuffer));
            if (!isMethodExecuteSuccess(resultSummary, methodType)) {
                onCheckFailed(onCheckPasswordCallback, "methodExecute failed");
                return;
            }
            if (resultSummary == null) {
                onCheckFailed(onCheckPasswordCallback, "resultSummary null");
                return;
            }
            RpmbResultParser.ResultParam resultParam = resultSummary.getResultParam(MethodParamType.PMS_CHALLENGE_T);
            if (resultParam == null) {
                onCheckFailed(onCheckPasswordCallback, "resultParam null");
                return;
            }
            if (KeyguardUtils.isArrayEmpty(resultParam.getBuffer())) {
                onCheckFailed(onCheckPasswordCallback, "resultParamBuffer empty");
                return;
            }
            RpmbResultParser.ResultParam resultParam2 = resultSummary.getResultParam(MethodParamType.PMS_PWD_INFO_T);
            if (resultParam2 == null) {
                onCheckFailed(onCheckPasswordCallback, "getPwdInfo null");
                return;
            }
            byte[] buffer = resultParam2.getBuffer();
            if (KeyguardUtils.isArrayEmpty(buffer)) {
                onCheckFailed(onCheckPasswordCallback, "pwdBuffer empty");
                return;
            }
            int length = buffer.length - 1;
            while (true) {
                if (length <= 0) {
                    length = 0;
                    break;
                } else if (buffer[length] != 0) {
                    break;
                } else {
                    length--;
                }
            }
            int i2 = length + 1;
            byte[] bArr2 = new byte[i2];
            System.arraycopy(buffer, 0, bArr2, 0, i2);
            String str = new String(bArr2, 0, i2, StandardCharsets.UTF_8);
            KgdLogUtil.i("RpmbChecker", "checkPassword succeed");
            onCheckPasswordCallback.onChecked(str, true);
        } catch (Exception e) {
            onCheckFailed(onCheckPasswordCallback, "exception: " + e.getMessage());
        }
    }

    private static String getCurrentTime() {
        return new SimpleDateFormat("yyyyMMddHHmm", Locale.ENGLISH).format(Calendar.getInstance().getTime());
    }

    public static boolean isMethodExecuteSuccess(RpmbResultParser.ResultSummary resultSummary, MethodType methodType) {
        KgdLogUtil.i("RpmbChecker", "isMethodExecuteSuccess(), methodType = " + methodType);
        if (resultSummary == null) {
            Log.e("RpmbChecker", "isMethodExecuteSuccess(), resultSummary is null");
            OplusKeyguardVerifyManagerExImpl.sRpmbCheckFailedReason = "resultSummaryNull";
            return false;
        }
        MethodType methodType2 = resultSummary.getMethodType();
        if (methodType2 == null) {
            Log.e("RpmbChecker", "isMethodExecuteSuccess(), resultMethodType is null");
            OplusKeyguardVerifyManagerExImpl.sRpmbCheckFailedReason = "resultMethodTypeNull";
            return false;
        }
        if (methodType2.getCode() == methodType.getCode()) {
            if (resultSummary.mIsExeSuccess) {
                return true;
            }
            Log.e("RpmbChecker", "isMethodExecuteSuccess isExeSuccess = false");
            OplusKeyguardVerifyManagerExImpl.sRpmbCheckFailedReason = "resultSummaryIsExeFailed";
            return false;
        }
        Log.e("RpmbChecker", "isMethodExecuteSuccess(), resultMethodType = " + methodType2 + ", methodType = " + methodType);
        OplusKeyguardVerifyManagerExImpl.sRpmbCheckFailedReason = "methodTypeCodeDiff";
        return false;
    }

    public static void onCheckFailed(OnCheckPasswordCallback onCheckPasswordCallback, String str) {
        KgdLogUtil.w("RpmbChecker", "checkPassword fail, reason=".concat(str));
        OplusKeyguardVerifyManagerExImpl.sRpmbCheckFailedReason = str;
        onCheckPasswordCallback.onChecked("", false);
    }

    public static void saveEncryptedSP(byte[] bArr, OplusPasswordChangedCallbackImpl.AnonymousClass1 anonymousClass1) {
        int i;
        byte[] paramBuffer = MethodBuffer.getParamBuffer(MethodParamType.PMS_SP_CIPHER_DATA_T, bArr);
        if (KeyguardUtils.isArrayEmpty(paramBuffer)) {
            Log.e("MethodBuffer", "appendBytes bytes is empty");
            paramBuffer = null;
            i = 0;
        } else {
            i = 1;
        }
        MethodType methodType = MethodType.CE_CMD_PMS_SAVE_SP;
        byte[] bArrConcat = MethodBuffer.concat(MethodBuffer.concat(MethodBuffer.concat(KeyguardUtils.intToByteArray(methodType.getCode()), KeyguardUtils.intToByteArray(StageCoordinatorExt.MIRAGE_ID_BASE)), KeyguardUtils.intToByteArray(i)), paramBuffer);
        try {
            RpmbChannel.getInstance().getClass();
            RpmbResultParser.ResultSummary resultSummary = RpmbResultParser.parse(RpmbChannel.processCmdV2(bArrConcat));
            if (resultSummary == null) {
                KgdLogUtil.e("RpmbChecker", "saveEncryptedSP failed, resultSummary null");
                anonymousClass1.onChecked(false);
            } else if (isMethodExecuteSuccess(resultSummary, methodType)) {
                KgdLogUtil.i("RpmbChecker", "saveEncryptedSP succeed");
                anonymousClass1.onChecked(true);
            } else {
                KgdLogUtil.e("RpmbChecker", "saveEncryptedSP failed, methodExecute failed");
                anonymousClass1.onChecked(false);
            }
        } catch (Exception e) {
            KgdLogUtil.e("RpmbChecker", "saveEncryptedSP exception: " + e.getMessage());
            anonymousClass1.onChecked(false);
        }
    }
}
