package com.android.compose.gesture;

import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Dp;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DragGestureDetectorCopyKt {
    public static final float mouseToTouchSlopRatio = Dp.m4514constructorimpl(0.125f) / Dp.m4514constructorimpl(18.0f);

    /* renamed from: access$isPointerUp-DmW0f2w, reason: not valid java name */
    public static final boolean m4934access$isPointerUpDmW0f2w(PointerEvent pointerEvent, long j) {
        PointerInputChange pointerInputChange;
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = changes.get(i);
            if (PointerId.m3765equalsimpl0(pointerInputChange.m3773getIdJ3iCeTQ(), j)) {
                break;
            }
            i++;
        }
        PointerInputChange pointerInputChange2 = pointerInputChange;
        if (pointerInputChange2 != null && pointerInputChange2.getPressed()) {
            z = true;
        }
        return true ^ z;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0103 A[PHI: r0 r1 r3 r5 r6 r7 r8 r9 r11 r12 r13 r15
  0x0103: PHI (r0v2 androidx.compose.ui.input.pointer.AwaitPointerEventScope) = 
  (r0v3 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
  (r0v6 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
 binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r1v1 long) = (r1v4 long), (r1v7 long) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r3v4 kotlin.jvm.functions.Function2) = (r3v5 kotlin.jvm.functions.Function2), (r3v7 kotlin.jvm.functions.Function2) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r5v2 int) = (r5v3 int), (r5v6 int) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r6v3 float) = (r6v4 float), (r6v6 float) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r7v2 com.android.compose.gesture.DragGestureDetectorCopyKt$awaitPointerSlopOrCancellation$1) = 
  (r7v3 com.android.compose.gesture.DragGestureDetectorCopyKt$awaitPointerSlopOrCancellation$1)
  (r7v6 com.android.compose.gesture.DragGestureDetectorCopyKt$awaitPointerSlopOrCancellation$1)
 binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r8v2 androidx.compose.foundation.gestures.Orientation) = (r8v21 androidx.compose.foundation.gestures.Orientation), (r8v24 androidx.compose.foundation.gestures.Orientation) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r9v1 long) = (r9v11 long), (r9v14 long) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r11v1 kotlin.jvm.internal.Ref$LongRef) = (r11v2 kotlin.jvm.internal.Ref$LongRef), (r11v5 kotlin.jvm.internal.Ref$LongRef) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r12v1 com.android.compose.gesture.TouchSlopDetector) = (r12v3 com.android.compose.gesture.TouchSlopDetector), (r12v8 com.android.compose.gesture.TouchSlopDetector) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r13v1 int) = (r13v2 int), (r13v6 int) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r15v0 java.lang.Object) = (r15v12 java.lang.Object), (r15v14 java.lang.Object) binds: [B:21:0x00ff, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01ec -> B:60:0x01f3). Please report as a decompilation issue!!! */
    /* renamed from: awaitPointerSlopOrCancellation-6ksA65w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m4935awaitPointerSlopOrCancellation6ksA65w(androidx.compose.ui.input.pointer.AwaitPointerEventScope r24, long r25, int r27, androidx.compose.foundation.gestures.Orientation r28, long r29, kotlin.jvm.functions.Function2 r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.DragGestureDetectorCopyKt.m4935awaitPointerSlopOrCancellation6ksA65w(androidx.compose.ui.input.pointer.AwaitPointerEventScope, long, int, androidx.compose.foundation.gestures.Orientation, long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: pointerSlop-E8SPZFQ, reason: not valid java name */
    public static final float m4936pointerSlopE8SPZFQ(ViewConfiguration viewConfiguration, int i) {
        return i == PointerType.Companion.m3799getMouseT8wyACA() ? viewConfiguration.getTouchSlop() * mouseToTouchSlopRatio : viewConfiguration.getTouchSlop();
    }
}
