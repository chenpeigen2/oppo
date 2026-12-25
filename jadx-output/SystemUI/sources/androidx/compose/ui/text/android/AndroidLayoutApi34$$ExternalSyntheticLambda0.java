package androidx.compose.ui.text.android;

import android.graphics.RectF;
import android.text.Layout;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidLayoutApi34$$ExternalSyntheticLambda0 implements Layout.TextInclusionStrategy {
    public /* synthetic */ Function2 f$0;

    @Override // android.text.Layout.TextInclusionStrategy
    public final boolean isSegmentInside(RectF rectF, RectF rectF2) {
        return ((Boolean) this.f$0.invoke(rectF, rectF2)).booleanValue();
    }
}
