package androidx.compose.ui.text.style;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LineBreak {
    public static final Companion Companion = new Companion();
    public static final int Heading;
    public static final int Paragraph;
    public static final int Simple;
    public int mask;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getHeading-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4408getHeadingrAG3T2k$annotations() {
        }

        /* renamed from: getParagraph-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4409getParagraphrAG3T2k$annotations() {
        }

        /* renamed from: getSimple-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4410getSimplerAG3T2k$annotations() {
        }

        /* renamed from: getUnspecified-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4411getUnspecifiedrAG3T2k$annotations() {
        }

        /* renamed from: getHeading-rAG3T2k, reason: not valid java name */
        public final int m4412getHeadingrAG3T2k() {
            return LineBreak.Heading;
        }

        /* renamed from: getParagraph-rAG3T2k, reason: not valid java name */
        public final int m4413getParagraphrAG3T2k() {
            return LineBreak.Paragraph;
        }

        /* renamed from: getSimple-rAG3T2k, reason: not valid java name */
        public final int m4414getSimplerAG3T2k() {
            return LineBreak.Simple;
        }

        /* renamed from: getUnspecified-rAG3T2k, reason: not valid java name */
        public final int m4415getUnspecifiedrAG3T2k() {
            Companion companion = LineBreak.Companion;
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Strategy {
        public static final Companion Companion = new Companion();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getBalanced-fcGXIks, reason: not valid java name */
            public final int m4417getBalancedfcGXIks() {
                return 3;
            }

            /* renamed from: getHighQuality-fcGXIks, reason: not valid java name */
            public final int m4418getHighQualityfcGXIks() {
                return 2;
            }

            /* renamed from: getSimple-fcGXIks, reason: not valid java name */
            public final int m4419getSimplefcGXIks() {
                return 1;
            }

            /* renamed from: getUnspecified-fcGXIks, reason: not valid java name */
            public final int m4420getUnspecifiedfcGXIks() {
                return 0;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m4416toStringimpl(int i) {
            return i == 1 ? "Strategy.Simple" : i == 2 ? "Strategy.HighQuality" : i == 3 ? "Strategy.Balanced" : i == 0 ? "Strategy.Unspecified" : "Invalid";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Strictness {
        public static final Companion Companion = new Companion();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getDefault-usljTpc, reason: not valid java name */
            public final int m4422getDefaultusljTpc() {
                return 1;
            }

            /* renamed from: getLoose-usljTpc, reason: not valid java name */
            public final int m4423getLooseusljTpc() {
                return 2;
            }

            /* renamed from: getNormal-usljTpc, reason: not valid java name */
            public final int m4424getNormalusljTpc() {
                return 3;
            }

            /* renamed from: getStrict-usljTpc, reason: not valid java name */
            public final int m4425getStrictusljTpc() {
                return 4;
            }

            /* renamed from: getUnspecified-usljTpc, reason: not valid java name */
            public final int m4426getUnspecifiedusljTpc() {
                return 0;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m4421toStringimpl(int i) {
            return i == 1 ? "Strictness.None" : i == 2 ? "Strictness.Loose" : i == 3 ? "Strictness.Normal" : i == 4 ? "Strictness.Strict" : i == 0 ? "Strictness.Unspecified" : "Invalid";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class WordBreak {
        public static final Companion Companion = new Companion();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getDefault-jp8hJ3c, reason: not valid java name */
            public final int m4428getDefaultjp8hJ3c() {
                return 1;
            }

            /* renamed from: getPhrase-jp8hJ3c, reason: not valid java name */
            public final int m4429getPhrasejp8hJ3c() {
                return 2;
            }

            /* renamed from: getUnspecified-jp8hJ3c, reason: not valid java name */
            public final int m4430getUnspecifiedjp8hJ3c() {
                return 0;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m4427toStringimpl(int i) {
            return i == 1 ? "WordBreak.None" : i == 2 ? "WordBreak.Phrase" : i == 0 ? "WordBreak.Unspecified" : "Invalid";
        }
    }

    static {
        Strategy.Companion companion = Strategy.Companion;
        int iM4419getSimplefcGXIks = companion.m4419getSimplefcGXIks();
        Strictness.Companion companion2 = Strictness.Companion;
        int iM4424getNormalusljTpc = companion2.m4424getNormalusljTpc();
        WordBreak.Companion companion3 = WordBreak.Companion;
        Simple = LineBreak_androidKt.access$packBytes(iM4419getSimplefcGXIks, iM4424getNormalusljTpc, companion3.m4428getDefaultjp8hJ3c());
        Heading = LineBreak_androidKt.access$packBytes(companion.m4417getBalancedfcGXIks(), companion2.m4423getLooseusljTpc(), companion3.m4429getPhrasejp8hJ3c());
        Paragraph = LineBreak_androidKt.access$packBytes(companion.m4418getHighQualityfcGXIks(), companion2.m4425getStrictusljTpc(), companion3.m4428getDefaultjp8hJ3c());
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ LineBreak m4406boximpl(int i) {
        LineBreak lineBreak = new LineBreak();
        lineBreak.mask = i;
        VarHandle.storeStoreFence();
        return lineBreak;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4407toStringimpl(int i) {
        return "LineBreak(strategy=" + ((Object) Strategy.m4416toStringimpl(i & 255)) + ", strictness=" + ((Object) Strictness.m4421toStringimpl((i >> 8) & 255)) + ", wordBreak=" + ((Object) WordBreak.m4427toStringimpl((i >> 16) & 255)) + ')';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LineBreak) && this.mask == ((LineBreak) obj).mask;
    }

    public final int hashCode() {
        return Integer.hashCode(this.mask);
    }

    public String toString() {
        return m4407toStringimpl(this.mask);
    }
}
