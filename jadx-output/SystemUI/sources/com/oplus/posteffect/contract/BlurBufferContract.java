package com.oplus.posteffect.contract;

import android.hardware.HardwareBuffer;
import android.os.Bundle;
import com.oplus.posteffect.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class BlurBufferContract {
    public static final String KEY_BLUR_RESULT_CODE = "blur_buffers_success";
    public static final String KEY_BUFFER_SIZE = "blur_buffers_buffer_size";
    public static final String KEY_INPUT_BUFFER = "blur_buffers_input";
    public static final String KEY_OUTPUT_BUFFER = "blur_buffers_output";
    public static final String KEY_RADIUS = "blur_buffers_radius";
    private static final String TAG = "BlurBuffersContract";

    public static final List<BlurBufferRequest> getBlurBufferRequests(Bundle bundle) {
        int i = bundle.getInt(KEY_BUFFER_SIZE, 0);
        if (i <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            HardwareBuffer hardwareBuffer = (HardwareBuffer) bundle.getParcelable(BaseContractKt.getIndexedDataKey(KEY_INPUT_BUFFER, i2), HardwareBuffer.class);
            float f = bundle.getFloat(BaseContractKt.getIndexedDataKey(KEY_RADIUS, i2), 0.0f);
            if (hardwareBuffer == null || hardwareBuffer.isClosed()) {
                Log.e(TAG, "[getBlurBufferRequests] no available input at pos=" + i2);
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (f <= 0.0f) {
                Log.e(TAG, "[getBlurBufferRequests] illegal radius=" + f + " at pos=" + i2);
                return CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(new BlurBufferRequest(hardwareBuffer, f));
        }
        return arrayList;
    }

    public static final int getBlurBufferResultCode(Bundle bundle, int i) {
        return bundle.getInt(KEY_BLUR_RESULT_CODE, i);
    }

    public static final List<HardwareBuffer> getBlurBuffers(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(KEY_OUTPUT_BUFFER, HardwareBuffer.class);
        return parcelableArrayList == null ? CollectionsKt__CollectionsKt.emptyList() : parcelableArrayList;
    }

    public static final void putBlurBufferRequest(Bundle bundle, BlurBufferRequest blurBufferRequest) {
        bundle.putInt(KEY_BUFFER_SIZE, 1);
        bundle.putParcelable(BaseContractKt.getIndexedDataKey(KEY_INPUT_BUFFER, 0), blurBufferRequest.getInputBuffer());
        bundle.putFloat(BaseContractKt.getIndexedDataKey(KEY_RADIUS, 0), blurBufferRequest.getRadius());
    }

    public static final void putBlurBufferRequests(Bundle bundle, List<BlurBufferRequest> list) {
        if (list.isEmpty()) {
            return;
        }
        bundle.putInt(KEY_BUFFER_SIZE, list.size());
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            BlurBufferRequest blurBufferRequest = (BlurBufferRequest) obj;
            bundle.putParcelable(BaseContractKt.getIndexedDataKey(KEY_INPUT_BUFFER, i), blurBufferRequest.getInputBuffer());
            bundle.putFloat(BaseContractKt.getIndexedDataKey(KEY_RADIUS, i), blurBufferRequest.getRadius());
            i = i2;
        }
    }

    public static final void putBlurBufferResult(Bundle bundle, ArrayList<HardwareBuffer> arrayList) {
        bundle.putInt(KEY_BLUR_RESULT_CODE, 1);
        bundle.putParcelableArrayList(KEY_OUTPUT_BUFFER, arrayList);
    }

    public static final void putBlurBufferResult(Bundle bundle, int i) {
        bundle.putInt(KEY_BLUR_RESULT_CODE, i);
    }

    public static final void putBlurBufferRequests(Bundle bundle, List<HardwareBuffer> list, float[] fArr) {
        int size = list.size();
        if (size != fArr.length) {
            Log.e(TAG, "[putBlurBufferRequests] missing blur radius param");
            return;
        }
        bundle.putInt(KEY_BUFFER_SIZE, size);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i >= 0) {
                bundle.putParcelable(BaseContractKt.getIndexedDataKey(KEY_INPUT_BUFFER, i), (HardwareBuffer) obj);
                bundle.putFloat(BaseContractKt.getIndexedDataKey(KEY_RADIUS, i), fArr[i]);
                i = i2;
            } else {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
        }
    }
}
