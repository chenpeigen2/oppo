package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class Recomposer$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ MutableScatterSet f$0;
    public /* synthetic */ ControlledComposition f$1;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r14 = this;
            androidx.collection.MutableScatterSet r0 = r14.f$0
            androidx.compose.runtime.ControlledComposition r14 = r14.f$1
            androidx.compose.runtime.Recomposer$Companion r1 = androidx.compose.runtime.Recomposer.Companion
            java.lang.Object[] r1 = r0.elements
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L49
            r3 = 0
            r4 = r3
        L11:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L44
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2b:
            if (r9 >= r7) goto L42
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            r14.recordWriteOf(r10)
        L3e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2b
        L42:
            if (r7 != r8) goto L49
        L44:
            if (r4 == r2) goto L49
            int r4 = r4 + 1
            goto L11
        L49:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda5.invoke():java.lang.Object");
    }
}
