package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.SnapchatApp;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import com.oplus.systemui.keyguard.data.quickaffordance.OplusSnapchatAffordanceConfig;
import com.oplus.systemui.keyguard.data.quickaffordance.snapchat.SnapchatAppData;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceExtraManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusSnapchatAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ OplusSnapchatAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusSnapchatAffordanceConfig$lockScreenState$1(OplusSnapchatAffordanceConfig oplusSnapchatAffordanceConfig, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusSnapchatAffordanceConfig;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusSnapchatAffordanceConfig$lockScreenState$1 oplusSnapchatAffordanceConfig$lockScreenState$1 = new OplusSnapchatAffordanceConfig$lockScreenState$1(this.this$0, this.$context, continuation);
        oplusSnapchatAffordanceConfig$lockScreenState$1.L$0 = obj;
        return oplusSnapchatAffordanceConfig$lockScreenState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusSnapchatAffordanceConfig$lockScreenState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusSnapchatAffordanceConfig oplusSnapchatAffordanceConfig = this.this$0;
            OplusSnapchatAffordanceConfig$lockScreenState$1$callback$1 oplusSnapchatAffordanceConfig$lockScreenState$1$callback$1 = new OplusSnapchatAffordanceConfig$lockScreenState$1$callback$1();
            oplusSnapchatAffordanceConfig$lockScreenState$1$callback$1.this$0 = oplusSnapchatAffordanceConfig;
            oplusSnapchatAffordanceConfig$lockScreenState$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusSnapchatAffordanceConfig-->init snapchatChangedFlow");
            }
            KeyguardQuickAffordanceConfig.LockScreenState lockScreenState = OplusSnapchatAffordanceConfig.SnapchatState.Hide.INSTANCE.toLockScreenState();
            OplusSnapchatAffordanceConfig oplusSnapchatAffordanceConfig2 = this.this$0;
            OplusSnapchatAffordanceConfig.Companion companion = OplusSnapchatAffordanceConfig.Companion;
            oplusSnapchatAffordanceConfig2.getClass();
            Context currentUserContext = MultiUserContentHelper.Companion.getCurrentUserContext(oplusSnapchatAffordanceConfig2.getContext());
            SnapchatAppData snapchatAppData = SnapchatAppData.INSTANCE;
            if (currentUserContext == null) {
                currentUserContext = oplusSnapchatAffordanceConfig2.getContext();
            }
            boolean zIsSupportShortCut = snapchatAppData.isSupportShortCut(currentUserContext);
            boolean zIsHidden = ProtectAppHelper.Companion.getInstance(this.$context).isHidden(SnapchatApp.PACKAGE_NAME_SNAPCHAT, false, 0);
            if (this.this$0.isStartButtonShow() && !this.this$0.isInBrickMode() && zIsSupportShortCut && !zIsHidden) {
                lockScreenState = OplusSnapchatAffordanceConfig.SnapchatState.Show.INSTANCE.toLockScreenState();
            }
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("isStartButtonShow = ", " !isInBrickMode = ", " isSnapchatInstalled = ", this.this$0.isStartButtonShow(), !this.this$0.isInBrickMode());
            KeyguardLogger$$ExternalSyntheticOutline0.m(" isHidden = ", " state = ", sbM, zIsSupportShortCut, zIsHidden);
            sbM.append(lockScreenState);
            KgdLogUtil.i("OplusSnapchatAffordanceConfig", sbM.toString());
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, lockScreenState, "OplusSnapchatAffordanceConfig", "init snapchatChangedFlow");
            AffordanceExtraManager.addAppChangeCallback(oplusSnapchatAffordanceConfig$lockScreenState$1$callback$1);
            OplusSnapchatAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 oplusSnapchatAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 = new OplusSnapchatAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0();
            oplusSnapchatAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0.f$0 = oplusSnapchatAffordanceConfig$lockScreenState$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusSnapchatAffordanceConfig$lockScreenState$1$callback$1);
            this.L$2 = SpillingKt.nullOutSpilledVariable(lockScreenState);
            this.Z$0 = zIsSupportShortCut;
            this.Z$1 = zIsHidden;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusSnapchatAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
