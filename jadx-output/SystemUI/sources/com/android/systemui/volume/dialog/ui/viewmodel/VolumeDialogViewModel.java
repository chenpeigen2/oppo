package com.android.systemui.volume.dialog.ui.viewmodel;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewTreeObserver;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerExtKt;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogViewModel {
    private final Context context;
    private final StateFlow dialogTitle;
    private final VolumeDialogVisibilityInteractor dialogVisibilityInteractor;
    private final Flow dialogVisibilityModel;
    private final Flow isHalfOpened;
    private final Collection<View> touchableBoundsViews;
    private final VolumeDialogStateInteractor volumeDialogStateInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VolumeDialogViewModel.this.addTouchableBounds(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$isHalfOpened$1, reason: invalid class name and case insensitive filesystem */
    final class C17681 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public C17681(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17681 c17681 = VolumeDialogViewModel.this.new C17681(continuation);
            c17681.L$0 = obj;
            return c17681;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17681) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Configuration configuration = VolumeDialogViewModel.this.context.getResources().getConfiguration();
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$isHalfOpened$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ int I$0;
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            AnonymousClass2 anonymousClass2 = VolumeDialogViewModel.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.I$0 = iIntValue;
            anonymousClass2.L$0 = (Configuration) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            Configuration configuration = (Configuration) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogViewModel.this.getClass();
            boolean z = false;
            boolean z2 = configuration.orientation == 2;
            boolean z3 = i == 2;
            if (z2 && z3) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
    }

    public VolumeDialogViewModel(Context context, CoroutineScope coroutineScope, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, VolumeDialogSlidersInteractor volumeDialogSlidersInteractor, VolumeDialogStateInteractor volumeDialogStateInteractor, DevicePostureController devicePostureController, ConfigurationController configurationController) {
        this.context = context;
        this.dialogVisibilityInteractor = volumeDialogVisibilityInteractor;
        this.volumeDialogStateInteractor = volumeDialogStateInteractor;
        this.isHalfOpened = FlowKt.combine(DevicePostureControllerExtKt.devicePosture(devicePostureController), FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new C17681(null)), new AnonymousClass2(null));
        this.dialogVisibilityModel = volumeDialogVisibilityInteractor.getDialogVisibility();
        Flow volumeDialogState = volumeDialogStateInteractor.getVolumeDialogState();
        Flow sliders = volumeDialogSlidersInteractor.getSliders();
        VolumeDialogViewModel$special$$inlined$map$1 volumeDialogViewModel$special$$inlined$map$1 = new VolumeDialogViewModel$special$$inlined$map$1();
        volumeDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = sliders;
        VarHandle.storeStoreFence();
        this.dialogTitle = FlowKt.stateIn(FlowKt.combine(volumeDialogState, volumeDialogViewModel$special$$inlined$map$1, new VolumeDialogViewModel$dialogTitle$2(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), "");
        this.touchableBoundsViews = new LinkedHashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addTouchableBounds(android.view.View[] r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$1 r0 = (com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$1 r0 = new com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            java.lang.Object r5 = r0.L$0
            android.view.View[] r5 = (android.view.View[]) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6e
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r7 = 0
            r0.I$0 = r7
            r0.label = r4
            kotlinx.coroutines.CancellableContinuationImpl r7 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r7.<init>(r2, r4)
            r7.initCancellability()
            java.util.Collection<android.view.View> r2 = r5.touchableBoundsViews
            kotlin.collections.CollectionsKt__MutableCollectionsKt.addAll(r2, r6)
            com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$2$1 r2 = new com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$2$1
            r2.<init>()
            r2.this$0 = r5
            r2.$views = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.invokeOnCancellation(r2)
            java.lang.Object r5 = r7.getResult()
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L6b
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L6b:
            if (r5 != r1) goto L6e
            return r1
        L6e:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel.addTouchableBounds(android.view.View[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void fillTouchableBounds(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        for (View view : this.touchableBoundsViews) {
            Rect rect = new Rect();
            internalInsetsInfo.setTouchableInsets(3);
            view.getBoundsInWindow(rect, false);
            internalInsetsInfo.touchableRegion.op(rect, Region.Op.UNION);
        }
    }

    public final StateFlow getDialogTitle() {
        return this.dialogTitle;
    }

    public final Flow getDialogVisibilityModel() {
        return this.dialogVisibilityModel;
    }

    public final Flow isHalfOpened() {
        return this.isHalfOpened;
    }

    public final void onHover(boolean z) {
        this.volumeDialogStateInteractor.setHovering(z);
        resetDialogTimeout();
    }

    public final void resetDialogTimeout() {
        this.dialogVisibilityInteractor.resetDismissTimeout();
    }
}
