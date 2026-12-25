package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.DensityKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyListStateKt {
    private static final LazyListMeasureResult EmptyLazyListMeasureResult;

    static {
        LazyListStateKt$EmptyLazyListMeasureResult$1 lazyListStateKt$EmptyLazyListMeasureResult$1 = new LazyListStateKt$EmptyLazyListMeasureResult$1();
        lazyListStateKt$EmptyLazyListMeasureResult$1.alignmentLines = MapsKt__MapsKt.emptyMap();
        VarHandle.storeStoreFence();
        EmptyLazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, lazyListStateKt$EmptyLazyListMeasureResult$1, 0.0f, false, CoroutineScopeKt.CoroutineScope(EmptyCoroutineContext.INSTANCE), DensityKt.Density(1.0f, 1.0f), ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), CollectionsKt__CollectionsKt.emptyList(), 0, 0, 0, false, Orientation.Vertical, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.lazy.LazyListState rememberLazyListState(int r6, int r7, androidx.compose.foundation.lazy.LazyListPrefetchStrategy r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
        /*
            r0 = r11 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r6 = r1
        L6:
            r0 = r11 & 2
            if (r0 == 0) goto Lb
            r7 = r1
        Lb:
            r0 = 4
            r11 = r11 & r0
            if (r11 == 0) goto L25
            java.lang.Object r8 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r8 != r11) goto L23
            r8 = 2
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r8 = androidx.compose.foundation.lazy.LazyListPrefetchStrategyKt.LazyListPrefetchStrategy(r8)
            r9.updateRememberedValue(r8)
        L23:
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r8 = (androidx.compose.foundation.lazy.LazyListPrefetchStrategy) r8
        L25:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L34
            r11 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:102)"
            r3 = 1287535208(0x4cbe3a68, float:9.973434E7)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r10, r11, r2)
        L34:
            java.lang.Object[] r11 = new java.lang.Object[]{r8}
            androidx.compose.foundation.lazy.LazyListState$Companion r2 = androidx.compose.foundation.lazy.LazyListState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.saver$foundation(r8)
            r3 = r10 & 14
            r3 = r3 ^ 6
            r4 = 1
            if (r3 <= r0) goto L4b
            boolean r3 = r9.changed(r6)
            if (r3 != 0) goto L4f
        L4b:
            r3 = r10 & 6
            if (r3 != r0) goto L51
        L4f:
            r0 = r4
            goto L52
        L51:
            r0 = r1
        L52:
            r3 = r10 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L60
            boolean r3 = r9.changed(r7)
            if (r3 != 0) goto L64
        L60:
            r3 = r10 & 48
            if (r3 != r5) goto L66
        L64:
            r3 = r4
            goto L67
        L66:
            r3 = r1
        L67:
            r0 = r0 | r3
            r3 = r10 & 896(0x380, float:1.256E-42)
            r3 = r3 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 <= r5) goto L76
            boolean r3 = r9.changedInstance(r8)
            if (r3 != 0) goto L7c
        L76:
            r10 = r10 & 384(0x180, float:5.38E-43)
            if (r10 != r5) goto L7b
            goto L7c
        L7b:
            r4 = r1
        L7c:
            r10 = r0 | r4
            java.lang.Object r0 = r9.rememberedValue()
            if (r10 != 0) goto L8c
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L9d
        L8c:
            androidx.compose.foundation.lazy.LazyListStateKt$$ExternalSyntheticLambda1 r0 = new androidx.compose.foundation.lazy.LazyListStateKt$$ExternalSyntheticLambda1
            r0.<init>(r1)
            r0.f$0 = r6
            r0.f$1 = r7
            r0.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r0)
        L9d:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r6 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r11, r2, r0, r9, r1)
            androidx.compose.foundation.lazy.LazyListState r6 = (androidx.compose.foundation.lazy.LazyListState) r6
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lae
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lae:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(int, int, androidx.compose.foundation.lazy.LazyListPrefetchStrategy, androidx.compose.runtime.Composer, int, int):androidx.compose.foundation.lazy.LazyListState");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.lazy.LazyListState rememberLazyListState(androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow r6, int r7, int r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
        /*
            r0 = r11 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r7 = r1
        L6:
            r0 = 4
            r11 = r11 & r0
            if (r11 == 0) goto Lb
            r8 = r1
        Lb:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L1a
            r11 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:130)"
            r3 = 1588550476(0x5eaf5b4c, float:6.3178884E18)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r10, r11, r2)
        L1a:
            java.lang.Object[] r11 = new java.lang.Object[]{r6}
            androidx.compose.foundation.lazy.LazyListState$Companion r2 = androidx.compose.foundation.lazy.LazyListState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.saver$foundation(r6)
            r3 = r10 & 14
            r3 = r3 ^ 6
            r4 = 1
            if (r3 <= r0) goto L31
            boolean r3 = r9.changed(r6)
            if (r3 != 0) goto L35
        L31:
            r3 = r10 & 6
            if (r3 != r0) goto L37
        L35:
            r0 = r4
            goto L38
        L37:
            r0 = r1
        L38:
            r3 = r10 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L46
            boolean r3 = r9.changed(r7)
            if (r3 != 0) goto L4a
        L46:
            r3 = r10 & 48
            if (r3 != r5) goto L4c
        L4a:
            r3 = r4
            goto L4d
        L4c:
            r3 = r1
        L4d:
            r0 = r0 | r3
            r3 = r10 & 896(0x380, float:1.256E-42)
            r3 = r3 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 <= r5) goto L5c
            boolean r3 = r9.changed(r8)
            if (r3 != 0) goto L60
        L5c:
            r10 = r10 & 384(0x180, float:5.38E-43)
            if (r10 != r5) goto L62
        L60:
            r10 = r4
            goto L63
        L62:
            r10 = r1
        L63:
            r10 = r10 | r0
            java.lang.Object r0 = r9.rememberedValue()
            if (r10 != 0) goto L72
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L83
        L72:
            androidx.compose.foundation.lazy.LazyListStateKt$$ExternalSyntheticLambda1 r0 = new androidx.compose.foundation.lazy.LazyListStateKt$$ExternalSyntheticLambda1
            r0.<init>(r4)
            r0.f$2 = r6
            r0.f$0 = r7
            r0.f$1 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r0)
        L83:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r6 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r11, r2, r0, r9, r1)
            androidx.compose.foundation.lazy.LazyListState r6 = (androidx.compose.foundation.lazy.LazyListState) r6
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L94
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L94:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow, int, int, androidx.compose.runtime.Composer, int, int):androidx.compose.foundation.lazy.LazyListState");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.lazy.LazyListState rememberLazyListState(int r6, int r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r0 = r10 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r6 = r1
        L6:
            r10 = r10 & 2
            if (r10 == 0) goto Lb
            r7 = r1
        Lb:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L1a
            r10 = -1
            java.lang.String r0 = "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:78)"
            r2 = 1470655220(0x57a86af4, float:3.7035463E14)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r10, r0)
        L1a:
            java.lang.Object[] r10 = new java.lang.Object[r1]
            androidx.compose.foundation.lazy.LazyListState$Companion r0 = androidx.compose.foundation.lazy.LazyListState.Companion
            androidx.compose.runtime.saveable.Saver r0 = r0.getSaver()
            r2 = r9 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 1
            if (r2 <= r3) goto L30
            boolean r2 = r8.changed(r6)
            if (r2 != 0) goto L34
        L30:
            r2 = r9 & 6
            if (r2 != r3) goto L36
        L34:
            r2 = r4
            goto L37
        L36:
            r2 = r1
        L37:
            r3 = r9 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L45
            boolean r3 = r8.changed(r7)
            if (r3 != 0) goto L4b
        L45:
            r9 = r9 & 48
            if (r9 != r5) goto L4a
            goto L4b
        L4a:
            r4 = r1
        L4b:
            r9 = r2 | r4
            java.lang.Object r2 = r8.rememberedValue()
            if (r9 != 0) goto L5b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r2 != r9) goto L6a
        L5b:
            androidx.compose.foundation.lazy.LazyListStateKt$$ExternalSyntheticLambda0 r2 = new androidx.compose.foundation.lazy.LazyListStateKt$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$0 = r6
            r2.f$1 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r2)
        L6a:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r6 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r10, r0, r2, r8, r1)
            androidx.compose.foundation.lazy.LazyListState r6 = (androidx.compose.foundation.lazy.LazyListState) r6
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L7b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(int, int, androidx.compose.runtime.Composer, int, int):androidx.compose.foundation.lazy.LazyListState");
    }
}
