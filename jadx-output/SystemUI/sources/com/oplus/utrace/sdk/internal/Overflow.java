package com.oplus.utrace.sdk.internal;

import android.util.LruCache;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.oplus.utrace.lib.UTraceRecordV2;
import com.oplus.utrace.utils.Logs;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Overflow {
    public static final Companion Companion = new Companion();
    private static final String TAG = "UTrace.Sdk.Overflow";
    private final LruCache<String, Boolean> overflowTraceIds = new LruCache<>(100);
    private final HashMap<String, FlowPt> flowPtMap = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    final class FlowKeyFrom {
        public static final /* synthetic */ FlowKeyFrom[] $VALUES;
        public static final FlowKeyFrom ERROR_CODE;
        public static final FlowKeyFrom ERROR_INFO;
        public static final FlowKeyFrom SPAN_NAME;

        static {
            FlowKeyFrom flowKeyFrom = new FlowKeyFrom("SPAN_NAME", 0);
            SPAN_NAME = flowKeyFrom;
            FlowKeyFrom flowKeyFrom2 = new FlowKeyFrom("ERROR_CODE", 1);
            ERROR_CODE = flowKeyFrom2;
            FlowKeyFrom flowKeyFrom3 = new FlowKeyFrom("ERROR_INFO", 2);
            ERROR_INFO = flowKeyFrom3;
            $VALUES = new FlowKeyFrom[]{flowKeyFrom, flowKeyFrom2, flowKeyFrom3};
        }

        public static FlowKeyFrom valueOf(String str) {
            return (FlowKeyFrom) Enum.valueOf(FlowKeyFrom.class, str);
        }

        public static FlowKeyFrom[] values() {
            return (FlowKeyFrom[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FlowPt {
        public long flow;
        public int idx;
        public boolean isOverflow;
        public long window;

        public FlowPt(int i, long j, long j2, boolean z) {
            this.window = j;
            this.flow = j2;
            this.isOverflow = z;
            this.idx = i;
        }

        public final FlowPt copy(long j, long j2, boolean z, int i) {
            return new FlowPt(i, j, j2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlowPt)) {
                return false;
            }
            FlowPt flowPt = (FlowPt) obj;
            return this.window == flowPt.window && this.flow == flowPt.flow && this.isOverflow == flowPt.isOverflow && this.idx == flowPt.idx;
        }

        public final long getFlow() {
            return this.flow;
        }

        public final int getIdx() {
            return this.idx;
        }

        public final long getWindow() {
            return this.window;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.window) * 31, 31, this.flow);
            boolean z = this.isOverflow;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return Integer.hashCode(this.idx) + ((iM + i) * 31);
        }

        public final void setFlow(long j) {
            this.flow = j;
        }

        public final void setIdx(int i) {
            this.idx = i;
        }

        public final void setOverflow(boolean z) {
            this.isOverflow = z;
        }

        public final void setWindow(long j) {
            this.window = j;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("FlowPt(window=");
            sb.append(this.window);
            sb.append(", flow=");
            sb.append(this.flow);
            sb.append(", isOverflow=");
            sb.append(this.isOverflow);
            sb.append(", idx=");
            return FloatList$$ExternalSyntheticOutline0.m(sb, this.idx, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlowKeyFrom.values().length];
            iArr[FlowKeyFrom.SPAN_NAME.ordinal()] = 1;
            iArr[FlowKeyFrom.ERROR_CODE.ordinal()] = 2;
            iArr[FlowKeyFrom.ERROR_INFO.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean checkIfOverflow(UTraceRecordV2 uTraceRecordV2) {
        if (this.overflowTraceIds.get(uTraceRecordV2.getTraceID()) != null) {
            Logs.INSTANCE.d(TAG, "checkIfOverflow() traceId=" + uTraceRecordV2.getTraceID() + " is marked as overflow");
            return true;
        }
        if (uTraceRecordV2.getType() == UTraceRecordV2.RecordType.TRACE_FLAG.getValue()) {
            return false;
        }
        boolean zUpdateAndCheckFlowPt = updateAndCheckFlowPt(uTraceRecordV2, FlowKeyFrom.SPAN_NAME);
        boolean zUpdateAndCheckFlowPt2 = updateAndCheckFlowPt(uTraceRecordV2, FlowKeyFrom.ERROR_CODE);
        boolean zUpdateAndCheckFlowPt3 = updateAndCheckFlowPt(uTraceRecordV2, FlowKeyFrom.ERROR_INFO);
        if (zUpdateAndCheckFlowPt && zUpdateAndCheckFlowPt2 && zUpdateAndCheckFlowPt3) {
            return false;
        }
        Logs.INSTANCE.d(TAG, "checkIfOverflow() overflow: record=" + uTraceRecordV2 + " overflow ( checkFlowPtSpanName=" + zUpdateAndCheckFlowPt + " checkFlowPtErrorCode=" + zUpdateAndCheckFlowPt2 + " checkFlowPtErrorInfo=" + zUpdateAndCheckFlowPt3 + ')');
        this.overflowTraceIds.put(uTraceRecordV2.getTraceID(), Boolean.TRUE);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateAndCheckFlowPt(com.oplus.utrace.lib.UTraceRecordV2 r14, com.oplus.utrace.sdk.internal.Overflow.FlowKeyFrom r15) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.utrace.sdk.internal.Overflow.updateAndCheckFlowPt(com.oplus.utrace.lib.UTraceRecordV2, com.oplus.utrace.sdk.internal.Overflow$FlowKeyFrom):boolean");
    }
}
