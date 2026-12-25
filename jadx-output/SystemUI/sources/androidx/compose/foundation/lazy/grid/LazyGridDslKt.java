package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyGridDslKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function1 {
        public /* synthetic */ List $items;
        public /* synthetic */ Function1 $key;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return this.$key.invoke(this.$items.get(((Number) obj).intValue()));
                default:
                    return this.$key.invoke(this.$items.get(((Number) obj).intValue()));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$3, reason: invalid class name */
    public final class AnonymousClass3 implements Function2 {
        public /* synthetic */ Object $items;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Function $span;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    int iIntValue = ((Number) obj2).intValue();
                    return GridItemSpan.m557boximpl(((GridItemSpan) ((Function2) this.$span).invoke((LazyGridItemSpanScope) obj, ((List) this.$items).get(iIntValue))).packedValue);
                case 1:
                    int iIntValue2 = ((Number) obj2).intValue();
                    return GridItemSpan.m557boximpl(((GridItemSpan) ((Function2) this.$span).invoke((LazyGridItemSpanScope) obj, ((Object[]) this.$items)[iIntValue2])).packedValue);
                case 2:
                    int iIntValue3 = ((Number) obj2).intValue();
                    return GridItemSpan.m557boximpl(((GridItemSpan) ((Function3) this.$span).invoke((LazyGridItemSpanScope) obj, Integer.valueOf(iIntValue3), ((List) this.$items).get(iIntValue3))).packedValue);
                default:
                    int iIntValue4 = ((Number) obj2).intValue();
                    return GridItemSpan.m557boximpl(((GridItemSpan) ((Function3) this.$span).invoke((LazyGridItemSpanScope) obj, Integer.valueOf(iIntValue4), ((Object[]) this.$items)[iIntValue4])).packedValue);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$5, reason: invalid class name */
    public final class AnonymousClass5 implements Function4 {
        public /* synthetic */ Function $itemContent;
        public /* synthetic */ Object $items;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            int i;
            int i2;
            int i3;
            int i4;
            switch (this.$r8$classId) {
                case 0:
                    int i5 = 16;
                    LazyGridItemScope lazyGridItemScope = (LazyGridItemScope) obj;
                    int iIntValue = ((Number) obj2).intValue();
                    Composer composer = (Composer) obj3;
                    int iIntValue2 = ((Number) obj4).intValue();
                    if ((iIntValue2 & 6) == 0) {
                        i = (composer.changed(lazyGridItemScope) ? 4 : 2) | iIntValue2;
                    } else {
                        i = iIntValue2;
                    }
                    if ((iIntValue2 & 48) == 0) {
                        if (composer.changed(iIntValue)) {
                            i5 = 32;
                        }
                        i |= i5;
                    }
                    if (composer.shouldExecute((i & 147) != 146, i & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1117249557, i, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:539)");
                        }
                        ((Function4) this.$itemContent).invoke(lazyGridItemScope, ((List) this.$items).get(iIntValue), composer, Integer.valueOf(i & 14));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer.skipToGroupEnd();
                    }
                    break;
                case 1:
                    int i6 = 16;
                    LazyGridItemScope lazyGridItemScope2 = (LazyGridItemScope) obj;
                    int iIntValue3 = ((Number) obj2).intValue();
                    Composer composer2 = (Composer) obj3;
                    int iIntValue4 = ((Number) obj4).intValue();
                    if ((iIntValue4 & 6) == 0) {
                        i2 = (composer2.changed(lazyGridItemScope2) ? 4 : 2) | iIntValue4;
                    } else {
                        i2 = iIntValue4;
                    }
                    if ((iIntValue4 & 48) == 0) {
                        if (composer2.changed(iIntValue3)) {
                            i6 = 32;
                        }
                        i2 |= i6;
                    }
                    if (composer2.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1179065086, i2, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:613)");
                        }
                        ((Function4) this.$itemContent).invoke(lazyGridItemScope2, ((Object[]) this.$items)[iIntValue3], composer2, Integer.valueOf(i2 & 14));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer2.skipToGroupEnd();
                    }
                    break;
                case 2:
                    LazyGridItemScope lazyGridItemScope3 = (LazyGridItemScope) obj;
                    int iIntValue5 = ((Number) obj2).intValue();
                    int i7 = 16;
                    Composer composer3 = (Composer) obj3;
                    int iIntValue6 = ((Number) obj4).intValue();
                    if ((iIntValue6 & 6) == 0) {
                        i3 = (composer3.changed(lazyGridItemScope3) ? 4 : 2) | iIntValue6;
                    } else {
                        i3 = iIntValue6;
                    }
                    if ((iIntValue6 & 48) == 0) {
                        if (composer3.changed(iIntValue5)) {
                            i7 = 32;
                        }
                        i3 |= i7;
                    }
                    if (composer3.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(49283819, i3, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:650)");
                        }
                        ((Function5) this.$itemContent).invoke(lazyGridItemScope3, Integer.valueOf(iIntValue5), ((Object[]) this.$items)[iIntValue5], composer3, Integer.valueOf(i3 & 126));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer3.skipToGroupEnd();
                    }
                    break;
                default:
                    LazyGridItemScope lazyGridItemScope4 = (LazyGridItemScope) obj;
                    int iIntValue7 = ((Number) obj2).intValue();
                    Composer composer4 = (Composer) obj3;
                    int iIntValue8 = ((Number) obj4).intValue();
                    if ((iIntValue8 & 6) == 0) {
                        i4 = (composer4.changed(lazyGridItemScope4) ? 4 : 2) | iIntValue8;
                    } else {
                        i4 = iIntValue8;
                    }
                    if ((iIntValue8 & 48) == 0) {
                        i4 |= composer4.changed(iIntValue7) ? 32 : 16;
                    }
                    if (composer4.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1942245546, i4, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:576)");
                        }
                        ((Function5) this.$itemContent).invoke(lazyGridItemScope4, Integer.valueOf(iIntValue7), ((List) this.$items).get(iIntValue7), composer4, Integer.valueOf(i4 & 126));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer4.skipToGroupEnd();
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$7, reason: invalid class name */
    public final class AnonymousClass7 implements Function1 {
        public /* synthetic */ Object[] $items;
        public /* synthetic */ Function1 $key;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass7(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return this.$key.invoke(this.$items[((Number) obj).intValue()]);
                default:
                    return this.$key.invoke(this.$items[((Number) obj).intValue()]);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$2, reason: invalid class name and case insensitive filesystem */
    public final class C10672 implements Function1 {
        public /* synthetic */ List $items;
        public /* synthetic */ Function2 $key;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ C10672(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    int iIntValue = ((Number) obj).intValue();
                    return this.$key.invoke(Integer.valueOf(iIntValue), this.$items.get(iIntValue));
                default:
                    int iIntValue2 = ((Number) obj).intValue();
                    return this.$key.invoke(Integer.valueOf(iIntValue2), this.$items.get(iIntValue2));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$7, reason: invalid class name and case insensitive filesystem */
    public final class C10687 implements Function1 {
        public /* synthetic */ Object[] $items;
        public /* synthetic */ Function2 $key;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ C10687(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    int iIntValue = ((Number) obj).intValue();
                    return this.$key.invoke(Integer.valueOf(iIntValue), this.$items[iIntValue]);
                default:
                    int iIntValue2 = ((Number) obj).intValue();
                    return this.$key.invoke(Integer.valueOf(iIntValue2), this.$items[iIntValue2]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LazyHorizontalGrid(androidx.compose.foundation.lazy.grid.GridCells r26, androidx.compose.ui.Modifier r27, androidx.compose.foundation.lazy.grid.LazyGridState r28, androidx.compose.foundation.layout.PaddingValues r29, boolean r30, androidx.compose.foundation.layout.Arrangement.Horizontal r31, androidx.compose.foundation.layout.Arrangement.Vertical r32, androidx.compose.foundation.gestures.FlingBehavior r33, boolean r34, androidx.compose.foundation.OverscrollEffect r35, kotlin.jvm.functions.Function1 r36, androidx.compose.runtime.Composer r37, int r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridDslKt.LazyHorizontalGrid(androidx.compose.foundation.lazy.grid.GridCells, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.layout.PaddingValues, boolean, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.gestures.FlingBehavior, boolean, androidx.compose.foundation.OverscrollEffect, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LazyVerticalGrid(androidx.compose.foundation.lazy.grid.GridCells r26, androidx.compose.ui.Modifier r27, androidx.compose.foundation.lazy.grid.LazyGridState r28, androidx.compose.foundation.layout.PaddingValues r29, boolean r30, androidx.compose.foundation.layout.Arrangement.Vertical r31, androidx.compose.foundation.layout.Arrangement.Horizontal r32, androidx.compose.foundation.gestures.FlingBehavior r33, boolean r34, androidx.compose.foundation.OverscrollEffect r35, kotlin.jvm.functions.Function1 r36, androidx.compose.runtime.Composer r37, int r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridDslKt.LazyVerticalGrid(androidx.compose.foundation.lazy.grid.GridCells, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.layout.PaddingValues, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.gestures.FlingBehavior, boolean, androidx.compose.foundation.OverscrollEffect, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final <T> void items(LazyGridScope lazyGridScope, List<? extends T> list, Function1 function1, Function2 function2, Function1 function12, Function4 function4) {
        Function1 function13;
        int size = list.size();
        int i = 0;
        AnonymousClass3 anonymousClass3 = null;
        if (function1 != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
            anonymousClass2.$key = function1;
            anonymousClass2.$items = list;
            VarHandle.storeStoreFence();
            function13 = anonymousClass2;
        } else {
            function13 = null;
        }
        if (function2 != null) {
            anonymousClass3 = new AnonymousClass3(i);
            anonymousClass3.$span = function2;
            anonymousClass3.$items = list;
            VarHandle.storeStoreFence();
        }
        Function2 function22 = anonymousClass3;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.$key = function12;
        anonymousClass22.$items = list;
        VarHandle.storeStoreFence();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(i);
        anonymousClass5.$itemContent = function4;
        anonymousClass5.$items = list;
        VarHandle.storeStoreFence();
        lazyGridScope.items(size, function13, function22, anonymousClass22, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, anonymousClass5));
    }

    public static final <T> void itemsIndexed(LazyGridScope lazyGridScope, List<? extends T> list, Function2 function2, Function3 function3, Function2 function22, Function5 function5) {
        Function1 function1;
        int size = list.size();
        AnonymousClass3 anonymousClass3 = null;
        if (function2 != null) {
            C10672 c10672 = new C10672(0);
            c10672.$key = function2;
            c10672.$items = list;
            VarHandle.storeStoreFence();
            function1 = c10672;
        } else {
            function1 = null;
        }
        if (function3 != null) {
            anonymousClass3 = new AnonymousClass3(2);
            anonymousClass3.$span = function3;
            anonymousClass3.$items = list;
            VarHandle.storeStoreFence();
        }
        Function2 function23 = anonymousClass3;
        C10672 c106722 = new C10672(1);
        c106722.$key = function22;
        c106722.$items = list;
        VarHandle.storeStoreFence();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(3);
        anonymousClass5.$itemContent = function5;
        anonymousClass5.$items = list;
        VarHandle.storeStoreFence();
        lazyGridScope.items(size, function1, function23, c106722, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, anonymousClass5));
    }

    public static final <T> void items(LazyGridScope lazyGridScope, T[] tArr, Function1 function1, Function2 function2, Function1 function12, Function4 function4) {
        Function1 function13;
        int length = tArr.length;
        AnonymousClass3 anonymousClass3 = null;
        if (function1 != null) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(0);
            anonymousClass7.$key = function1;
            anonymousClass7.$items = tArr;
            VarHandle.storeStoreFence();
            function13 = anonymousClass7;
        } else {
            function13 = null;
        }
        int i = 1;
        if (function2 != null) {
            anonymousClass3 = new AnonymousClass3(i);
            anonymousClass3.$span = function2;
            anonymousClass3.$items = tArr;
            VarHandle.storeStoreFence();
        }
        Function2 function22 = anonymousClass3;
        AnonymousClass7 anonymousClass72 = new AnonymousClass7(i);
        anonymousClass72.$key = function12;
        anonymousClass72.$items = tArr;
        VarHandle.storeStoreFence();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(i);
        anonymousClass5.$itemContent = function4;
        anonymousClass5.$items = tArr;
        VarHandle.storeStoreFence();
        lazyGridScope.items(length, function13, function22, anonymousClass72, ComposableLambdaKt.composableLambdaInstance(1179065086, true, anonymousClass5));
    }

    public static final <T> void itemsIndexed(LazyGridScope lazyGridScope, T[] tArr, Function2 function2, Function3 function3, Function2 function22, Function5 function5) {
        Function1 function1;
        int length = tArr.length;
        AnonymousClass3 anonymousClass3 = null;
        if (function2 != null) {
            C10687 c10687 = new C10687(0);
            c10687.$key = function2;
            c10687.$items = tArr;
            VarHandle.storeStoreFence();
            function1 = c10687;
        } else {
            function1 = null;
        }
        if (function3 != null) {
            anonymousClass3 = new AnonymousClass3(3);
            anonymousClass3.$span = function3;
            anonymousClass3.$items = tArr;
            VarHandle.storeStoreFence();
        }
        Function2 function23 = anonymousClass3;
        C10687 c106872 = new C10687(1);
        c106872.$key = function22;
        c106872.$items = tArr;
        VarHandle.storeStoreFence();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(2);
        anonymousClass5.$itemContent = function5;
        anonymousClass5.$items = tArr;
        VarHandle.storeStoreFence();
        lazyGridScope.items(length, function1, function23, c106872, ComposableLambdaKt.composableLambdaInstance(49283819, true, anonymousClass5));
    }
}
