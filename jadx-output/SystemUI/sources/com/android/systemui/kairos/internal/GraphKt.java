package com.android.systemui.kairos.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class GraphKt {
    private static final DepthTracker InputTracker;

    static {
        DepthTracker depthTracker = new DepthTracker();
        depthTracker.setSnapshotIsDirect(true);
        InputTracker = depthTracker;
    }

    public static final DepthTracker getInputTracker() {
        return InputTracker;
    }

    public static final boolean isEmpty(DownstreamSet downstreamSet) {
        return downstreamSet.getNodes().isEmpty() && downstreamSet.getOutputs().isEmpty() && downstreamSet.getMuxMovers().isEmpty() && downstreamSet.getStateWriters().isEmpty();
    }

    public static final boolean isNotEmpty(DownstreamSet downstreamSet) {
        return !isEmpty(downstreamSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean scheduleAll(int r23, com.android.systemui.kairos.internal.DownstreamSet r24, com.android.systemui.kairos.internal.EvalScope r25) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.GraphKt.scheduleAll(int, com.android.systemui.kairos.internal.DownstreamSet, com.android.systemui.kairos.internal.EvalScope):boolean");
    }
}
