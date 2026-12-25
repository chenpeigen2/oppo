package androidx.compose.ui.text.input;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeAction {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDefault-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4304getDefaulteUduSuo$annotations() {
        }

        /* renamed from: getDone-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4305getDoneeUduSuo$annotations() {
        }

        /* renamed from: getGo-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4306getGoeUduSuo$annotations() {
        }

        /* renamed from: getNext-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4307getNexteUduSuo$annotations() {
        }

        /* renamed from: getNone-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4308getNoneeUduSuo$annotations() {
        }

        /* renamed from: getPrevious-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4309getPreviouseUduSuo$annotations() {
        }

        /* renamed from: getSearch-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4310getSearcheUduSuo$annotations() {
        }

        /* renamed from: getSend-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4311getSendeUduSuo$annotations() {
        }

        /* renamed from: getUnspecified-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m4312getUnspecifiedeUduSuo$annotations() {
        }

        /* renamed from: getDefault-eUduSuo, reason: not valid java name */
        public final int m4313getDefaulteUduSuo() {
            return 1;
        }

        /* renamed from: getDone-eUduSuo, reason: not valid java name */
        public final int m4314getDoneeUduSuo() {
            return 7;
        }

        /* renamed from: getGo-eUduSuo, reason: not valid java name */
        public final int m4315getGoeUduSuo() {
            return 2;
        }

        /* renamed from: getNext-eUduSuo, reason: not valid java name */
        public final int m4316getNexteUduSuo() {
            return 6;
        }

        /* renamed from: getNone-eUduSuo, reason: not valid java name */
        public final int m4317getNoneeUduSuo() {
            return 0;
        }

        /* renamed from: getPrevious-eUduSuo, reason: not valid java name */
        public final int m4318getPreviouseUduSuo() {
            return 5;
        }

        /* renamed from: getSearch-eUduSuo, reason: not valid java name */
        public final int m4319getSearcheUduSuo() {
            return 3;
        }

        /* renamed from: getSend-eUduSuo, reason: not valid java name */
        public final int m4320getSendeUduSuo() {
            return 4;
        }

        /* renamed from: getUnspecified-eUduSuo, reason: not valid java name */
        public final int m4321getUnspecifiedeUduSuo() {
            return -1;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ImeAction m4302boximpl(int i) {
        ImeAction imeAction = new ImeAction();
        imeAction.value = i;
        VarHandle.storeStoreFence();
        return imeAction;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4303toStringimpl(int i) {
        return i == -1 ? "Unspecified" : i == 0 ? "None" : i == 1 ? "Default" : i == 2 ? "Go" : i == 3 ? "Search" : i == 4 ? "Send" : i == 5 ? "Previous" : i == 6 ? "Next" : i == 7 ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ImeAction) && this.value == ((ImeAction) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4303toStringimpl(this.value);
    }
}
