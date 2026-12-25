package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AutoAddableSetting implements AutoAddable {
    private final AutoAddTracking.IfNotAdded autoAddTracking;
    private final CoroutineDispatcher bgDispatcher;
    private final String description;
    private final SecureSettings secureSettings;
    private final String setting;
    private final TileSpec spec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AutoAddableSetting create(String str, TileSpec tileSpec);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.AutoAddableSetting$autoAddSignal$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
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
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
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

    public AutoAddableSetting(SecureSettings secureSettings, CoroutineDispatcher coroutineDispatcher, String str, TileSpec tileSpec) {
        this.secureSettings = secureSettings;
        this.bgDispatcher = coroutineDispatcher;
        this.setting = str;
        this.spec = tileSpec;
        this.autoAddTracking = new AutoAddTracking.IfNotAdded(tileSpec);
        this.description = "AutoAddableSetting: " + str + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + tileSpec + " (" + getAutoAddTracking() + ")";
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public Flow autoAddSignal(int i) {
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.secureSettings, i, this.setting), new AnonymousClass1(2, null));
        AutoAddableSetting$autoAddSignal$$inlined$map$1 autoAddableSetting$autoAddSignal$$inlined$map$1 = new AutoAddableSetting$autoAddSignal$$inlined$map$1();
        autoAddableSetting$autoAddSignal$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        autoAddableSetting$autoAddSignal$$inlined$map$1.this$0 = this;
        autoAddableSetting$autoAddSignal$$inlined$map$1.$userId$inlined = i;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(autoAddableSetting$autoAddSignal$$inlined$map$1);
        AutoAddableSetting$autoAddSignal$$inlined$filter$1 autoAddableSetting$autoAddSignal$$inlined$filter$1 = new AutoAddableSetting$autoAddSignal$$inlined$filter$1();
        autoAddableSetting$autoAddSignal$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        AutoAddableSetting$autoAddSignal$$inlined$map$2 autoAddableSetting$autoAddSignal$$inlined$map$2 = new AutoAddableSetting$autoAddSignal$$inlined$map$2();
        autoAddableSetting$autoAddSignal$$inlined$map$2.$this_unsafeTransform$inlined = autoAddableSetting$autoAddSignal$$inlined$filter$1;
        autoAddableSetting$autoAddSignal$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(autoAddableSetting$autoAddSignal$$inlined$map$2, this.bgDispatcher);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AutoAddableSetting)) {
            return false;
        }
        AutoAddableSetting autoAddableSetting = (AutoAddableSetting) obj;
        return Intrinsics.areEqual(this.spec, autoAddableSetting.spec) && Intrinsics.areEqual(this.setting, autoAddableSetting.setting);
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public String getDescription() {
        return this.description;
    }

    public final int hashCode() {
        return Objects.hash(this.spec, this.setting);
    }

    public String toString() {
        return getDescription();
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public AutoAddTracking.IfNotAdded getAutoAddTracking() {
        return this.autoAddTracking;
    }
}
