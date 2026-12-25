package androidx.compose.ui.text.platform;

import android.content.Context;
import androidx.collection.ScatterMap;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontListFontFamily;
import androidx.compose.ui.text.font.FontMatcher;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidFontListTypeface implements AndroidTypeface {
    private static final Companion Companion = new Companion();
    private static final FontMatcher fontMatcher = new FontMatcher();
    private final FontFamily fontFamily;
    private final FontMatcher fontMatcher$1;
    private final ScatterMap loadedTypefaces;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FontMatcher getFontMatcher() {
            return AndroidFontListTypeface.fontMatcher;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AndroidFontListTypeface(androidx.compose.ui.text.font.FontListFontFamily r8, android.content.Context r9, java.util.List<kotlin.Pair<androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.font.FontStyle>> r10, androidx.compose.ui.text.font.FontMatcher r11) {
        /*
            r7 = this;
            r7.<init>()
            r7.fontMatcher$1 = r11
            java.util.List r11 = r8.getFonts()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L1b:
            if (r3 >= r1) goto L36
            java.lang.Object r4 = r11.get(r3)
            r5 = r4
            androidx.compose.ui.text.font.Font r5 = (androidx.compose.ui.text.font.Font) r5
            int r5 = r5.mo4252getLoadingStrategyPKNRLFQ()
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r6 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r6 = r6.m4269getBlockingPKNRLFQ()
            if (r5 != r6) goto L33
            r0.add(r4)
        L33:
            int r3 = r3 + 1
            goto L1b
        L36:
            if (r10 == 0) goto La6
            java.util.ArrayList r11 = new java.util.ArrayList
            int r1 = r10.size()
            r11.<init>(r1)
            r1 = r10
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r3 = r2
        L49:
            if (r3 >= r1) goto L71
            java.lang.Object r4 = r10.get(r3)
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r5 = r4.component1()
            androidx.compose.ui.text.font.FontWeight r5 = (androidx.compose.ui.text.font.FontWeight) r5
            java.lang.Object r4 = r4.component2()
            androidx.compose.ui.text.font.FontStyle r4 = (androidx.compose.ui.text.font.FontStyle) r4
            int r4 = r4.value
            androidx.compose.ui.text.font.FontMatcher r6 = r7.fontMatcher$1
            java.util.List r4 = r6.m4273matchFontRetOiIg(r0, r5, r4)
            java.lang.Object r4 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r4)
            androidx.compose.ui.text.font.Font r4 = (androidx.compose.ui.text.font.Font) r4
            r11.add(r4)
            int r3 = r3 + 1
            goto L49
        L71:
            java.util.List r10 = androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(r11)
            if (r10 == 0) goto La6
            androidx.collection.MutableScatterSet r11 = new androidx.collection.MutableScatterSet
            int r1 = r10.size()
            r11.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r10.size()
            r1.<init>(r3)
            r3 = r10
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r4 = r2
        L91:
            if (r4 >= r3) goto La7
            java.lang.Object r5 = r10.get(r4)
            r6 = r5
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            boolean r6 = r11.add(r6)
            if (r6 == 0) goto La3
            r1.add(r5)
        La3:
            int r4 = r4 + 1
            goto L91
        La6:
            r1 = 0
        La7:
            if (r1 != 0) goto Laa
            goto Lab
        Laa:
            r0 = r1
        Lab:
            boolean r10 = r0.isEmpty()
            if (r10 == 0) goto Lb6
            java.lang.String r10 = "Could not match font"
            androidx.compose.ui.text.internal.InlineClassHelperKt.throwIllegalStateException(r10)
        Lb6:
            androidx.collection.MutableScatterMap r10 = androidx.collection.ScatterMapKt.mutableScatterMapOf()
            int r11 = r0.size()
        Lbe:
            if (r2 >= r11) goto Le4
            java.lang.Object r1 = r0.get(r2)
            androidx.compose.ui.text.font.Font r1 = (androidx.compose.ui.text.font.Font) r1
            androidx.compose.ui.text.platform.AndroidTypefaceCache r3 = androidx.compose.ui.text.platform.AndroidTypefaceCache.INSTANCE     // Catch: java.lang.Exception -> Ld0
            android.graphics.Typeface r3 = r3.getOrCreate(r9, r1)     // Catch: java.lang.Exception -> Ld0
            r10.set(r1, r3)     // Catch: java.lang.Exception -> Ld0
            goto Le1
        Ld0:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Cannot create Typeface from "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            androidx.compose.ui.text.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        Le1:
            int r2 = r2 + 1
            goto Lbe
        Le4:
            r7.loadedTypefaces = r10
            r7.fontFamily = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.AndroidFontListTypeface.<init>(androidx.compose.ui.text.font.FontListFontFamily, android.content.Context, java.util.List, androidx.compose.ui.text.font.FontMatcher):void");
    }

    @Override // androidx.compose.ui.text.platform.AndroidTypeface, androidx.compose.ui.text.font.Typeface
    public FontFamily getFontFamily() {
        return this.fontFamily;
    }

    public final FontMatcher getFontMatcher() {
        return this.fontMatcher$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    @Override // androidx.compose.ui.text.platform.AndroidTypeface
    /* renamed from: getNativeTypeface-PYhJU0U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Typeface mo4364getNativeTypefacePYhJU0U(androidx.compose.ui.text.font.FontWeight r19, int r20, int r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            androidx.collection.ScatterMap r4 = r0.loadedTypefaces
            java.lang.Object[] r5 = r4.keys
            long[] r4 = r4.metadata
            int r6 = r4.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L52
            r7 = 0
            r8 = r7
        L18:
            r9 = r4[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L4d
            int r11 = r8 - r6
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L32:
            if (r13 >= r11) goto L4b
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L47
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r5[r14]
            androidx.compose.ui.text.font.Font r14 = (androidx.compose.ui.text.font.Font) r14
            r3.add(r14)
        L47:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L32
        L4b:
            if (r11 != r12) goto L52
        L4d:
            if (r8 == r6) goto L52
            int r8 = r8 + 1
            goto L18
        L52:
            androidx.compose.ui.text.font.FontMatcher r4 = r0.fontMatcher$1
            java.util.List r3 = r4.m4273matchFontRetOiIg(r3, r1, r2)
            java.lang.Object r3 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.text.font.Font r3 = (androidx.compose.ui.text.font.Font) r3
            r4 = 0
            if (r3 == 0) goto L7d
            androidx.collection.ScatterMap r0 = r0.loadedTypefaces
            java.lang.Object r0 = r0.get(r3)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L74
            r5 = r21
            java.lang.Object r0 = androidx.compose.ui.text.font.FontSynthesis_androidKt.m4286synthesizeTypefaceFxwP2eA(r5, r0, r3, r1, r2)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            return r0
        L74:
            java.lang.String r0 = "Could not load typeface"
            androidx.compose.ui.text.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r4
        L7d:
            java.lang.String r0 = "Could not load font"
            androidx.compose.ui.text.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.AndroidFontListTypeface.mo4364getNativeTypefacePYhJU0U(androidx.compose.ui.text.font.FontWeight, int, int):android.graphics.Typeface");
    }

    public /* synthetic */ AndroidFontListTypeface(FontListFontFamily fontListFontFamily, Context context, List list) {
        this(fontListFontFamily, context, list, fontMatcher);
    }
}
