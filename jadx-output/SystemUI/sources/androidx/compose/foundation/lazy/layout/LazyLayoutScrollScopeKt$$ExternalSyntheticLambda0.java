package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutScrollScopeKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LazyLayoutScrollScope f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Ref$ObjectRef f$10;
    public /* synthetic */ float f$2;
    public /* synthetic */ Ref$FloatRef f$3;
    public /* synthetic */ Ref$BooleanRef f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ Ref$IntRef f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[PHI: r10
  0x0033: PHI (r10v11 float) = (r10v5 float), (r10v14 float) binds: [B:11:0x0041, B:7:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r14) {
        /*
            r13 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope r0 = r13.f$0
            int r1 = r13.f$1
            float r2 = r13.f$2
            kotlin.jvm.internal.Ref$FloatRef r3 = r13.f$3
            kotlin.jvm.internal.Ref$BooleanRef r4 = r13.f$4
            boolean r5 = r13.f$5
            float r6 = r13.f$6
            kotlin.jvm.internal.Ref$IntRef r7 = r13.f$7
            int r8 = r13.f$8
            int r9 = r13.f$9
            kotlin.jvm.internal.Ref$ObjectRef r13 = r13.f$10
            androidx.compose.animation.core.AnimationScope r14 = (androidx.compose.animation.core.AnimationScope) r14
            boolean r10 = androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt.isItemVisible(r0, r1)
            r11 = 0
            if (r10 != 0) goto Lb3
            r10 = 0
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 <= 0) goto L35
            java.lang.Object r10 = r14.getValue()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            int r12 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r12 <= 0) goto L33
            goto L43
        L33:
            r2 = r10
            goto L43
        L35:
            java.lang.Object r10 = r14.getValue()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            int r12 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r12 >= 0) goto L33
        L43:
            float r10 = r3.element
            float r2 = r2 - r10
            float r10 = r0.scrollBy(r2)
            boolean r12 = androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt.isItemVisible(r0, r1)
            if (r12 == 0) goto L51
            goto Lb3
        L51:
            boolean r12 = androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt.animateScrollToItem$isOvershot(r5, r0, r1, r9)
            if (r12 != 0) goto Lb3
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 != 0) goto Lab
            float r10 = r3.element
            float r10 = r10 + r2
            r3.element = r10
            if (r5 == 0) goto L74
            java.lang.Object r2 = r14.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 <= 0) goto L86
            r14.cancelAnimation()
            goto L86
        L74:
            java.lang.Object r2 = r14.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r3 = -r6
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L86
            r14.cancelAnimation()
        L86:
            r2 = 2
            if (r5 == 0) goto L9b
            int r3 = r7.element
            if (r3 < r2) goto Lb3
            int r2 = r0.getLastVisibleItemIndex()
            int r2 = r1 - r2
            if (r2 <= r8) goto Lb3
            int r2 = r1 - r8
            r0.snapToItem(r2, r11)
            goto Lb3
        L9b:
            int r3 = r7.element
            if (r3 < r2) goto Lb3
            int r2 = r0.getFirstVisibleItemIndex()
            int r2 = r2 - r1
            if (r2 <= r8) goto Lb3
            int r8 = r8 + r1
            r0.snapToItem(r8, r11)
            goto Lb3
        Lab:
            r14.cancelAnimation()
            r4.element = r11
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        Lb3:
            boolean r2 = androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt.animateScrollToItem$isOvershot(r5, r0, r1, r9)
            if (r2 == 0) goto Lc4
            r0.snapToItem(r1, r9)
            r4.element = r11
            r14.cancelAnimation()
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        Lc4:
            boolean r14 = androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt.isItemVisible(r0, r1)
            if (r14 != 0) goto Lcd
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        Lcd:
            int r14 = r0.calculateDistanceTo(r1)
            androidx.compose.foundation.lazy.layout.ItemFoundInScroll r0 = new androidx.compose.foundation.lazy.layout.ItemFoundInScroll
            T r13 = r13.element
            androidx.compose.animation.core.AnimationState r13 = (androidx.compose.animation.core.AnimationState) r13
            r0.<init>(r14, r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt$$ExternalSyntheticLambda0.invoke(java.lang.Object):java.lang.Object");
    }
}
