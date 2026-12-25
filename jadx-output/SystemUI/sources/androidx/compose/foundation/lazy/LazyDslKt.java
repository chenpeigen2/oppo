package androidx.compose.foundation.lazy;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyDslKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$2, reason: invalid class name */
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
    /* renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$4, reason: invalid class name */
    public final class AnonymousClass4 implements Function4 {
        public /* synthetic */ Function $itemContent;
        public /* synthetic */ Object $items;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass4(int i) {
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
                    LazyItemScope lazyItemScope = (LazyItemScope) obj;
                    int iIntValue = ((Number) obj2).intValue();
                    Composer composer = (Composer) obj3;
                    int iIntValue2 = ((Number) obj4).intValue();
                    if ((iIntValue2 & 6) == 0) {
                        i = (composer.changed(lazyItemScope) ? 4 : 2) | iIntValue2;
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
                            ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                        }
                        ((Function4) this.$itemContent).invoke(lazyItemScope, ((List) this.$items).get(iIntValue), composer, Integer.valueOf(i & 14));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer.skipToGroupEnd();
                    }
                    break;
                case 1:
                    int i6 = 16;
                    LazyItemScope lazyItemScope2 = (LazyItemScope) obj;
                    int iIntValue3 = ((Number) obj2).intValue();
                    Composer composer2 = (Composer) obj3;
                    int iIntValue4 = ((Number) obj4).intValue();
                    if ((iIntValue4 & 6) == 0) {
                        i2 = (composer2.changed(lazyItemScope2) ? 4 : 2) | iIntValue4;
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
                            ComposerKt.traceEventStart(-1781742563, i2, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:250)");
                        }
                        ((Function4) this.$itemContent).invoke(lazyItemScope2, ((Object[]) this.$items)[iIntValue3], composer2, Integer.valueOf(i2 & 14));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer2.skipToGroupEnd();
                    }
                    break;
                case 2:
                    LazyItemScope lazyItemScope3 = (LazyItemScope) obj;
                    int iIntValue5 = ((Number) obj2).intValue();
                    int i7 = 16;
                    Composer composer3 = (Composer) obj3;
                    int iIntValue6 = ((Number) obj4).intValue();
                    if ((iIntValue6 & 6) == 0) {
                        i3 = (composer3.changed(lazyItemScope3) ? 4 : 2) | iIntValue6;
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
                            ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                        }
                        ((Function5) this.$itemContent).invoke(lazyItemScope3, Integer.valueOf(iIntValue5), ((List) this.$items).get(iIntValue5), composer3, Integer.valueOf(i3 & 126));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer3.skipToGroupEnd();
                    }
                    break;
                default:
                    LazyItemScope lazyItemScope4 = (LazyItemScope) obj;
                    int iIntValue7 = ((Number) obj2).intValue();
                    Composer composer4 = (Composer) obj3;
                    int iIntValue8 = ((Number) obj4).intValue();
                    if ((iIntValue8 & 6) == 0) {
                        i4 = (composer4.changed(lazyItemScope4) ? 4 : 2) | iIntValue8;
                    } else {
                        i4 = iIntValue8;
                    }
                    if ((iIntValue8 & 48) == 0) {
                        i4 |= composer4.changed(iIntValue7) ? 32 : 16;
                    }
                    if (composer4.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1763000017, i4, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:286)");
                        }
                        ((Function5) this.$itemContent).invoke(lazyItemScope4, Integer.valueOf(iIntValue7), ((Object[]) this.$items)[iIntValue7], composer4, Integer.valueOf(i4 & 126));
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
    /* renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$6, reason: invalid class name */
    public final class AnonymousClass6 implements Function1 {
        public /* synthetic */ Object[] $items;
        public /* synthetic */ Function1 $key;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass6(int i) {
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
    /* renamed from: androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2, reason: invalid class name and case insensitive filesystem */
    public final class C10632 implements Function1 {
        public /* synthetic */ List $items;
        public /* synthetic */ Function2 $key;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ C10632(int i) {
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
    /* renamed from: androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6, reason: invalid class name and case insensitive filesystem */
    public final class C10646 implements Function1 {
        public /* synthetic */ Object[] $items;
        public /* synthetic */ Function2 $key;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ C10646(int i) {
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LazyColumn(androidx.compose.ui.Modifier r21, androidx.compose.foundation.lazy.LazyListState r22, androidx.compose.foundation.layout.PaddingValues r23, boolean r24, androidx.compose.foundation.layout.Arrangement.Vertical r25, androidx.compose.ui.Alignment.Horizontal r26, androidx.compose.foundation.gestures.FlingBehavior r27, boolean r28, androidx.compose.foundation.OverscrollEffect r29, kotlin.jvm.functions.Function1 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.PaddingValues, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Horizontal, androidx.compose.foundation.gestures.FlingBehavior, boolean, androidx.compose.foundation.OverscrollEffect, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LazyRow(androidx.compose.ui.Modifier r21, androidx.compose.foundation.lazy.LazyListState r22, androidx.compose.foundation.layout.PaddingValues r23, boolean r24, androidx.compose.foundation.layout.Arrangement.Horizontal r25, androidx.compose.ui.Alignment.Vertical r26, androidx.compose.foundation.gestures.FlingBehavior r27, boolean r28, androidx.compose.foundation.OverscrollEffect r29, kotlin.jvm.functions.Function1 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyDslKt.LazyRow(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.PaddingValues, boolean, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.ui.Alignment$Vertical, androidx.compose.foundation.gestures.FlingBehavior, boolean, androidx.compose.foundation.OverscrollEffect, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final <T> void items(LazyListScope lazyListScope, List<? extends T> list, Function1 function1, Function1 function12, Function4 function4) {
        AnonymousClass2 anonymousClass2;
        int size = list.size();
        int i = 0;
        if (function1 != null) {
            anonymousClass2 = new AnonymousClass2(i);
            anonymousClass2.$key = function1;
            anonymousClass2.$items = list;
            VarHandle.storeStoreFence();
        } else {
            anonymousClass2 = null;
        }
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.$key = function12;
        anonymousClass22.$items = list;
        VarHandle.storeStoreFence();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(i);
        anonymousClass4.$itemContent = function4;
        anonymousClass4.$items = list;
        VarHandle.storeStoreFence();
        lazyListScope.items(size, anonymousClass2, anonymousClass22, ComposableLambdaKt.composableLambdaInstance(802480018, true, anonymousClass4));
    }

    public static final <T> void itemsIndexed(LazyListScope lazyListScope, List<? extends T> list, Function2 function2, Function2 function22, Function5 function5) {
        C10632 c10632;
        int size = list.size();
        if (function2 != null) {
            c10632 = new C10632(0);
            c10632.$key = function2;
            c10632.$items = list;
            VarHandle.storeStoreFence();
        } else {
            c10632 = null;
        }
        C10632 c106322 = new C10632(1);
        c106322.$key = function22;
        c106322.$items = list;
        VarHandle.storeStoreFence();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(2);
        anonymousClass4.$itemContent = function5;
        anonymousClass4.$items = list;
        VarHandle.storeStoreFence();
        lazyListScope.items(size, c10632, c106322, ComposableLambdaKt.composableLambdaInstance(2039820996, true, anonymousClass4));
    }

    public static final <T> void items(LazyListScope lazyListScope, T[] tArr, Function1 function1, Function1 function12, Function4 function4) {
        AnonymousClass6 anonymousClass6;
        int length = tArr.length;
        if (function1 != null) {
            anonymousClass6 = new AnonymousClass6(0);
            anonymousClass6.$key = function1;
            anonymousClass6.$items = tArr;
            VarHandle.storeStoreFence();
        } else {
            anonymousClass6 = null;
        }
        int i = 1;
        AnonymousClass6 anonymousClass62 = new AnonymousClass6(i);
        anonymousClass62.$key = function12;
        anonymousClass62.$items = tArr;
        VarHandle.storeStoreFence();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(i);
        anonymousClass4.$itemContent = function4;
        anonymousClass4.$items = tArr;
        VarHandle.storeStoreFence();
        lazyListScope.items(length, anonymousClass6, anonymousClass62, ComposableLambdaKt.composableLambdaInstance(-1781742563, true, anonymousClass4));
    }

    public static final <T> void itemsIndexed(LazyListScope lazyListScope, T[] tArr, Function2 function2, Function2 function22, Function5 function5) {
        C10646 c10646;
        int length = tArr.length;
        if (function2 != null) {
            c10646 = new C10646(0);
            c10646.$key = function2;
            c10646.$items = tArr;
            VarHandle.storeStoreFence();
        } else {
            c10646 = null;
        }
        C10646 c106462 = new C10646(1);
        c106462.$key = function22;
        c106462.$items = tArr;
        VarHandle.storeStoreFence();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(3);
        anonymousClass4.$itemContent = function5;
        anonymousClass4.$items = tArr;
        VarHandle.storeStoreFence();
        lazyListScope.items(length, c10646, c106462, ComposableLambdaKt.composableLambdaInstance(1763000017, true, anonymousClass4));
    }
}
