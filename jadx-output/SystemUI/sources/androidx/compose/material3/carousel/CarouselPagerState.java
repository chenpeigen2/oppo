package androidx.compose.material3.carousel;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CarouselPagerState extends PagerState {
    public static final Companion Companion = new Companion();
    private static final Saver Saver = ListSaverKt.listSaver(new CarouselPagerState$$ExternalSyntheticLambda0(), new CarouselPagerState$$ExternalSyntheticLambda1());
    private MutableState pageCountState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver getSaver() {
            return CarouselPagerState.Saver;
        }
    }

    public CarouselPagerState(int i, float f, Function0 function0) {
        super(i, f, null);
        this.pageCountState = SnapshotStateKt.mutableStateOf(function0, SnapshotStateKt.structuralEqualityPolicy());
    }

    @Override // androidx.compose.foundation.pager.PagerState
    public int getPageCount() {
        return ((Number) ((Function0) this.pageCountState.getValue()).invoke()).intValue();
    }

    public final MutableState getPageCountState() {
        return this.pageCountState;
    }

    public final void setPageCountState(MutableState mutableState) {
        this.pageCountState = mutableState;
    }
}
