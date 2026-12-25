package com.oplus.keyguard.security.verify;

import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.verify.RpmbResultParser;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.nio.charset.StandardCharsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class RpmbCheckTask$$ExternalSyntheticLambda1 {
    public /* synthetic */ RpmbCheckTask f$0;

    public final void onChecked(boolean z, byte[] bArr) {
        RpmbCheckTask rpmbCheckTask = this.f$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("checkRpmbWhenInput(), checkToken, matched=", "RpmbCheckTask", z);
        if (z) {
            int i = rpmbCheckTask.mRequestedQuality;
            String str = rpmbCheckTask.mVerifyEntry;
            if (bArr == null || bArr.length != 64) {
                KgdLogUtil.w("RpmbChecker", "modifyPasswordPrivacyByChallenge challenge null");
                return;
            }
            MethodType methodType = MethodType.CE_CMD_PMS_MODIFY;
            MethodBuffer methodBuffer = new MethodBuffer(methodType);
            int i2 = 2;
            methodBuffer.appendIntParam(MethodParamType.PMS_TYPE_T, 2);
            methodBuffer.appendBytes(MethodBuffer.getParamBuffer(MethodParamType.PMS_CHALLENGE_T, bArr));
            methodBuffer.appendIntParam(MethodParamType.PMS_INFO_TYPE_T, 1);
            if (i == 0) {
                i2 = 0;
            } else if (i == 65536) {
                i2 = 5;
            } else if (i != 131072) {
                if (i == 196608) {
                    i2 = 3;
                } else if (i == 262144 || i == 327680) {
                    i2 = 4;
                }
            }
            methodBuffer.appendIntParam(MethodParamType.PMS_PWD_TYPE_T, i2);
            byte[] bArr2 = new byte[32];
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            methodBuffer.appendBytes(MethodBuffer.getParamBuffer(MethodParamType.PMS_INFO_BUFFER_T, bArr2));
            byte[] bArrBuildBuffer = methodBuffer.buildBuffer();
            try {
                RpmbChannel.getInstance().getClass();
                RpmbResultParser.ResultSummary resultSummary = RpmbResultParser.parse(RpmbChannel.processCmdV2(bArrBuildBuffer));
                if (RpmbChecker.isMethodExecuteSuccess(resultSummary, methodType)) {
                    RpmbResultParser.ResultParam resultParam = resultSummary.getResultParam(MethodParamType.PMS_HANDLER_T);
                    if (resultParam == null) {
                        Log.e("RpmbChecker", "modifyPasswordPrivacyByChallenge, failed, getResultParam null.");
                        return;
                    } else if (!KeyguardUtils.isArrayEmpty(resultParam.getBuffer())) {
                        KgdLogUtil.w("RpmbChecker", "modifyPasswordPrivacyByChallenge succeed");
                        return;
                    }
                }
            } catch (Exception e) {
                KgdLogUtil.e("RpmbChecker", "modifyPasswordPrivacyByChallenge e = " + e.getMessage(), e);
            }
            KgdLogUtil.i("RpmbChecker", "modifyPasswordPrivacyByChallenge fail");
        }
    }
}
