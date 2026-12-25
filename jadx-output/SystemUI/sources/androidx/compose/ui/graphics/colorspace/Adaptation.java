package androidx.compose.ui.graphics.colorspace;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class Adaptation {
    private static final Adaptation Bradford;
    private static final Adaptation Ciecat02;
    public static final Companion Companion = new Companion();
    private static final Adaptation VonKries;
    private final float[] transform;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Adaptation getBradford() {
            return Adaptation.Bradford;
        }

        public final Adaptation getCiecat02() {
            return Adaptation.Ciecat02;
        }

        public final Adaptation getVonKries() {
            return Adaptation.VonKries;
        }
    }

    static {
        final float[] fArr = {0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f};
        final int i = 0;
        Bradford = new Adaptation(fArr) { // from class: androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Bradford$1
            public final String toString() {
                switch (i) {
                    case 0:
                        return "Bradford";
                    case 1:
                        return "Ciecat02";
                    default:
                        return "VonKries";
                }
            }
        };
        final float[] fArr2 = {0.40024f, -0.2263f, 0.0f, 0.7076f, 1.16532f, 0.0f, -0.08081f, 0.0457f, 0.91822f};
        final int i2 = 2;
        VonKries = new Adaptation(fArr2) { // from class: androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Bradford$1
            public final String toString() {
                switch (i2) {
                    case 0:
                        return "Bradford";
                    case 1:
                        return "Ciecat02";
                    default:
                        return "VonKries";
                }
            }
        };
        final float[] fArr3 = {0.7328f, -0.7036f, 0.003f, 0.4296f, 1.6975f, 0.0136f, -0.1624f, 0.0061f, 0.9834f};
        final int i3 = 1;
        Ciecat02 = new Adaptation(fArr3) { // from class: androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Bradford$1
            public final String toString() {
                switch (i3) {
                    case 0:
                        return "Bradford";
                    case 1:
                        return "Ciecat02";
                    default:
                        return "VonKries";
                }
            }
        };
    }

    public Adaptation(float[] fArr) {
        this.transform = fArr;
    }

    public final float[] getTransform$ui_graphics() {
        return this.transform;
    }
}
