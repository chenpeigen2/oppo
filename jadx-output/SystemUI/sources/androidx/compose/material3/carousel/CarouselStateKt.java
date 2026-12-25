package androidx.compose.material3.carousel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CarouselStateKt {
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.carousel.CarouselState rememberCarouselState(int r6, kotlin.jvm.functions.Function0 r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r0 = 1
            r10 = r10 & r0
            r1 = 0
            if (r10 == 0) goto L6
            r6 = r1
        L6:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L15
            r10 = -1
            java.lang.String r2 = "androidx.compose.material3.carousel.rememberCarouselState (CarouselState.kt:147)"
            r3 = -217285684(0xfffffffff30c7bcc, float:-1.1130256E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r9, r10, r2)
        L15:
            java.lang.Object[] r10 = new java.lang.Object[r1]
            androidx.compose.material3.carousel.CarouselState$Companion r2 = androidx.compose.material3.carousel.CarouselState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.getSaver()
            r3 = r9 & 14
            r3 = r3 ^ 6
            r4 = 4
            if (r3 <= r4) goto L2a
            boolean r3 = r8.changed(r6)
            if (r3 != 0) goto L2e
        L2a:
            r3 = r9 & 6
            if (r3 != r4) goto L30
        L2e:
            r3 = r0
            goto L31
        L30:
            r3 = r1
        L31:
            r4 = r9 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            r5 = 32
            if (r4 <= r5) goto L3f
            boolean r4 = r8.changed(r7)
            if (r4 != 0) goto L45
        L3f:
            r9 = r9 & 48
            if (r9 != r5) goto L44
            goto L45
        L44:
            r0 = r1
        L45:
            r9 = r3 | r0
            java.lang.Object r0 = r8.rememberedValue()
            if (r9 != 0) goto L55
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L64
        L55:
            androidx.compose.material3.carousel.CarouselStateKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.material3.carousel.CarouselStateKt$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r6
            r0.f$1 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r0)
        L64:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r6 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r10, r2, r0, r8, r1)
            androidx.compose.material3.carousel.CarouselState r6 = (androidx.compose.material3.carousel.CarouselState) r6
            androidx.compose.material3.carousel.CarouselPagerState r8 = r6.getPagerState$material3()
            androidx.compose.runtime.MutableState r8 = r8.getPageCountState()
            r8.setValue(r7)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L80
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L80:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.CarouselStateKt.rememberCarouselState(int, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.carousel.CarouselState");
    }
}
