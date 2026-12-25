package androidx.compose.ui.text.font;

import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface Font {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ResourceLoader {
        @Deprecated
        Object load(Font font);
    }

    /* renamed from: getLoadingStrategy-PKNRLFQ */
    default int mo4252getLoadingStrategyPKNRLFQ() {
        return FontLoadingStrategy.Companion.m4269getBlockingPKNRLFQ();
    }

    /* renamed from: getStyle-_-LCdwA */
    int mo4253getStyle_LCdwA();

    FontWeight getWeight();
}
