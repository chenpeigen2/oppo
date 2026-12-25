package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import android.content.Context;
import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor;
import com.android.systemui.keyboard.shortcut.extensions.ShortcutKeyExtensionsKt;
import com.android.systemui.keyboard.shortcut.shared.model.KeyCombination;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutCustomizationViewModel extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    private static final List<Key> SUPPORTED_MODIFIERS;
    private final MutableStateFlow _shortcutCustomizationUiState;
    private final Context context;
    private KeyEvent keyDownEventCache;
    private final ShortcutCustomizationInteractor shortcutCustomizationInteractor;
    private final StateFlow shortcutCustomizationUiState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ShortcutCustomizationViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShortcutCustomizationRequestResult.values().length];
            try {
                ShortcutCustomizationRequestResult shortcutCustomizationRequestResult = ShortcutCustomizationRequestResult.SUCCESS;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ShortcutCustomizationRequestResult shortcutCustomizationRequestResult2 = ShortcutCustomizationRequestResult.SUCCESS;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ShortcutCustomizationRequestResult shortcutCustomizationRequestResult3 = ShortcutCustomizationRequestResult.SUCCESS;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$deleteShortcutCurrentlyBeingCustomized$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutCustomizationViewModel.this.deleteShortcutCurrentlyBeingCustomized(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$1, reason: invalid class name and case insensitive filesystem */
    final class C13701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C13701(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutCustomizationViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ShortcutCustomizationViewModel this$0;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.util.List r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel r0 = r6.this$0
                boolean r1 = r8 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2$emit$1
                if (r1 == 0) goto L15
                r1 = r8
                com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2$emit$1 r1 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2$emit$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2$emit$1 r1 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2$emit$1
                r1.<init>(r6, r8)
            L1a:
                java.lang.Object r6 = r1.result
                java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r1.label
                r3 = 1
                if (r2 == 0) goto L3a
                if (r2 != r3) goto L33
                java.lang.Object r7 = r1.L$1
                java.util.List r7 = (java.util.List) r7
                java.lang.Object r8 = r1.L$0
                java.util.List r8 = (java.util.List) r8
                kotlin.ResultKt.throwOnFailure(r6)
                goto L55
            L33:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L3a:
                kotlin.ResultKt.throwOnFailure(r6)
                java.util.List r6 = com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.access$filterDefaultCustomShortcutModifierKey(r0, r7)
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$0 = r7
                r1.L$1 = r6
                r1.label = r3
                java.lang.Object r7 = com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.access$getErrorMessageForPressedKeys(r0, r6, r1)
                if (r7 != r8) goto L52
                return r8
            L52:
                r5 = r7
                r7 = r6
                r6 = r5
            L55:
                java.lang.String r6 = (java.lang.String) r6
                kotlinx.coroutines.flow.MutableStateFlow r8 = com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.access$get_shortcutCustomizationUiState$p(r0)
            L5b:
                java.lang.Object r1 = r8.getValue()
                r2 = r1
                com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState r2 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState) r2
                boolean r3 = r2 instanceof com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog
                if (r3 == 0) goto L71
                com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r2 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog) r2
                java.lang.String r3 = com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.access$getAccessibilityDescForPressedKeys(r0, r7)
                r4 = 5
                com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r2 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog.copy$default(r2, r6, r7, r3, r4)
            L71:
                r3 = r8
                kotlinx.coroutines.flow.StateFlowImpl r3 = (kotlinx.coroutines.flow.StateFlowImpl) r3
                boolean r1 = r3.compareAndSet(r1, r2)
                if (r1 == 0) goto L5b
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.AnonymousClass2.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onSetShortcut$1, reason: invalid class name and case insensitive filesystem */
    final class C13711 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C13711(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutCustomizationViewModel.this.onSetShortcut(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$resetAllCustomShortcuts$1, reason: invalid class name and case insensitive filesystem */
    final class C13721 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C13721(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutCustomizationViewModel.this.resetAllCustomShortcuts(this);
        }
    }

    static {
        Key.Companion companion = Key.Companion;
        SUPPORTED_MODIFIERS = CollectionsKt__CollectionsKt.listOf((Object[]) new Key[]{Key.m3401boximpl(companion.m3548getMetaLeftEK5gGoQ()), Key.m3401boximpl(companion.m3549getMetaRightEK5gGoQ()), Key.m3401boximpl(companion.m3469getCtrlRightEK5gGoQ()), Key.m3401boximpl(companion.m3468getCtrlLeftEK5gGoQ()), Key.m3401boximpl(companion.m3407getAltLeftEK5gGoQ()), Key.m3401boximpl(companion.m3408getAltRightEK5gGoQ()), Key.m3401boximpl(companion.m3627getShiftLeftEK5gGoQ()), Key.m3401boximpl(companion.m3628getShiftRightEK5gGoQ()), Key.m3401boximpl(companion.m3508getFunctionEK5gGoQ()), Key.m3401boximpl(companion.m3641getSymbolEK5gGoQ())});
    }

    public ShortcutCustomizationViewModel(Context context, ShortcutCustomizationInteractor shortcutCustomizationInteractor) {
        this.context = context;
        this.shortcutCustomizationInteractor = shortcutCustomizationInteractor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(ShortcutCustomizationUiState.Inactive.INSTANCE);
        this._shortcutCustomizationUiState = MutableStateFlow;
        this.shortcutCustomizationUiState = FlowKt.asStateFlow(MutableStateFlow);
    }

    public static final List access$filterDefaultCustomShortcutModifierKey(ShortcutCustomizationViewModel shortcutCustomizationViewModel, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual((ShortcutKey) obj, shortcutCustomizationViewModel.shortcutCustomizationInteractor.getDefaultCustomShortcutModifierKey())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final String access$getAccessibilityDescForPressedKeys(ShortcutCustomizationViewModel shortcutCustomizationViewModel, List list) {
        String string = shortcutCustomizationViewModel.context.getString(R.string.shortcut_helper_key_combinations_and_conjunction);
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String contentDescription = ShortcutKeyExtensionsKt.toContentDescription((ShortcutKey) it.next(), shortcutCustomizationViewModel.context);
            if (contentDescription != null) {
                if (sb.length() > 0) {
                    NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m(", ", string, " ", sb);
                }
                sb.append(contentDescription);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getErrorMessageForPressedKeys(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel r5, java.util.List r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L32
            boolean r6 = r0.Z$0
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r6.isEmpty()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            r0.Z$0 = r7
            r0.label = r3
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r6 = r5.shortcutCustomizationInteractor
            java.lang.Object r6 = r6.isSelectedKeyCombinationAvailable(r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            r4 = r7
            r7 = r6
            r6 = r4
        L56:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r6 = r6 | r7
            if (r6 == 0) goto L62
            java.lang.String r5 = ""
            return r5
        L62:
            android.content.Context r5 = r5.context
            r6 = 2131956340(0x7f131274, float:1.9549233E38)
            java.lang.String r5 = r5.getString(r6)
            r5.getClass()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.access$getErrorMessageForPressedKeys(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void clearSelectedKeyCombination() {
        this.shortcutCustomizationInteractor.updateUserSelectedKeyCombination(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$deleteShortcutCurrentlyBeingCustomized$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$deleteShortcutCurrentlyBeingCustomized$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$deleteShortcutCurrentlyBeingCustomized$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3e
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r6 = r5.shortcutCustomizationInteractor
            r0.label = r3
            java.lang.Object r6 = r6.deleteShortcutCurrentlyBeingCustomized(r0)
            if (r6 != r1) goto L3e
            return r1
        L3e:
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r6 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r6
            kotlinx.coroutines.flow.MutableStateFlow r5 = r5._shortcutCustomizationUiState
        L42:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState r1 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState) r1
            int[] r2 = com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.WhenMappings.$EnumSwitchMapping$0
            int r4 = r6.ordinal()
            r2 = r2[r4]
            if (r2 != r3) goto L55
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$Inactive r1 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.Inactive.INSTANCE
        L55:
            r2 = r5
            kotlinx.coroutines.flow.StateFlowImpl r2 = (kotlinx.coroutines.flow.StateFlowImpl) r2
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L42
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final StateFlow getShortcutCustomizationUiState() {
        return this.shortcutCustomizationUiState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C13701
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C13701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r6 = r5.shortcutCustomizationInteractor
            kotlinx.coroutines.flow.StateFlow r6 = r6.getPressedKeys()
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2 r2 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onDialogDismissed() {
        this._shortcutCustomizationUiState.setValue(ShortcutCustomizationUiState.Inactive.INSTANCE);
        this.shortcutCustomizationInteractor.onCustomizationRequested(null);
        clearSelectedKeyCombination();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070 A[PHI: r5
  0x0070: PHI (r5v6 com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog) = 
  (r5v5 com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog)
  (r5v9 com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog)
 binds: [B:40:0x008e, B:30:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSetShortcut(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C13711
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onSetShortcut$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C13711) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onSetShortcut$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onSetShortcut$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3e
        L2a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r9 = r8.shortcutCustomizationInteractor
            r0.label = r4
            java.lang.Object r9 = r9.confirmAndSetShortcutCurrentlyBeingCustomized(r0)
            if (r9 != r1) goto L3e
            return r1
        L3e:
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r9 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r9
            kotlinx.coroutines.flow.MutableStateFlow r0 = r8._shortcutCustomizationUiState
        L42:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState r2 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState) r2
            int r5 = r9.ordinal()
            if (r5 == 0) goto L91
            r6 = 29
            if (r5 == r4) goto L76
            r7 = 2
            if (r5 != r7) goto L72
            android.content.Context r5 = r8.context
            r7 = 2131956339(0x7f131273, float:1.954923E38)
            java.lang.String r5 = r5.getString(r7)
            boolean r7 = r2 instanceof com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog
            if (r7 == 0) goto L67
            r7 = r2
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r7 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog) r7
            goto L68
        L67:
            r7 = r3
        L68:
            if (r7 == 0) goto L93
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r5 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog.copy$default(r7, r5, r3, r3, r6)
            if (r5 == 0) goto L93
        L70:
            r2 = r5
            goto L93
        L72:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        L76:
            android.content.Context r5 = r8.context
            r7 = 2131956340(0x7f131274, float:1.9549233E38)
            java.lang.String r5 = r5.getString(r7)
            boolean r7 = r2 instanceof com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog
            if (r7 == 0) goto L87
            r7 = r2
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r7 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog) r7
            goto L88
        L87:
            r7 = r3
        L88:
            if (r7 == 0) goto L93
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r5 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog.copy$default(r7, r5, r3, r3, r6)
            if (r5 == 0) goto L93
            goto L70
        L91:
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$Inactive r2 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.Inactive.INSTANCE
        L93:
            r5 = r0
            kotlinx.coroutines.flow.StateFlowImpl r5 = (kotlinx.coroutines.flow.StateFlowImpl) r5
            boolean r1 = r5.compareAndSet(r1, r2)
            if (r1 == 0) goto L42
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.onSetShortcut(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onShortcutCustomizationRequested(ShortcutCustomizationRequestInfo shortcutCustomizationRequestInfo) {
        this.shortcutCustomizationInteractor.onCustomizationRequested(shortcutCustomizationRequestInfo);
        if (shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) {
            this._shortcutCustomizationUiState.setValue(new ShortcutCustomizationUiState.AddShortcutDialog(((ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) shortcutCustomizationRequestInfo).getLabel(), "", this.shortcutCustomizationInteractor.getDefaultCustomShortcutModifierKey(), CollectionsKt__CollectionsKt.emptyList(), ""));
            return;
        }
        if (shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete) {
            this._shortcutCustomizationUiState.setValue(ShortcutCustomizationUiState.DeleteShortcutDialog.INSTANCE);
        } else if (Intrinsics.areEqual(shortcutCustomizationRequestInfo, ShortcutCustomizationRequestInfo.Reset.INSTANCE)) {
            this._shortcutCustomizationUiState.setValue(ShortcutCustomizationUiState.ResetShortcutDialog.INSTANCE);
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    /* renamed from: onShortcutKeyCombinationSelected-ZmokQxo, reason: not valid java name */
    public final boolean m5931onShortcutKeyCombinationSelectedZmokQxo(KeyEvent keyEvent) {
        List<Key> list = SUPPORTED_MODIFIERS;
        if (list.contains(Key.m3401boximpl(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent)))) {
            return false;
        }
        if (KeyEvent_androidKt.m3714isMetaPressedZmokQxo(keyEvent) && KeyEvent_androidKt.m3710getTypeZmokQxo(keyEvent) == KeyEventType.Companion.m3706getKeyDownCS__XNY()) {
            this.keyDownEventCache = keyEvent;
            return true;
        }
        if (KeyEvent_androidKt.m3710getTypeZmokQxo(keyEvent) != KeyEventType.Companion.m3707getKeyUpCS__XNY()) {
            return false;
        }
        long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
        KeyEvent keyEvent2 = this.keyDownEventCache;
        Key keyM3401boximpl = keyEvent2 != null ? Key.m3401boximpl(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent2)) : null;
        if (keyM3401boximpl == null || jM3709getKeyZmokQxo != keyM3401boximpl.keyCode) {
            return false;
        }
        KeyEvent keyEvent3 = this.keyDownEventCache;
        keyEvent3.getClass();
        this.shortcutCustomizationInteractor.updateUserSelectedKeyCombination(new KeyCombination(keyEvent3.getModifiers(), !list.contains(Key.m3401boximpl(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent3))) ? Integer.valueOf((int) (KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent3) >> 32)) : null));
        this.keyDownEventCache = null;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resetAllCustomShortcuts(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C13721
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$resetAllCustomShortcuts$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C13721) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$resetAllCustomShortcuts$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$resetAllCustomShortcuts$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3e
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r6 = r5.shortcutCustomizationInteractor
            r0.label = r3
            java.lang.Object r6 = r6.resetAllCustomShortcuts(r0)
            if (r6 != r1) goto L3e
            return r1
        L3e:
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r6 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r6
            kotlinx.coroutines.flow.MutableStateFlow r5 = r5._shortcutCustomizationUiState
        L42:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState r1 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState) r1
            int[] r2 = com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.WhenMappings.$EnumSwitchMapping$0
            int r4 = r6.ordinal()
            r2 = r2[r4]
            if (r2 != r3) goto L55
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$Inactive r1 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.Inactive.INSTANCE
        L55:
            r2 = r5
            kotlinx.coroutines.flow.StateFlowImpl r2 = (kotlinx.coroutines.flow.StateFlowImpl) r2
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L42
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.resetAllCustomShortcuts(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
