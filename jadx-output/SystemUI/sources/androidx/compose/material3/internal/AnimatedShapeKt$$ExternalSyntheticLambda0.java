package androidx.compose.material3.internal;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.Channel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimatedShapeKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Channel f$0;
    public /* synthetic */ CornerBasedShape f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.mo11133trySendJP2dKIU((RoundedCornerShape) this.f$1);
                break;
            default:
                this.f$0.mo11133trySendJP2dKIU(this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
