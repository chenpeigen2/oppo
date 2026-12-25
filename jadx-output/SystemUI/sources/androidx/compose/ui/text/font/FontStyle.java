package androidx.compose.ui.text.font;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FontStyle {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getItalic-_-LCdwA$annotations, reason: not valid java name */
        public static /* synthetic */ void m4276getItalic_LCdwA$annotations() {
        }

        /* renamed from: getNormal-_-LCdwA$annotations, reason: not valid java name */
        public static /* synthetic */ void m4277getNormal_LCdwA$annotations() {
        }

        /* renamed from: getItalic-_-LCdwA, reason: not valid java name */
        public final int m4278getItalic_LCdwA() {
            return 1;
        }

        /* renamed from: getNormal-_-LCdwA, reason: not valid java name */
        public final int m4279getNormal_LCdwA() {
            return 0;
        }

        public final List<FontStyle> values() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new FontStyle[]{FontStyle.m4274boximpl(m4279getNormal_LCdwA()), FontStyle.m4274boximpl(m4278getItalic_LCdwA())});
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FontStyle m4274boximpl(int i) {
        FontStyle fontStyle = new FontStyle();
        fontStyle.value = i;
        VarHandle.storeStoreFence();
        return fontStyle;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4275toStringimpl(int i) {
        return i == 0 ? "Normal" : i == 1 ? "Italic" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FontStyle) && this.value == ((FontStyle) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4275toStringimpl(this.value);
    }
}
