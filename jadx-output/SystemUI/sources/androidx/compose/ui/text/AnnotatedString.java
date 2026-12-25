package androidx.compose.ui.text;

import androidx.collection.IntListKt;
import androidx.collection.MutableIntList;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AnnotatedString implements CharSequence {
    public static final Companion Companion = new Companion();
    private static final Saver Saver = SaversKt.getAnnotatedStringSaver();
    private final List<Range> annotations;
    private final List<Range> paragraphStylesOrNull;
    private final List<Range> spanStylesOrNull;
    private final String text;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Annotation {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver getSaver() {
            return AnnotatedString.Saver;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnnotatedString(List<? extends Range> list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.annotations = list;
        this.text = str;
        if (list != 0) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                Range range = (Range) list.get(i);
                if (range.getItem() instanceof SpanStyle) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(range);
                } else if (range.getItem() instanceof ParagraphStyle) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(range);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.spanStylesOrNull = arrayList;
        this.paragraphStylesOrNull = arrayList2;
        List listSortedWith = arrayList2 != null ? CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AnnotatedString$special$$inlined$sortedBy$1()) : null;
        List list2 = listSortedWith;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        MutableIntList mutableIntListMutableIntListOf = IntListKt.mutableIntListOf(((Range) CollectionsKt___CollectionsKt.first(listSortedWith)).getEnd());
        int size2 = listSortedWith.size();
        for (int i2 = 1; i2 < size2; i2++) {
            Range range2 = (Range) listSortedWith.get(i2);
            while (true) {
                if (mutableIntListMutableIntListOf._size == 0) {
                    break;
                }
                int iLast = mutableIntListMutableIntListOf.last();
                if (range2.getStart() >= iLast) {
                    mutableIntListMutableIntListOf.removeAt(mutableIntListMutableIntListOf._size - 1);
                } else if (range2.getEnd() > iLast) {
                    InlineClassHelperKt.throwIllegalArgumentException("Paragraph overlap not allowed, end " + range2.getEnd() + " should be less than or equal to " + iLast);
                }
            }
            mutableIntListMutableIntListOf.add(range2.getEnd());
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.text.charAt(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnotatedString)) {
            return false;
        }
        AnnotatedString annotatedString = (AnnotatedString) obj;
        return Intrinsics.areEqual(this.text, annotatedString.text) && Intrinsics.areEqual(this.annotations, annotatedString.annotations);
    }

    public final AnnotatedString flatMapAnnotations(Function1 function1) {
        Builder builder = new Builder(this);
        builder.flatMapAnnotations$ui_text(function1);
        return builder.toAnnotatedString();
    }

    public final List<Range> getAnnotations$ui_text() {
        return this.annotations;
    }

    public int getLength() {
        return this.text.length();
    }

    public final List<Range> getLinkAnnotations(int i, int i2) {
        List<Range> list = this.annotations;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Range range = list.get(i3);
            Range range2 = range;
            if ((range2.getItem() instanceof LinkAnnotation) && AnnotatedStringKt.intersect(i, i2, range2.getStart(), range2.getEnd())) {
                arrayList.add(range);
            }
        }
        return arrayList;
    }

    public final List<Range> getParagraphStyles() {
        List<Range> list = this.paragraphStylesOrNull;
        return list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    public final List<Range> getParagraphStylesOrNull$ui_text() {
        return this.paragraphStylesOrNull;
    }

    public final List<Range> getSpanStyles() {
        List<Range> list = this.spanStylesOrNull;
        return list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    public final List<Range> getSpanStylesOrNull$ui_text() {
        return this.spanStylesOrNull;
    }

    public final List<Range> getStringAnnotations(String str, int i, int i2) {
        List<Range> list = this.annotations;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Range range = list.get(i3);
            if ((range.getItem() instanceof StringAnnotation) && Intrinsics.areEqual(str, range.getTag()) && AnnotatedStringKt.intersect(i, i2, range.getStart(), range.getEnd())) {
                arrayList.add(StringAnnotationKt.unbox(range));
            }
        }
        return arrayList;
    }

    public final String getText() {
        return this.text;
    }

    public final List<Range> getTtsAnnotations(int i, int i2) {
        List<Range> list = this.annotations;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Range range = list.get(i3);
            Range range2 = range;
            if ((range2.getItem() instanceof TtsAnnotation) && AnnotatedStringKt.intersect(i, i2, range2.getStart(), range2.getEnd())) {
                arrayList.add(range);
            }
        }
        return arrayList;
    }

    @Deprecated
    public final List<Range> getUrlAnnotations(int i, int i2) {
        List<Range> list = this.annotations;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Range range = list.get(i3);
            Range range2 = range;
            if ((range2.getItem() instanceof UrlAnnotation) && AnnotatedStringKt.intersect(i, i2, range2.getStart(), range2.getEnd())) {
                arrayList.add(range);
            }
        }
        return arrayList;
    }

    public final boolean hasEqualAnnotations(AnnotatedString annotatedString) {
        return Intrinsics.areEqual(this.annotations, annotatedString.annotations);
    }

    public final boolean hasLinkAnnotations(int i) {
        List<Range> list = this.annotations;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Range range = list.get(i2);
                if ((range.getItem() instanceof LinkAnnotation) && AnnotatedStringKt.intersect(0, i, range.getStart(), range.getEnd())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean hasStringAnnotations(String str, int i, int i2) {
        List<Range> list = this.annotations;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Range range = list.get(i3);
                if ((range.getItem() instanceof StringAnnotation) && Intrinsics.areEqual(str, range.getTag()) && AnnotatedStringKt.intersect(i, i2, range.getStart(), range.getEnd())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        List<Range> list = this.annotations;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final AnnotatedString mapAnnotations(Function1 function1) {
        Builder builder = new Builder(this);
        builder.mapAnnotations$ui_text(function1);
        return builder.toAnnotatedString();
    }

    public final AnnotatedString plus(AnnotatedString annotatedString) {
        Builder builder = new Builder(this);
        builder.append(annotatedString);
        return builder.toAnnotatedString();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    @Override // java.lang.CharSequence
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.text.AnnotatedString subSequence(int r10, int r11) {
        /*
            r9 = this;
            r0 = 0
            if (r10 > r11) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            r2 = 41
            java.lang.String r3 = "start ("
            if (r1 != 0) goto L27
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r10)
            java.lang.String r4 = ") should be less or equal to end ("
            r1.append(r4)
            r1.append(r11)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            androidx.compose.ui.text.internal.InlineClassHelperKt.throwIllegalArgumentException(r1)
        L27:
            if (r10 != 0) goto L32
            java.lang.String r1 = r9.text
            int r1 = r1.length()
            if (r11 != r1) goto L32
            return r9
        L32:
            java.lang.String r1 = r9.text
            java.lang.String r1 = r1.substring(r10, r11)
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range> r9 = r9.annotations
            int r4 = androidx.compose.ui.text.AnnotatedStringKt.$r8$clinit
            if (r10 > r11) goto L3f
            goto L59
        L3f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            r4.append(r10)
            java.lang.String r3 = ") should be less than or equal to end ("
            r4.append(r3)
            r4.append(r11)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            androidx.compose.ui.text.internal.InlineClassHelperKt.throwIllegalArgumentException(r2)
        L59:
            if (r9 != 0) goto L5c
            goto Lad
        L5c:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r9.size()
            r2.<init>(r3)
            r3 = r9
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
        L6c:
            if (r0 >= r3) goto La7
            java.lang.Object r4 = r9.get(r0)
            androidx.compose.ui.text.AnnotatedString$Range r4 = (androidx.compose.ui.text.AnnotatedString.Range) r4
            int r5 = r4.getStart()
            int r6 = r4.getEnd()
            boolean r5 = androidx.compose.ui.text.AnnotatedStringKt.intersect(r10, r11, r5, r6)
            if (r5 == 0) goto La4
            androidx.compose.ui.text.AnnotatedString$Range r5 = new androidx.compose.ui.text.AnnotatedString$Range
            java.lang.Object r6 = r4.getItem()
            int r7 = r4.getStart()
            int r7 = java.lang.Math.max(r10, r7)
            int r7 = r7 - r10
            int r8 = r4.getEnd()
            int r8 = java.lang.Math.min(r11, r8)
            int r8 = r8 - r10
            java.lang.String r4 = r4.getTag()
            r5.<init>(r6, r7, r8, r4)
            r2.add(r5)
        La4:
            int r0 = r0 + 1
            goto L6c
        La7:
            boolean r9 = r2.isEmpty()
            if (r9 == 0) goto Lae
        Lad:
            r2 = 0
        Lae:
            androidx.compose.ui.text.AnnotatedString r9 = new androidx.compose.ui.text.AnnotatedString
            r9.<init>(r2, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.AnnotatedString.subSequence(int, int):androidx.compose.ui.text.AnnotatedString");
    }

    /* renamed from: subSequence-5zc-tL8, reason: not valid java name */
    public final AnnotatedString m4120subSequence5zctL8(long j) {
        return subSequence(TextRange.m4218getMinimpl(j), TextRange.m4217getMaximpl(j));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.text;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Builder implements Appendable {
        private final List<MutableRange> annotations;
        private final BulletScope bulletScope;
        private final List<MutableRange> styleStack;
        private final StringBuilder text;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class BulletScope {
            private final Builder builder;
            private final List<Pair<TextUnit, Bullet>> bulletListSettingStack = new ArrayList();

            public BulletScope(Builder builder) {
                this.builder = builder;
            }

            public final Builder getBuilder$ui_text() {
                return this.builder;
            }

            public final List<Pair<TextUnit, Bullet>> getBulletListSettingStack$ui_text() {
                return this.bulletListSettingStack;
            }
        }

        public Builder() {
            this.text = new StringBuilder(16);
            this.styleStack = new ArrayList();
            this.annotations = new ArrayList();
            this.bulletScope = new BulletScope(this);
        }

        public final void addBullet(Bullet bullet, int i, int i2) {
            this.annotations.add(new MutableRange(i, i2, 8, bullet, null));
        }

        /* renamed from: addBullet-r9BaKPg, reason: not valid java name */
        public final void m4121addBulletr9BaKPg(Bullet bullet, long j, int i, int i2) {
            int i3 = 8;
            this.annotations.add(new MutableRange(i, i2, i3, new ParagraphStyle(new TextIndent(j, j)), null));
            this.annotations.add(new MutableRange(i, i2, 8, bullet, null));
        }

        public final void addLink(LinkAnnotation.Url url, int i, int i2) {
            this.annotations.add(new MutableRange(i, i2, 8, url, null));
        }

        public final void addStringAnnotation(String str, String str2, int i, int i2) {
            this.annotations.add(new MutableRange(new StringAnnotation(StringAnnotation.m4196constructorimpl(str2)), i, i2, str));
        }

        public final void addStyle(SpanStyle spanStyle, int i, int i2) {
            this.annotations.add(new MutableRange(i, i2, 8, spanStyle, null));
        }

        public final void addTtsAnnotation(TtsAnnotation ttsAnnotation, int i, int i2) {
            this.annotations.add(new MutableRange(i, i2, 8, ttsAnnotation, null));
        }

        @Deprecated
        public final void addUrlAnnotation(UrlAnnotation urlAnnotation, int i, int i2) {
            this.annotations.add(new MutableRange(i, i2, 8, urlAnnotation, null));
        }

        public final void append(AnnotatedString annotatedString, int i, int i2) {
            int length = this.text.length();
            this.text.append((CharSequence) annotatedString.getText(), i, i2);
            List localAnnotations = AnnotatedStringKt.getLocalAnnotations(annotatedString, i, i2, null);
            if (localAnnotations != null) {
                int size = localAnnotations.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Range range = (Range) localAnnotations.get(i3);
                    this.annotations.add(new MutableRange(range.getItem(), range.getStart() + length, range.getEnd() + length, range.getTag()));
                }
            }
        }

        public final void flatMapAnnotations$ui_text(Function1 function1) {
            List<MutableRange> list = this.annotations;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                List list2 = (List) function1.invoke(list.get(i).toRange(Integer.MIN_VALUE));
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList2.add(MutableRange.Companion.fromRange((Range) list2.get(i2)));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
            }
            this.annotations.clear();
            this.annotations.addAll(arrayList);
        }

        public final int getLength() {
            return this.text.length();
        }

        public final void mapAnnotations$ui_text(Function1 function1) {
            int size = this.annotations.size();
            for (int i = 0; i < size; i++) {
                this.annotations.set(i, MutableRange.Companion.fromRange((Range) function1.invoke(this.annotations.get(i).toRange(Integer.MIN_VALUE))));
            }
        }

        public final void pop(int i) {
            if (!(i < this.styleStack.size())) {
                InlineClassHelperKt.throwIllegalStateException(i + " should be less than " + this.styleStack.size());
            }
            while (this.styleStack.size() - 1 >= i) {
                pop();
            }
        }

        public final int pushBullet(Bullet bullet) {
            MutableRange mutableRange = new MutableRange(this.text.length(), 0, 12, bullet, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int pushLink(LinkAnnotation linkAnnotation) {
            MutableRange mutableRange = new MutableRange(this.text.length(), 0, 12, linkAnnotation, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int pushStringAnnotation(String str, String str2) {
            MutableRange mutableRange = new MutableRange(this.text.length(), 0, 4, new StringAnnotation(StringAnnotation.m4196constructorimpl(str2)), str);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int pushStyle(SpanStyle spanStyle) {
            MutableRange mutableRange = new MutableRange(this.text.length(), 0, 12, spanStyle, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int pushTtsAnnotation(TtsAnnotation ttsAnnotation) {
            MutableRange mutableRange = new MutableRange(this.text.length(), 0, 12, ttsAnnotation, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        @Deprecated
        public final int pushUrlAnnotation(UrlAnnotation urlAnnotation) {
            MutableRange mutableRange = new MutableRange(this.text.length(), 0, 12, urlAnnotation, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final AnnotatedString toAnnotatedString() {
            String string = this.text.toString();
            List<MutableRange> list = this.annotations;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).toRange(this.text.length()));
            }
            return new AnnotatedString(string, arrayList);
        }

        /* renamed from: withBulletList-o2QH7mI, reason: not valid java name */
        public final <R> R m4122withBulletListo2QH7mI(long j, Bullet bullet, Function1 function1) {
            Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) this.bulletScope.getBulletListSettingStack$ui_text());
            if (pair != null) {
                long j2 = ((TextUnit) pair.getFirst()).packedValue;
                if (!TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(j2), TextUnit.m4584getTypeUIouoOA(j))) {
                    InlineClassHelperKt.throwIllegalStateException("Indentation unit types of nested bullet lists must match. Current " + ((Object) TextUnit.m4587toStringimpl(j2)) + " and previous is " + ((Object) TextUnit.m4587toStringimpl(j)));
                }
                long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(j);
                TextUnitType.Companion companion = TextUnitType.Companion;
                if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
                    j = TextUnitKt.pack(TextUnit.m4585getValueimpl(j2) + TextUnit.m4585getValueimpl(j), 4294967296L);
                } else if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA())) {
                    j = TextUnitKt.pack(TextUnit.m4585getValueimpl(j2) + TextUnit.m4585getValueimpl(j), 8589934592L);
                }
            }
            int iPushStyle = pushStyle(new ParagraphStyle(new TextIndent(j, j)));
            this.bulletScope.getBulletListSettingStack$ui_text().add(new Pair<>(TextUnit.m4582boximpl(j), bullet));
            try {
                return (R) function1.invoke(this.bulletScope);
            } finally {
                if (!this.bulletScope.getBulletListSettingStack$ui_text().isEmpty()) {
                    this.bulletScope.getBulletListSettingStack$ui_text().remove(CollectionsKt__CollectionsKt.getLastIndex(this.bulletScope.getBulletListSettingStack$ui_text()));
                }
                pop(iPushStyle);
            }
        }

        public final <R> R withBulletListItem(BulletScope bulletScope, Bullet bullet, Function1 function1) {
            Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) bulletScope.getBulletListSettingStack$ui_text());
            long jM4127getDefaultIndentationXSAIIZE = pair != null ? ((TextUnit) pair.getFirst()).packedValue : Bullet.Companion.m4127getDefaultIndentationXSAIIZE();
            if (bullet == null && (pair == null || (bullet = (Bullet) pair.getSecond()) == null)) {
                bullet = Bullet.Companion.getDefault();
            }
            int iPushStyle = bulletScope.getBuilder$ui_text().pushStyle(new ParagraphStyle(new TextIndent(jM4127getDefaultIndentationXSAIIZE, jM4127getDefaultIndentationXSAIIZE)));
            int iPushBullet = bulletScope.getBuilder$ui_text().pushBullet(bullet);
            try {
                return (R) function1.invoke(bulletScope.getBuilder$ui_text());
            } finally {
                bulletScope.getBuilder$ui_text().pop(iPushBullet);
                bulletScope.getBuilder$ui_text().pop(iPushStyle);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class MutableRange {
            public static final Companion Companion = new Companion();
            public int end;
            public final Object item;
            public final int start;
            private final String tag;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Companion {
                public final <T> MutableRange fromRange(Range range) {
                    return new MutableRange(range.getItem(), range.getStart(), range.getEnd(), range.getTag());
                }
            }

            public /* synthetic */ MutableRange(int i, int i2, int i3, Object obj, String str) {
                this(obj, i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, (i3 & 8) != 0 ? "" : str);
            }

            public final String component4() {
                return this.tag;
            }

            public final MutableRange copy(Object obj, int i, int i2, String str) {
                return new MutableRange(obj, i, i2, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) obj;
                return Intrinsics.areEqual(this.item, mutableRange.item) && this.start == mutableRange.start && this.end == mutableRange.end && Intrinsics.areEqual(this.tag, mutableRange.tag);
            }

            public final int getEnd() {
                return this.end;
            }

            public final Object getItem() {
                return this.item;
            }

            public final int getStart() {
                return this.start;
            }

            public final String getTag() {
                return this.tag;
            }

            public final int hashCode() {
                Object obj = this.item;
                return this.tag.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.end, MonoSpline$$ExternalSyntheticOutline0.m(this.start, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
            }

            public final void setEnd(int i) {
                this.end = i;
            }

            public final <R> Range toRange(Function1 function1, int i) {
                int i2 = this.end;
                if (i2 != Integer.MIN_VALUE) {
                    i = i2;
                }
                if (!(i != Integer.MIN_VALUE)) {
                    InlineClassHelperKt.throwIllegalStateException("Item.end should be set first");
                }
                return new Range(function1.invoke(this.item), this.start, i, this.tag);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("MutableRange(item=");
                sb.append(this.item);
                sb.append(", start=");
                sb.append(this.start);
                sb.append(", end=");
                sb.append(this.end);
                sb.append(", tag=");
                return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.tag, ')');
            }

            public MutableRange(Object obj, int i, int i2, String str) {
                this.item = obj;
                this.start = i;
                this.end = i2;
                this.tag = str;
            }

            public final Range toRange(int i) {
                int i2 = this.end;
                if (i2 != Integer.MIN_VALUE) {
                    i = i2;
                }
                if (!(i != Integer.MIN_VALUE)) {
                    InlineClassHelperKt.throwIllegalStateException("Item.end should be set first");
                }
                return new Range(this.item, this.start, i, this.tag);
            }
        }

        public final void addLink(LinkAnnotation.Clickable clickable, int i, int i2) {
            this.annotations.add(new MutableRange(i, i2, 8, clickable, null));
        }

        public final void addStyle(ParagraphStyle paragraphStyle, int i, int i2) {
            this.annotations.add(new MutableRange(i, i2, 8, paragraphStyle, null));
        }

        public Builder(String str) {
            this();
            append(str);
        }

        public final int pushStyle(ParagraphStyle paragraphStyle) {
            MutableRange mutableRange = new MutableRange(this.text.length(), 0, 12, paragraphStyle, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public Builder(AnnotatedString annotatedString) {
            this();
            append(annotatedString);
        }

        public final void pop() {
            if (this.styleStack.isEmpty()) {
                InlineClassHelperKt.throwIllegalStateException("Nothing to pop.");
            }
            this.styleStack.remove(r0.size() - 1).setEnd(this.text.length());
        }

        public final void append(String str) {
            this.text.append(str);
        }

        @Override // java.lang.Appendable
        public Builder append(CharSequence charSequence) {
            if (charSequence instanceof AnnotatedString) {
                append((AnnotatedString) charSequence);
                return this;
            }
            this.text.append(charSequence);
            return this;
        }

        @Override // java.lang.Appendable
        public Builder append(CharSequence charSequence, int i, int i2) {
            if (charSequence instanceof AnnotatedString) {
                append((AnnotatedString) charSequence, i, i2);
                return this;
            }
            this.text.append(charSequence, i, i2);
            return this;
        }

        @Override // java.lang.Appendable
        public Builder append(char c) {
            this.text.append(c);
            return this;
        }

        public final void append(AnnotatedString annotatedString) {
            int length = this.text.length();
            this.text.append(annotatedString.getText());
            List<Range> annotations$ui_text = annotatedString.getAnnotations$ui_text();
            if (annotations$ui_text != null) {
                int size = annotations$ui_text.size();
                for (int i = 0; i < size; i++) {
                    Range range = annotations$ui_text.get(i);
                    this.annotations.add(new MutableRange(range.getItem(), range.getStart() + length, range.getEnd() + length, range.getTag()));
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Range {
        public final int end;
        public final Object item;
        public final int start;
        private final String tag;

        public Range(Object obj, int i, int i2, String str) {
            this.item = obj;
            this.start = i;
            this.end = i2;
            this.tag = str;
            if (i <= i2) {
                return;
            }
            InlineClassHelperKt.throwIllegalArgumentException("Reversed range is not supported");
        }

        public static /* synthetic */ Range copy$default(Range range, Annotation annotation, int i, int i2, int i3) {
            Object obj = annotation;
            if ((i3 & 1) != 0) {
                obj = range.item;
            }
            if ((i3 & 2) != 0) {
                i = range.start;
            }
            if ((i3 & 4) != 0) {
                i2 = range.end;
            }
            return range.copy(obj, i, i2, range.tag);
        }

        public final String component4() {
            return this.tag;
        }

        public final Range copy(Object obj, int i, int i2, String str) {
            return new Range(obj, i, i2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Range)) {
                return false;
            }
            Range range = (Range) obj;
            return Intrinsics.areEqual(this.item, range.item) && this.start == range.start && this.end == range.end && Intrinsics.areEqual(this.tag, range.tag);
        }

        public final int getEnd() {
            return this.end;
        }

        public final Object getItem() {
            return this.item;
        }

        public final int getStart() {
            return this.start;
        }

        public final String getTag() {
            return this.tag;
        }

        public final int hashCode() {
            Object obj = this.item;
            return this.tag.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.end, MonoSpline$$ExternalSyntheticOutline0.m(this.start, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Range(item=");
            sb.append(this.item);
            sb.append(", start=");
            sb.append(this.start);
            sb.append(", end=");
            sb.append(this.end);
            sb.append(", tag=");
            return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.tag, ')');
        }

        public Range(Object obj, int i, int i2) {
            this(obj, i, i2, "");
        }
    }

    public final List<Range> getStringAnnotations(int i, int i2) {
        List<Range> list = this.annotations;
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Range range = list.get(i3);
                if ((range.getItem() instanceof StringAnnotation) && AnnotatedStringKt.intersect(i, i2, range.getStart(), range.getEnd())) {
                    arrayList.add(StringAnnotationKt.unbox(range));
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public /* synthetic */ AnnotatedString(String str, List list, int i) {
        this(str, (List<Range>) list, (List<Range>) CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnnotatedString(String str, List<Range> list, List<Range> list2) {
        int i = AnnotatedStringKt.$r8$clinit;
        if (list.isEmpty() && list2.isEmpty()) {
            list = null;
        } else if (!list2.isEmpty()) {
            if (list.isEmpty()) {
                list = list2;
            } else {
                ArrayList arrayList = new ArrayList(list2.size() + list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(list.get(i2));
                }
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    arrayList.add(list2.get(i3));
                }
                list = arrayList;
            }
        }
        this(list, str);
    }

    public /* synthetic */ AnnotatedString(String str) {
        this(str, (List<? extends Range>) CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnnotatedString(String str, List<? extends Range> list) {
        List<? extends Range> list2 = list;
        this(list2.isEmpty() ? null : list2, str);
    }
}
