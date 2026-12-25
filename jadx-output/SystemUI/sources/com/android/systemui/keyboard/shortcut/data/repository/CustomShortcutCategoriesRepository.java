package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.AppLaunchData;
import android.hardware.input.InputGestureData;
import android.hardware.input.InputManager;
import android.util.Log;
import com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult;
import com.android.systemui.keyboard.shortcut.shared.model.KeyCombination;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomShortcutCategoriesRepository implements ShortcutCategoriesRepository {
    private static final Companion Companion = new Companion();
    private static final String TAG = "CustomShortcutCategoriesRepository";
    private final MutableStateFlow _selectedKeyCombination;
    private final MutableStateFlow _shortcutBeingCustomized;
    private final AppLaunchDataRepository appLaunchDataRepository;
    private final CoroutineScope backgroundScope;
    private final Flow categories;
    private final CustomInputGesturesRepository customInputGesturesRepository;
    private final ShortcutHelperInputDeviceRepository inputDeviceRepository;
    private final InputGestureDataAdapter inputGestureDataAdapter;
    private final InputManager inputManager;
    private final StateFlow pressedKeys;
    private final ShortcutCategoriesUtils shortcutCategoriesUtils;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository$isSelectedKeyCombinationAvailable$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomShortcutCategoriesRepository.this.isSelectedKeyCombinationAvailable(this);
        }
    }

    public CustomShortcutCategoriesRepository(ShortcutHelperInputDeviceRepository shortcutHelperInputDeviceRepository, CoroutineScope coroutineScope, ShortcutCategoriesUtils shortcutCategoriesUtils, InputGestureDataAdapter inputGestureDataAdapter, CustomInputGesturesRepository customInputGesturesRepository, InputManager inputManager, AppLaunchDataRepository appLaunchDataRepository) {
        this.inputDeviceRepository = shortcutHelperInputDeviceRepository;
        this.backgroundScope = coroutineScope;
        this.shortcutCategoriesUtils = shortcutCategoriesUtils;
        this.inputGestureDataAdapter = inputGestureDataAdapter;
        this.customInputGesturesRepository = customInputGesturesRepository;
        this.inputManager = inputManager;
        this.appLaunchDataRepository = appLaunchDataRepository;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._selectedKeyCombination = MutableStateFlow;
        this._shortcutBeingCustomized = StateFlowKt.MutableStateFlow(null);
        Flow flowFlowCombine = FlowKt.flowCombine(MutableStateFlow, shortcutHelperInputDeviceRepository.getActiveInputDevice(), new CustomShortcutCategoriesRepository$pressedKeys$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.pressedKeys = FlowKt.stateIn(flowFlowCombine, coroutineScope, companion.getLazily(), CollectionsKt__CollectionsKt.emptyList());
        this.categories = FlowKt.stateIn(FlowKt.combine(shortcutHelperInputDeviceRepository.getActiveInputDevice(), customInputGesturesRepository.getCustomInputGestures(), new CustomShortcutCategoriesRepository$categories$1(this, null)), coroutineScope, companion.getLazily(), CollectionsKt__CollectionsKt.emptyList());
    }

    private final Integer getKeyGestureTypeForShortcutBeingCustomized() {
        ShortcutCustomizationRequestInfo shortcutBeingCustomized = getShortcutBeingCustomized();
        ShortcutCustomizationRequestInfo.SingleShortcutCustomization singleShortcutCustomization = shortcutBeingCustomized instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization ? (ShortcutCustomizationRequestInfo.SingleShortcutCustomization) shortcutBeingCustomized : null;
        if (singleShortcutCustomization != null) {
            return this.inputGestureDataAdapter.getKeyGestureTypeForShortcut(singleShortcutCustomization.getLabel(), singleShortcutCustomization.getCategoryType());
        }
        Log.w(TAG, "Requested key gesture type from label but shortcut being customized is null");
        return null;
    }

    public final InputGestureData buildInputGestureDataForShortcutBeingCustomized() {
        try {
            InputGestureData.Builder builder = new InputGestureData.Builder();
            Integer keyGestureTypeForShortcutBeingCustomized = getKeyGestureTypeForShortcutBeingCustomized();
            if (keyGestureTypeForShortcutBeingCustomized == null) {
                Log.w(TAG, "Could not find KeyGestureType for shortcut " + this._shortcutBeingCustomized.getValue());
            } else {
                builder = builder.setKeyGestureType(keyGestureTypeForShortcutBeingCustomized.intValue());
            }
            InputGestureData.Builder trigger = builder.setTrigger(buildTriggerFromSelectedKeyCombination());
            Object value = this._shortcutBeingCustomized.getValue();
            ShortcutCustomizationRequestInfo.SingleShortcutCustomization singleShortcutCustomization = value instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization ? (ShortcutCustomizationRequestInfo.SingleShortcutCustomization) value : null;
            if (singleShortcutCustomization != null && Intrinsics.areEqual(singleShortcutCustomization.getCategoryType(), ShortcutCategoryType.AppCategories.INSTANCE)) {
                ShortcutCommand defaultShortcutCommand = singleShortcutCustomization.getDefaultShortcutCommand();
                AppLaunchData appLaunchDataCreateLaunchDataForComponent = defaultShortcutCommand == null ? AppLaunchData.createLaunchDataForComponent(singleShortcutCustomization.getPackageName(), singleShortcutCustomization.getClassName()) : this.appLaunchDataRepository.getAppLaunchDataForShortcutWithCommand(defaultShortcutCommand);
                if (appLaunchDataCreateLaunchDataForComponent != null) {
                    trigger = trigger.setAppLaunchData(appLaunchDataCreateLaunchDataForComponent);
                }
            }
            return trigger.build();
        } catch (IllegalArgumentException e) {
            Log.w(TAG, "could not add custom shortcut: " + e);
            return null;
        }
    }

    public final InputGestureData.Trigger buildTriggerFromSelectedKeyCombination() {
        KeyCombination keyCombination = (KeyCombination) this._selectedKeyCombination.getValue();
        if ((keyCombination != null ? keyCombination.getKeyCode() : null) == null) {
            Log.w(TAG, "User requested to set shortcut but selected key combination is " + keyCombination);
            return null;
        }
        int iIntValue = keyCombination.getKeyCode().intValue();
        ShortcutCategoriesUtils shortcutCategoriesUtils = this.shortcutCategoriesUtils;
        int modifiers = keyCombination.getModifiers();
        shortcutCategoriesUtils.getClass();
        return InputGestureData.createKeyTrigger(iIntValue, ShortcutCategoriesUtils.removeUnsupportedModifiers(modifiers));
    }

    public final Object confirmAndSetShortcutCurrentlyBeingCustomized(Continuation continuation) {
        InputGestureData inputGestureDataBuildInputGestureDataForShortcutBeingCustomized = buildInputGestureDataForShortcutBeingCustomized();
        return inputGestureDataBuildInputGestureDataForShortcutBeingCustomized == null ? ShortcutCustomizationRequestResult.ERROR_OTHER : this.customInputGesturesRepository.addCustomInputGesture(inputGestureDataBuildInputGestureDataForShortcutBeingCustomized, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[LOOP:1: B:19:0x005f->B:58:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation r15) {
        /*
            r14 = this;
            java.lang.Integer r0 = r14.getKeyGestureTypeForShortcutBeingCustomized()
            com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository r1 = r14.customInputGesturesRepository
            java.util.List r1 = r1.retrieveCustomInputGestures()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L37
            java.lang.Object r3 = r1.next()
            r4 = r3
            android.hardware.input.InputGestureData r4 = (android.hardware.input.InputGestureData) r4
            android.hardware.input.InputGestureData$Action r4 = r4.getAction()
            int r4 = r4.keyGestureType()
            if (r0 != 0) goto L2d
            goto L15
        L2d:
            int r5 = r0.intValue()
            if (r4 != r5) goto L15
            r2.add(r3)
            goto L15
        L37:
            if (r0 != 0) goto L3b
            goto Le0
        L3b:
            int r0 = r0.intValue()
            r1 = 51
            if (r0 != r1) goto Le0
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo r0 = r14.getShortcutBeingCustomized()
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo$SingleShortcutCustomization$Delete r0 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete) r0
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand r1 = r0.getCustomShortcutCommand()
            r3 = 0
            if (r1 != 0) goto L59
            java.lang.String r0 = "CustomShortcutCategoriesRepository"
            java.lang.String r1 = "Requested to delete custom shortcut but customShortcutCommand was null"
            android.util.Log.w(r0, r1)
            goto Le7
        L59:
            int r1 = r2.size()
            r4 = 0
            r5 = r4
        L5f:
            if (r5 >= r1) goto Ldd
            java.lang.Object r6 = r2.get(r5)
            int r5 = r5 + 1
            r7 = r6
            android.hardware.input.InputGestureData r7 = (android.hardware.input.InputGestureData) r7
            android.hardware.input.InputGestureData$Trigger r7 = r7.getTrigger()
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand r8 = r0.getCustomShortcutCommand()
            java.util.List r8 = r8.getKeys()
            boolean r9 = r7 instanceof android.hardware.input.InputGestureData.KeyTrigger
            if (r9 == 0) goto L88
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperInputDeviceRepository r9 = r14.inputDeviceRepository
            kotlinx.coroutines.flow.StateFlow r9 = r9.getActiveInputDevice()
            java.lang.Object r9 = r9.getValue()
            android.view.InputDevice r9 = (android.view.InputDevice) r9
            if (r9 != 0) goto L8a
        L88:
            r7 = r3
            goto Lc4
        L8a:
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesUtils r10 = r14.shortcutCategoriesUtils
            int r11 = r9.getId()
            android.hardware.input.InputManager r12 = r14.inputManager
            android.hardware.input.KeyGlyphMap r11 = r12.getKeyGlyphMap(r11)
            android.hardware.input.InputGestureData$KeyTrigger r7 = (android.hardware.input.InputGestureData.KeyTrigger) r7
            int r12 = r7.getModifierState()
            java.util.List r10 = r10.toShortcutModifierKeys(r12, r11)
            if (r10 != 0) goto La3
            goto L88
        La3:
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesUtils r11 = r14.shortcutCategoriesUtils
            int r12 = r9.getId()
            android.hardware.input.InputManager r13 = r14.inputManager
            android.hardware.input.KeyGlyphMap r12 = r13.getKeyGlyphMap(r12)
            android.view.KeyCharacterMap r9 = r9.getKeyCharacterMap()
            int r7 = r7.getKeycode()
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey r7 = r11.toShortcutKey(r12, r9, r7, r4)
            if (r7 != 0) goto Lbe
            goto L88
        Lbe:
            java.util.Collection r10 = (java.util.Collection) r10
            java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.plus(r10, r7)
        Lc4:
            if (r7 == 0) goto Ld1
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r7 = r7.containsAll(r8)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto Ld2
        Ld1:
            r7 = r3
        Ld2:
            if (r7 == 0) goto Ld9
            boolean r7 = r7.booleanValue()
            goto Lda
        Ld9:
            r7 = r4
        Lda:
            if (r7 == 0) goto L5f
            r3 = r6
        Ldd:
            android.hardware.input.InputGestureData r3 = (android.hardware.input.InputGestureData) r3
            goto Le7
        Le0:
            java.lang.Object r0 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r2)
            r3 = r0
            android.hardware.input.InputGestureData r3 = (android.hardware.input.InputGestureData) r3
        Le7:
            if (r3 != 0) goto Lec
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r14 = com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult.ERROR_OTHER
            return r14
        Lec:
            com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository r14 = r14.customInputGesturesRepository
            java.lang.Object r14 = r14.deleteCustomInputGesture(r3, r15)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository.deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesRepository
    public Flow getCategories() {
        return this.categories;
    }

    public final StateFlow getPressedKeys() {
        return this.pressedKeys;
    }

    public final ShortcutCustomizationRequestInfo getShortcutBeingCustomized() {
        return (ShortcutCustomizationRequestInfo) this._shortcutBeingCustomized.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isSelectedKeyCombinationAvailable(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository$isSelectedKeyCombinationAvailable$1 r0 = (com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository$isSelectedKeyCombinationAvailable$1 r0 = new com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository$isSelectedKeyCombinationAvailable$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.L$0
            android.hardware.input.InputGestureData$Trigger r5 = (android.hardware.input.InputGestureData.Trigger) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L54
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            android.hardware.input.InputGestureData$Trigger r6 = r5.buildTriggerFromSelectedKeyCombination()
            if (r6 != 0) goto L43
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r5
        L43:
            com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository r5 = r5.customInputGesturesRepository
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r6 = r5.getInputGestureByTrigger(r6, r0)
            if (r6 != r1) goto L54
            return r1
        L54:
            if (r6 != 0) goto L57
            r3 = r4
        L57:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository.isSelectedKeyCombinationAvailable(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onCustomizationRequested(ShortcutCustomizationRequestInfo shortcutCustomizationRequestInfo) {
        this._shortcutBeingCustomized.setValue(shortcutCustomizationRequestInfo);
    }

    public final Object resetAllCustomShortcuts(Continuation continuation) {
        return this.customInputGesturesRepository.resetAllCustomInputGestures(continuation);
    }

    public final void updateUserKeyCombination(KeyCombination keyCombination) {
        this._selectedKeyCombination.setValue(keyCombination);
    }
}
