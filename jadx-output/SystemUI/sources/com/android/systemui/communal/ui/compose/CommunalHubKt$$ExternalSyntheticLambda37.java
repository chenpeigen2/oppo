package com.android.systemui.communal.ui.compose;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputChange;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda37 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda37(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                CommunalHubKt.DisclaimerBottomSheetContent((Function0) obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                CommunalHubKt.ToolbarButtonText((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), (String) obj3);
                break;
            case 2:
                Function3 function3 = (Function3) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(415176631, iIntValue, -1, "com.android.systemui.communal.ui.compose.ResizableItemFrameWrapper.<anonymous> (CommunalHub.kt:782)");
                    }
                    function3.invoke(Modifier.Companion, composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                ((Float) obj2).getClass();
                pointerInputChange.consume();
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 2, Float.intBitsToFloat((int) (pointerInputChange.m3776getPositionF1C5BW0() >> 32)), Float.intBitsToFloat((int) (pointerInputChange.m3776getPositionF1C5BW0() & 4294967295L)), 0);
                ((BaseCommunalViewModel) obj3).getMediaHost().getHostView().dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                break;
        }
        return Unit.INSTANCE;
    }
}
