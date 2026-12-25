package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IllegalStateException {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((VideoPlayerControlsViewModel) obj2).updatePlaying(((Boolean) obj).booleanValue());
                break;
            case 1:
                ((VideoPlayerControlsViewModel) obj2).updateMuted(((Boolean) obj).booleanValue());
                break;
            case 2:
                SemanticsPropertiesKt.setStateDescription((SemanticsPropertyReceiver) obj, ((VideoPlayerControlsViewModel) obj2).getA11yProgressDescription());
                break;
            case 3:
                ((VideoPlayerControlsViewModel) obj2).seek(MathKt.roundToInt(((Float) obj).floatValue()));
                break;
            default:
                DrawScope.m3252drawRectAsUm42w$default((DrawScope) obj, (Brush) obj2, 0L, 0L, 0.0f, null, null, 0, 126);
                break;
        }
        return Unit.INSTANCE;
    }
}
