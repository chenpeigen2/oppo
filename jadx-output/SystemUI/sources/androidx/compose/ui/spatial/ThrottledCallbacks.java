package androidx.compose.ui.spatial;

import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.unit.IntOffset;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ThrottledCallbacks {
    private Entry globalChangeEntries;
    public long screenOffset;
    private float[] viewToWindowMatrix;
    public long windowOffset;
    public long windowSize;
    private final MutableIntObjectMap rectChangedMap = IntObjectMapKt.mutableIntObjectMapOf();
    public long minDebounceDeadline = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Entry implements DelegatableNode.RegistrationHandle {
        public long bottomRight;
        private final Function1 callback;
        public final long debounceMillis;
        public final int id;
        public long lastInvokeMillis = Long.MIN_VALUE;
        public long lastUninvokedFireMillis = -1;
        private Entry next;
        private final DelegatableNode node;
        public final long throttleMillis;
        public long topLeft;

        public Entry(int i, long j, long j2, DelegatableNode delegatableNode, Function1 function1) {
            this.id = i;
            this.throttleMillis = j;
            this.debounceMillis = j2;
            this.node = delegatableNode;
            this.callback = function1;
        }

        /* renamed from: fire-9b-9wPM, reason: not valid java name */
        public final void m4109fire9b9wPM(long j, long j2, long j3, long j4, float[] fArr) {
            RelativeLayoutBounds relativeLayoutBoundsM4110rectInfoForDg36KO4 = ThrottledCallbacksKt.m4110rectInfoForDg36KO4(this.node, j, j2, j3, j4, ThrottledCallbacks.this.getWindowSize(), fArr);
            if (relativeLayoutBoundsM4110rectInfoForDg36KO4 == null) {
                return;
            }
            this.callback.invoke(relativeLayoutBoundsM4110rectInfoForDg36KO4);
        }

        public final long getBottomRight() {
            return this.bottomRight;
        }

        public final Function1 getCallback() {
            return this.callback;
        }

        public final long getDebounceMillis() {
            return this.debounceMillis;
        }

        public final int getId() {
            return this.id;
        }

        public final long getLastInvokeMillis() {
            return this.lastInvokeMillis;
        }

        public final long getLastUninvokedFireMillis() {
            return this.lastUninvokedFireMillis;
        }

        public final Entry getNext() {
            return this.next;
        }

        public final DelegatableNode getNode() {
            return this.node;
        }

        public final long getThrottleMillis() {
            return this.throttleMillis;
        }

        public final long getTopLeft() {
            return this.topLeft;
        }

        public final void setBottomRight(long j) {
            this.bottomRight = j;
        }

        public final void setLastInvokeMillis(long j) {
            this.lastInvokeMillis = j;
        }

        public final void setLastUninvokedFireMillis(long j) {
            this.lastUninvokedFireMillis = j;
        }

        public final void setNext(Entry entry) {
            this.next = entry;
        }

        public final void setTopLeft(long j) {
            this.topLeft = j;
        }

        public final void unregister() {
            ThrottledCallbacks throttledCallbacks = ThrottledCallbacks.this;
            MutableIntObjectMap rectChangedMap = throttledCallbacks.getRectChangedMap();
            int i = this.id;
            Entry next = (Entry) rectChangedMap.remove(i);
            if (next != null) {
                if (next != this) {
                    rectChangedMap.put(i, next);
                    while (next != null) {
                        Entry next2 = next.getNext();
                        if (next2 != null) {
                            if (next2 == this) {
                                next.setNext(getNext());
                                setNext(null);
                                return;
                            }
                            next = next.getNext();
                        }
                    }
                    return;
                }
                Entry next3 = getNext();
                setNext(null);
                if (next3 != null) {
                    rectChangedMap.put(i, next3);
                    return;
                }
                LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(getNode().getNode());
                if (layoutNodeRequireLayoutNode.isAttached$1()) {
                    LayoutNodeKt.requireOwner(layoutNodeRequireLayoutNode).getRectManager().unsetHasCallbacksFor(layoutNodeRequireLayoutNode);
                    return;
                }
                return;
            }
            ThrottledCallbacks.access$removeFromGlobalEntries(throttledCallbacks, this);
        }
    }

    public ThrottledCallbacks() {
        IntOffset.Companion companion = IntOffset.Companion;
        this.windowOffset = companion.m4554getZeronOccac();
        this.screenOffset = companion.m4554getZeronOccac();
    }

    public static final void access$removeFromGlobalEntries(ThrottledCallbacks throttledCallbacks, Entry entry) {
        Entry entry2 = throttledCallbacks.globalChangeEntries;
        if (entry2 == entry) {
            throttledCallbacks.globalChangeEntries = entry2.getNext();
            entry.setNext(null);
            return;
        }
        Entry next = entry2 != null ? entry2.getNext() : null;
        while (true) {
            Entry entry3 = entry2;
            entry2 = next;
            if (entry2 == null) {
                return;
            }
            if (entry2 == entry) {
                if (entry3 != null) {
                    entry3.setNext(entry2.getNext());
                }
                entry.setNext(null);
                return;
            }
            next = entry2.getNext();
        }
    }

    /* renamed from: debounceEntry-b8qMvQI, reason: not valid java name */
    public static long m4100debounceEntryb8qMvQI(Entry entry, long j, long j2, float[] fArr, long j3, long j4) {
        if (entry.getDebounceMillis() <= 0 || entry.getLastUninvokedFireMillis() <= 0) {
            return j4;
        }
        if (j3 - entry.getLastUninvokedFireMillis() < entry.getDebounceMillis()) {
            return Math.min(j4, entry.getDebounceMillis() + entry.getLastUninvokedFireMillis());
        }
        entry.setLastInvokeMillis(j3);
        entry.setLastUninvokedFireMillis(-1L);
        entry.m4109fire9b9wPM(entry.getTopLeft(), entry.getBottomRight(), j, j2, fArr);
        return j4;
    }

    /* renamed from: fire-WY9HvpM, reason: not valid java name */
    public final void m4101fireWY9HvpM(Entry entry, long j, long j2, float[] fArr, long j3) {
        long lastInvokeMillis = entry.getLastInvokeMillis();
        boolean z = j3 - lastInvokeMillis > entry.getThrottleMillis() || lastInvokeMillis == Long.MIN_VALUE;
        boolean z2 = entry.getDebounceMillis() == 0;
        entry.setLastUninvokedFireMillis(j3);
        if (z && z2) {
            entry.setLastInvokeMillis(j3);
            entry.m4109fire9b9wPM(entry.getTopLeft(), entry.getBottomRight(), j, j2, fArr);
        }
        if (z2) {
            return;
        }
        long j4 = this.minDebounceDeadline;
        long debounceMillis = entry.getDebounceMillis() + j3;
        if (j4 <= 0 || debounceMillis >= j4) {
            return;
        }
        this.minDebounceDeadline = j4;
    }

    public final void fireGlobalChangeEntries(long j) {
        long j2 = this.windowOffset;
        long j3 = this.screenOffset;
        float[] fArr = this.viewToWindowMatrix;
        Entry entry = this.globalChangeEntries;
        if (entry != null) {
            for (Entry next = entry; next != null; next = next.getNext()) {
                LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(next.getNode());
                next.setTopLeft(LayoutNodeKt.requireOwner(layoutNodeRequireLayoutNode).getRectManager().m4095getOffsetFromRectListForBjo55l4(layoutNodeRequireLayoutNode));
                next.setBottomRight(((layoutNodeRequireLayoutNode.getWidth() + ((int) (r7 >> 32))) << 32) | ((layoutNodeRequireLayoutNode.getHeight() + ((int) (r7 & 4294967295L))) & 4294967295L));
                m4101fireWY9HvpM(next, j2, j3, fArr, j);
            }
        }
    }

    public final void fireOnRectChangedEntries(long j) {
        ThrottledCallbacks throttledCallbacks = this;
        long j2 = throttledCallbacks.windowOffset;
        long j3 = throttledCallbacks.screenOffset;
        float[] fArr = throttledCallbacks.viewToWindowMatrix;
        MutableIntObjectMap mutableIntObjectMap = throttledCallbacks.rectChangedMap;
        Object[] objArr = mutableIntObjectMap.values;
        long[] jArr = mutableIntObjectMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j4 = jArr[i];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                long j5 = j4;
                int i3 = 0;
                while (i3 < i2) {
                    if ((j5 & 255) < 128) {
                        Entry next = (Entry) objArr[(i << 3) + i3];
                        while (next != null) {
                            int i4 = i3;
                            Entry entry = next;
                            throttledCallbacks.m4101fireWY9HvpM(entry, j2, j3, fArr, j);
                            next = entry.getNext();
                            throttledCallbacks = this;
                            i3 = i4;
                        }
                    }
                    j5 >>= 8;
                    i3++;
                    throttledCallbacks = this;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            }
            i++;
            throttledCallbacks = this;
        }
    }

    public final void fireOnUpdatedRect(int i, long j, long j2, long j3) {
        Entry next = (Entry) this.rectChangedMap.get(i);
        while (true) {
            Entry entry = next;
            if (entry == null) {
                return;
            }
            next = entry.getNext();
            fireWithUpdatedRect$ui(entry, j, j2, j3);
        }
    }

    public final void fireWithUpdatedRect$ui(Entry entry, long j, long j2, long j3) {
        long lastInvokeMillis = entry.getLastInvokeMillis();
        long throttleMillis = entry.getThrottleMillis();
        long debounceMillis = entry.getDebounceMillis();
        boolean z = j3 - lastInvokeMillis >= throttleMillis || lastInvokeMillis == Long.MIN_VALUE;
        boolean z2 = debounceMillis == 0;
        boolean z3 = throttleMillis == 0;
        entry.setTopLeft(j);
        entry.setBottomRight(j2);
        boolean z4 = !(z2 || z3) || z2;
        if (z && z4) {
            entry.setLastUninvokedFireMillis(-1L);
            entry.setLastInvokeMillis(j3);
            entry.m4109fire9b9wPM(j, j2, this.windowOffset, this.screenOffset, this.viewToWindowMatrix);
        } else {
            if (z2) {
                return;
            }
            entry.setLastUninvokedFireMillis(j3);
            long j4 = this.minDebounceDeadline;
            long j5 = j3 + debounceMillis;
            if (j4 <= 0 || j5 >= j4) {
                return;
            }
            this.minDebounceDeadline = j4;
        }
    }

    public final void forEachNewCallbackNeverInvoked(Function1 function1) {
        MutableIntObjectMap rectChangedMap = getRectChangedMap();
        Object[] objArr = rectChangedMap.values;
        long[] jArr = rectChangedMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        Entry entry = (Entry) objArr[(i << 3) + i3];
                        for (Entry next = entry; next != null; next = next.getNext()) {
                            if (entry.getLastInvokeMillis() == Long.MIN_VALUE) {
                                function1.invoke(entry);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final Entry getGlobalChangeEntries() {
        return this.globalChangeEntries;
    }

    public final long getMinDebounceDeadline() {
        return this.minDebounceDeadline;
    }

    public final MutableIntObjectMap getRectChangedMap() {
        return this.rectChangedMap;
    }

    /* renamed from: getScreenOffset-nOcc-ac, reason: not valid java name */
    public final long m4102getScreenOffsetnOccac() {
        return this.screenOffset;
    }

    /* renamed from: getViewToWindowMatrix-3i98HWw, reason: not valid java name */
    public final float[] m4103getViewToWindowMatrix3i98HWw() {
        return this.viewToWindowMatrix;
    }

    /* renamed from: getWindowOffset-nOcc-ac, reason: not valid java name */
    public final long m4104getWindowOffsetnOccac() {
        return this.windowOffset;
    }

    public final long getWindowSize() {
        return this.windowSize;
    }

    public final DelegatableNode.RegistrationHandle registerOnGlobalChange(int i, long j, long j2, DelegatableNode delegatableNode, Function1 function1) {
        Entry entry = new Entry(i, j, j2 == 0 ? j : j2, delegatableNode, function1);
        entry.setNext(this.globalChangeEntries);
        this.globalChangeEntries = entry;
        return entry;
    }

    public final DelegatableNode.RegistrationHandle registerOnRectChanged(int i, long j, long j2, DelegatableNode delegatableNode, Function1 function1) {
        long j3 = j2 == 0 ? j : j2;
        MutableIntObjectMap mutableIntObjectMap = this.rectChangedMap;
        Entry entry = new Entry(i, j, j3, delegatableNode, function1);
        Object obj = mutableIntObjectMap.get(i);
        if (obj == null) {
            mutableIntObjectMap.set(i, entry);
            obj = entry;
        }
        Entry next = (Entry) obj;
        if (next != entry) {
            while (next.getNext() != null) {
                next = next.getNext();
                next.getClass();
            }
            next.setNext(entry);
        }
        return entry;
    }

    public final void setGlobalChangeEntries(Entry entry) {
        this.globalChangeEntries = entry;
    }

    public final void setMinDebounceDeadline(long j) {
        this.minDebounceDeadline = j;
    }

    /* renamed from: setScreenOffset--gyyYBs, reason: not valid java name */
    public final void m4105setScreenOffsetgyyYBs(long j) {
        this.screenOffset = j;
    }

    /* renamed from: setViewToWindowMatrix-Q8lPUPs, reason: not valid java name */
    public final void m4106setViewToWindowMatrixQ8lPUPs(float[] fArr) {
        this.viewToWindowMatrix = fArr;
    }

    /* renamed from: setWindowOffset--gyyYBs, reason: not valid java name */
    public final void m4107setWindowOffsetgyyYBs(long j) {
        this.windowOffset = j;
    }

    public final void setWindowSize(long j) {
        this.windowSize = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c A[LOOP:0: B:8:0x0023->B:25:0x008c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096 A[EDGE_INSN: B:39:0x0096->B:27:0x0096 BREAK  A[LOOP:0: B:8:0x0023->B:25:0x008c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void triggerDebounced(long r27) {
        /*
            r26 = this;
            r0 = r26
            long r1 = r0.minDebounceDeadline
            int r1 = (r1 > r27 ? 1 : (r1 == r27 ? 0 : -1))
            if (r1 <= 0) goto L9
            return
        L9:
            long r3 = r0.windowOffset
            long r5 = r0.screenOffset
            float[] r7 = r0.viewToWindowMatrix
            androidx.collection.MutableIntObjectMap r1 = r0.rectChangedMap
            java.lang.Object[] r12 = r1.values
            long[] r1 = r1.metadata
            int r2 = r1.length
            int r13 = r2 + (-2)
            if (r13 < 0) goto L8f
            r16 = 0
            r2 = r16
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L23:
            r10 = r1[r2]
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r14 = ~r10
            r19 = 7
            long r14 = r14 << r19
            long r14 = r14 & r10
            r19 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r19
            int r14 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r14 == 0) goto L8a
            int r14 = r2 - r13
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r19 = r10
            r10 = r16
        L48:
            if (r10 >= r14) goto L84
            r21 = 255(0xff, double:1.26E-321)
            long r21 = r19 & r21
            r23 = 128(0x80, double:6.3E-322)
            int r11 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r11 >= 0) goto L7a
            int r11 = r2 << 3
            int r11 = r11 + r10
            r11 = r12[r11]
            androidx.compose.ui.spatial.ThrottledCallbacks$Entry r11 = (androidx.compose.ui.spatial.ThrottledCallbacks.Entry) r11
        L5b:
            if (r11 == 0) goto L74
            r25 = r2
            r21 = r10
            r2 = r11
            r10 = r8
            r8 = r27
            long r10 = m4100debounceEntryb8qMvQI(r2, r3, r5, r7, r8, r10)
            androidx.compose.ui.spatial.ThrottledCallbacks$Entry r2 = r2.getNext()
            r8 = r10
            r10 = r21
            r11 = r2
            r2 = r25
            goto L5b
        L74:
            r21 = r10
            r10 = r8
        L77:
            r25 = r2
            goto L7d
        L7a:
            r21 = r10
            goto L77
        L7d:
            long r19 = r19 >> r15
            int r10 = r21 + 1
            r2 = r25
            goto L48
        L84:
            r25 = r2
            if (r14 != r15) goto L96
            r2 = r25
        L8a:
            if (r2 == r13) goto L96
            int r2 = r2 + 1
            goto L23
        L8f:
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = r17
        L96:
            androidx.compose.ui.spatial.ThrottledCallbacks$Entry r1 = r0.globalChangeEntries
            if (r1 == 0) goto Laa
            r2 = r1
            r10 = r8
        L9c:
            if (r2 == 0) goto La9
            r8 = r27
            long r10 = m4100debounceEntryb8qMvQI(r2, r3, r5, r7, r8, r10)
            androidx.compose.ui.spatial.ThrottledCallbacks$Entry r2 = r2.getNext()
            goto L9c
        La9:
            r8 = r10
        Laa:
            int r1 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r1 != 0) goto Lb0
            r8 = -1
        Lb0:
            r0.minDebounceDeadline = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.spatial.ThrottledCallbacks.triggerDebounced(long):void");
    }

    /* renamed from: updateOffsets-LDcG7Xg, reason: not valid java name */
    public final boolean m4108updateOffsetsLDcG7Xg(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (IntOffset.m4549equalsimpl0(j2, this.windowOffset)) {
            z = false;
        } else {
            this.windowOffset = j2;
            z = true;
        }
        if (!IntOffset.m4549equalsimpl0(j, this.screenOffset)) {
            this.screenOffset = j;
            z = true;
        }
        if (fArr != null) {
            this.viewToWindowMatrix = fArr;
            z = true;
        }
        long j3 = (i << 32) | (i2 & 4294967295L);
        if (j3 == this.windowSize) {
            return z;
        }
        this.windowSize = j3;
        return true;
    }
}
