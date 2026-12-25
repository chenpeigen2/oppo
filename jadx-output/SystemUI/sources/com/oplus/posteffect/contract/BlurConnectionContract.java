package com.oplus.posteffect.contract;

import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BlurConnectionContract {
    public static final String READY_KEY_BUFFER = "on_blur_ready_blur_buffer";
    public static final String READY_KEY_BUFFER_ROTATION = "on_blur_ready_buffer_rotation";
    public static final String READY_KEY_BUFFER_SCALE = "on_blur_ready_buffer_scale";
    public static final String READY_KEY_BUFFER_SIZE = "on_blur_ready_buffer_size";
    public static final String READY_KEY_CAPTURE_REGION = "on_blur_ready_capture_region";
    public static final String READY_KEY_DRAWABLES = "on_blur_ready_drawable_ids";

    public static final HardwareBuffer getBlurReadyBuffer(Bundle bundle, int i) {
        return (HardwareBuffer) bundle.getParcelable(BaseContractKt.getIndexedDataKey(READY_KEY_BUFFER, i), HardwareBuffer.class);
    }

    public static final int getBlurReadyBufferRotation(Bundle bundle) {
        return bundle.getInt(READY_KEY_BUFFER_ROTATION, -1);
    }

    public static final float getBlurReadyBufferScale(Bundle bundle) {
        return bundle.getFloat(READY_KEY_BUFFER_SCALE, 1.0f);
    }

    public static final int getBlurReadyBufferSize(Bundle bundle) {
        return bundle.getInt(READY_KEY_BUFFER_SIZE, 1);
    }

    public static final Rect getBlurReadyCaptureRegion(Bundle bundle) {
        Rect rect = (Rect) bundle.getParcelable(READY_KEY_CAPTURE_REGION, Rect.class);
        return rect != null ? new Rect(rect) : new Rect();
    }

    public static final ArrayList<Integer> getBlurReadyDrawables(Bundle bundle, int i) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(BaseContractKt.getIndexedDataKey(READY_KEY_DRAWABLES, i));
        return integerArrayList == null ? new ArrayList<>() : integerArrayList;
    }

    public static final void putBlurReadyData(Bundle bundle, ArrayList<Integer> arrayList, HardwareBuffer hardwareBuffer, int i, float f, Rect rect) {
        bundle.putInt(READY_KEY_BUFFER_SIZE, 1);
        bundle.putIntegerArrayList(BaseContractKt.getIndexedDataKey(READY_KEY_DRAWABLES, 0), arrayList);
        bundle.putParcelable(BaseContractKt.getIndexedDataKey(READY_KEY_BUFFER, 0), hardwareBuffer);
        bundle.putInt(READY_KEY_BUFFER_ROTATION, i);
        bundle.putFloat(READY_KEY_BUFFER_SCALE, f);
        bundle.putParcelable(READY_KEY_CAPTURE_REGION, new Rect(rect));
    }

    public static final void putMergedBlurReadyData(Bundle bundle, List<? extends ArrayList<Integer>> list, List<HardwareBuffer> list2, int i, float f, Rect rect) {
        int size = list2.size();
        if (size == 0 || size != list.size()) {
            return;
        }
        bundle.putInt(READY_KEY_BUFFER_SIZE, size);
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList<Integer> arrayList = list.get(i2);
            HardwareBuffer hardwareBuffer = list2.get(i2);
            bundle.putIntegerArrayList(BaseContractKt.getIndexedDataKey(READY_KEY_DRAWABLES, i2), arrayList);
            bundle.putParcelable(BaseContractKt.getIndexedDataKey(READY_KEY_BUFFER, i2), hardwareBuffer);
        }
        bundle.putInt(READY_KEY_BUFFER_ROTATION, i);
        bundle.putFloat(READY_KEY_BUFFER_SCALE, f);
        bundle.putParcelable(READY_KEY_CAPTURE_REGION, new Rect(rect));
    }
}
