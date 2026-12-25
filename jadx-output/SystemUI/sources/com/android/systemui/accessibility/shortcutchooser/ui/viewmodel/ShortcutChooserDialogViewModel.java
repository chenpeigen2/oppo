package com.android.systemui.accessibility.shortcutchooser.ui.viewmodel;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutChooserDialogViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private static final Companion Companion;
    private static final String TAG;
    private final MutableStateFlow _dialogRequest;
    private final MutableStateFlow _dialogType;
    private final MutableStateFlow _isEditButtonVisible;
    private final MutableStateFlow _warningDialogTarget;
    private final ReadOnlyProperty accessibilityButtonTargetComponent$delegate;
    private final Context applicationContext;
    private final StateFlow dialogRequest;
    private final StateFlow dialogType;
    private final ShortcutChooserDialogInteractor interactor;
    private final StateFlow isEditButtonVisible;
    private final KeyguardInteractor keyguardInteractor;
    private final StateFlow warningDialogTarget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DialogType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DialogType[] $VALUES;
        public static final DialogType EDIT_TARGETS;
        public static final DialogType NAV_BAR_CHOOSER;
        public static final DialogType NONE;
        public static final DialogType QUICK_ACCESS;
        public static final DialogType TOGGLE_TARGETS;
        public static final DialogType TUTORIAL;

        static {
            DialogType dialogType = new DialogType("NONE", 0);
            NONE = dialogType;
            DialogType dialogType2 = new DialogType("TUTORIAL", 1);
            TUTORIAL = dialogType2;
            DialogType dialogType3 = new DialogType("EDIT_TARGETS", 2);
            EDIT_TARGETS = dialogType3;
            DialogType dialogType4 = new DialogType("TOGGLE_TARGETS", 3);
            TOGGLE_TARGETS = dialogType4;
            DialogType dialogType5 = new DialogType("QUICK_ACCESS", 4);
            QUICK_ACCESS = dialogType5;
            DialogType dialogType6 = new DialogType("NAV_BAR_CHOOSER", 5);
            NAV_BAR_CHOOSER = dialogType6;
            DialogType[] dialogTypeArr = {dialogType, dialogType2, dialogType3, dialogType4, dialogType5, dialogType6};
            $VALUES = dialogTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dialogTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DialogType valueOf(String str) {
            return (DialogType) Enum.valueOf(DialogType.class, str);
        }

        public static DialogType[] values() {
            return (DialogType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ShortcutChooserDialogViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$1, reason: invalid class name */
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
            return ShortcutChooserDialogViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShortcutChooserDialogViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C00731 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ ShortcutChooserDialogViewModel this$0;

                public /* synthetic */ C00731(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            Object objAccess$onDialogRequest = ShortcutChooserDialogViewModel.access$onDialogRequest(this.this$0, (DialogRequestModel) obj, continuation);
                            if (objAccess$onDialogRequest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                        default:
                            Object objAccess$updateEditButtonVisibility = ShortcutChooserDialogViewModel.access$updateEditButtonVisibility(this.this$0, continuation);
                            if (objAccess$updateEditButtonVisibility != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShortcutChooserDialogViewModel shortcutChooserDialogViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shortcutChooserDialogViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    Flow dialogRequest = this.this$0.interactor.getDialogRequest();
                    ShortcutChooserDialogViewModel shortcutChooserDialogViewModel = this.this$0;
                    C00731 c00731 = new C00731(0);
                    c00731.this$0 = shortcutChooserDialogViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (dialogRequest.collect(c00731, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C00742 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShortcutChooserDialogViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00742(ShortcutChooserDialogViewModel shortcutChooserDialogViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shortcutChooserDialogViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00742(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00742) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow dialogType = this.this$0.getDialogType();
                    ShortcutChooserDialogViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1 shortcutChooserDialogViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1 = new ShortcutChooserDialogViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1();
                    shortcutChooserDialogViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = dialogType;
                    VarHandle.storeStoreFence();
                    ShortcutChooserDialogViewModel shortcutChooserDialogViewModel = this.this$0;
                    AnonymousClass1.C00731 c00731 = new AnonymousClass1.C00731(i2);
                    c00731.this$0 = shortcutChooserDialogViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (shortcutChooserDialogViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1.collect(c00731, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ShortcutChooserDialogViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(ShortcutChooserDialogViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00742(ShortcutChooserDialogViewModel.this, null), 7);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onEditTargetsDoneClick$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11881 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C11881(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutChooserDialogViewModel.this.onEditTargetsDoneClick(0, this);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ShortcutChooserDialogViewModel.class, "accessibilityButtonTargetComponent", "getAccessibilityButtonTargetComponent()Ljava/lang/String;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
        TAG = Reflection.getOrCreateKotlinClass(ShortcutChooserDialogViewModel.class).getSimpleName();
    }

    public ShortcutChooserDialogViewModel(Context context, ShortcutChooserDialogInteractor shortcutChooserDialogInteractor, KeyguardInteractor keyguardInteractor) {
        super(3, null, false);
        this.applicationContext = context;
        this.interactor = shortcutChooserDialogInteractor;
        this.keyguardInteractor = keyguardInteractor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new DialogRequestModel(0, -1));
        this._dialogRequest = MutableStateFlow;
        this.dialogRequest = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(DialogType.NONE);
        this._dialogType = MutableStateFlow2;
        this.dialogType = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._warningDialogTarget = MutableStateFlow3;
        this.warningDialogTarget = FlowKt.asStateFlow(MutableStateFlow3);
        this.accessibilityButtonTargetComponent$delegate = hydratedStateOf(shortcutChooserDialogInteractor.getAccessibilityButtonTargetComponent(), (Flow) null).provideDelegate(this, $$delegatedProperties[0]);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isEditButtonVisible = MutableStateFlow4;
        this.isEditButtonVisible = FlowKt.asStateFlow(MutableStateFlow4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r2, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$onDialogRequest(com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel r7, com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.access$onDialogRequest(com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel, com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$updateEditButtonVisibility(com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$updateEditButtonVisibility$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$updateEditButtonVisibility$1 r0 = (com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$updateEditButtonVisibility$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$updateEditButtonVisibility$1 r0 = new com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$updateEditButtonVisibility$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.flow.MutableStateFlow r0 = (kotlinx.coroutines.flow.MutableStateFlow) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.MutableStateFlow r6 = r5._isEditButtonVisible
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor r2 = r5.interactor
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r0 = r2.isCompletedFullUser(r0)
            if (r0 != r1) goto L49
            return r1
        L49:
            r4 = r0
            r0 = r6
            r6 = r4
        L4c:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L5d
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r5 = r5.keyguardInteractor
            boolean r5 = r5.isKeyguardCurrentlyShowing()
            if (r5 != 0) goto L5d
            goto L5e
        L5d:
            r3 = 0
        L5e:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r0.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.access$updateEditButtonVisibility(com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void allowUntrustedService(AccessibilityTargetModel accessibilityTargetModel) {
        enableShortcutForTarget(true, accessibilityTargetModel.getShortcutType(), accessibilityTargetModel.getTargetName());
    }

    public final void denyUntrustedService(AccessibilityTargetModel accessibilityTargetModel) {
        enableShortcutForTarget(false, accessibilityTargetModel.getShortcutType(), accessibilityTargetModel.getTargetName());
    }

    public final void dismissDialog() {
        this._dialogType.setValue(DialogType.NONE);
    }

    public final void dismissWarningDialog() {
        this._warningDialogTarget.setValue(null);
    }

    public final void enableShortcutForTarget(boolean z, int i, String str) {
        this.interactor.enableShortcutForTarget(z, i, str);
    }

    public final String getAccessibilityButtonTargetComponent() {
        return (String) this.accessibilityButtonTargetComponent$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final AccessibilityServiceInfo getAccessibilityServiceInfo(AccessibilityTargetModel accessibilityTargetModel) {
        return this.interactor.getAccessibilityServiceInfo(accessibilityTargetModel);
    }

    public final Flow getAllAccessibilityTargets(int i) {
        return this.interactor.getAllAccessibilityTargets(i);
    }

    public final Flow getAssignedAccessibilityTargets(int i) {
        return this.interactor.getAssignedAccessibilityTargets(i);
    }

    public final Context getDialogContextByDisplayId(int i) {
        return this.interactor.getDialogContextByDisplayId(i, this.applicationContext);
    }

    public final StateFlow getDialogRequest() {
        return this.dialogRequest;
    }

    public final StateFlow getDialogType() {
        return this.dialogType;
    }

    public final StateFlow getWarningDialogTarget() {
        return this.warningDialogTarget;
    }

    public final StateFlow isEditButtonVisible() {
        return this.isEditButtonVisible;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$1 r0 = (com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$1 r0 = new com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$1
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
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$2 r6 = new com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onEditTargetsDoneClick(int r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.C11881
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onEditTargetsDoneClick$1 r0 = (com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.C11881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onEditTargetsDoneClick$1 r0 = new com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$onEditTargetsDoneClick$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor r6 = r4.interactor
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.getAssignedAccessibilityTargetsCount(r5, r0)
            if (r6 != r1) goto L40
            return r1
        L40:
            java.lang.Number r6 = (java.lang.Number) r6
            int r5 = r6.intValue()
            r6 = 2
            if (r5 >= r6) goto L4d
            r4.dismissDialog()
            goto L54
        L4d:
            kotlinx.coroutines.flow.MutableStateFlow r4 = r4._dialogType
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel$DialogType r5 = com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.DialogType.TOGGLE_TARGETS
            r4.setValue(r5)
        L54:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel.onEditTargetsDoneClick(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object onNavBarTargetSelected(String str, Continuation continuation) {
        Object accessibilityButtonTargetComponent = this.interactor.setAccessibilityButtonTargetComponent(str, continuation);
        return accessibilityButtonTargetComponent == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? accessibilityButtonTargetComponent : Unit.INSTANCE;
    }

    public final void performAccessibilityShortcut(int i, int i2, String str) {
        this.interactor.performAccessibilityShortcut(i, i2, str);
    }

    public final Object setAccessibilityButtonTargetComponent(String str, Continuation continuation) {
        Object accessibilityButtonTargetComponent = this.interactor.setAccessibilityButtonTargetComponent(str, continuation);
        return accessibilityButtonTargetComponent == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? accessibilityButtonTargetComponent : Unit.INSTANCE;
    }

    public final void showEditDialog() {
        this._dialogType.setValue(DialogType.EDIT_TARGETS);
    }

    public final boolean showWarningDialogIfNeeded(AccessibilityTargetModel accessibilityTargetModel) {
        if (!this.interactor.isServiceWarningRequired(accessibilityTargetModel)) {
            return false;
        }
        this._warningDialogTarget.setValue(accessibilityTargetModel);
        return true;
    }
}
