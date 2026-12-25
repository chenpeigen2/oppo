package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.SnapshotMutationPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldLayoutStateCache$MeasureInputs$Companion$mutationPolicy$1 implements SnapshotMutationPolicy {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[RETURN] */
    @Override // androidx.compose.runtime.SnapshotMutationPolicy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equivalent(java.lang.Object r4, java.lang.Object r5) {
        /*
            r3 = this;
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs r4 = (androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs) r4
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs r5 = (androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs) r5
            r3 = 0
            r0 = 1
            if (r4 == 0) goto L49
            if (r5 == 0) goto L49
            float r1 = r4.getDensityValue()
            float r2 = r5.getDensityValue()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L57
            float r1 = r4.getFontScale()
            float r2 = r5.getFontScale()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L57
            androidx.compose.ui.unit.LayoutDirection r1 = r4.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r2 = r5.getLayoutDirection()
            if (r1 != r2) goto L57
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r4.getFontFamilyResolver()
            androidx.compose.ui.text.font.FontFamily$Resolver r2 = r5.getFontFamilyResolver()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L57
            long r1 = r4.m870getConstraintsmsEJaDk()
            long r4 = r5.m870getConstraintsmsEJaDk()
            boolean r4 = androidx.compose.ui.unit.Constraints.m4492equalsimpl0(r1, r4)
            if (r4 == 0) goto L57
            goto L56
        L49:
            if (r4 != 0) goto L4d
            r4 = r0
            goto L4e
        L4d:
            r4 = r3
        L4e:
            if (r5 != 0) goto L52
            r5 = r0
            goto L53
        L52:
            r5 = r3
        L53:
            r4 = r4 ^ r5
            if (r4 != 0) goto L57
        L56:
            return r0
        L57:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs$Companion$mutationPolicy$1.equivalent(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // androidx.compose.runtime.SnapshotMutationPolicy
    public /* bridge */ /* synthetic */ Object merge(Object obj, Object obj2, Object obj3) {
        return super.merge(obj, obj2, obj3);
    }
}
