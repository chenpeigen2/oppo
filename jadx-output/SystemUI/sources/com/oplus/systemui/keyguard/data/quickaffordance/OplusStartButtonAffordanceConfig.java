package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.util.concurrency.MessageRouterImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusStartButtonAffordanceConfig implements KeyguardQuickAffordanceConfig {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusStartButtonAffordanceConfig";
    public Lazy centralSurfacesImpl;
    private final Context context;
    public Lazy keyguardBottomAreaController;
    private final String key = "";
    private final Flow lockScreenState = FlowKt.flowOf(KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE);
    public final boolean mShowStartAffordance = getContext().getResources().getBoolean(R.bool.config_keyguardShowLeftAffordance);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig$brickModeFlow$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = OplusStartButtonAffordanceConfig.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusStartButtonAffordanceConfig oplusStartButtonAffordanceConfig = OplusStartButtonAffordanceConfig.this;
                OplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1 oplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1 = new OplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1();
                oplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                oplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1.this$0 = oplusStartButtonAffordanceConfig;
                VarHandle.storeStoreFence();
                OplusSceneModeObserver.Companion.getInstance(oplusStartButtonAffordanceConfig.getContext()).addCallback(oplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1);
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(OplusStartButtonAffordanceConfig.this.isInBrickMode()), OplusStartButtonAffordanceConfig.TAG, "brickModeFlow init");
                OplusStartButtonAffordanceConfig oplusStartButtonAffordanceConfig2 = OplusStartButtonAffordanceConfig.this;
                OplusStartButtonAffordanceConfig$brickModeFlow$1$$ExternalSyntheticLambda0 oplusStartButtonAffordanceConfig$brickModeFlow$1$$ExternalSyntheticLambda0 = new OplusStartButtonAffordanceConfig$brickModeFlow$1$$ExternalSyntheticLambda0();
                oplusStartButtonAffordanceConfig$brickModeFlow$1$$ExternalSyntheticLambda0.f$0 = oplusStartButtonAffordanceConfig2;
                oplusStartButtonAffordanceConfig$brickModeFlow$1$$ExternalSyntheticLambda0.f$1 = oplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(oplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, oplusStartButtonAffordanceConfig$brickModeFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public OplusStartButtonAffordanceConfig(Context context) {
        this.context = context;
    }

    public Flow brickModeFlow() {
        return FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)));
    }

    public final Lazy getCentralSurfacesImpl() {
        Lazy lazy = this.centralSurfacesImpl;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    public Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return this.key;
    }

    public final Lazy getKeyguardBottomAreaController() {
        Lazy lazy = this.keyguardBottomAreaController;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return 0;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ Object getPickerScreenState(Continuation continuation) {
        return super.getPickerScreenState(continuation);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    public final boolean isInBrickMode() {
        return OplusSceneModeObserver.Companion.getInstance(getContext()).isInBrickMode;
    }

    public final boolean isStartButtonShow() {
        return this.mShowStartAffordance;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    public final void onTriggeredWithKeyguardExist() {
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) getCentralSurfacesImpl().get();
        centralSurfacesImpl.getClass();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "CentralSurfaces", "cancel MSG_LAUNCH_TRANSITION_TIMEOUT");
        }
        ((MessageRouterImpl) centralSurfacesImpl.mMessageRouter).cancelMessages(1003);
        KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) getKeyguardBottomAreaController().get()).getKeyguardAffordanceHelper();
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.clearLaunchAnimView();
        }
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return "";
    }

    public final void setCentralSurfacesImpl(Lazy lazy) {
        this.centralSurfacesImpl = lazy;
    }

    public final void setKeyguardBottomAreaController(Lazy lazy) {
        this.keyguardBottomAreaController = lazy;
    }
}
