package androidx.compose.foundation.gestures;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TransformableKt {
    public static final Offset access$consumePointerEventAsCtrlScrollOrNull(AwaitPointerEventScope awaitPointerEventScope, PointerEvent pointerEvent, ScrollConfig scrollConfig) {
        long jM2843getZeroF1C5BW0;
        long j;
        if ((pointerEvent.m3744getKeyboardModifiersk7X9c1A() & 4096) == 0) {
            return null;
        }
        int iM3745getType7fucELk = pointerEvent.m3745getType7fucELk();
        PointerEventType.Companion companion = PointerEventType.Companion;
        if (iM3745getType7fucELk != companion.m3761getScroll7fucELk() && pointerEvent.m3745getType7fucELk() != companion.m3755getPanStart7fucELk() && pointerEvent.m3745getType7fucELk() != companion.m3754getPanMove7fucELk() && pointerEvent.m3745getType7fucELk() != companion.m3753getPanEnd7fucELk()) {
            return null;
        }
        long jMo249calculateMouseWheelScroll8xgXZGE = scrollConfig.mo249calculateMouseWheelScroll8xgXZGE(awaitPointerEventScope, pointerEvent, awaitPointerEventScope.mo3732getSizeYbymL2g());
        PointerInputChange pointerInputChange = (PointerInputChange) CollectionsKt___CollectionsKt.firstOrNull((List) pointerEvent.getChanges());
        if (pointerInputChange != null) {
            long jM3775getPanOffsetF1C5BW0 = pointerInputChange.m3775getPanOffsetF1C5BW0() ^ (-9223372034707292160L);
            List<HistoricalChange> historical = pointerInputChange.getHistorical();
            Offset offsetM2828boximpl = Offset.m2828boximpl(Offset.Companion.m2843getZeroF1C5BW0());
            int size = historical.size();
            int i = 0;
            while (true) {
                j = offsetM2828boximpl.packedValue;
                if (i >= size) {
                    break;
                }
                offsetM2828boximpl = Offset.m2828boximpl(Offset.m2834minusMKHz9U(j, historical.get(i).m3734getPanOffsetF1C5BW0()));
                i++;
            }
            jM2843getZeroF1C5BW0 = Offset.m2835plusMKHz9U(jM3775getPanOffsetF1C5BW0, j);
        } else {
            jM2843getZeroF1C5BW0 = Offset.Companion.m2843getZeroF1C5BW0();
        }
        long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(jMo249calculateMouseWheelScroll8xgXZGE, jM2843getZeroF1C5BW0);
        if (Offset.m2831equalsimpl0(jM2835plusMKHz9U, Offset.Companion.m2843getZeroF1C5BW0())) {
            return null;
        }
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size2 = changes.size();
        for (int i2 = 0; i2 < size2; i2++) {
            changes.get(i2).consume();
        }
        return Offset.m2828boximpl(jM2835plusMKHz9U);
    }

    public static final Offset access$consumePointerEventAsPanOrNull(PointerEvent pointerEvent) {
        long jM2843getZeroF1C5BW0;
        long j;
        int iM3745getType7fucELk = pointerEvent.m3745getType7fucELk();
        PointerEventType.Companion companion = PointerEventType.Companion;
        if (iM3745getType7fucELk != companion.m3755getPanStart7fucELk() && pointerEvent.m3745getType7fucELk() != companion.m3754getPanMove7fucELk() && pointerEvent.m3745getType7fucELk() != companion.m3753getPanEnd7fucELk()) {
            return null;
        }
        PointerInputChange pointerInputChange = (PointerInputChange) CollectionsKt___CollectionsKt.firstOrNull((List) pointerEvent.getChanges());
        if (pointerInputChange != null) {
            long jM3775getPanOffsetF1C5BW0 = pointerInputChange.m3775getPanOffsetF1C5BW0() ^ (-9223372034707292160L);
            List<HistoricalChange> historical = pointerInputChange.getHistorical();
            Offset offsetM2828boximpl = Offset.m2828boximpl(Offset.Companion.m2843getZeroF1C5BW0());
            int size = historical.size();
            int i = 0;
            while (true) {
                j = offsetM2828boximpl.packedValue;
                if (i >= size) {
                    break;
                }
                offsetM2828boximpl = Offset.m2828boximpl(Offset.m2834minusMKHz9U(j, historical.get(i).m3734getPanOffsetF1C5BW0()));
                i++;
            }
            jM2843getZeroF1C5BW0 = Offset.m2835plusMKHz9U(jM3775getPanOffsetF1C5BW0, j);
        } else {
            jM2843getZeroF1C5BW0 = Offset.Companion.m2843getZeroF1C5BW0();
        }
        if (Offset.m2831equalsimpl0(jM2843getZeroF1C5BW0, Offset.Companion.m2843getZeroF1C5BW0())) {
            return null;
        }
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size2 = changes.size();
        for (int i2 = 0; i2 < size2; i2++) {
            changes.get(i2).consume();
        }
        return Offset.m2828boximpl(jM2843getZeroF1C5BW0);
    }

    public static final Float access$consumePointerEventAsScaleOrNull(PointerEvent pointerEvent) {
        int iM3745getType7fucELk = pointerEvent.m3745getType7fucELk();
        PointerEventType.Companion companion = PointerEventType.Companion;
        if (iM3745getType7fucELk != companion.m3760getScaleStart7fucELk() && pointerEvent.m3745getType7fucELk() != companion.m3758getScaleChange7fucELk() && pointerEvent.m3745getType7fucELk() != companion.m3759getScaleEnd7fucELk()) {
            return null;
        }
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        float f = 1.0f;
        int i = 0;
        while (i < size) {
            PointerInputChange pointerInputChange = changes.get(i);
            float scaleFactor = pointerInputChange.getScaleFactor() * f;
            List<HistoricalChange> historical = pointerInputChange.getHistorical();
            int size2 = historical.size();
            for (int i2 = 0; i2 < size2; i2++) {
                scaleFactor *= historical.get(i2).getScaleFactor();
            }
            i++;
            f = scaleFactor;
        }
        if (f == 1.0f) {
            return null;
        }
        List<PointerInputChange> changes2 = pointerEvent.getChanges();
        int size3 = changes2.size();
        for (int i3 = 0; i3 < size3; i3++) {
            changes2.get(i3).consume();
        }
        return Float.valueOf(f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0313, code lost:
    
        if (r13 != 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0315, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x015f, code lost:
    
        r0 = r1.m3745getType7fucELk();
        r11 = androidx.compose.ui.input.pointer.PointerEventType.Companion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0169, code lost:
    
        if (r0 != r11.m3755getPanStart7fucELk()) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0174, code lost:
    
        if (r1.m3745getType7fucELk() != r11.m3754getPanMove7fucELk()) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x017f, code lost:
    
        if (r1.m3745getType7fucELk() != r11.m3753getPanEnd7fucELk()) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x018a, code lost:
    
        if (r1.m3745getType7fucELk() != r11.m3760getScaleStart7fucELk()) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0195, code lost:
    
        if (r1.m3745getType7fucELk() != r11.m3758getScaleChange7fucELk()) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01a0, code lost:
    
        if (r1.m3745getType7fucELk() != r11.m3759getScaleEnd7fucELk()) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a4, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x031a A[EDGE_INSN: B:123:0x031a->B:112:0x031a BREAK  A[LOOP:0: B:106:0x0305->B:111:0x0317], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x015f A[EDGE_INSN: B:127:0x015f->B:34:0x015f BREAK  A[LOOP:2: B:29:0x014d->B:33:0x015c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0290  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x02dd -> B:14:0x006b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$detectZoom(androidx.compose.ui.input.pointer.AwaitPointerEventScope r32, boolean r33, kotlinx.coroutines.channels.Channel r34, kotlin.jvm.functions.Function1 r35, kotlin.coroutines.jvm.internal.BaseContinuationImpl r36) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableKt.access$detectZoom(androidx.compose.ui.input.pointer.AwaitPointerEventScope, boolean, kotlinx.coroutines.channels.Channel, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Modifier transformable(Modifier modifier, TransformableState transformableState, boolean z, boolean z2) {
        return transformable(modifier, transformableState, new TransformableKt$$ExternalSyntheticLambda0(0), z, z2);
    }

    public static final Modifier transformable(Modifier modifier, TransformableState transformableState, Function1 function1, boolean z, boolean z2) {
        return modifier.then(new TransformableElement(transformableState, function1, z, z2));
    }
}
