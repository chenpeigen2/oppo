package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import android.hardware.input.InputGestureData;
import android.hardware.input.InputManager;
import android.hardware.input.InputSettings;
import android.util.Log;
import com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult;
import com.android.systemui.settings.UserTracker;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomInputGesturesRepository {
    private static final Companion Companion = new Companion();
    private static final String TAG = "CustomInputGesturesRepository";
    private final MutableStateFlow _customInputGesture;
    private final CoroutineContext bgCoroutineContext;
    private final Flow customInputGestures;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository$addCustomInputGesture$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ InputGestureData $inputGesture;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InputGestureData inputGestureData, Continuation continuation) {
            super(2, continuation);
            this.$inputGesture = inputGestureData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomInputGesturesRepository.this.new AnonymousClass2(this.$inputGesture, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int iAddCustomInputGesture = CustomInputGesturesRepository.this.getInputManager().addCustomInputGesture(this.$inputGesture);
            if (iAddCustomInputGesture == 1) {
                CustomInputGesturesRepository.this.refreshCustomInputGestures();
                return ShortcutCustomizationRequestResult.SUCCESS;
            }
            if (iAddCustomInputGesture != 2 && iAddCustomInputGesture != 4) {
                Log.w(CustomInputGesturesRepository.TAG, "Attempted to add inputGesture: " + this.$inputGesture + " but ran into an error with code: " + iAddCustomInputGesture);
                return ShortcutCustomizationRequestResult.ERROR_OTHER;
            }
            return ShortcutCustomizationRequestResult.ERROR_RESERVED_COMBINATION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository$deleteCustomInputGesture$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13652 extends SuspendLambda implements Function2 {
        final /* synthetic */ InputGestureData $inputGesture;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13652(InputGestureData inputGestureData, Continuation continuation) {
            super(2, continuation);
            this.$inputGesture = inputGestureData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomInputGesturesRepository.this.new C13652(this.$inputGesture, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13652) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int iRemoveCustomInputGesture = CustomInputGesturesRepository.this.getInputManager().removeCustomInputGesture(this.$inputGesture);
            if (iRemoveCustomInputGesture == 1) {
                CustomInputGesturesRepository.this.refreshCustomInputGestures();
                return ShortcutCustomizationRequestResult.SUCCESS;
            }
            Log.w(CustomInputGesturesRepository.TAG, "Attempted to delete inputGesture: " + this.$inputGesture + " but ran into an error with code: " + iRemoveCustomInputGesture);
            return ShortcutCustomizationRequestResult.ERROR_OTHER;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository$getInputGestureByTrigger$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13662 extends SuspendLambda implements Function2 {
        final /* synthetic */ InputGestureData.Trigger $trigger;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13662(InputGestureData.Trigger trigger, Continuation continuation) {
            super(2, continuation);
            this.$trigger = trigger;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomInputGesturesRepository.this.new C13662(this.$trigger, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13662) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return CustomInputGesturesRepository.this.getInputManager().getInputGesture(this.$trigger);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository$resetAllCustomInputGestures$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13672 extends SuspendLambda implements Function2 {
        int label;

        public C13672(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomInputGesturesRepository.this.new C13672(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13672) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                CustomInputGesturesRepository.this.getInputManager().removeAllCustomInputGestures(InputGestureData.Filter.KEY);
                CustomInputGesturesRepository.this.setCustomInputGestures(CollectionsKt__CollectionsKt.emptyList());
                return ShortcutCustomizationRequestResult.SUCCESS;
            } catch (Exception e) {
                Log.w(CustomInputGesturesRepository.TAG, "Attempted to remove all custom shortcut but ran into a remote error: " + e);
                return ShortcutCustomizationRequestResult.ERROR_OTHER;
            }
        }
    }

    public CustomInputGesturesRepository(UserTracker userTracker, CoroutineContext coroutineContext) {
        this.userTracker = userTracker;
        this.bgCoroutineContext = coroutineContext;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._customInputGesture = MutableStateFlow;
        this.customInputGestures = FlowKt.onStart(MutableStateFlow, new CustomInputGesturesRepository$customInputGestures$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputManager getInputManager() {
        return (InputManager) getUserContext().getSystemService("input");
    }

    private final Context getUserContext() {
        UserTracker userTracker = this.userTracker;
        return userTracker.createCurrentUserContext(userTracker.getUserContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCustomInputGestures(List<InputGestureData> list) {
        this._customInputGesture.setValue(list);
    }

    public final Object addCustomInputGesture(InputGestureData inputGestureData, Continuation continuation) {
        return BuildersKt.withContext(this.bgCoroutineContext, new AnonymousClass2(inputGestureData, null), continuation);
    }

    public final Object deleteCustomInputGesture(InputGestureData inputGestureData, Continuation continuation) {
        return BuildersKt.withContext(this.bgCoroutineContext, new C13652(inputGestureData, null), continuation);
    }

    public final Flow getCustomInputGestures() {
        return this.customInputGestures;
    }

    public final Object getInputGestureByTrigger(InputGestureData.Trigger trigger, Continuation continuation) {
        return BuildersKt.withContext(this.bgCoroutineContext, new C13662(trigger, null), continuation);
    }

    public final void refreshCustomInputGestures() {
        setCustomInputGestures(retrieveCustomInputGestures());
    }

    public final Object resetAllCustomInputGestures(Continuation continuation) {
        return BuildersKt.withContext(this.bgCoroutineContext, new C13672(null), continuation);
    }

    public final List<InputGestureData> retrieveCustomInputGestures() {
        if (!InputSettings.isCustomizableInputGesturesFeatureFlagEnabled()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<InputGestureData> customInputGestures = getInputManager().getCustomInputGestures(InputGestureData.Filter.KEY);
        customInputGestures.getClass();
        return customInputGestures;
    }
}
