package com.android.systemui.keyguard.ui.viewmodel;

import android.os.Handler;
import android.transition.Transition;
import android.transition.TransitionManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardBlueprintViewModel {
    private final MutableStateFlow _currentTransition;
    private final StateFlow blueprint;
    private final Flow blueprintId;
    private final LogBuffer blueprintLog;
    private final StateFlow currentTransition;
    private final Handler handler;
    private final KeyguardBlueprintInteractor keyguardBlueprintInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final Logger logger;
    private final MutableSharedFlow refreshTransition;
    private final Set<Transition> runningTransitions;
    private final KeyguardBlueprintViewModel$transitionListener$1 transitionListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel$runTransition$6, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ Function0 $apply;
        public /* synthetic */ ConstraintLayout $constraintLayout;
        public /* synthetic */ IntraBlueprintTransition.Config $newConfig;
        public /* synthetic */ Transition $transition;
        public /* synthetic */ KeyguardBlueprintViewModel this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel$runTransition$6$1, reason: invalid class name */
        /* loaded from: classes3.dex */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ Transition $transition;
            public /* synthetic */ KeyguardBlueprintViewModel this$0;

            @Override // java.lang.Runnable
            public final void run() {
                KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
                Transition transition = this.$transition;
                KeyguardBlueprintViewModel$$ExternalSyntheticLambda2 keyguardBlueprintViewModel$$ExternalSyntheticLambda2 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda2(1);
                keyguardBlueprintViewModel$$ExternalSyntheticLambda2.f$0 = transition;
                VarHandle.storeStoreFence();
                keyguardBlueprintViewModel.updateTransitions(null, keyguardBlueprintViewModel$$ExternalSyntheticLambda2);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$newConfig.getTerminatePrevious()) {
                TransitionManager.endTransitions(this.$constraintLayout);
            }
            TransitionManager.beginDelayedTransition(this.$constraintLayout, this.$transition);
            this.$apply.invoke();
            Handler handler = this.this$0.handler;
            KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
            Transition transition = this.$transition;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = keyguardBlueprintViewModel;
            anonymousClass1.$transition = transition;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }

    public KeyguardBlueprintViewModel(Handler handler, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, LogBuffer logBuffer) {
        this.handler = handler;
        this.keyguardBlueprintInteractor = keyguardBlueprintInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.blueprintLog = logBuffer;
        this.logger = new Logger(logBuffer, "KeyguardBlueprintViewModel");
        this.blueprint = keyguardBlueprintInteractor.getBlueprint();
        this.blueprintId = keyguardBlueprintInteractor.getBlueprintId();
        this.refreshTransition = keyguardBlueprintInteractor.getRefreshTransition();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._currentTransition = MutableStateFlow;
        this.currentTransition = FlowKt.asStateFlow(MutableStateFlow);
        this.runningTransitions = new LinkedHashSet();
        KeyguardBlueprintViewModel$transitionListener$1 keyguardBlueprintViewModel$transitionListener$1 = new KeyguardBlueprintViewModel$transitionListener$1();
        keyguardBlueprintViewModel$transitionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.transitionListener = keyguardBlueprintViewModel$transitionListener$1;
    }

    public final StateFlow getBlueprint() {
        return this.blueprint;
    }

    public final Flow getBlueprintId() {
        return this.blueprintId;
    }

    public final StateFlow getCurrentTransition() {
        return this.currentTransition;
    }

    public final MutableSharedFlow getRefreshTransition() {
        return this.refreshTransition;
    }

    public final void refreshBlueprint(IntraBlueprintTransition.Type type) {
        this.keyguardBlueprintInteractor.refreshBlueprint(type);
    }

    public final void runTransition(ConstraintLayout constraintLayout, Transition transition, IntraBlueprintTransition.Config config, Function0 function0) {
        TransitionData transitionData = (TransitionData) this.currentTransition.getValue();
        int priority = transitionData != null ? transitionData.getConfig().getType().getPriority() : -1;
        if (config.getCheckPriority() && config.getType().getPriority() < priority) {
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(0), null);
            logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
            logMessageObtain.setInt1(priority);
            logMessageObtain.setStr2(String.valueOf(config));
            logger.getBuffer().commit(logMessageObtain);
            function0.invoke();
            return;
        }
        if (this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.OFF) {
            IntraBlueprintTransition.Type type = IntraBlueprintTransition.Type.ClockSize;
            config = config.copy(IntraBlueprintTransition.Type.Init, config.checkPriority, config.terminatePrevious, config.rebuildSections);
        }
        Logger logger2 = this.logger;
        LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.INFO, new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(1), null);
        logMessageObtain2.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logMessageObtain2.setInt1(priority);
        logMessageObtain2.setStr2(String.valueOf(config));
        logger2.getBuffer().commit(logMessageObtain2);
        TransitionData transitionData2 = new TransitionData(config, System.currentTimeMillis());
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda2 keyguardBlueprintViewModel$$ExternalSyntheticLambda2 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda2(0);
        keyguardBlueprintViewModel$$ExternalSyntheticLambda2.f$0 = transition;
        VarHandle.storeStoreFence();
        updateTransitions(transitionData2, keyguardBlueprintViewModel$$ExternalSyntheticLambda2);
        transition.addListener(this.transitionListener);
        Handler handler = this.handler;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.$newConfig = config;
        anonymousClass6.$constraintLayout = constraintLayout;
        anonymousClass6.$transition = transition;
        anonymousClass6.$apply = function0;
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass6);
    }

    public final void updateTransitions(TransitionData transitionData, Function1 function1) {
        function1.invoke(this.runningTransitions);
        if (this.runningTransitions.size() <= 0) {
            this._currentTransition.setValue(null);
        } else if (transitionData != null) {
            this._currentTransition.setValue(transitionData);
        }
    }

    public final void runTransition(ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, IntraBlueprintTransition.Config config, Function0 function0) {
        IntraBlueprintTransition.Config configCopy;
        if (this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.OFF) {
            IntraBlueprintTransition.Type type = IntraBlueprintTransition.Type.ClockSize;
            configCopy = config.copy(IntraBlueprintTransition.Type.Init, config.checkPriority, config.terminatePrevious, config.rebuildSections);
        } else {
            configCopy = config;
        }
        runTransition(constraintLayout, new IntraBlueprintTransition(configCopy, keyguardClockViewModel, keyguardSmartspaceViewModel, this.blueprintLog), config, function0);
    }
}
