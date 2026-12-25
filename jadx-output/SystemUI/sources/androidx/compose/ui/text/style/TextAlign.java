package androidx.compose.ui.text.style;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TextAlign {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCenter-e0LSkKk, reason: not valid java name */
        public final int m4452getCentere0LSkKk() {
            return 3;
        }

        /* renamed from: getEnd-e0LSkKk, reason: not valid java name */
        public final int m4453getEnde0LSkKk() {
            return 6;
        }

        /* renamed from: getJustify-e0LSkKk, reason: not valid java name */
        public final int m4454getJustifye0LSkKk() {
            return 4;
        }

        /* renamed from: getLeft-e0LSkKk, reason: not valid java name */
        public final int m4455getLefte0LSkKk() {
            return 1;
        }

        /* renamed from: getRight-e0LSkKk, reason: not valid java name */
        public final int m4456getRighte0LSkKk() {
            return 2;
        }

        /* renamed from: getStart-e0LSkKk, reason: not valid java name */
        public final int m4457getStarte0LSkKk() {
            return 5;
        }

        /* renamed from: getUnspecified-e0LSkKk, reason: not valid java name */
        public final int m4458getUnspecifiede0LSkKk() {
            return 0;
        }

        public final List<TextAlign> values() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new TextAlign[]{TextAlign.m4450boximpl(m4455getLefte0LSkKk()), TextAlign.m4450boximpl(m4456getRighte0LSkKk()), TextAlign.m4450boximpl(m4452getCentere0LSkKk()), TextAlign.m4450boximpl(m4454getJustifye0LSkKk()), TextAlign.m4450boximpl(m4457getStarte0LSkKk()), TextAlign.m4450boximpl(m4453getEnde0LSkKk())});
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextAlign m4450boximpl(int i) {
        TextAlign textAlign = new TextAlign();
        textAlign.value = i;
        VarHandle.storeStoreFence();
        return textAlign;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4451toStringimpl(int i) {
        return i == 1 ? "Left" : i == 2 ? "Right" : i == 3 ? "Center" : i == 4 ? "Justify" : i == 5 ? "Start" : i == 6 ? "End" : i == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextAlign) && this.value == ((TextAlign) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4451toStringimpl(this.value);
    }
}
