package androidx.compose.foundation.style;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.interaction.Interaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InteractionSet {
    private Object setOrValue;

    public final void add(Interaction interaction) {
        Object obj = this.setOrValue;
        if (obj == null) {
            this.setOrValue = interaction;
        } else if (obj instanceof MutableScatterSet) {
            ((MutableScatterSet) obj).add(interaction);
        } else {
            if (obj.equals(interaction)) {
                return;
            }
            this.setOrValue = ScatterSetKt.mutableScatterSetOf((Interaction) obj, interaction);
        }
    }

    public final boolean isNotEmpty() {
        return this.setOrValue != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void remove(androidx.compose.foundation.interaction.Interaction r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.setOrValue
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r14)
            r2 = 0
            if (r1 == 0) goto Lc
            r13.setOrValue = r2
            return
        Lc:
            boolean r1 = r0 instanceof androidx.collection.MutableScatterSet
            if (r1 == 0) goto L6d
            androidx.collection.MutableScatterSet r0 = (androidx.collection.MutableScatterSet) r0
            r0.remove(r14)
            int r14 = r0.getSize()
            if (r14 == 0) goto L6b
            r1 = 1
            if (r14 == r1) goto L1f
            goto L6d
        L1f:
            java.lang.Object[] r14 = r0.elements
            long[] r0 = r0.metadata
            int r1 = r0.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L62
            r2 = 0
            r3 = r2
        L2a:
            r4 = r0[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L5d
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L44:
            if (r8 >= r6) goto L5b
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L57
            int r0 = r3 << 3
            int r0 = r0 + r8
            r14 = r14[r0]
            r13.setOrValue = r14
            return
        L57:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L44
        L5b:
            if (r6 != r7) goto L62
        L5d:
            if (r3 == r1) goto L62
            int r3 = r3 + 1
            goto L2a
        L62:
            java.lang.String r13 = "The ScatterSet is empty"
            androidx.collection.internal.RuntimeHelpersKt.throwNoSuchElementExceptionForInline(r13)
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return
        L6b:
            r13.setOrValue = r2
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.style.InteractionSet.remove(androidx.compose.foundation.interaction.Interaction):void");
    }
}
