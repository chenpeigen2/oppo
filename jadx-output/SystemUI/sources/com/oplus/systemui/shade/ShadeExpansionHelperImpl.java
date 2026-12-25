package com.oplus.systemui.shade;

import android.os.SystemProperties;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executors;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShadeExpansionHelperImpl {
    public static final Companion Companion = new Companion();
    public static final String PROP_EXPAND_STATUS = "persist.sys.statusbar.status";
    public static final String TAG = "ShadeExpansionHelperImpl";
    public static final String VAL_EXPANDED_PANEL_ONLY = "1";
    public static final String VAL_EXPANDED_PANEL_QS_BOTH = "2";
    public static final String VAL_INVALID = "-1";
    public static final String VAL_NORMAL = "0";
    private final ExecutorCoroutineDispatcher executor;
    public boolean panelExpanded;
    private String prevPropValue;
    public boolean qsExpanded;
    private final Lazy shadeInteractorLazy;
    private final CoroutineScope singleCoroutineScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.ShadeExpansionHelperImpl$init$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shade.ShadeExpansionHelperImpl$init$1$1, reason: invalid class name and collision with other inner class name */
        final class C08961 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeExpansionHelperImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.shade.ShadeExpansionHelperImpl$init$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C08971 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ ShadeExpansionHelperImpl this$0;

                public /* synthetic */ C08971(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            ShadeExpansionHelperImpl shadeExpansionHelperImpl = this.this$0;
                            shadeExpansionHelperImpl.panelExpanded = zBooleanValue;
                            ShadeExpansionHelperImpl.access$updateExpandedState(shadeExpansionHelperImpl);
                            break;
                        default:
                            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                            ShadeExpansionHelperImpl shadeExpansionHelperImpl2 = this.this$0;
                            shadeExpansionHelperImpl2.qsExpanded = zBooleanValue2;
                            ShadeExpansionHelperImpl.access$updateExpandedState(shadeExpansionHelperImpl2);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08961(ShadeExpansionHelperImpl shadeExpansionHelperImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeExpansionHelperImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08961(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08961) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowIsShadeFullyExpanded = ((ShadeInteractor) this.this$0.shadeInteractorLazy.get()).isShadeFullyExpanded();
                    ShadeExpansionHelperImpl shadeExpansionHelperImpl = this.this$0;
                    C08971 c08971 = new C08971(0);
                    c08971.this$0 = shadeExpansionHelperImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowIsShadeFullyExpanded.collect(c08971, this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shade.ShadeExpansionHelperImpl$init$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeExpansionHelperImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ShadeExpansionHelperImpl shadeExpansionHelperImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeExpansionHelperImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsQsExpanded = ((ShadeInteractor) this.this$0.shadeInteractorLazy.get()).isQsExpanded();
                    ShadeExpansionHelperImpl shadeExpansionHelperImpl = this.this$0;
                    C08961.C08971 c08971 = new C08961.C08971(i2);
                    c08971.this$0 = shadeExpansionHelperImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (stateFlowIsQsExpanded.collect(c08971, this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ShadeExpansionHelperImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ShadeExpansionHelperImpl.access$updateExpandedState(ShadeExpansionHelperImpl.this);
            BuildersKt.launch$default(coroutineScope, null, null, new C08961(ShadeExpansionHelperImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(ShadeExpansionHelperImpl.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    public ShadeExpansionHelperImpl(Lazy lazy) {
        this.shadeInteractorLazy = lazy;
        ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from(Executors.newSingleThreadExecutor());
        this.executor = executorCoroutineDispatcherFrom;
        this.singleCoroutineScope = CoroutineScopeKt.CoroutineScope(executorCoroutineDispatcherFrom);
        this.prevPropValue = "-1";
    }

    public static final void access$updateExpandedState(ShadeExpansionHelperImpl shadeExpansionHelperImpl) {
        String str = shadeExpansionHelperImpl.qsExpanded ? "2" : shadeExpansionHelperImpl.panelExpanded ? "1" : "0";
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            boolean z = shadeExpansionHelperImpl.panelExpanded;
            boolean z2 = shadeExpansionHelperImpl.qsExpanded;
            String str2 = shadeExpansionHelperImpl.prevPropValue;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateExpandedState called ... panelExpanded = ", " , qsExpanded = ", " , val = ", z, z2);
            sbM.append(str);
            sbM.append(" , prevVal = ");
            sbM.append(str2);
            Log.d("SystemUi--QuickSettings", "ShadeExpansionHelperImpl-->".concat(sbM.toString()));
        }
        if (str.equals(shadeExpansionHelperImpl.prevPropValue)) {
            return;
        }
        shadeExpansionHelperImpl.prevPropValue = str;
        SystemProperties.set(PROP_EXPAND_STATUS, str);
    }

    public final void init() {
        BuildersKt.launch$default(this.singleCoroutineScope, null, null, new AnonymousClass1(null), 3);
    }
}
