package com.android.systemui.keyboard.shortcut.domain.interactor;

import com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperCustomizationModeRepository;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import com.android.systemui.keyboard.shortcut.shared.model.AppShortcutCustomizationState;
import com.android.systemui.keyboard.shortcut.shared.model.AppShortcutInfo;
import com.android.systemui.keyboard.shortcut.shared.model.KeyCombination;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutCustomizationInteractor {
    private final CustomShortcutCategoriesRepository customShortcutRepository;
    private final ShortcutHelperCustomizationModeRepository customizationModeRepository;
    private final StateFlow pressedKeys;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$confirmAndSetShortcutCurrentlyBeingCustomized$1, reason: invalid class name */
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
            return ShortcutCustomizationInteractor.this.confirmAndSetShortcutCurrentlyBeingCustomized(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$deleteShortcutCurrentlyBeingCustomized$1, reason: invalid class name and case insensitive filesystem */
    final class C13691 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C13691(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutCustomizationInteractor.this.deleteShortcutCurrentlyBeingCustomized(this);
        }
    }

    public ShortcutCustomizationInteractor(CustomShortcutCategoriesRepository customShortcutCategoriesRepository, ShortcutHelperCustomizationModeRepository shortcutHelperCustomizationModeRepository) {
        this.customShortcutRepository = customShortcutCategoriesRepository;
        this.customizationModeRepository = shortcutHelperCustomizationModeRepository;
        this.pressedKeys = customShortcutCategoriesRepository.getPressedKeys();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object confirmAndSetShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$confirmAndSetShortcutCurrentlyBeingCustomized$1 r0 = (com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$confirmAndSetShortcutCurrentlyBeingCustomized$1 r0 = new com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$confirmAndSetShortcutCurrentlyBeingCustomized$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository r5 = r4.customShortcutRepository
            r0.label = r3
            java.lang.Object r5 = r5.confirmAndSetShortcutCurrentlyBeingCustomized(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            r0 = r5
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r0 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r0
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r1 = com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult.SUCCESS
            if (r0 != r1) goto L48
            r4.updateAppShortcutsModifiedInCurrentCustomizationSession()
        L48:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.confirmAndSetShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.C13691
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$deleteShortcutCurrentlyBeingCustomized$1 r0 = (com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.C13691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$deleteShortcutCurrentlyBeingCustomized$1 r0 = new com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$deleteShortcutCurrentlyBeingCustomized$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository r5 = r4.customShortcutRepository
            r0.label = r3
            java.lang.Object r5 = r5.deleteShortcutCurrentlyBeingCustomized(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            r0 = r5
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r0 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r0
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r1 = com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult.SUCCESS
            if (r0 != r1) goto L48
            r4.updateAppShortcutsModifiedInCurrentCustomizationSession()
        L48:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ShortcutKey.Icon.ResIdIcon getDefaultCustomShortcutModifierKey() {
        return new ShortcutKey.Icon.ResIdIcon(ShortcutHelperKeys.INSTANCE.getMetaModifierIconResId());
    }

    public final StateFlow getPressedKeys() {
        return this.pressedKeys;
    }

    public final Object isSelectedKeyCombinationAvailable(Continuation continuation) {
        return this.customShortcutRepository.isSelectedKeyCombinationAvailable(continuation);
    }

    public final void onCustomizationRequested(ShortcutCustomizationRequestInfo shortcutCustomizationRequestInfo) {
        this.customShortcutRepository.onCustomizationRequested(shortcutCustomizationRequestInfo);
    }

    public final Object resetAllCustomShortcuts(Continuation continuation) {
        return this.customShortcutRepository.resetAllCustomShortcuts(continuation);
    }

    public final void updateAppShortcutsModifiedInCurrentCustomizationSession() {
        AppShortcutCustomizationState appShortcutCustomizationState;
        ShortcutCustomizationRequestInfo.SingleShortcutCustomization singleShortcutCustomization = (ShortcutCustomizationRequestInfo.SingleShortcutCustomization) this.customShortcutRepository.getShortcutBeingCustomized();
        if (Intrinsics.areEqual(singleShortcutCustomization.getCategoryType(), ShortcutCategoryType.AppCategories.INSTANCE)) {
            ShortcutHelperCustomizationModeRepository shortcutHelperCustomizationModeRepository = this.customizationModeRepository;
            AppShortcutInfo appShortcutInfo = new AppShortcutInfo(singleShortcutCustomization.getLabel(), singleShortcutCustomization.getPackageName(), singleShortcutCustomization.getClassName());
            if (singleShortcutCustomization instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) {
                appShortcutCustomizationState = AppShortcutCustomizationState.NOT_CUSTOMIZED;
            } else {
                if (!(singleShortcutCustomization instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                appShortcutCustomizationState = AppShortcutCustomizationState.CUSTOMIZED;
            }
            shortcutHelperCustomizationModeRepository.updateAppShortcutPreCustomizationState(appShortcutInfo, appShortcutCustomizationState);
        }
    }

    public final void updateUserSelectedKeyCombination(KeyCombination keyCombination) {
        this.customShortcutRepository.updateUserKeyCombination(keyCombination);
    }
}
