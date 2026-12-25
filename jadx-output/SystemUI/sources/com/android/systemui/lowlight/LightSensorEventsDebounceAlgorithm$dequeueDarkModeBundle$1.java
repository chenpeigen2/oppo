package com.android.systemui.lowlight;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LightSensorEventsDebounceAlgorithm this$0;

    public /* synthetic */ LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (this.this$0.callback != null) {
                    try {
                        ArrayList<Float> arrayListRemove = this.this$0.getBundlesQueueDarkMode().remove(0);
                        LightSensorEventsDebounceAlgorithm lightSensorEventsDebounceAlgorithm = this.this$0;
                        arrayListRemove.getClass();
                        lightSensorEventsDebounceAlgorithm.setBundleDarkMode(arrayListRemove);
                        if (LightSensorEventsDebounceAlgorithm.DEBUG) {
                            ExifInterface$$ExternalSyntheticOutline1.m(this.this$0.getBundleDarkMode().size(), "dequeued a dark mode bundle of size ", "LightDebounceAlgorithm");
                            break;
                        }
                    } catch (IndexOutOfBoundsException unused) {
                        return;
                    }
                }
                break;
            case 1:
                if (this.this$0.callback != null) {
                    try {
                        ArrayList<Float> arrayListRemove2 = this.this$0.getBundlesQueueLightMode().remove(0);
                        LightSensorEventsDebounceAlgorithm lightSensorEventsDebounceAlgorithm2 = this.this$0;
                        arrayListRemove2.getClass();
                        lightSensorEventsDebounceAlgorithm2.setBundleLightMode(arrayListRemove2);
                        if (LightSensorEventsDebounceAlgorithm.DEBUG) {
                            ExifInterface$$ExternalSyntheticOutline1.m(this.this$0.getBundleLightMode().size(), "dequeued a light mode bundle of size ", "LightDebounceAlgorithm");
                            break;
                        }
                    } catch (IndexOutOfBoundsException unused2) {
                        return;
                    }
                }
                break;
            case 2:
                if (this.this$0.callback != null) {
                    if (LightSensorEventsDebounceAlgorithm.DEBUG) {
                        Log.d("LightDebounceAlgorithm", "enqueueing a dark mode bundle");
                    }
                    this.this$0.getBundlesQueueDarkMode().add(new ArrayList<>());
                    this.this$0.executor.executeDelayed(this.this$0.getDequeueDarkModeBundle(), this.this$0.darkSamplingSpanMillis);
                    this.this$0.executor.executeDelayed(this, this.this$0.darkSamplingFrequencyMillis);
                    break;
                }
                break;
            default:
                if (this.this$0.callback != null) {
                    if (LightSensorEventsDebounceAlgorithm.DEBUG) {
                        Log.d("LightDebounceAlgorithm", "enqueueing a light mode bundle");
                    }
                    this.this$0.getBundlesQueueLightMode().add(new ArrayList<>());
                    this.this$0.executor.executeDelayed(this.this$0.getDequeueLightModeBundle(), this.this$0.lightSamplingSpanMillis);
                    this.this$0.executor.executeDelayed(this, this.this$0.lightSamplingFrequencyMillis);
                    break;
                }
                break;
        }
    }
}
