package com.android.systemui.dreams.homecontrols.system;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.dreams.homecontrols.HomeControlsDreamService;
import com.android.systemui.dreams.homecontrols.system.domain.interactor.HomeControlsComponentInteractor;
import com.android.systemui.settings.UserContextProvider;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HomeControlsDreamStartable implements CoreStartable {
    private final CoroutineScope bgScope;
    private final ComponentName componentName;
    private final HomeControlsComponentInteractor homeControlsComponentInteractor;
    private final PackageManager systemPackageManager;
    private final UserContextProvider userContextProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.homecontrols.system.HomeControlsDreamStartable$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.dreams.homecontrols.system.HomeControlsDreamStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01871 implements FlowCollector {
            public /* synthetic */ HomeControlsDreamStartable this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.setEnableHomeControlPanel(((ComponentName) obj) != null);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomeControlsDreamStartable.this.new AnonymousClass1(continuation);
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
                StateFlow panelComponent = HomeControlsDreamStartable.this.homeControlsComponentInteractor.getPanelComponent();
                HomeControlsDreamStartable homeControlsDreamStartable = HomeControlsDreamStartable.this;
                C01871 c01871 = new C01871();
                c01871.this$0 = homeControlsDreamStartable;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (panelComponent.collect(c01871, this) == coroutine_suspended) {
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

    public HomeControlsDreamStartable(Context context, PackageManager packageManager, UserContextProvider userContextProvider, HomeControlsComponentInteractor homeControlsComponentInteractor, CoroutineScope coroutineScope) {
        this.systemPackageManager = packageManager;
        this.userContextProvider = userContextProvider;
        this.homeControlsComponentInteractor = homeControlsComponentInteractor;
        this.bgScope = coroutineScope;
        this.componentName = new ComponentName(context, (Class<?>) HomeControlsDreamService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEnableHomeControlPanel(boolean z) {
        this.userContextProvider.getUserContext().getPackageManager().setComponentEnabledSetting(this.componentName, z ? 1 : 2, 1);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
