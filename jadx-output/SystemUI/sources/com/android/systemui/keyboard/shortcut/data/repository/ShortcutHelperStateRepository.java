package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.InputManager;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState;
import com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShortcutHelperStateRepository {
    private final MutableStateFlow _state;
    private final CoroutineDispatcher backgroundDispatcher;
    private final FocusedDisplayRepository focusedDisplayRepository;
    private final InputManager inputManager;
    private final StateFlow state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$show$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutHelperStateRepository.this.show(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$toggle$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13681 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C13681(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutHelperStateRepository.this.toggle(null, this);
        }
    }

    public ShortcutHelperStateRepository(InputManager inputManager, CoroutineDispatcher coroutineDispatcher, FocusedDisplayRepository focusedDisplayRepository) {
        this.inputManager = inputManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.focusedDisplayRepository = focusedDisplayRepository;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(ShortcutHelperState.Inactive.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow getState() {
        return this.state;
    }

    public final void hide() {
        OplusKeyboardShortcutsDependencyInstance oplusKeyboardShortcutsDependencyInstance = OplusKeyboardShortcutsDependencyInstance.INSTANCE;
        if (oplusKeyboardShortcutsDependencyInstance.getOplusKeyboardShortcutsInstance().getKeyboardShortcutsEx().isGoogleKeyboard()) {
            this._state.setValue(ShortcutHelperState.Inactive.INSTANCE);
        } else {
            oplusKeyboardShortcutsDependencyInstance.getOplusKeyboardShortcutsInstance().getKeyboardShortcutsEx().dismissOplusKeyboardShortcuts();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object show(java.lang.Integer r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$show$1 r0 = (com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$show$1 r0 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$show$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L36
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.flow.MutableStateFlow r7 = (kotlinx.coroutines.flow.MutableStateFlow) r7
            java.lang.Object r0 = r0.L$0
            java.lang.Integer r0 = (java.lang.Integer) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb3
        L36:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3c:
            java.lang.Object r7 = r0.L$0
            java.lang.Integer r7 = (java.lang.Integer) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L44:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r7 == 0) goto L4e
            int r8 = r7.intValue()
            goto L66
        L4e:
            r0.L$0 = r7
            r0.label = r5
            kotlinx.coroutines.CoroutineDispatcher r8 = r6.backgroundDispatcher
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$findPhysicalKeyboardId$2 r2 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$findPhysicalKeyboardId$2
            r2.<init>(r6, r3)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L60
            goto Lb1
        L60:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
        L66:
            com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance r2 = com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance.INSTANCE
            com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx r5 = r2.getOplusKeyboardShortcutsInstance()
            com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx r5 = r5.getKeyboardShortcutsEx()
            boolean r5 = r5.isGoogleKeyboard()
            if (r5 != 0) goto L84
            com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx r6 = r2.getOplusKeyboardShortcutsInstance()
            com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx r6 = r6.getKeyboardShortcutsEx()
            r6.showOplusKeyboardShortcuts(r8)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L84:
            com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx r2 = r2.getOplusKeyboardShortcutsInstance()
            com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx r2 = r2.getKeyboardShortcutsEx()
            r2.addKeyboardPoint()
            kotlinx.coroutines.flow.MutableStateFlow r2 = r6._state
            if (r7 == 0) goto L98
            int r7 = r7.intValue()
            goto Lbb
        L98:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.L$1 = r2
            r0.I$0 = r8
            r0.label = r4
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.backgroundDispatcher
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$findPhysicalKeyboardId$2 r8 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$findPhysicalKeyboardId$2
            r8.<init>(r6, r3)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r0)
            if (r8 != r1) goto Lb2
        Lb1:
            return r1
        Lb2:
            r7 = r2
        Lb3:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r2 = r7
            r7 = r8
        Lbb:
            com.android.systemui.display.data.repository.FocusedDisplayRepository r6 = r6.focusedDisplayRepository
            kotlinx.coroutines.flow.StateFlow r6 = r6.getFocusedDisplayId()
            java.lang.Object r6 = r6.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState$Active r8 = new com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState$Active
            r8.<init>(r7, r6)
            r2.setValue(r8)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.show(java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        if (show(r7, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toggle(java.lang.Integer r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.C13681
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$toggle$1 r0 = (com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.C13681) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$toggle$1 r0 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$toggle$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            java.lang.Integer r6 = (java.lang.Integer) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L9e
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            java.lang.Object r6 = r0.L$0
            java.lang.Integer r6 = (java.lang.Integer) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6f
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance r8 = com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance.INSTANCE
            com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx r8 = r8.getOplusKeyboardShortcutsInstance()
            com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx r8 = r8.getKeyboardShortcutsEx()
            boolean r8 = r8.isGoogleKeyboard()
            if (r8 != 0) goto L85
            if (r7 == 0) goto L59
            int r6 = r7.intValue()
            goto L75
        L59:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r5
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.backgroundDispatcher
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$findPhysicalKeyboardId$2 r8 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$findPhysicalKeyboardId$2
            r8.<init>(r6, r3)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r0)
            if (r8 != r1) goto L6f
            goto L9d
        L6f:
            java.lang.Number r8 = (java.lang.Number) r8
            int r6 = r8.intValue()
        L75:
            com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance r7 = com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance.INSTANCE
            com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx r7 = r7.getOplusKeyboardShortcutsInstance()
            com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx r7 = r7.getKeyboardShortcutsEx()
            r7.toggle(r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L85:
            kotlinx.coroutines.flow.MutableStateFlow r8 = r6._state
            java.lang.Object r8 = r8.getValue()
            boolean r8 = r8 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState.Inactive
            if (r8 == 0) goto La1
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r6 = r6.show(r7, r0)
            if (r6 != r1) goto L9e
        L9d:
            return r1
        L9e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        La1:
            r6.hide()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.toggle(java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
