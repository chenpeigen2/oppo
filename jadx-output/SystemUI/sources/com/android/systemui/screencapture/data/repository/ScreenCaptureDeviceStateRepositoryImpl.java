package com.android.systemui.screencapture.data.repository;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScreenCaptureDeviceStateRepositoryImpl implements ScreenCaptureDeviceStateRepository {
    private final StateFlow isLargeScreen;
    private final Resources resources;
    private final CoroutineScope scope;
    private final CoroutineDispatcher uiBackgroundDispatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.data.repository.ScreenCaptureDeviceStateRepositoryImpl$isLargeScreen$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ScreenCaptureDeviceStateRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Configuration configuration = ScreenCaptureDeviceStateRepositoryImpl.this.resources.getConfiguration();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(configuration, this) == coroutine_suspended) {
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

    public ScreenCaptureDeviceStateRepositoryImpl(Resources resources, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ConfigurationController configurationController) {
        this.resources = resources;
        this.scope = coroutineScope;
        this.uiBackgroundDispatcher = coroutineDispatcher;
        Flow flowOnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new AnonymousClass1(null));
        ScreenCaptureDeviceStateRepositoryImpl$special$$inlined$map$1 screenCaptureDeviceStateRepositoryImpl$special$$inlined$map$1 = new ScreenCaptureDeviceStateRepositoryImpl$special$$inlined$map$1();
        screenCaptureDeviceStateRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        screenCaptureDeviceStateRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isLargeScreen = FlowKt.stateIn(FlowKt.flowOn(screenCaptureDeviceStateRepositoryImpl$special$$inlined$map$1, coroutineDispatcher), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.valueOf(resources.getBoolean(R.bool.config_enableLargeScreenScreencapture)));
    }

    @Override // com.android.systemui.screencapture.data.repository.ScreenCaptureDeviceStateRepository
    public StateFlow isLargeScreen() {
        return this.isLargeScreen;
    }
}
