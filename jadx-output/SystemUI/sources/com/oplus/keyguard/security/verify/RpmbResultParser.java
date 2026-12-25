package com.oplus.keyguard.security.verify;

import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RpmbResultParser {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ResultParam {
        public byte[] mBuffer;
        public int mBufferLen;
        public MethodParamType mMethodParamType;

        public byte[] getBuffer() {
            return this.mBuffer;
        }

        public int getBufferLen() {
            return this.mBufferLen;
        }

        public MethodParamType getMethodParamType() {
            return this.mMethodParamType;
        }

        public void setBuffer(byte[] bArr) {
            this.mBuffer = bArr;
        }

        public void setBufferLen(int i) {
            this.mBufferLen = i;
        }

        public void setMethodParamType(MethodParamType methodParamType) {
            this.mMethodParamType = methodParamType;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ResultSummary {
        public boolean mIsExeSuccess;
        public MethodType mMethodType;
        public int mParamsNum;
        public HashMap mResultParamMap;

        public MethodType getMethodType() {
            return this.mMethodType;
        }

        public int getParamsNum() {
            return this.mParamsNum;
        }

        public final ResultParam getResultParam(MethodParamType methodParamType) {
            HashMap map = this.mResultParamMap;
            if (map != null) {
                return (ResultParam) map.get(methodParamType);
            }
            return null;
        }

        public HashMap<MethodParamType, ResultParam> getResultParamMap() {
            return this.mResultParamMap;
        }

        public void setIsExeSuccess(boolean z) {
            this.mIsExeSuccess = z;
        }

        public void setMethodType(MethodType methodType) {
            this.mMethodType = methodType;
        }

        public void setParamsNum(int i) {
            this.mParamsNum = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [byte[], com.oplus.keyguard.security.verify.MethodParamType] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static ResultSummary parse(byte[] bArr) {
        MethodType methodType;
        ResultSummary resultSummary;
        MethodParamType methodParamType;
        ?? r2 = 0;
        if (KeyguardUtils.isArrayEmpty(bArr)) {
            Log.e("RpmbResultParser", "parse(), buffer is empty");
            return null;
        }
        ResultSummary resultSummary2 = new ResultSummary();
        resultSummary2.mMethodType = null;
        resultSummary2.mIsExeSuccess = false;
        resultSummary2.mParamsNum = 0;
        resultSummary2.mResultParamMap = new HashMap();
        int length = bArr.length;
        int i = 12;
        if (length < 12) {
            ExifInterface$$ExternalSyntheticOutline1.m(length, "parse(), totalBufferNum = ", "RpmbResultParser");
            return resultSummary2;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 4);
        if (KeyguardUtils.isArrayEmpty(bArrCopyOfRange)) {
            Log.e("RpmbResultParser", "parse(), methodTypeBytes is empty");
            return null;
        }
        int iByteArrayToInt = KeyguardUtils.byteArrayToInt(bArrCopyOfRange);
        if (iByteArrayToInt <= 0) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(iByteArrayToInt, "parse(), invalid methodTypeCode = ", "RpmbResultParser");
            return null;
        }
        MethodType[] methodTypeArrValues = MethodType.values();
        int length2 = methodTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                methodType = null;
                break;
            }
            methodType = methodTypeArrValues[i2];
            if (methodType.getCode() == iByteArrayToInt) {
                break;
            }
            i2++;
        }
        if (methodType == null) {
            Log.e("RpmbResultParser", "parse(), invalid methodType is null");
            return null;
        }
        resultSummary2.setMethodType(methodType);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 4, 8);
        if (KeyguardUtils.isArrayEmpty(bArrCopyOfRange2)) {
            Log.e("RpmbResultParser", "parse(), isExeSuccessBytes is empty");
            return null;
        }
        int iByteArrayToInt2 = KeyguardUtils.byteArrayToInt(bArrCopyOfRange2);
        if (iByteArrayToInt2 != 0) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(iByteArrayToInt2, "parse(), exeResultCode = ", "RpmbResultParser");
            return resultSummary2;
        }
        resultSummary2.setIsExeSuccess(true);
        byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr, 8, 12);
        if (KeyguardUtils.isArrayEmpty(bArrCopyOfRange3)) {
            Log.e("RpmbResultParser", "parse(), paramsNumBytes is empty");
            return null;
        }
        int iByteArrayToInt3 = KeyguardUtils.byteArrayToInt(bArrCopyOfRange3);
        if (iByteArrayToInt3 <= 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(iByteArrayToInt3, "parse(), invalid paramsNum = ", "RpmbResultParser");
            return resultSummary2;
        }
        resultSummary2.setParamsNum(iByteArrayToInt3);
        int i3 = 0;
        while (i3 < iByteArrayToInt3) {
            int i4 = i + 8;
            if (i4 >= length) {
                ResultSummary resultSummary3 = r2;
                Log.e("RpmbResultParser", "parse(), invalid (hasParsedBytesNum + RESULT_PARAM_HEAD_LEN) = " + i4 + ", totalBufferNum = " + length);
                return resultSummary3;
            }
            ResultParam resultParam = new ResultParam();
            resultParam.mMethodParamType = r2;
            resultParam.mBufferLen = 0;
            resultParam.mBuffer = r2;
            int i5 = i + 4;
            byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArr, i, i5);
            if (KeyguardUtils.isArrayEmpty(bArrCopyOfRange4)) {
                ResultSummary resultSummary4 = r2;
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i3, "parse(), methodParamsTypeBytes is empty i = ", "RpmbResultParser");
                return resultSummary4;
            }
            int iByteArrayToInt4 = KeyguardUtils.byteArrayToInt(bArrCopyOfRange4);
            MethodParamType[] methodParamTypeArrValues = MethodParamType.values();
            int length3 = methodParamTypeArrValues.length;
            int i6 = 0;
            MethodParamType methodParamType2 = r2;
            while (true) {
                if (i6 >= length3) {
                    resultSummary = methodParamType2;
                    methodParamType = methodParamType2;
                    break;
                }
                MethodParamType methodParamType3 = methodParamTypeArrValues[i6];
                resultSummary = methodParamType2;
                if (methodParamType3.getCode() == iByteArrayToInt4) {
                    methodParamType = methodParamType3;
                    break;
                }
                i6++;
                methodParamType2 = resultSummary;
            }
            if (methodParamType == null) {
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i3, "parse(), methodParamType is null, i = ", "RpmbResultParser");
                return resultSummary;
            }
            resultParam.setMethodParamType(methodParamType);
            int i7 = i + 8;
            byte[] bArrCopyOfRange5 = Arrays.copyOfRange(bArr, i5, i7);
            if (KeyguardUtils.isArrayEmpty(bArrCopyOfRange5)) {
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i3, "parse(), bufferLenBytes is empty i = ", "RpmbResultParser");
                return resultSummary;
            }
            int iByteArrayToInt5 = KeyguardUtils.byteArrayToInt(bArrCopyOfRange5);
            if (iByteArrayToInt5 > 0) {
                resultParam.setBufferLen(iByteArrayToInt5);
                int bufferLen = resultParam.getBufferLen();
                i5 = i7 + bufferLen;
                if (i5 > length) {
                    StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("parse(), bufferLenBytes is empty i = ", i3, i7, ", hasParsedBytesNum = ", ", bufferlen = ");
                    sbM.append(bufferLen);
                    sbM.append(", totalBufferNum = ");
                    sbM.append(length);
                    Log.e("RpmbResultParser", sbM.toString());
                    return resultSummary;
                }
                byte[] bArrCopyOfRange6 = Arrays.copyOfRange(bArr, i7, i5);
                if (KeyguardUtils.isArrayEmpty(bArrCopyOfRange6)) {
                    WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i3, "parse(), resultBuffer is empty i = ", "RpmbResultParser");
                    return resultSummary;
                }
                resultParam.setBuffer(bArrCopyOfRange6);
                if (resultParam.getMethodParamType() != null) {
                    resultSummary2.mResultParamMap.put(resultParam.getMethodParamType(), resultParam);
                }
            } else {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(i3, "parse(), bufferLen is invalid, i = ", "RpmbResultParser");
            }
            i = i5;
            i3++;
            r2 = resultSummary;
        }
        return resultSummary2;
    }
}
