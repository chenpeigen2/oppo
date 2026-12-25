package com.android.systemui.communal.posturing.data.repository;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.hardware.SensorEvent;
import android.util.MathUtils;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.communal.posturing.data.model.PositionState;
import com.android.systemui.communal.posturing.data.repository.AccelVector;
import com.android.systemui.communal.posturing.shared.model.ConfidenceLevel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.oplus.systemui.aod.bitmoji.triggers.StationaryTrigger;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PostureDetectionAlgorithm {
    public static final Companion Companion = new Companion();
    public static final String POSTURE_DETECTION_FLAT_ANGLE_TH = "posture_detection_flat_angle_th";
    public static final String POSTURE_DETECTION_UPRIGHT_ANGLE_TH = "posture_detection_upright_angle_th";
    public static final long SAMPLE_WINDOW_DURATION;
    public static final long SENSOR_SAMPLING_PERIOD_US;
    private static final String TAG = "PostureDetectionAlgorithm";
    private static final String TRACK_GROUP_NAME = "posturing";
    private final float[] avg;
    public final float flatGravityMax;
    public final float flatGravityMin;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private PositionStateLogInfo prevLogInfo;
    private final float[] sum;
    private final float[] sumOfSquares;
    private final float[] temp;
    public final float uprightThresholdMin;
    private final float[] variance;
    private final TrackTracer tracer = new TrackTracer(TAG, TRACK_GROUP_NAME, 2);
    private final TraceStateLogger stationaryStateLogger = createTraceStateLogger(StationaryTrigger.TRIGGER_ID);
    private final TraceStateLogger posturedStateLogger = createTraceStateLogger("postured");
    private final TraceStateLogger orientationStateLogger = createTraceStateLogger("orientation");
    private final AccelSampleBuffer samples = new AccelSampleBuffer(((int) Duration.m11082divLRDsOJo(SAMPLE_WINDOW_DURATION, SENSOR_SAMPLING_PERIOD_US)) * 2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getSENSOR_SAMPLING_PERIOD_US-UwyO8pc, reason: not valid java name */
        public final long m5594getSENSOR_SAMPLING_PERIOD_USUwyO8pc() {
            return PostureDetectionAlgorithm.SENSOR_SAMPLING_PERIOD_US;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0167  */
    /* renamed from: $r8$lambda$AmIFdexaBmkg-Q-OFhMT_xY2bR0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.android.systemui.communal.posturing.data.model.PositionState m5593$r8$lambda$AmIFdexaBmkgQOFhMT_xY2bR0(android.hardware.SensorEvent r13, com.android.systemui.communal.posturing.data.repository.PostureDetectionAlgorithm r14) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.posturing.data.repository.PostureDetectionAlgorithm.m5593$r8$lambda$AmIFdexaBmkgQOFhMT_xY2bR0(android.hardware.SensorEvent, com.android.systemui.communal.posturing.data.repository.PostureDetectionAlgorithm):com.android.systemui.communal.posturing.data.model.PositionState");
    }

    public static ConfidenceLevel $r8$lambda$KMhCujsgHXsKPsbK1H8H9xFAH2E(AccelSampleBuffer accelSampleBuffer, PostureDetectionAlgorithm postureDetectionAlgorithm) {
        int size = accelSampleBuffer.getSize();
        AccelVector.m5590setimpl(postureDetectionAlgorithm.sum, 0.0f, 0.0f, 0.0f);
        AccelVector.m5590setimpl(postureDetectionAlgorithm.sumOfSquares, 0.0f, 0.0f, 0.0f);
        int i = accelSampleBuffer.head;
        int size2 = accelSampleBuffer.getSize();
        for (int i2 = 0; i2 < size2; i2++) {
            AccelVector.m5590setimpl(postureDetectionAlgorithm.temp, accelSampleBuffer.xValues[i], accelSampleBuffer.yValues[i], accelSampleBuffer.zValues[i]);
            AccelVector.m5589plusAssignY8nfYAc(postureDetectionAlgorithm.sum, postureDetectionAlgorithm.temp);
            AccelVector.m5584addSquareY8nfYAc(postureDetectionAlgorithm.sumOfSquares, postureDetectionAlgorithm.temp);
            i++;
            if (i == accelSampleBuffer.capacity) {
                i = 0;
            }
        }
        float[] fArr = postureDetectionAlgorithm.avg;
        float[] fArr2 = postureDetectionAlgorithm.sum;
        AccelVector.m5590setimpl(fArr, fArr2[0], fArr2[1], fArr2[2]);
        float[] fArr3 = postureDetectionAlgorithm.avg;
        float f = size;
        fArr3[0] = fArr3[0] / f;
        fArr3[1] = fArr3[1] / f;
        fArr3[2] = fArr3[2] / f;
        float[] fArr4 = postureDetectionAlgorithm.variance;
        float[] fArr5 = postureDetectionAlgorithm.sumOfSquares;
        AccelVector.m5590setimpl(fArr4, fArr5[0], fArr5[1], fArr5[2]);
        float[] fArr6 = postureDetectionAlgorithm.variance;
        fArr6[0] = fArr6[0] / f;
        fArr6[1] = fArr6[1] / f;
        fArr6[2] = fArr6[2] / f;
        float[] fArr7 = postureDetectionAlgorithm.temp;
        float[] fArr8 = postureDetectionAlgorithm.avg;
        AccelVector.m5590setimpl(fArr7, fArr8[0], fArr8[1], fArr8[2]);
        AccelVector.m5585componentwiseProductAssignY8nfYAc(postureDetectionAlgorithm.temp, postureDetectionAlgorithm.avg);
        AccelVector.m5588minusAssignY8nfYAc(postureDetectionAlgorithm.variance, postureDetectionAlgorithm.temp);
        float[] fArr9 = postureDetectionAlgorithm.variance;
        float f2 = fArr9[0];
        float f3 = fArr9[1];
        float f4 = fArr9[2];
        float f5 = f2 + f3 + f4;
        if (f2 > 1.0f || f3 > 1.0f || f4 > 1.0f || f5 > 1.0f) {
            return ConfidenceLevel.Negative.m5598boximpl(1.0f);
        }
        if (f5 < 0.01f) {
            ConfidenceLevel.Positive positive = new ConfidenceLevel.Positive();
            positive.confidence = 1.0f;
            VarHandle.storeStoreFence();
            return positive;
        }
        float fLerpInv = MathUtils.lerpInv(1.0f, 0.01f, f5);
        ConfidenceLevel.Positive positive2 = new ConfidenceLevel.Positive();
        positive2.confidence = fLerpInv;
        VarHandle.storeStoreFence();
        return positive2;
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        SENSOR_SAMPLING_PERIOD_US = DurationKt.toDuration(20, durationUnit);
        SAMPLE_WINDOW_DURATION = DurationKt.toDuration(500, durationUnit);
    }

    public PostureDetectionAlgorithm(int i, int i2, LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
        this.logger = new Logger(logBuffer, TAG);
        AccelVector.Companion companion = AccelVector.Companion;
        this.sum = companion.m5592zeroMQjTfx0();
        this.sumOfSquares = companion.m5592zeroMQjTfx0();
        this.temp = companion.m5592zeroMQjTfx0();
        this.avg = companion.m5592zeroMQjTfx0();
        this.variance = companion.m5592zeroMQjTfx0();
        this.flatGravityMin = ((float) Math.cos(MathUtils.radians(i))) * 9.8f;
        this.flatGravityMax = 10.780001f;
        this.uprightThresholdMin = ((float) Math.cos(MathUtils.radians(i2))) * 9.8f;
    }

    public final TraceStateLogger createTraceStateLogger(String str) {
        return new TraceStateLogger(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.tracer.getTrackName(), "#", str), true, false, false, 12);
    }

    public final PositionState onSensorChanged(SensorEvent sensorEvent) {
        TrackTracer trackTracer = this.tracer;
        PostureDetectionAlgorithm$$ExternalSyntheticLambda0 postureDetectionAlgorithm$$ExternalSyntheticLambda0 = new PostureDetectionAlgorithm$$ExternalSyntheticLambda0(0);
        postureDetectionAlgorithm$$ExternalSyntheticLambda0.f$0 = sensorEvent;
        VarHandle.storeStoreFence();
        PostureDetectionAlgorithm$$ExternalSyntheticLambda1 postureDetectionAlgorithm$$ExternalSyntheticLambda1 = new PostureDetectionAlgorithm$$ExternalSyntheticLambda1(0);
        postureDetectionAlgorithm$$ExternalSyntheticLambda1.f$0 = sensorEvent;
        postureDetectionAlgorithm$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return (PositionState) trackTracer.traceSyncAndAsync(postureDetectionAlgorithm$$ExternalSyntheticLambda0, postureDetectionAlgorithm$$ExternalSyntheticLambda1);
    }

    public final void reset() {
        this.prevLogInfo = null;
        AccelSampleBuffer accelSampleBuffer = this.samples;
        accelSampleBuffer.size = 0;
        accelSampleBuffer.head = 0;
    }
}
