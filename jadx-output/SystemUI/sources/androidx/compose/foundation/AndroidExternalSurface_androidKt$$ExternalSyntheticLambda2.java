package androidx.compose.foundation;

import android.view.SurfaceView;
import androidx.compose.foundation.AndroidExternalSurfaceZOrder;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidExternalSurface_androidKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        boolean z2 = this.f$3;
        SurfaceView surfaceView = (SurfaceView) obj;
        if (IntSize.m4575equalsimpl0(j, IntSize.Companion.m4577getZeroYbymL2g())) {
            surfaceView.getHolder().setSizeFromLayout();
        } else {
            surfaceView.getHolder().setFixedSize((int) (j >> 32), (int) (j & 4294967295L));
        }
        surfaceView.getHolder().setFormat(z ? -1 : -3);
        AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.Companion;
        if (i == companion.m132getBehindB_4ceCc()) {
            surfaceView.setZOrderOnTop(false);
        } else if (i == companion.m133getMediaOverlayB_4ceCc()) {
            surfaceView.setZOrderMediaOverlay(true);
        } else if (i == companion.m134getOnTopB_4ceCc()) {
            surfaceView.setZOrderOnTop(true);
        }
        surfaceView.setSecure(z2);
        return Unit.INSTANCE;
    }
}
