package com.android.systemui.keyboard.shortcut.data.repository;

import com.android.systemui.keyboard.shortcut.shared.model.AppShortcutCustomizationState;
import com.android.systemui.keyboard.shortcut.shared.model.AppShortcutInfo;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutHelperCustomizationModeRepository {
    private final MutableStateFlow _isCustomizationModeRequested;
    private final HashMap<AppShortcutInfo, AppShortcutCustomizationState> appShortcutsPreCustomizationStates;
    private final StateFlow isCustomizationModeEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperCustomizationModeRepository$isCustomizationModeEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$0 = (ShortcutHelperState) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            ShortcutHelperState shortcutHelperState = (ShortcutHelperState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && (shortcutHelperState instanceof ShortcutHelperState.Active));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public ShortcutHelperCustomizationModeRepository(ShortcutHelperStateRepository shortcutHelperStateRepository, CoroutineScope coroutineScope) {
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isCustomizationModeRequested = MutableStateFlow;
        this.appShortcutsPreCustomizationStates = new HashMap<>();
        this.isCustomizationModeEnabled = FlowKt.stateIn(FlowKt.combine(MutableStateFlow, shortcutHelperStateRepository.getState(), new AnonymousClass1(3, null)), coroutineScope, SharingStarted.Companion.getLazily(), bool);
    }

    public final AppShortcutCustomizationState getPreCustomizationStateForAppShortcut(AppShortcutInfo appShortcutInfo) {
        return this.appShortcutsPreCustomizationStates.get(appShortcutInfo);
    }

    public final StateFlow isCustomizationModeEnabled() {
        return this.isCustomizationModeEnabled;
    }

    public final void toggleCustomizationMode(boolean z) {
        this._isCustomizationModeRequested.setValue(Boolean.valueOf(z));
        if (((Boolean) this.isCustomizationModeEnabled.getValue()).booleanValue()) {
            return;
        }
        this.appShortcutsPreCustomizationStates.clear();
    }

    public final void updateAppShortcutPreCustomizationState(AppShortcutInfo appShortcutInfo, AppShortcutCustomizationState appShortcutCustomizationState) {
        if (!((Boolean) this.isCustomizationModeEnabled.getValue()).booleanValue() || this.appShortcutsPreCustomizationStates.containsKey(appShortcutInfo)) {
            return;
        }
        this.appShortcutsPreCustomizationStates.put(appShortcutInfo, appShortcutCustomizationState);
    }
}
