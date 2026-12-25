package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSet;
import com.android.systemui.kairos.internal.Schedulable;
import java.util.ArrayList;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DownstreamSet {
    private final MutableScatterSet outputs = new MutableScatterSet(0);
    private final ArrayList<StateSource> stateWriters = new ArrayList<>(0);
    private final MutableScatterSet muxMovers = new MutableScatterSet(0);
    private final MutableScatterSet nodes = new MutableScatterSet(0);

    public final void add(Schedulable schedulable) {
        if (schedulable instanceof Schedulable.S) {
            this.stateWriters.add(((Schedulable.S) schedulable).getState());
            return;
        }
        if (schedulable instanceof Schedulable.M) {
            this.muxMovers.add(((Schedulable.M) schedulable).getMuxMover());
            return;
        }
        if (schedulable instanceof Schedulable.N) {
            this.nodes.add(((Schedulable.N) schedulable).getNode());
        } else if (schedulable instanceof Schedulable.O) {
            this.outputs.add(((Schedulable.O) schedulable).getOutput());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public final void adjustDirectUpstream(Scheduler scheduler, int i, int i2) {
        MutableScatterSet mutableScatterSet = this.nodes;
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        ((SchedulableNode) objArr[(i3 << 3) + i5]).adjustDirectUpstream(scheduler, i, i2);
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void adjustIndirectUpstream(com.android.systemui.kairos.internal.Scheduler r27, int r28, int r29, androidx.collection.ScatterSet r30, androidx.collection.ScatterSet r31) {
        /*
            r26 = this;
            r0 = r26
            androidx.collection.MutableScatterSet r1 = r0.nodes
            java.lang.Object[] r2 = r1.elements
            long[] r1 = r1.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            r6 = 255(0xff, double:1.26E-321)
            r8 = 7
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r11 = 8
            r12 = 0
            if (r3 < 0) goto L57
            r13 = r12
        L19:
            r14 = r1[r13]
            r16 = 128(0x80, double:6.3E-322)
            long r4 = ~r14
            long r4 = r4 << r8
            long r4 = r4 & r14
            long r4 = r4 & r9
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 == 0) goto L52
            int r4 = r13 - r3
            int r4 = ~r4
            int r4 = r4 >>> 31
            int r4 = 8 - r4
            r5 = r12
        L2d:
            if (r5 >= r4) goto L50
            long r18 = r14 & r6
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 >= 0) goto L4c
            int r18 = r13 << 3
            int r18 = r18 + r5
            r18 = r2[r18]
            r19 = r18
            com.android.systemui.kairos.internal.SchedulableNode r19 = (com.android.systemui.kairos.internal.SchedulableNode) r19
            r20 = r27
            r21 = r28
            r22 = r29
            r23 = r30
            r24 = r31
            r19.adjustIndirectUpstream(r20, r21, r22, r23, r24)
        L4c:
            long r14 = r14 >> r11
            int r5 = r5 + 1
            goto L2d
        L50:
            if (r4 != r11) goto L59
        L52:
            if (r13 == r3) goto L59
            int r13 = r13 + 1
            goto L19
        L57:
            r16 = 128(0x80, double:6.3E-322)
        L59:
            androidx.collection.MutableScatterSet r0 = r0.muxMovers
            java.lang.Object[] r1 = r0.elements
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto La0
            r3 = r12
        L65:
            r4 = r0[r3]
            long r13 = ~r4
            long r13 = r13 << r8
            long r13 = r13 & r4
            long r13 = r13 & r9
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 == 0) goto L9b
            int r13 = r3 - r2
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r12
        L77:
            if (r14 >= r13) goto L99
            long r18 = r4 & r6
            int r15 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r15 >= 0) goto L95
            int r15 = r3 << 3
            int r15 = r15 + r14
            r15 = r1[r15]
            r20 = r15
            com.android.systemui.kairos.internal.MuxDeferredNode r20 = (com.android.systemui.kairos.internal.MuxDeferredNode) r20
            r21 = r27
            r22 = r28
            r23 = r29
            r24 = r30
            r25 = r31
            r20.adjustIndirectPatchNode(r21, r22, r23, r24, r25)
        L95:
            long r4 = r4 >> r11
            int r14 = r14 + 1
            goto L77
        L99:
            if (r13 != r11) goto La0
        L9b:
            if (r3 == r2) goto La0
            int r3 = r3 + 1
            goto L65
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DownstreamSet.adjustIndirectUpstream(com.android.systemui.kairos.internal.Scheduler, int, int, androidx.collection.ScatterSet, androidx.collection.ScatterSet):void");
    }

    public final MutableScatterSet getMuxMovers() {
        return this.muxMovers;
    }

    public final MutableScatterSet getNodes() {
        return this.nodes;
    }

    public final MutableScatterSet getOutputs() {
        return this.outputs;
    }

    public final ArrayList<StateSource> getStateWriters() {
        return this.stateWriters;
    }

    public final void moveDirectUpstreamToIndirect(Scheduler scheduler, int i, int i2, ScatterSet scatterSet) {
        long j;
        long j2;
        long j3;
        char c;
        char c2;
        MutableScatterSet mutableScatterSet = this.nodes;
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j4 & 255) < 128) {
                            c2 = c3;
                            ((SchedulableNode) objArr[(i3 << 3) + i5]).moveDirectUpstreamToIndirect(scheduler, i, i2, scatterSet);
                        } else {
                            c2 = c3;
                        }
                        j4 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        MutableScatterSet mutableScatterSet2 = this.muxMovers;
        Object[] objArr2 = mutableScatterSet2.elements;
        long[] jArr2 = mutableScatterSet2.metadata;
        int length2 = jArr2.length - 2;
        if (length2 < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j5 = jArr2[i6];
            if ((((~j5) << c) & j5 & j3) != j3) {
                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((j5 & j2) < j) {
                        ((MuxDeferredNode) objArr2[(i6 << 3) + i8]).moveDirectPatchNodeToIndirect(scheduler, i2, scatterSet);
                    }
                    j5 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length2) {
                return;
            } else {
                i6++;
            }
        }
    }

    public final void moveIndirectUpstreamToDirect(Scheduler scheduler, int i, ScatterSet scatterSet, int i2) {
        long j;
        long j2;
        long j3;
        char c;
        char c2;
        MutableScatterSet mutableScatterSet = this.nodes;
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j4 & 255) < 128) {
                            c2 = c3;
                            ((SchedulableNode) objArr[(i3 << 3) + i5]).moveIndirectUpstreamToDirect(scheduler, i, scatterSet, i2);
                        } else {
                            c2 = c3;
                        }
                        j4 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        MutableScatterSet mutableScatterSet2 = this.muxMovers;
        Object[] objArr2 = mutableScatterSet2.elements;
        long[] jArr2 = mutableScatterSet2.metadata;
        int length2 = jArr2.length - 2;
        if (length2 < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j5 = jArr2[i6];
            if ((((~j5) << c) & j5 & j3) != j3) {
                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((j5 & j2) < j) {
                        ((MuxDeferredNode) objArr2[(i6 << 3) + i8]).moveIndirectPatchNodeToDirect(scheduler, i, scatterSet);
                    }
                    j5 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length2) {
                return;
            } else {
                i6++;
            }
        }
    }

    public final void remove(Schedulable schedulable) {
        if (schedulable instanceof Schedulable.S) {
            Path$$ExternalSyntheticBUOutline0.m$1("WTF: latches are never removed");
            return;
        }
        if (schedulable instanceof Schedulable.M) {
            this.muxMovers.remove(((Schedulable.M) schedulable).getMuxMover());
            return;
        }
        if (schedulable instanceof Schedulable.N) {
            this.nodes.remove(((Schedulable.N) schedulable).getNode());
        } else if (schedulable instanceof Schedulable.O) {
            this.outputs.remove(((Schedulable.O) schedulable).getOutput());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeDirectUpstream(com.android.systemui.kairos.internal.Scheduler r24, int r25) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DownstreamSet.removeDirectUpstream(com.android.systemui.kairos.internal.Scheduler, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeIndirectUpstream(com.android.systemui.kairos.internal.Scheduler r25, int r26, androidx.collection.ScatterSet r27) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DownstreamSet.removeIndirectUpstream(com.android.systemui.kairos.internal.Scheduler, int, androidx.collection.ScatterSet):void");
    }
}
