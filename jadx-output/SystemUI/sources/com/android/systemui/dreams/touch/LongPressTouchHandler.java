package com.android.systemui.dreams.touch;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.ambient.touch.TouchMonitor$$ExternalSyntheticLambda5;
import com.android.systemui.dreams.DreamOverlayContainerView;
import com.android.systemui.dreams.ui.viewmodel.DreamDialogController;
import com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel;
import com.android.systemui.statusbar.VibratorHelper;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LongPressTouchHandler implements TouchHandler {
    private final DreamOverlayContainerView containerView;
    private final DreamDialogController dialogController;
    private final DreamTouchHandlerLogger logger;
    private final VibratorHelper vibratorHelper;

    /* renamed from: $r8$lambda$geSqpuJ_8Lx3rWt1GeRe__MEN-4, reason: not valid java name */
    public static Unit m5740$r8$lambda$geSqpuJ_8Lx3rWt1GeRe__MEN4(LongPressTouchHandler longPressTouchHandler, TouchHandler.TouchSession touchSession) {
        if (((DreamOverlayContainerViewModel) longPressTouchHandler.dialogController).showDialog()) {
            TouchMonitor.TouchSessionImpl touchSessionImpl = (TouchMonitor.TouchSessionImpl) touchSession;
            Executor executor = touchSessionImpl.mTouchMonitor.mMainExecutor;
            TouchMonitor$$ExternalSyntheticLambda5 touchMonitor$$ExternalSyntheticLambda5 = new TouchMonitor$$ExternalSyntheticLambda5(3);
            touchMonitor$$ExternalSyntheticLambda5.f$0 = touchSessionImpl;
            VarHandle.storeStoreFence();
            executor.execute(touchMonitor$$ExternalSyntheticLambda5);
            longPressTouchHandler.logger.logLongPressDetected();
            VibratorHelper vibratorHelper = longPressTouchHandler.vibratorHelper;
            DreamOverlayContainerView dreamOverlayContainerView = longPressTouchHandler.containerView;
            vibratorHelper.getClass();
            dreamOverlayContainerView.performHapticFeedback(0);
        } else {
            longPressTouchHandler.logger.logLongPressIgnored();
        }
        return Unit.INSTANCE;
    }

    public LongPressTouchHandler(VibratorHelper vibratorHelper, DreamOverlayContainerView dreamOverlayContainerView, DreamDialogController dreamDialogController, DreamTouchHandlerLogger dreamTouchHandlerLogger) {
        this.vibratorHelper = vibratorHelper;
        this.containerView = dreamOverlayContainerView;
        this.dialogController = dreamDialogController;
        this.logger = dreamTouchHandlerLogger;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public void onSessionStart(TouchHandler.TouchSession touchSession) {
        final LongPressTouchHandler$$ExternalSyntheticLambda0 longPressTouchHandler$$ExternalSyntheticLambda0 = new LongPressTouchHandler$$ExternalSyntheticLambda0();
        longPressTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        longPressTouchHandler$$ExternalSyntheticLambda0.f$1 = touchSession;
        VarHandle.storeStoreFence();
        ((TouchMonitor.TouchSessionImpl) touchSession).registerGestureListener(new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.dreams.touch.LongPressTouchHandlerKt$registerGestureListener$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                longPressTouchHandler$$ExternalSyntheticLambda0.invoke(motionEvent);
            }
        });
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public /* bridge */ /* synthetic */ void setIsEnabled(Boolean bool) {
        super.setIsEnabled(bool);
    }
}
