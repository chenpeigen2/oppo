package com.oplus.systemui.statusbar.pipeline.mobile.ui;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.policy.MobileIconSets;
import com.oplus.systemui.utils.OplusThemeController;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMobileThemeManagerRepositoryImpl implements OplusMobileThemeManagerRepository {
    public static final Companion Companion = new Companion();
    private static final String KEY_THEME_ADAPTER_STACKED_SIGNAL_MODE = "theme_adapter_stacked_signal_display_mode";
    private static final String TAG = "OplusMobileThemeManagerRepo";
    private final Context context;
    private final OplusThemeController oplusThemeController;
    private final StateFlow themeAdapterState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.OplusMobileThemeManagerRepositoryImpl$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.OplusMobileThemeManagerRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        public final class C09451 implements FlowCollector {
            public /* synthetic */ OplusMobileThemeManagerRepositoryImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                MobileThemeAdapterState mobileThemeAdapterState = (MobileThemeAdapterState) obj;
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusMobileThemeManagerRepositoryImpl.TAG, "themeAdapterState changed, write Settings state:" + mobileThemeAdapterState, null, 8);
                Settings.System.putIntForUser(this.this$0.context.getContentResolver(), OplusMobileThemeManagerRepositoryImpl.KEY_THEME_ADAPTER_STACKED_SIGNAL_MODE, (mobileThemeAdapterState.isAdaptOs17Stacked || !mobileThemeAdapterState.isAdaptOs16Independent) ? 1 : 0, -2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusMobileThemeManagerRepositoryImpl.this.new AnonymousClass1(continuation);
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
                StateFlow themeAdapterState = OplusMobileThemeManagerRepositoryImpl.this.getThemeAdapterState();
                OplusMobileThemeManagerRepositoryImpl oplusMobileThemeManagerRepositoryImpl = OplusMobileThemeManagerRepositoryImpl.this;
                C09451 c09451 = new C09451();
                c09451.this$0 = oplusMobileThemeManagerRepositoryImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (themeAdapterState.collect(c09451, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusMobileThemeManagerRepositoryImpl(Context context, CoroutineScope coroutineScope, OplusThemeController oplusThemeController) {
        this.context = context;
        this.oplusThemeController = oplusThemeController;
        this.themeAdapterState = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new OplusMobileThemeManagerRepositoryImpl$themeAdapterState$1(this, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), calculateAdapterState(oplusThemeController.isThirdTheme));
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    public final MobileThemeAdapterState calculateAdapterState(boolean z) {
        boolean z2 = !z || MobileIconSets.Companion.isAdaptOs17IndependentSignal(this.context);
        boolean z3 = !z || MobileIconSets.Companion.isAdaptOs17StackedSignal(this.context);
        boolean z4 = z && MobileIconSets.Companion.isAdaptOs16IndependentSignal(this.context);
        MobileThemeAdapterState mobileThemeAdapterState = new MobileThemeAdapterState(z2, z3, z4);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("calculateAdapterState isThirdTheme:", " isAdaptOs17Independent:", " isAdaptOs17Stacked:", z, z2), z3, " isAdaptOs16Independent:", z4), null, 8);
        return mobileThemeAdapterState;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.OplusMobileThemeManagerRepository
    public StateFlow getThemeAdapterState() {
        return this.themeAdapterState;
    }
}
