package com.oplus.systemui.qs.pipeline.data.event;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository;
import com.oplus.systemui.qs.pipeline.data.model.TileModifyEvent;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AlexaTileAutoAddEvent implements TileModifyEvent {
    private static final String ALEXA_TILE_DATA_KEY = "alexa_data_key";
    private static final String ALEXA_TILE_PACKAGE = "com.amazon.dee.app";
    private static final String ALEXA_TILE_SP_KEY = "custom_alexa_key";
    public static final Companion Companion = new Companion();
    private static final String TAG = "AlexaTileAutoAddEvent";
    private final CoroutineContext bgCoroutineContext;
    private final InstalledTilesComponentRepository installedTilesComponents;
    private final Lazy sharedPreferences$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = AlexaTileAutoAddEvent.this.new AnonymousClass3((Continuation) obj3);
            anonymousClass3.L$0 = (Pair) obj;
            anonymousClass3.L$1 = (ComponentName) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            ComponentName componentName = (ComponentName) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            if (zBooleanValue && componentName == null) {
                LogUtil.i$default(LogUtil.TAG_QS, AlexaTileAutoAddEvent.TAG, "modifyTilesSignal: mark as not added", null, 8);
                AlexaTileAutoAddEvent.this.setAlexaTileAdded(false);
                return TuplesKt.to(Boxing.boxBoolean(false), null);
            }
            if (zBooleanValue || componentName == null) {
                return TuplesKt.to(Boxing.boxBoolean(zBooleanValue), null);
            }
            LogUtil.i$default(LogUtil.TAG_QS, AlexaTileAutoAddEvent.TAG, "modifyTilesSignal: add " + componentName, null, 8);
            AlexaTileAutoAddEvent.this.setAlexaTileAdded(true);
            return TuplesKt.to(Boxing.boxBoolean(true), componentName);
        }
    }

    public AlexaTileAutoAddEvent(Context context, CoroutineContext coroutineContext, InstalledTilesComponentRepository installedTilesComponentRepository) {
        this.bgCoroutineContext = coroutineContext;
        this.installedTilesComponents = installedTilesComponentRepository;
        AlexaTileAutoAddEvent$$ExternalSyntheticLambda0 alexaTileAutoAddEvent$$ExternalSyntheticLambda0 = new AlexaTileAutoAddEvent$$ExternalSyntheticLambda0();
        alexaTileAutoAddEvent$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.sharedPreferences$delegate = LazyKt__LazyJVMKt.lazy(alexaTileAutoAddEvent$$ExternalSyntheticLambda0);
    }

    private final SharedPreferences getSharedPreferences() {
        return (SharedPreferences) this.sharedPreferences$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlexaTileAdded(boolean z) {
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putBoolean(ALEXA_TILE_DATA_KEY, z);
        editorEdit.commit();
    }

    @Override // com.oplus.systemui.qs.pipeline.data.model.TileModifyEvent
    public Flow modifyTilesSignal(int i) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.sIsAlexaSupport) {
            return FlowKt.emptyFlow();
        }
        Flow installedTilesComponents = this.installedTilesComponents.getInstalledTilesComponents(i);
        AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1 alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1 = new AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1(0);
        alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1.$this_unsafeTransform$inlined = installedTilesComponents;
        VarHandle.storeStoreFence();
        AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1 alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1 = new AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1(0);
        alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1.$this_unsafeTransform$inlined = alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1;
        VarHandle.storeStoreFence();
        Flow flowScan = FlowKt.scan(FlowKt.distinctUntilChanged(alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1), TuplesKt.to(Boolean.valueOf(getSharedPreferences().getBoolean(ALEXA_TILE_DATA_KEY, false)), null), new AnonymousClass3(null));
        AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1 alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$12 = new AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1(1);
        alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$12.$this_unsafeTransform$inlined = flowScan;
        VarHandle.storeStoreFence();
        AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1 alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$12 = new AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1(1);
        alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$12.$this_unsafeTransform$inlined = alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$12;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$12, this.bgCoroutineContext);
    }
}
