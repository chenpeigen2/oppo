package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data;

import android.util.Log;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.settings.DisplayTracker;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutState;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusShortcutStateRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusShortcutStateRepository";
    private final MutableStateFlow _state;
    private final CoroutineScope backgroundScope;
    private final DisplayTracker displayTracker;
    private final StateFlow state;
    private final SysUiState sysUiState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutStateRepository$setSysUiStateFlagEnabled$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusShortcutStateRepository.this.new AnonymousClass1(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ((SysUiStateImpl) OplusShortcutStateRepository.this.sysUiState.setFlag(4294967296L, this.$enabled)).commitUpdate(OplusShortcutStateRepository.this.displayTracker.getDefaultDisplayId());
            return Unit.INSTANCE;
        }
    }

    public OplusShortcutStateRepository(DisplayTracker displayTracker, CoroutineScope coroutineScope, SysUiState sysUiState) {
        this.displayTracker = displayTracker;
        this.backgroundScope = coroutineScope;
        this.sysUiState = sysUiState;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(OplusShortcutState.Inactive.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    private final void setSysUiStateFlagEnabled(boolean z) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(z, null), 3);
    }

    public final StateFlow getState() {
        return this.state;
    }

    public final void hide() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "OplusShortcutStateRepository-->hide");
        }
        this._state.setValue(OplusShortcutState.Inactive.INSTANCE);
        setSysUiStateFlagEnabled(false);
    }

    public final void show(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "OplusShortcutStateRepository-->".concat("show: deviceId=" + i + " _state.value：" + this._state.getValue()));
        }
        this._state.setValue(new OplusShortcutState.Active(i));
        setSysUiStateFlagEnabled(true);
    }
}
