package com.android.systemui.statusbar.data.repository;

import android.util.Log;
import com.android.internal.view.AppearanceRegion;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.data.model.StatusBarAppearance;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Flow[] $flows$inlined;
    public /* synthetic */ StatusBarModePerDisplayRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Object[this.$flows.length];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ StatusBarModePerDisplayRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(StatusBarModePerDisplayRepositoryImpl statusBarModePerDisplayRepositoryImpl, Continuation continuation) {
            super(3, continuation);
            this.this$0 = statusBarModePerDisplayRepositoryImpl;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, (Continuation) obj3);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            StatusBarAppearance statusBarAppearance = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                ((Boolean) objArr[5]).booleanValue();
                ((Boolean) obj6).booleanValue();
                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                StatusBarModePerDisplayRepositoryImpl.ModifiedStatusBarAttributes modifiedStatusBarAttributes = (StatusBarModePerDisplayRepositoryImpl.ModifiedStatusBarAttributes) obj2;
                if (modifiedStatusBarAttributes != null) {
                    StatusBarModePerDisplayRepositoryImpl statusBarModePerDisplayRepositoryImpl = this.this$0;
                    int appearance = modifiedStatusBarAttributes.getAppearance();
                    StatusBarModePerDisplayRepositoryImpl.Companion companion = StatusBarModePerDisplayRepositoryImpl.Companion;
                    statusBarModePerDisplayRepositoryImpl.getClass();
                    StatusBarMode statusBarMode = ((zBooleanValue && zBooleanValue2) || zBooleanValue3) ? StatusBarMode.SEMI_TRANSPARENT : (appearance & 5) == 5 ? StatusBarMode.LIGHTS_OUT : (appearance & 4) != 0 ? StatusBarMode.LIGHTS_OUT_TRANSPARENT : (appearance & 1) != 0 ? StatusBarMode.OPAQUE_DARK : (appearance & 32) != 0 ? StatusBarMode.SEMI_TRANSPARENT : (16777216 & appearance) != 0 ? StatusBarMode.SHADOW : StatusBarMode.TRANSPARENT;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        StringBuilder sb = new StringBuilder("StatusBarModePerDisplayRepository-->");
                        List<AppearanceRegion> appearanceRegions = modifiedStatusBarAttributes.getAppearanceRegions();
                        StringBuilder sb2 = new StringBuilder("statusBarAppearance->statusBarMode:");
                        sb2.append(statusBarMode);
                        sb2.append(" isTransientShown:");
                        sb2.append(zBooleanValue3);
                        sb2.append(" isInFullscreenMode:");
                        KeyguardLogger$$ExternalSyntheticOutline0.m(" hasOngoingCall:", " modifiedAttributes.appearanceRegions:", sb2, zBooleanValue2, zBooleanValue);
                        sb2.append(appearanceRegions);
                        sb.append(sb2.toString());
                        Log.d("SystemUi--Statusbar", sb.toString());
                    }
                    statusBarAppearance = new StatusBarAppearance(statusBarMode, modifiedStatusBarAttributes.getStatusBarBounds(), modifiedStatusBarAttributes.getAppearanceRegions(), modifiedStatusBarAttributes.getNavbarColorManagedByIme());
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                this.label = 1;
                if (flowCollector.emit(statusBarAppearance, this) == coroutine_suspended) {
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

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow[] flowArr = this.$flows$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$flows = flowArr;
        VarHandle.storeStoreFence();
        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(this.this$0, null), continuation);
        return objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
    }
}
