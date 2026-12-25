package androidx.compose.ui.layout;

import io.grpc.Status$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ScaleFactorKt {
    /* renamed from: takeOrElse-oyDd2qo, reason: not valid java name */
    public static final long m3885takeOrElseoyDd2qo(long j, Function0 function0) {
        if (j != ScaleFactor.Companion.m3884getUnspecified_hLwfpc()) {
            return j;
        }
        function0.invoke().getClass();
        Status$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    /* renamed from: times-UQTWf7w, reason: not valid java name */
    public static final long m3886timesUQTWf7w(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }
}
