package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import android.app.ActivityManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.panels.domain.interactor.QSPreferencesInteractor;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditModeButtonViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final ActivityStarter activityStarter;
    private final DualShadeEducationInteractor dualShadeEducationInteractor;
    private final EditModeViewModel editModeViewModel;
    private final FalsingInteractor falsingInteractor;
    private final ReadOnlyProperty isEditButtonVisible$delegate;
    private final QSPreferencesInteractor qsPreferencesInteractor;
    public final boolean runningInTestHarness;
    private final ShadeModeInteractor shadeModeInteractor;
    private final MutableState showTooltip$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getTOOLTIP_APPEARANCE_DELAY_MS$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        EditModeButtonViewModel create(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ EditModeButtonViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EditModeButtonViewModel editModeButtonViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = editModeButtonViewModel;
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
                    EditModeButtonViewModel editModeButtonViewModel = this.this$0;
                    this.label = 1;
                    if (EditModeButtonViewModel.access$showTooltipsAsNeeded(editModeButtonViewModel, this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = EditModeButtonViewModel.this.new AnonymousClass2(continuation);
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
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(EditModeButtonViewModel.this, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel$onButtonClick$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ EditModeButtonViewModel this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.editModeViewModel.startEditing();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditModeButtonViewModel.class, "isEditButtonVisible", "isEditButtonVisible()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditModeButtonViewModel(EditModeViewModel editModeViewModel, FalsingInteractor falsingInteractor, ActivityStarter activityStarter, QSPreferencesInteractor qSPreferencesInteractor, SelectedUserInteractor selectedUserInteractor, DualShadeEducationInteractor dualShadeEducationInteractor, ShadeModeInteractor shadeModeInteractor, boolean z) {
        super(3, null, false);
        Object[] objArr = 0;
        this.editModeViewModel = editModeViewModel;
        this.falsingInteractor = falsingInteractor;
        this.activityStarter = activityStarter;
        this.qsPreferencesInteractor = qSPreferencesInteractor;
        this.dualShadeEducationInteractor = dualShadeEducationInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.runningInTestHarness = !z && ActivityManager.isRunningInUserTestHarness();
        StateFlow stateFlowIsCurrentUserHeadlessSystemUser = selectedUserInteractor.isCurrentUserHeadlessSystemUser();
        EditModeButtonViewModel$special$$inlined$map$1 editModeButtonViewModel$special$$inlined$map$1 = new EditModeButtonViewModel$special$$inlined$map$1(objArr == true ? 1 : 0);
        editModeButtonViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsCurrentUserHeadlessSystemUser;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        this.isEditButtonVisible$delegate = hydratedStateOf((Flow) editModeButtonViewModel$special$$inlined$map$1, (EditModeButtonViewModel$special$$inlined$map$1) bool).provideDelegate(this, $$delegatedProperties[0]);
        this.showTooltip$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
    }

    public static final Object access$repeatWhenTooltipStillNeedsToBeShown(EditModeButtonViewModel editModeButtonViewModel, Function1 function1, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(editModeButtonViewModel.qsPreferencesInteractor.getEditTooltipShown()), new EditModeButtonViewModel$repeatWhenTooltipStillNeedsToBeShown$2(function1, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$showTooltipsAsNeeded(EditModeButtonViewModel editModeButtonViewModel, Continuation continuation) {
        if (editModeButtonViewModel.runningInTestHarness) {
            return Unit.INSTANCE;
        }
        EditModeButtonViewModel$showTooltipsAsNeeded$2 editModeButtonViewModel$showTooltipsAsNeeded$2 = new EditModeButtonViewModel$showTooltipsAsNeeded$2(editModeButtonViewModel, null);
        StateFlow shadeMode = editModeButtonViewModel.shadeModeInteractor.getShadeMode();
        EditModeButtonViewModel$special$$inlined$map$1 editModeButtonViewModel$special$$inlined$map$1 = new EditModeButtonViewModel$special$$inlined$map$1(1);
        editModeButtonViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = shadeMode;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.transformLatest(FlowKt.distinctUntilChanged(editModeButtonViewModel$special$$inlined$map$1), new EditModeButtonViewModel$repeatWhenSpaceIsAvailable$$inlined$flatMapLatest$1(editModeButtonViewModel, null)), new EditModeButtonViewModel$repeatWhenSpaceIsAvailable$4(editModeButtonViewModel$showTooltipsAsNeeded$2, null), continuation);
        if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCollectLatest = Unit.INSTANCE;
        }
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowTooltip(boolean z) {
        this.showTooltip$delegate.setValue(Boolean.valueOf(z));
    }

    public final boolean getShowTooltip() {
        return ((Boolean) this.showTooltip$delegate.getValue()).booleanValue();
    }

    public final boolean isEditButtonVisible() {
        return ((Boolean) this.isEditButtonVisible$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onButtonClick() {
        if (this.falsingInteractor.isFalseTap(1)) {
            return;
        }
        ActivityStarter activityStarter = this.activityStarter;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        activityStarter.postQSRunnableDismissingKeyguard(anonymousClass1);
    }

    public final void onTooltipDisposed() {
        setShowTooltip(false);
        this.qsPreferencesInteractor.setEditTooltipShown(true);
    }
}
