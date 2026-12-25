package com.oplus.systemui.qs;

import android.content.Context;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.LargeScreenUtils;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSSmallSpaceController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSSmallSpaceController";
    public static boolean isInit;
    public static boolean isSmallSpace;
    private final CoroutineScope applicationScope;
    private final OplusQSSmallSpaceController$configurationCallback$1 configurationCallback;
    private final ConfigurationController configurationController;
    private final Context context;
    private final QSLogger qsLogger;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSSmallSpaceController$init$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.OplusQSSmallSpaceController$init$1$1, reason: invalid class name and collision with other inner class name */
        public final class C08251 implements FlowCollector {
            public /* synthetic */ OplusQSSmallSpaceController this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                OplusQSSmallSpaceController oplusQSSmallSpaceController = this.this$0;
                boolean zIsSmallSpace = zBooleanValue ? false : OplusQSSmallSpaceController.Companion.isSmallSpace(oplusQSSmallSpaceController.context, false);
                LogUtil.i$default(LogUtil.TAG_QS, OplusQSSmallSpaceController.TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("separate mode change: isSmallSpace= ", " -> ", OplusQSSmallSpaceController.isSmallSpace, zIsSmallSpace), null, 8);
                oplusQSSmallSpaceController.qsLogger.i(OplusQSSmallSpaceController.TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("separate mode change: isSmallSpace= ", " -> ", OplusQSSmallSpaceController.isSmallSpace, zIsSmallSpace));
                OplusQSSmallSpaceController.isSmallSpace = zIsSmallSpace;
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusQSSmallSpaceController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow enableSeparateNotificationAndQS = OplusQSSmallSpaceController.this.separateNotificationAndQSState.getEnableSeparateNotificationAndQS();
                OplusQSSmallSpaceController oplusQSSmallSpaceController = OplusQSSmallSpaceController.this;
                C08251 c08251 = new C08251();
                c08251.this$0 = oplusQSSmallSpaceController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (enableSeparateNotificationAndQS.collect(c08251, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public OplusQSSmallSpaceController(Context context, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, ConfigurationController configurationController, CoroutineScope coroutineScope, QSLogger qSLogger) {
        this.context = context;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.configurationController = configurationController;
        this.applicationScope = coroutineScope;
        this.qsLogger = qSLogger;
        OplusQSSmallSpaceController$configurationCallback$1 oplusQSSmallSpaceController$configurationCallback$1 = new OplusQSSmallSpaceController$configurationCallback$1();
        oplusQSSmallSpaceController$configurationCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationCallback = oplusQSSmallSpaceController$configurationCallback$1;
    }

    public static final boolean isSmallSpace(Context context) {
        return Companion.isSmallSpace(context);
    }

    public final void init() {
        this.configurationController.addCallback(this.configurationCallback);
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(null), 3);
        boolean zIsSmallSpace = Companion.isSmallSpace(this.context, false);
        isSmallSpace = zIsSmallSpace;
        isInit = true;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("init: isSmallSpace = ", zIsSmallSpace), null, 8);
        this.qsLogger.i(TAG, "init: isSmallSpace = " + isSmallSpace);
    }

    public static final boolean isSmallSpace(Context context, boolean z) {
        return Companion.isSmallSpace(context, z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isSmallSpace(Context context, boolean z) {
            if (z && OplusQSSmallSpaceController.isInit) {
                return OplusQSSmallSpaceController.isSmallSpace;
            }
            boolean z2 = false;
            if (context != null) {
                FeatureOption.INSTANCE.getClass();
                if (!FeatureOption.isTablet() && LargeScreenUtils.shouldUseSplitNotificationShade(context.getResources())) {
                    z2 = true;
                }
            }
            OplusQSSmallSpaceController.isSmallSpace = z2;
            LogUtil.i$default(LogUtil.TAG_QS, OplusQSSmallSpaceController.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isSmallSpace: ", z2), null, 8);
            return z2;
        }

        public final boolean isSmallSpace(Context context) {
            return isSmallSpace(context, false);
        }
    }
}
