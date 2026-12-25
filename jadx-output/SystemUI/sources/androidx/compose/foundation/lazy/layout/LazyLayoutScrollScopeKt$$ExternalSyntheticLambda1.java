package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutScrollScopeKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Ref$FloatRef f$1;
    public /* synthetic */ LazyLayoutScrollScope f$2;

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[PHI: r2
  0x001c: PHI (r2v6 float) = (r2v3 float), (r2v9 float) binds: [B:12:0x002f, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r5) {
        /*
            r4 = this;
            float r0 = r4.f$0
            kotlin.jvm.internal.Ref$FloatRef r1 = r4.f$1
            androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope r4 = r4.f$2
            androidx.compose.animation.core.AnimationScope r5 = (androidx.compose.animation.core.AnimationScope) r5
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L1f
            java.lang.Object r2 = r5.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 <= 0) goto L1c
            goto L1d
        L1c:
            r0 = r2
        L1d:
            r2 = r0
            goto L32
        L1f:
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 >= 0) goto L32
            java.lang.Object r2 = r5.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 >= 0) goto L1c
            goto L1d
        L32:
            float r0 = r1.element
            float r0 = r2 - r0
            float r4 = r4.scrollBy(r0)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L4d
            java.lang.Object r4 = r5.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L4d
            goto L50
        L4d:
            r5.cancelAnimation()
        L50:
            float r4 = r1.element
            float r4 = r4 + r0
            r1.element = r4
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
    }
}
