package com.android.systemui.desktop.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DesktopInteractor {
    private final StateFlow isDesktopForFalsingPurposes;
    private final Resources resources;
    private final CoroutineScope scope;
    private final StateFlow useDesktopStatusBar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.desktop.domain.interactor.DesktopInteractor$isDesktopForFalsingPurposes$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DesktopInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(DesktopInteractor.this.resources.getBoolean(R.bool.config_isDesktopForFalsingPurposes));
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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

    public DesktopInteractor(Resources resources, CoroutineScope coroutineScope, ConfigurationController configurationController) {
        this.resources = resources;
        this.scope = coroutineScope;
        Flow onConfigChanged = ConfigurationControllerExtKt.getOnConfigChanged(configurationController);
        DesktopInteractor$special$$inlined$map$1 desktopInteractor$special$$inlined$map$1 = new DesktopInteractor$special$$inlined$map$1(0);
        desktopInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = onConfigChanged;
        desktopInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(desktopInteractor$special$$inlined$map$1, new AnonymousClass2(null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isDesktopForFalsingPurposes = FlowKt.stateIn(flowOnStart, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(resources.getBoolean(R.bool.config_isDesktopForFalsingPurposes)));
        Flow onConfigChanged2 = ConfigurationControllerExtKt.getOnConfigChanged(configurationController);
        DesktopInteractor$special$$inlined$map$1 desktopInteractor$special$$inlined$map$12 = new DesktopInteractor$special$$inlined$map$1(1);
        desktopInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = onConfigChanged2;
        desktopInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.useDesktopStatusBar = FlowKt.stateIn(FlowKt.onStart(desktopInteractor$special$$inlined$map$12, new DesktopInteractor$useDesktopStatusBar$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(resources.getBoolean(R.bool.config_useDesktopStatusBar)));
    }

    public final StateFlow getUseDesktopStatusBar() {
        return this.useDesktopStatusBar;
    }

    public final StateFlow isDesktopForFalsingPurposes() {
        return this.isDesktopForFalsingPurposes;
    }
}
