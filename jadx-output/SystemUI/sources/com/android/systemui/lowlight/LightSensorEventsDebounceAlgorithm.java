package com.android.systemui.lowlight;

import android.util.Log;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.util.RingBuffer;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lowlight.AmbientLightModeMonitor;
import com.android.systemui.lowlight.LowLightBehaviorCoreStartable$isLowLightFromSensor$1$1$1;
import com.android.systemui.lowlightclock.LowLightLogger;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LightSensorEventsDebounceAlgorithm implements Dumpable, AmbientLightModeMonitor.DebounceAlgorithm {
    public double bundleAverageDarkMode;
    public double bundleAverageLightMode;
    private AmbientLightModeMonitor.Callback callback;
    public final float darkModeThreshold;
    public final int darkSamplingFrequencyMillis;
    public final int darkSamplingSpanMillis;
    private final Runnable dequeueDarkModeBundle;
    private final Runnable dequeueLightModeBundle;
    private final Runnable enqueueDarkModeBundle;
    private final Runnable enqueueLightModeBundle;
    private final DelayableExecutor executor;
    public boolean isDarkMode;
    public boolean isLightMode;
    private LightSensorStateRecord lastRecordedLightSensorState;
    public final float lightModeThreshold;
    public final int lightSamplingFrequencyMillis;
    public final int lightSamplingSpanMillis;
    public float lightSensorLevel;
    private final LowLightLogger logger;
    public static final Companion Companion = new Companion();
    private static final String TAG = "LightDebounceAlgorithm";
    public static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private final CopyOnWriteArrayList<ArrayList<Float>> bundlesQueueLightMode = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<ArrayList<Float>> bundlesQueueDarkMode = new CopyOnWriteArrayList<>();
    private final Object lock = new Object();

    @GuardedBy({"lock"})
    private final RingBuffer<LightSensorStateRecord> lightSensorStateRecords = new RingBuffer<>(LightSensorStateRecord.class, 100);
    public boolean immediateResult = true;
    public int mode = 2;
    private ArrayList<Float> bundleLightMode = new ArrayList<>();
    private ArrayList<Float> bundleDarkMode = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LightSensorEventsDebounceAlgorithm(DelayableExecutor delayableExecutor, DumpManager dumpManager, LowLightLogger lowLightLogger, float f, float f2, int i, int i2, int i3, int i4) {
        this.executor = delayableExecutor;
        this.logger = lowLightLogger;
        this.lightModeThreshold = f;
        this.darkModeThreshold = f2;
        this.lightSamplingSpanMillis = i;
        this.darkSamplingSpanMillis = i2;
        this.lightSamplingFrequencyMillis = i3;
        this.darkSamplingFrequencyMillis = i4;
        LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1 lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1 = new LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1(3);
        lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.enqueueLightModeBundle = lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1;
        LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1 lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$12 = new LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1(2);
        lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.enqueueDarkModeBundle = lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$12;
        LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1 lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$13 = new LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1(1);
        lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.dequeueLightModeBundle = lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$13;
        LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1 lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$14 = new LightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$1(0);
        lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$14.this$0 = this;
        VarHandle.storeStoreFence();
        this.dequeueDarkModeBundle = lightSensorEventsDebounceAlgorithm$dequeueDarkModeBundle$14;
        dumpManager.registerNormalDumpable(TAG, this);
    }

    public static /* synthetic */ void getMode$annotations() {
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "started: ", this.callback != null);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("lightModeThreshold: ", this.lightModeThreshold, printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("darkModeThreshold: ", this.darkModeThreshold, printWriter);
        synchronized (this.lock) {
            if (!this.lightSensorStateRecords.isEmpty()) {
                printWriter.println();
                printWriter.println("Last " + this.lightSensorStateRecords.size() + " events:");
                LightSensorStateRecord[] lightSensorStateRecordArr = (LightSensorStateRecord[]) this.lightSensorStateRecords.toArray();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
                Iterator it = ArrayIteratorKt.iterator(lightSensorStateRecordArr);
                while (it.hasNext()) {
                    printWriter.println("  " + ((LightSensorStateRecord) it.next()).toString(simpleDateFormat));
                }
            }
        }
    }

    public final double getBundleAverageDarkMode() {
        return this.bundleAverageDarkMode;
    }

    public final double getBundleAverageLightMode() {
        return this.bundleAverageLightMode;
    }

    public final ArrayList<Float> getBundleDarkMode() {
        return this.bundleDarkMode;
    }

    public final ArrayList<Float> getBundleLightMode() {
        return this.bundleLightMode;
    }

    public final CopyOnWriteArrayList<ArrayList<Float>> getBundlesQueueDarkMode() {
        return this.bundlesQueueDarkMode;
    }

    public final CopyOnWriteArrayList<ArrayList<Float>> getBundlesQueueLightMode() {
        return this.bundlesQueueLightMode;
    }

    public final Runnable getDequeueDarkModeBundle() {
        return this.dequeueDarkModeBundle;
    }

    public final Runnable getDequeueLightModeBundle() {
        return this.dequeueLightModeBundle;
    }

    public final Runnable getEnqueueDarkModeBundle() {
        return this.enqueueDarkModeBundle;
    }

    public final Runnable getEnqueueLightModeBundle() {
        return this.enqueueLightModeBundle;
    }

    public final float getLightSensorLevel() {
        return this.lightSensorLevel;
    }

    public final int getMode() {
        return this.mode;
    }

    @Override // com.android.systemui.lowlight.AmbientLightModeMonitor.DebounceAlgorithm
    public final void onUpdateLightSensorEvent(float f) {
        if (this.callback != null) {
            setLightSensorLevel(f);
        } else if (DEBUG) {
            Log.w(TAG, "ignore light sensor event because algorithm not started");
        }
    }

    public final void setBundleAverageDarkMode(double d) {
        this.bundleAverageDarkMode = d;
        if (DEBUG) {
            Log.d(TAG, "dark mode average: " + d);
        }
        setDarkMode(d < ((double) this.darkModeThreshold));
    }

    public final void setBundleAverageLightMode(double d) {
        this.bundleAverageLightMode = d;
        if (DEBUG) {
            Log.d(TAG, "light mode average: " + d);
        }
        setLightMode(d > ((double) this.lightModeThreshold));
    }

    public final void setBundleDarkMode(ArrayList<Float> arrayList) {
        this.bundleDarkMode = arrayList;
        double dAverageOfFloat = CollectionsKt___CollectionsKt.averageOfFloat(arrayList);
        if (Double.isNaN(dAverageOfFloat)) {
            return;
        }
        setBundleAverageDarkMode(dAverageOfFloat);
    }

    public final void setBundleLightMode(ArrayList<Float> arrayList) {
        this.bundleLightMode = arrayList;
        double dAverageOfFloat = CollectionsKt___CollectionsKt.averageOfFloat(arrayList);
        if (Double.isNaN(dAverageOfFloat)) {
            return;
        }
        setBundleAverageLightMode(dAverageOfFloat);
    }

    public final void setDarkMode(boolean z) {
        if (this.isDarkMode == z) {
            return;
        }
        this.isDarkMode = z;
        if (DEBUG) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("isDarkMode: ", TAG, z);
        }
        updateMode();
    }

    public final void setLightMode(boolean z) {
        if (this.isLightMode == z) {
            return;
        }
        this.isLightMode = z;
        if (DEBUG) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("isLightMode: ", TAG, z);
        }
        updateMode();
    }

    public final void setLightSensorLevel(float f) {
        this.lightSensorLevel = f;
        if (this.immediateResult) {
            if (DEBUG) {
                Log.d(TAG, "using light sensor value to compute an immediate result");
            }
            double d = f;
            setBundleAverageLightMode(d);
            setBundleAverageDarkMode(d);
        }
        Iterator<T> it = this.bundlesQueueLightMode.iterator();
        while (it.hasNext()) {
            ((ArrayList) it.next()).add(Float.valueOf(f));
        }
        Iterator<T> it2 = this.bundlesQueueDarkMode.iterator();
        while (it2.hasNext()) {
            ((ArrayList) it2.next()).add(Float.valueOf(f));
        }
        synchronized (this.lock) {
            LightSensorStateRecord lightSensorStateRecord = new LightSensorStateRecord(this.mode, this.lightSensorLevel, this.bundleAverageLightMode, this.bundlesQueueLightMode.size(), this.bundleAverageDarkMode, this.bundlesQueueDarkMode.size());
            if (!lightSensorStateRecord.equals(this.lastRecordedLightSensorState)) {
                this.lastRecordedLightSensorState = lightSensorStateRecord;
                this.lightSensorStateRecords.append(lightSensorStateRecord);
            }
        }
    }

    public final void setMode(int i) {
        if (this.mode == i) {
            return;
        }
        this.mode = i;
        if (this.immediateResult && i != 2) {
            this.logger.d(TAG, "stopping immediate result because ambient light mode has been determined");
            this.immediateResult = false;
        }
        this.logger.d(TAG, "Light mode changed: " + new LightSensorStateRecord(this.mode, this.lightSensorLevel, this.bundleAverageLightMode, this.bundlesQueueLightMode.size(), this.bundleAverageDarkMode, this.bundlesQueueDarkMode.size()).toString(null));
        AmbientLightModeMonitor.Callback callback = this.callback;
        if (callback != null) {
            ((LowLightBehaviorCoreStartable$isLowLightFromSensor$1$1$1.AnonymousClass1) callback).$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Integer.valueOf(i));
        }
    }

    @Override // com.android.systemui.lowlight.AmbientLightModeMonitor.DebounceAlgorithm
    public void start(AmbientLightModeMonitor.Callback callback) {
        this.logger.d(TAG, "Starting light sensor events debounce algorithm.");
        boolean z = DEBUG;
        if (callback == null) {
            if (z) {
                Log.w(TAG, "callback is null");
            }
        } else {
            if (this.callback != null) {
                if (z) {
                    Log.w(TAG, "already started");
                    return;
                }
                return;
            }
            this.callback = callback;
            ((ExecutorImpl) this.executor).execute(this.enqueueLightModeBundle);
            ((ExecutorImpl) this.executor).execute(this.enqueueDarkModeBundle);
        }
    }

    @Override // com.android.systemui.lowlight.AmbientLightModeMonitor.DebounceAlgorithm
    public final void stop() {
        AmbientLightModeMonitor.Callback callback = this.callback;
        LowLightLogger lowLightLogger = this.logger;
        if (callback == null) {
            lowLightLogger.d(TAG, "Skip stopping light sensor events debounce algorithm because it has not been started.");
            return;
        }
        lowLightLogger.d(TAG, "Stopping light sensor events debounce algorithm.");
        this.callback = null;
        this.bundlesQueueLightMode.clear();
        this.bundlesQueueDarkMode.clear();
        setLightSensorLevel(0.0f);
        this.bundleLightMode.clear();
        this.bundleDarkMode.clear();
        setBundleAverageLightMode(0.0d);
        setBundleAverageDarkMode(0.0d);
        setLightMode(false);
        setDarkMode(false);
        setMode(2);
        this.immediateResult = true;
        synchronized (this.lock) {
            this.lightSensorStateRecords.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateMode() {
        /*
            r5 = this;
            int r0 = r5.mode
            r1 = 1
            if (r0 == 0) goto L24
            r2 = 0
            if (r0 == r1) goto L1b
            boolean r3 = r5.isDarkMode
            if (r3 == 0) goto L11
            boolean r4 = r5.isLightMode
            if (r4 != 0) goto L11
            goto L2c
        L11:
            boolean r1 = r5.isLightMode
            if (r1 == 0) goto L19
            if (r3 != 0) goto L19
        L17:
            r1 = r2
            goto L2c
        L19:
            r1 = r0
            goto L2c
        L1b:
            boolean r1 = r5.isLightMode
            if (r1 == 0) goto L19
            boolean r1 = r5.isDarkMode
            if (r1 != 0) goto L19
            goto L17
        L24:
            boolean r2 = r5.isDarkMode
            if (r2 == 0) goto L19
            boolean r2 = r5.isLightMode
            if (r2 != 0) goto L19
        L2c:
            if (r1 == r0) goto L31
            r5.setMode(r1)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lowlight.LightSensorEventsDebounceAlgorithm.updateMode():void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LightSensorStateRecord {
        public final double bundleAverageDarkMode;
        public final double bundleAverageLightMode;
        public final int bundlesQueueDarkModeSize;
        public final int bundlesQueueLightModeSize;
        public final float lightSensorLevel;
        public final int mode;
        public final long timestamp = System.currentTimeMillis();

        public LightSensorStateRecord(int i, float f, double d, int i2, double d2, int i3) {
            this.mode = i;
            this.lightSensorLevel = f;
            this.bundleAverageLightMode = d;
            this.bundlesQueueLightModeSize = i2;
            this.bundleAverageDarkMode = d2;
            this.bundlesQueueDarkModeSize = i3;
        }

        public final LightSensorStateRecord copy(int i, float f, double d, int i2, double d2, int i3) {
            return new LightSensorStateRecord(i, f, d, i2, d2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LightSensorStateRecord)) {
                return false;
            }
            LightSensorStateRecord lightSensorStateRecord = (LightSensorStateRecord) obj;
            return this.mode == lightSensorStateRecord.mode && Float.compare(this.lightSensorLevel, lightSensorStateRecord.lightSensorLevel) == 0 && Double.compare(this.bundleAverageLightMode, lightSensorStateRecord.bundleAverageLightMode) == 0 && this.bundlesQueueLightModeSize == lightSensorStateRecord.bundlesQueueLightModeSize && Double.compare(this.bundleAverageDarkMode, lightSensorStateRecord.bundleAverageDarkMode) == 0 && this.bundlesQueueDarkModeSize == lightSensorStateRecord.bundlesQueueDarkModeSize;
        }

        public final double getBundleAverageDarkMode() {
            return this.bundleAverageDarkMode;
        }

        public final double getBundleAverageLightMode() {
            return this.bundleAverageLightMode;
        }

        public final int getBundlesQueueDarkModeSize() {
            return this.bundlesQueueDarkModeSize;
        }

        public final int getBundlesQueueLightModeSize() {
            return this.bundlesQueueLightModeSize;
        }

        public final float getLightSensorLevel() {
            return this.lightSensorLevel;
        }

        public final int getMode() {
            return this.mode;
        }

        public final int hashCode() {
            return Integer.hashCode(this.bundlesQueueDarkModeSize) + ((Double.hashCode(this.bundleAverageDarkMode) + MonoSpline$$ExternalSyntheticOutline0.m(this.bundlesQueueLightModeSize, (Double.hashCode(this.bundleAverageLightMode) + ChangeSize$$ExternalSyntheticOutline0.m(this.lightSensorLevel, Integer.hashCode(this.mode) * 31, 31)) * 31, 31)) * 31);
        }

        public final String toString(SimpleDateFormat simpleDateFormat) {
            StringBuilder sb = new StringBuilder();
            if (simpleDateFormat != null) {
                NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("time=", simpleDateFormat.format(new Date(this.timestamp)), ", ", sb);
            }
            int i = this.mode;
            NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("mode=", i != 0 ? i != 1 ? "AMBIENT_LIGHT_MODE_UNDECIDED" : "AMBIENT_LIGHT_MODE_DARK" : "AMBIENT_LIGHT_MODE_LIGHT", ", ", sb);
            sb.append("lsl=" + this.lightSensorLevel + ", ");
            sb.append("balm=" + this.bundleAverageLightMode + ", ");
            sb.append("bqlms=" + this.bundlesQueueLightModeSize + ", ");
            sb.append("badm=" + this.bundleAverageDarkMode + ", ");
            StringBuilder sb2 = new StringBuilder("bqdms=");
            sb2.append(this.bundlesQueueDarkModeSize);
            sb.append(sb2.toString());
            return sb.toString();
        }

        public String toString() {
            StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(this.lightSensorLevel, this.mode, "LightSensorStateRecord(mode=", ", lightSensorLevel=", ", bundleAverageLightMode=");
            sbM.append(this.bundleAverageLightMode);
            sbM.append(", bundlesQueueLightModeSize=");
            sbM.append(this.bundlesQueueLightModeSize);
            sbM.append(", bundleAverageDarkMode=");
            sbM.append(this.bundleAverageDarkMode);
            sbM.append(", bundlesQueueDarkModeSize=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.bundlesQueueDarkModeSize, ")", sbM);
        }
    }
}
