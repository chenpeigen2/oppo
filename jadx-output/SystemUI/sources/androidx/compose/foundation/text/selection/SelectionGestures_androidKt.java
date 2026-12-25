package androidx.compose.foundation.text.selection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectionGestures_androidKt {
    private static final SelectionAdjustment FirstLongPressSelectionAdjustment = SelectionAdjustment.Companion.getWord();

    public static final SelectionAdjustment getFirstLongPressSelectionAdjustment() {
        return FirstLongPressSelectionAdjustment;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isMouseOrTouchPad(androidx.compose.ui.input.pointer.PointerEvent r7) {
        /*
            java.util.List r0 = r7.getChanges()
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        Ld:
            r4 = 1
            if (r3 >= r1) goto L45
            java.lang.Object r5 = r0.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            int r5 = r5.m3779getTypeT8wyACA()
            androidx.compose.ui.input.pointer.PointerType$Companion r6 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r6 = r6.m3799getMouseT8wyACA()
            if (r5 != r6) goto L25
            int r3 = r3 + 1
            goto Ld
        L25:
            android.view.MotionEvent r0 = r7.getMotionEvent()
            if (r0 == 0) goto L34
            r1 = 8194(0x2002, float:1.1482E-41)
            boolean r0 = r0.isFromSource(r1)
            if (r0 != r4) goto L34
            goto L45
        L34:
            android.view.MotionEvent r7 = r7.getMotionEvent()
            if (r7 == 0) goto L44
            r0 = 1048584(0x100008, float:1.469379E-39)
            boolean r7 = r7.isFromSource(r0)
            if (r7 != r4) goto L44
            goto L45
        L44:
            return r2
        L45:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGestures_androidKt.isMouseOrTouchPad(androidx.compose.ui.input.pointer.PointerEvent):boolean");
    }
}
