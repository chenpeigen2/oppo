package androidx.compose.ui.input.pointer.util;

import androidx.compose.ui.internal.InlineClassHelperKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.internal.Symbol;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VelocityTracker1D {
    public int index;
    public final boolean isDataDifferential;
    public final int minSampleSize;
    private final float[] reusableDataPointsArray;
    private final float[] reusableTimeArray;
    private final float[] reusableVelocityCoefficients;
    private final DataPointAtTime[] samples;
    private final Strategy strategy;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Strategy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Strategy[] $VALUES;
        public static final Strategy Impulse;
        public static final Strategy Lsq2;

        static {
            Strategy strategy = new Strategy("Lsq2", 0);
            Lsq2 = strategy;
            Strategy strategy2 = new Strategy("Impulse", 1);
            Impulse = strategy2;
            Strategy[] strategyArr = {strategy, strategy2};
            $VALUES = strategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(strategyArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Strategy valueOf(String str) {
            return (Strategy) Enum.valueOf(Strategy.class, str);
        }

        public static Strategy[] values() {
            return (Strategy[]) $VALUES.clone();
        }
    }

    public VelocityTracker1D(boolean z, Strategy strategy) {
        int i;
        this.isDataDifferential = z;
        this.strategy = strategy;
        if (z && strategy.equals(Strategy.Lsq2)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int iOrdinal = strategy.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                throw null;
            }
            i = 2;
        }
        this.minSampleSize = i;
        this.samples = new DataPointAtTime[20];
        this.reusableDataPointsArray = new float[20];
        this.reusableTimeArray = new float[20];
        this.reusableVelocityCoefficients = new float[3];
    }

    public final void addDataPoint(float f, long j) {
        int i = (this.index + 1) % 20;
        this.index = i;
        DataPointAtTime[] dataPointAtTimeArr = this.samples;
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i];
        if (dataPointAtTime == null) {
            dataPointAtTimeArr[i] = new DataPointAtTime(f, j);
        } else {
            dataPointAtTime.setTime(j);
            dataPointAtTime.setDataPoint(f);
        }
    }

    public final float calculateVelocity() {
        boolean z;
        float fSignum;
        float[] fArr = this.reusableDataPointsArray;
        float[] fArr2 = this.reusableTimeArray;
        int i = this.index;
        DataPointAtTime dataPointAtTime = this.samples[i];
        float f = 0.0f;
        if (dataPointAtTime == null) {
            return 0.0f;
        }
        int i2 = 0;
        DataPointAtTime dataPointAtTime2 = dataPointAtTime;
        while (true) {
            DataPointAtTime dataPointAtTime3 = this.samples[i];
            z = this.isDataDifferential;
            if (dataPointAtTime3 == null) {
                break;
            }
            float time = dataPointAtTime.getTime() - dataPointAtTime3.getTime();
            float fAbs = Math.abs(dataPointAtTime3.getTime() - dataPointAtTime2.getTime());
            DataPointAtTime dataPointAtTime4 = (this.strategy == Strategy.Lsq2 || z) ? dataPointAtTime3 : dataPointAtTime;
            if (time > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i2] = dataPointAtTime3.getDataPoint();
            fArr2[i2] = -time;
            if (i == 0) {
                i = 20;
            }
            i--;
            i2++;
            if (i2 >= 20) {
                break;
            }
            dataPointAtTime2 = dataPointAtTime4;
        }
        if (i2 < this.minSampleSize) {
            return 0.0f;
        }
        int iOrdinal = this.strategy.ordinal();
        if (iOrdinal == 0) {
            try {
                f = VelocityTrackerKt.polyFitLeastSquares(fArr2, fArr, i2, 2, this.reusableVelocityCoefficients)[1];
            } catch (IllegalArgumentException unused) {
            }
            fSignum = f;
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0.0f;
            }
            int i3 = i2 - 1;
            float f2 = fArr2[i3];
            int i4 = i3;
            while (i4 > 0) {
                int i5 = i4 - 1;
                float f3 = fArr2[i5];
                if (f2 != f3) {
                    float f4 = (z ? -fArr[i5] : fArr[i4] - fArr[i5]) / (f2 - f3);
                    float fAbs2 = (Math.abs(f4) * (f4 - (Math.signum(f) * ((float) Math.sqrt(Math.abs(f) * 2.0f))))) + f;
                    if (i4 == i3) {
                        fAbs2 *= 0.5f;
                    }
                    f = fAbs2;
                }
                i4--;
                f2 = f3;
            }
            fSignum = Math.signum(f) * ((float) Math.sqrt(Math.abs(f) * 2.0f));
        }
        return fSignum * 1000.0f;
    }

    public final void resetTracking() {
        DataPointAtTime[] dataPointAtTimeArr = this.samples;
        ArraysKt___ArraysJvmKt.fill((Symbol[]) dataPointAtTimeArr, (Symbol) null, 0, dataPointAtTimeArr.length);
        this.index = 0;
    }

    public /* synthetic */ VelocityTracker1D() {
        this(false, Strategy.Lsq2);
    }

    public VelocityTracker1D(boolean z) {
        this(z, Strategy.Impulse);
    }

    public final float calculateVelocity(float f) {
        if (f <= 0.0f) {
            InlineClassHelperKt.throwIllegalStateException("maximumVelocity should be a positive value. You specified=" + f);
        }
        float fCalculateVelocity = calculateVelocity();
        if (fCalculateVelocity == 0.0f || Float.isNaN(fCalculateVelocity)) {
            return 0.0f;
        }
        if (fCalculateVelocity <= 0.0f) {
            float f2 = -f;
            if (fCalculateVelocity < f2) {
                return f2;
            }
        } else if (fCalculateVelocity > f) {
            return f;
        }
        return fCalculateVelocity;
    }
}
