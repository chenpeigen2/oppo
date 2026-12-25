package com.android.systemui.shade;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Trace;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.shade.data.repository.ShadeRepository;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationPanelViewController f$0;

    public /* synthetic */ NotificationPanelViewController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        boolean z = true;
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        switch (i) {
            case 0:
                boolean z2 = NotificationPanelViewController.DEBUG_LOGCAT;
                if (((TransitionStep) obj).getTransitionState() == TransitionState.FINISHED) {
                    notificationPanelViewController.updateExpandedHeightToMaxHeight();
                    break;
                }
                break;
            case 1:
                Runnable runnable = notificationPanelViewController.mPanelAlphaEndAction;
                if (runnable != null) {
                    runnable.run();
                }
                NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = new NotificationPanelViewController$$ExternalSyntheticLambda4(8);
                notificationPanelViewController$$ExternalSyntheticLambda4.f$0 = notificationPanelViewController;
                VarHandle.storeStoreFence();
                notificationPanelViewController.mView.post(notificationPanelViewController$$ExternalSyntheticLambda4);
                break;
            case 2:
                Runnable runnable2 = notificationPanelViewController.mPanelAlphaEndAction;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 3:
                notificationPanelViewController.mKeyguardStatusBarViewController.setAlpha(((Float) obj).floatValue());
                break;
            case 4:
                Boolean bool = (Boolean) obj;
                NotificationPanelView notificationPanelView = notificationPanelViewController.mView;
                BlurConfig blurConfig = notificationPanelViewController.mBlurConfig;
                ShadeRepository shadeRepository = notificationPanelViewController.mShadeRepository;
                boolean z3 = notificationPanelViewController.mStatusBarStateController.getState() != 1;
                Boolean bool2 = (Boolean) shadeRepository.getLegacyIsQsExpanded().getValue();
                boolean zBooleanValue = bool2.booleanValue();
                boolean z4 = ((Float) shadeRepository.getLockscreenShadeExpansion().getValue()).floatValue() > 0.0f;
                if (!z3 && !zBooleanValue && !z4) {
                    z = false;
                }
                notificationPanelViewController.debugLog("statusBarStateIsNotKeyguard=%s, qsExpanded=%s, lockscreenShadeExpanded=%s", Boolean.valueOf(z3), bool2, Boolean.valueOf(z4));
                if (!bool.booleanValue() || !z) {
                    notificationPanelViewController.debugLog("Resetting blur RenderEffect on shade.", new Object[0]);
                    Trace.asyncTraceForTrackEnd(4096L, "ShadeBlurRenderEffect", 0);
                    notificationPanelView.setRenderEffect(null);
                    break;
                } else {
                    if (notificationPanelViewController.mBlurRenderEffect == null) {
                        notificationPanelViewController.mBlurRenderEffect = RenderEffect.createBlurEffect(blurConfig.getMaxBlurRadiusPx(), blurConfig.getMaxBlurRadiusPx(), Shader.TileMode.CLAMP);
                    }
                    notificationPanelViewController.debugLog("Applying blur RenderEffect to shade.", new Object[0]);
                    Trace.asyncTraceForTrackBegin(4096L, "ShadeBlurRenderEffect", "active", 0);
                    notificationPanelView.setRenderEffect(notificationPanelViewController.mBlurRenderEffect);
                    break;
                }
            case 5:
                boolean z5 = NotificationPanelViewController.DEBUG_LOGCAT;
                if (((Boolean) obj).booleanValue()) {
                    notificationPanelViewController.updateSystemUiStateFlags();
                    break;
                }
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue2 = bool3.booleanValue();
                MutableStateFlow mutableStateFlow = notificationPanelViewController.mIsBrightnessMirrorShowing;
                if (!((Boolean) mutableStateFlow.getValue()).booleanValue()) {
                    mutableStateFlow.setValue(bool3);
                }
                notificationPanelViewController.setAlpha(zBooleanValue2 ? 0 : 255, true);
                break;
        }
    }
}
