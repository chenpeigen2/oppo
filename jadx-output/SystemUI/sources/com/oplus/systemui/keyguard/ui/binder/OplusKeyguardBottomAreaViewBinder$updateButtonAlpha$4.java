package com.oplus.systemui.keyguard.ui.binder;

import android.view.View;
import android.widget.ImageView;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4 implements FlowCollector {
    public /* synthetic */ Object $oplusKeyguardStyleBaseUIController;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $viewId;

    public /* synthetic */ OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ImageView endButton;
        switch (this.$r8$classId) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = (OplusKeyguardStyleBaseUIControllerImpl) this.$oplusKeyguardStyleBaseUIController;
                String str = (String) this.$viewId;
                if ("bottom_start".equals(str)) {
                    ImageView startButton = oplusKeyguardStyleBaseUIControllerImpl.getStartButton();
                    if (startButton != null) {
                        startButton.setAlpha(fFloatValue);
                    }
                } else if ("bottom_end".equals(str) && (endButton = oplusKeyguardStyleBaseUIControllerImpl.getEndButton()) != null) {
                    endButton.setAlpha(fFloatValue);
                }
                break;
            default:
                float fFloatValue2 = ((Number) obj).floatValue();
                View view = (View) this.$viewId;
                if (view != null) {
                    view.setImportantForAccessibility(fFloatValue2 == 0.0f ? 4 : 0);
                    view.setAlpha(fFloatValue2);
                }
                OplusKeyguardBottomAreaControllerEx oplusKeyguardBottomAreaController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController();
                oplusKeyguardBottomAreaController.updateOplusKgdTipAlpha(fFloatValue2);
                oplusKeyguardBottomAreaController.updateAffordanceAlpha(fFloatValue2);
                ((OplusKeyguardDependencyEx) this.$oplusKeyguardStyleBaseUIController).getOplusPictorialEngineController().updateKeyguardSlideAndEngineAlpha(fFloatValue2);
                break;
        }
        return Unit.INSTANCE;
    }
}
