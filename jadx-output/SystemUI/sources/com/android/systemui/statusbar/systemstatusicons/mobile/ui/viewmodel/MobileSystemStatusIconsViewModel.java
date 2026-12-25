package com.android.systemui.statusbar.systemstatusicons.mobile.ui.viewmodel;

import android.content.Context;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileSystemStatusIconsViewModel extends ExclusiveActivatable implements SystemStatusIconViewModel.MobileIcons {
    private final Lazy mobileIcons$delegate;
    private final String slotName;
    private final Lazy stackedMobileIconViewModel$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        MobileSystemStatusIconsViewModel create(Context context);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.systemstatusicons.mobile.ui.viewmodel.MobileSystemStatusIconsViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.mobile.ui.viewmodel.MobileSystemStatusIconsViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ MobileSystemStatusIconsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MobileSystemStatusIconsViewModel mobileSystemStatusIconsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = mobileSystemStatusIconsViewModel;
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
                    MobileIconsState mobileIcons = this.this$0.getMobileIcons();
                    this.label = 1;
                    if (mobileIcons.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.systemstatusicons.mobile.ui.viewmodel.MobileSystemStatusIconsViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C05762 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ MobileSystemStatusIconsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05762(MobileSystemStatusIconsViewModel mobileSystemStatusIconsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = mobileSystemStatusIconsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05762(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05762) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StackedMobileIconViewModel stackedMobileIconViewModel = this.this$0.getStackedMobileIconViewModel();
                    this.label = 1;
                    if (stackedMobileIconViewModel.activate(this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = MobileSystemStatusIconsViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(MobileSystemStatusIconsViewModel.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C05762(MobileSystemStatusIconsViewModel.this, null), 3);
        }
    }

    public MobileSystemStatusIconsViewModel(Context context, MobileIconsState.Factory factory, StackedMobileIconViewModel.Factory factory2) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(17042152);
        MobileSystemStatusIconsViewModel$$ExternalSyntheticLambda0 mobileSystemStatusIconsViewModel$$ExternalSyntheticLambda0 = new MobileSystemStatusIconsViewModel$$ExternalSyntheticLambda0(0);
        mobileSystemStatusIconsViewModel$$ExternalSyntheticLambda0.f$0 = factory2;
        VarHandle.storeStoreFence();
        this.stackedMobileIconViewModel$delegate = LazyKt__LazyJVMKt.lazy(mobileSystemStatusIconsViewModel$$ExternalSyntheticLambda0);
        MobileSystemStatusIconsViewModel$$ExternalSyntheticLambda0 mobileSystemStatusIconsViewModel$$ExternalSyntheticLambda02 = new MobileSystemStatusIconsViewModel$$ExternalSyntheticLambda0(1);
        mobileSystemStatusIconsViewModel$$ExternalSyntheticLambda02.f$0 = factory;
        VarHandle.storeStoreFence();
        this.mobileIcons$delegate = LazyKt__LazyJVMKt.lazy(mobileSystemStatusIconsViewModel$$ExternalSyntheticLambda02);
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.MobileIcons
    public MobileIconsState getMobileIcons() {
        return (MobileIconsState) this.mobileIcons$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.MobileIcons, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.MobileIcons
    public StackedMobileIconViewModel getStackedMobileIconViewModel() {
        return (StackedMobileIconViewModel) this.stackedMobileIconViewModel$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.MobileIcons, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return !getMobileIcons().getMobileSubViewModels().isEmpty();
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
