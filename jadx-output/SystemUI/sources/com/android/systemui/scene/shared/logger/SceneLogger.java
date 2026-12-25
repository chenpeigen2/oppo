package com.android.systemui.scene.shared.logger;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.scene.data.model.SceneStack;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneLogger extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SceneFramework";
    private final CoroutineContext backgroundContext;
    private final LogBuffer logBuffer;
    private final Channel queue = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    final class SceneContainerFrameworkEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SceneContainerFrameworkEvent[] $VALUES;
        public static final SceneContainerFrameworkEvent SCENE_FRAMEWORK_DISABLED;
        public static final SceneContainerFrameworkEvent SCENE_FRAMEWORK_ENABLED = null;
        private final int id;

        static {
            SceneContainerFrameworkEvent sceneContainerFrameworkEvent = new SceneContainerFrameworkEvent("SCENE_FRAMEWORK_ENABLED", 0, 2520);
            SceneContainerFrameworkEvent sceneContainerFrameworkEvent2 = new SceneContainerFrameworkEvent("SCENE_FRAMEWORK_DISABLED", 1, 2521);
            SCENE_FRAMEWORK_DISABLED = sceneContainerFrameworkEvent2;
            SceneContainerFrameworkEvent[] sceneContainerFrameworkEventArr = {sceneContainerFrameworkEvent, sceneContainerFrameworkEvent2};
            $VALUES = sceneContainerFrameworkEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneContainerFrameworkEventArr);
        }

        public SceneContainerFrameworkEvent(String str, int i, int i2) {
            this.id = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SceneContainerFrameworkEvent valueOf(String str) {
            return (SceneContainerFrameworkEvent) Enum.valueOf(SceneContainerFrameworkEvent.class, str);
        }

        public static SceneContainerFrameworkEvent[] values() {
            return (SceneContainerFrameworkEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.id;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.shared.logger.SceneLogger$onActivated$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.shared.logger.SceneLogger$onActivated$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Function0) obj).invoke();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SceneLogger.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(SceneLogger.this.queue);
                this.label = 1;
                if (flowReceiveAsFlow.collect(AnonymousClass1.INSTANCE, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static Unit $r8$lambda$1ZycRJ_B94WxLPSNBvC21YUd53E(SceneLogger sceneLogger, SceneStack sceneStack, String str) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(13);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            logMessageObtain.setStr1(sceneStack.toString());
            logMessageObtain.setStr2(str);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$1ze-S-sh4NRDtaxOzfPvy714EZM, reason: not valid java name */
    public static Unit m6570$r8$lambda$1zeSsh4NRDtaxOzfPvy714EZM(SceneLogger sceneLogger, SceneKey sceneKey, SceneKey sceneKey2, String str, KeyguardState keyguardState, boolean z) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda18 sceneLogger$$ExternalSyntheticLambda18 = new SceneLogger$$ExternalSyntheticLambda18();
        sceneLogger$$ExternalSyntheticLambda18.f$0 = z;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda18, null);
            logMessageObtain.setStr1(sceneKey.getDebugName() + " → " + sceneKey2.getDebugName());
            logMessageObtain.setStr2(str);
            logMessageObtain.setStr3(keyguardState != null ? keyguardState.toString() : null);
            logMessageObtain.setBool1(z);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$6_wCEONVW5Lgc1vmGT2sXMr_O9c(SceneLogger sceneLogger, boolean z, String str) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(12);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, z ? "visible" : "invisible", str, logBuffer, logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$868wCvr6moiPIxb6_7c7_ICpAFs(SceneLogger sceneLogger, OverlayKey overlayKey, OverlayKey overlayKey2, String str) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(4);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            logMessageObtain.setStr1(overlayKey != null ? overlayKey.getDebugName() : null);
            logMessageObtain.setStr2(overlayKey2 != null ? overlayKey2.getDebugName() : null);
            logMessageObtain.setStr3(str);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$9dPNa9dorIYtxqdr_abBlnnQcWQ(SceneLogger sceneLogger, SceneInteractor.Event event) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(14);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            logMessageObtain.setStr1("Event: " + event);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$LIR7Im_RnTj3rVdGla-5XyWmQXs, reason: not valid java name */
    public static Unit m6571$r8$lambda$LIR7Im_RnTj3rVdGla5XyWmQXs(SceneLogger sceneLogger, boolean z, boolean z2, String str) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(0);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            logMessageObtain.setStr1(z ? "visible" : "invisible");
            logMessageObtain.setStr2(z2 ? "visible" : "invisible");
            logMessageObtain.setStr3(str);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$LVcVpREk5u7KoIKyNrDaRJhe5lQ(SceneLogger sceneLogger, ContentKey contentKey, ContentKey contentKey2, String str, String str2) {
        String debugName;
        String debugName2;
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(11);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            String str3 = "<none>";
            if (contentKey == null || (debugName = contentKey.getDebugName()) == null) {
                debugName = "<none>";
            }
            if (contentKey2 != null && (debugName2 = contentKey2.getDebugName()) != null) {
                str3 = debugName2;
            }
            logMessageObtain.setStr1(debugName + " → " + str3);
            logMessageObtain.setStr2(str);
            logMessageObtain.setStr3(str2);
            logMessageObtain.setBool1(contentKey2 instanceof OverlayKey);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$_24cBCH6YXo9oBPXvRP9p9B3CJw(SceneLogger sceneLogger, SceneKey sceneKey, Object obj) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(5);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            logMessageObtain.setStr1(sceneKey.getDebugName());
            logMessageObtain.setStr2(obj != null ? obj.toString() : null);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$egKE4vPdp8ZUw2iKBu52L47hVa4(ObservableTransitionState observableTransitionState, SceneLogger sceneLogger) {
        if (observableTransitionState instanceof ObservableTransitionState.Transition) {
            LogBuffer logBuffer = sceneLogger.logBuffer;
            LogLevel logLevel = LogLevel.INFO;
            SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(7);
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
                ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
                logMessageObtain.setStr1(transition.getFromContent().getDebugName());
                logMessageObtain.setStr2(transition.getToContent().getDebugName());
                logBuffer.commit(logMessageObtain);
            }
        } else {
            if (!(observableTransitionState instanceof ObservableTransitionState.Idle)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            LogBuffer logBuffer2 = sceneLogger.logBuffer;
            LogLevel logLevel2 = LogLevel.INFO;
            SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda122 = new SceneLogger$$ExternalSyntheticLambda12(8);
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain2 = logBuffer2.obtain(TAG, logLevel2, sceneLogger$$ExternalSyntheticLambda122, null);
                ObservableTransitionState.Idle idle = (ObservableTransitionState.Idle) observableTransitionState;
                logMessageObtain2.setStr1(idle.getCurrentScene().getDebugName());
                logMessageObtain2.setStr2(CollectionsKt___CollectionsKt.joinToString$default(idle.getCurrentOverlays(), null, null, null, new SceneLogger$$ExternalSyntheticLambda12(9), 31));
                logBuffer2.commit(logMessageObtain2);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$emmyjKNORA5T-DUI7W-pLhdt9lg, reason: not valid java name */
    public static Unit m6572$r8$lambda$emmyjKNORA5TDUI7WpLhdt9lg(SceneLogger sceneLogger) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.WARNING;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(15);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            logMessageObtain.setBool1(false);
            logBuffer.commit(logMessageObtain);
        }
        sceneLogger.uiEventLogger.log(SceneContainerFrameworkEvent.SCENE_FRAMEWORK_DISABLED);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$lNEEUXWpT_r08zDitVr4hkRBj2E(SceneLogger sceneLogger, ContentKey contentKey, ContentKey contentKey2, boolean z) {
        String debugName;
        String debugName2;
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(6);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            String str = "<none>";
            if (contentKey == null || (debugName = contentKey.getDebugName()) == null) {
                debugName = "<none>";
            }
            if (contentKey2 != null && (debugName2 = contentKey2.getDebugName()) != null) {
                str = debugName2;
            }
            logMessageObtain.setStr1(debugName + " → " + str);
            logMessageObtain.setBool1(contentKey2 instanceof OverlayKey);
            logMessageObtain.setBool2(z);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$mjG1rvqZyJcGMPhQi8R7CELk1Rs(TransitionState transitionState, SceneLogger sceneLogger) {
        if (transitionState instanceof TransitionState.Transition) {
            LogBuffer logBuffer = sceneLogger.logBuffer;
            LogLevel logLevel = LogLevel.INFO;
            SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(1);
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
                TransitionState.Transition transition = (TransitionState.Transition) transitionState;
                logMessageObtain.setStr1(transition.getFromContent().getDebugName());
                logMessageObtain.setStr2(transition.getToContent().getDebugName());
                logBuffer.commit(logMessageObtain);
            }
        } else {
            if (!(transitionState instanceof TransitionState.Idle)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            LogBuffer logBuffer2 = sceneLogger.logBuffer;
            LogLevel logLevel2 = LogLevel.INFO;
            SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda122 = new SceneLogger$$ExternalSyntheticLambda12(2);
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain2 = logBuffer2.obtain(TAG, logLevel2, sceneLogger$$ExternalSyntheticLambda122, null);
                TransitionState.Idle idle = (TransitionState.Idle) transitionState;
                logMessageObtain2.setStr1(idle.getCurrentScene().getDebugName());
                logMessageObtain2.setStr2(CollectionsKt___CollectionsKt.joinToString$default(idle.getCurrentOverlays(), null, null, null, new SceneLogger$$ExternalSyntheticLambda12(3), 31));
                logBuffer2.commit(logMessageObtain2);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$x4WeryH_FqFFZq2Q8q-fV_yfvMg, reason: not valid java name */
    public static Unit m6573$r8$lambda$x4WeryH_FqFFZq2Q8qfV_yfvMg(SceneLogger sceneLogger, String str) {
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda12 sceneLogger$$ExternalSyntheticLambda12 = new SceneLogger$$ExternalSyntheticLambda12(10);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, sceneLogger$$ExternalSyntheticLambda12, null);
            logMessageObtain.setStr1(str);
            logBuffer.commit(logMessageObtain);
        }
        return Unit.INSTANCE;
    }

    public SceneLogger(LogBuffer logBuffer, UiEventLogger uiEventLogger, CoroutineContext coroutineContext) {
        this.logBuffer = logBuffer;
        this.uiEventLogger = uiEventLogger;
        this.backgroundContext = coroutineContext;
    }

    public static /* synthetic */ void logOverlayChangeRequested$default(SceneLogger sceneLogger, OverlayKey overlayKey, OverlayKey overlayKey2, String str, int i) {
        if ((i & 1) != 0) {
            overlayKey = null;
        }
        if ((i & 2) != 0) {
            overlayKey2 = null;
        }
        sceneLogger.logOverlayChangeRequested(overlayKey, overlayKey2, str);
    }

    public final void falsingCheckForContentChange(ContentKey contentKey, ContentKey contentKey2, boolean z) {
        SceneLogger$$ExternalSyntheticLambda0 sceneLogger$$ExternalSyntheticLambda0 = new SceneLogger$$ExternalSyntheticLambda0();
        sceneLogger$$ExternalSyntheticLambda0.f$0 = this;
        sceneLogger$$ExternalSyntheticLambda0.f$1 = contentKey;
        sceneLogger$$ExternalSyntheticLambda0.f$2 = contentKey2;
        sceneLogger$$ExternalSyntheticLambda0.f$3 = z;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda0);
    }

    public final void logContentChangeRejection(ContentKey contentKey, ContentKey contentKey2, String str, String str2) {
        SceneLogger$$ExternalSyntheticLambda11 sceneLogger$$ExternalSyntheticLambda11 = new SceneLogger$$ExternalSyntheticLambda11();
        sceneLogger$$ExternalSyntheticLambda11.f$0 = this;
        sceneLogger$$ExternalSyntheticLambda11.f$1 = contentKey;
        sceneLogger$$ExternalSyntheticLambda11.f$2 = contentKey2;
        sceneLogger$$ExternalSyntheticLambda11.f$3 = str2;
        sceneLogger$$ExternalSyntheticLambda11.f$4 = str;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda11);
    }

    public final void logEvent(SceneInteractor.Event event) {
        SceneLogger$$ExternalSyntheticLambda3 sceneLogger$$ExternalSyntheticLambda3 = new SceneLogger$$ExternalSyntheticLambda3(1);
        sceneLogger$$ExternalSyntheticLambda3.f$1 = this;
        sceneLogger$$ExternalSyntheticLambda3.f$0 = event;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda3);
    }

    public final void logOverlayChangeRequested(OverlayKey overlayKey, OverlayKey overlayKey2, String str) {
        SceneLogger$$ExternalSyntheticLambda9 sceneLogger$$ExternalSyntheticLambda9 = new SceneLogger$$ExternalSyntheticLambda9();
        sceneLogger$$ExternalSyntheticLambda9.f$0 = this;
        sceneLogger$$ExternalSyntheticLambda9.f$1 = overlayKey;
        sceneLogger$$ExternalSyntheticLambda9.f$2 = overlayKey2;
        sceneLogger$$ExternalSyntheticLambda9.f$3 = str;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda9);
    }

    public final void logRemoteUserInputStarted(String str) {
        SceneLogger$$ExternalSyntheticLambda3 sceneLogger$$ExternalSyntheticLambda3 = new SceneLogger$$ExternalSyntheticLambda3(2);
        sceneLogger$$ExternalSyntheticLambda3.f$1 = this;
        sceneLogger$$ExternalSyntheticLambda3.f$0 = str;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda3);
    }

    public final void logSceneBackStack(SceneStack sceneStack, String str) {
        SceneLogger$$ExternalSyntheticLambda2 sceneLogger$$ExternalSyntheticLambda2 = new SceneLogger$$ExternalSyntheticLambda2(0);
        sceneLogger$$ExternalSyntheticLambda2.f$0 = this;
        sceneLogger$$ExternalSyntheticLambda2.f$1 = sceneStack;
        sceneLogger$$ExternalSyntheticLambda2.f$2 = str;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda2);
    }

    public final void logSceneChangeCancellation(SceneKey sceneKey, Object obj) {
        SceneLogger$$ExternalSyntheticLambda2 sceneLogger$$ExternalSyntheticLambda2 = new SceneLogger$$ExternalSyntheticLambda2(1);
        sceneLogger$$ExternalSyntheticLambda2.f$0 = this;
        sceneLogger$$ExternalSyntheticLambda2.f$1 = sceneKey;
        sceneLogger$$ExternalSyntheticLambda2.f$2 = obj;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda2);
    }

    public final void logSceneChanged(SceneKey sceneKey, SceneKey sceneKey2, KeyguardState keyguardState, String str, boolean z) {
        SceneLogger$$ExternalSyntheticLambda7 sceneLogger$$ExternalSyntheticLambda7 = new SceneLogger$$ExternalSyntheticLambda7();
        sceneLogger$$ExternalSyntheticLambda7.f$0 = this;
        sceneLogger$$ExternalSyntheticLambda7.f$1 = sceneKey;
        sceneLogger$$ExternalSyntheticLambda7.f$2 = sceneKey2;
        sceneLogger$$ExternalSyntheticLambda7.f$3 = str;
        sceneLogger$$ExternalSyntheticLambda7.f$4 = keyguardState;
        sceneLogger$$ExternalSyntheticLambda7.f$5 = z;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda7);
    }

    public final void logSceneTransition(ObservableTransitionState observableTransitionState) {
        SceneLogger$$ExternalSyntheticLambda3 sceneLogger$$ExternalSyntheticLambda3 = new SceneLogger$$ExternalSyntheticLambda3(0);
        sceneLogger$$ExternalSyntheticLambda3.f$0 = observableTransitionState;
        sceneLogger$$ExternalSyntheticLambda3.f$1 = this;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda3);
    }

    public final void logUserInputFinished(TransitionState transitionState) {
        SceneLogger$$ExternalSyntheticLambda3 sceneLogger$$ExternalSyntheticLambda3 = new SceneLogger$$ExternalSyntheticLambda3(3);
        sceneLogger$$ExternalSyntheticLambda3.f$0 = transitionState;
        sceneLogger$$ExternalSyntheticLambda3.f$1 = this;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda3);
    }

    public final void logVisibilityChange(boolean z, boolean z2, String str) {
        SceneLogger$$ExternalSyntheticLambda1 sceneLogger$$ExternalSyntheticLambda1 = new SceneLogger$$ExternalSyntheticLambda1();
        sceneLogger$$ExternalSyntheticLambda1.f$0 = this;
        sceneLogger$$ExternalSyntheticLambda1.f$1 = z;
        sceneLogger$$ExternalSyntheticLambda1.f$2 = z2;
        sceneLogger$$ExternalSyntheticLambda1.f$3 = str;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda1);
    }

    public final void logVisibilityRejection(boolean z, String str) {
        SceneLogger$$ExternalSyntheticLambda8 sceneLogger$$ExternalSyntheticLambda8 = new SceneLogger$$ExternalSyntheticLambda8();
        sceneLogger$$ExternalSyntheticLambda8.f$0 = this;
        sceneLogger$$ExternalSyntheticLambda8.f$1 = z;
        sceneLogger$$ExternalSyntheticLambda8.f$2 = str;
        VarHandle.storeStoreFence();
        withQueue(sceneLogger$$ExternalSyntheticLambda8);
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void withQueue(Function0 function0) {
        this.queue.mo11133trySendJP2dKIU(function0);
    }
}
