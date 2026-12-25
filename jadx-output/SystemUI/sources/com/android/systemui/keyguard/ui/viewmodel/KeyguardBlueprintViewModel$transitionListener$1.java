package com.android.systemui.keyguard.ui.viewmodel;

import android.transition.Transition;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardBlueprintViewModel$transitionListener$1 implements Transition.TransitionListener {
    public /* synthetic */ KeyguardBlueprintViewModel this$0;

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(6);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda2 keyguardBlueprintViewModel$$ExternalSyntheticLambda2 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda2(6);
        keyguardBlueprintViewModel$$ExternalSyntheticLambda2.f$0 = transition;
        VarHandle.storeStoreFence();
        keyguardBlueprintViewModel.updateTransitions(null, keyguardBlueprintViewModel$$ExternalSyntheticLambda2);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(3);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda2 keyguardBlueprintViewModel$$ExternalSyntheticLambda2 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda2(3);
        keyguardBlueprintViewModel$$ExternalSyntheticLambda2.f$0 = transition;
        VarHandle.storeStoreFence();
        keyguardBlueprintViewModel.updateTransitions(null, keyguardBlueprintViewModel$$ExternalSyntheticLambda2);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(2);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda2 keyguardBlueprintViewModel$$ExternalSyntheticLambda2 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda2(2);
        keyguardBlueprintViewModel$$ExternalSyntheticLambda2.f$0 = transition;
        VarHandle.storeStoreFence();
        keyguardBlueprintViewModel.updateTransitions(null, keyguardBlueprintViewModel$$ExternalSyntheticLambda2);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(4);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda2 keyguardBlueprintViewModel$$ExternalSyntheticLambda2 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda2(4);
        keyguardBlueprintViewModel$$ExternalSyntheticLambda2.f$0 = transition;
        VarHandle.storeStoreFence();
        keyguardBlueprintViewModel.updateTransitions(null, keyguardBlueprintViewModel$$ExternalSyntheticLambda2);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(5);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda2 keyguardBlueprintViewModel$$ExternalSyntheticLambda2 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda2(5);
        keyguardBlueprintViewModel$$ExternalSyntheticLambda2.f$0 = transition;
        VarHandle.storeStoreFence();
        keyguardBlueprintViewModel.updateTransitions(null, keyguardBlueprintViewModel$$ExternalSyntheticLambda2);
    }
}
