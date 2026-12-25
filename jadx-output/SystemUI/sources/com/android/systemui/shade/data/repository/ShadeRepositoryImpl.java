package com.android.systemui.shade.data.repository;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.shade.ShadeOverlayBoundsListener;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeRepositoryImpl implements ShadeRepository, Dumpable {
    private final MutableStateFlow _legacyExpandImmediate;
    private final MutableStateFlow _legacyExpandedOrAwaitingInputTransfer;
    private final MutableStateFlow _legacyExpandedOrAwaitingInputTransferForQS;
    private final MutableStateFlow _legacyIsClosing;
    private final MutableStateFlow _legacyIsQsExpanded;
    private final MutableStateFlow _legacyQsFullscreen;
    private final MutableStateFlow _legacyQsTracking;
    private final MutableStateFlow _legacyShadeExpansion;
    private final MutableStateFlow _legacyShadeTracking;
    private final MutableStateFlow _lockscreenShadeExpansion;
    private final MutableStateFlow _qsExpansion;
    private final MutableStateFlow _qsShadeTracking;
    private final MutableStateFlow _separateQsExpansion;
    private MutableStateFlow _udfpsTransitionToFullShadeProgress;
    private final CoroutineScope backgroundScope;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow currentFling;
    private final StateFlow legacyExpandImmediate;
    private final StateFlow legacyExpandedOrAwaitingInputTransfer;
    private final StateFlow legacyExpandedOrAwaitingInputTransferForQS;
    private final StateFlow legacyIsClosing;
    private final StateFlow legacyIsQsExpanded;
    private final MutableStateFlow legacyLockscreenShadeTracking;
    private final StateFlow legacyQsFullscreen;
    private final StateFlow legacyQsTracking;
    private final StateFlow legacyShadeExpansion;
    private final StateFlow legacyShadeTracking;
    private final StateFlow lockscreenShadeExpansion;
    private final StateFlow qsExpansion;
    private final StateFlow qsShadeTracking;
    private final StateFlow separateQsExpansion;
    private Rect shadeOverlayBounds;
    private final CopyOnWriteArrayList<ShadeOverlayBoundsListener> shadeOverlayBoundsListeners;
    private final StateFlow udfpsTransitionToFullShadeProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.data.repository.ShadeRepositoryImpl$setCurrentFling$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FlingInfo $info;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FlingInfo flingInfo, Continuation continuation) {
            super(2, continuation);
            this.$info = flingInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeRepositoryImpl.this.new AnonymousClass1(this.$info, continuation);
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
                MutableSharedFlow currentFling = ShadeRepositoryImpl.this.getCurrentFling();
                FlingInfo flingInfo = this.$info;
                this.label = 1;
                if (currentFling.emit(flingInfo, this) == coroutine_suspended) {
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

    public ShadeRepositoryImpl(CoroutineScope coroutineScope, DumpManager dumpManager) {
        this.backgroundScope = coroutineScope;
        dumpManager.registerDumpable("ShadeRepositoryImpl", this);
        Float fValueOf = Float.valueOf(0.0f);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(fValueOf);
        this._qsExpansion = MutableStateFlow;
        this.qsExpansion = FlowKt.asStateFlow(MutableStateFlow);
        this.shadeOverlayBoundsListeners = new CopyOnWriteArrayList<>();
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(fValueOf);
        this._lockscreenShadeExpansion = MutableStateFlow2;
        this.lockscreenShadeExpansion = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(fValueOf);
        this._udfpsTransitionToFullShadeProgress = MutableStateFlow3;
        this.udfpsTransitionToFullShadeProgress = FlowKt.asStateFlow(MutableStateFlow3);
        this.currentFling = SharedFlowKt.MutableSharedFlow$default(2, 0, BufferOverflow.DROP_OLDEST, 2);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(fValueOf);
        this._legacyShadeExpansion = MutableStateFlow4;
        this.legacyShadeExpansion = FlowKt.asStateFlow(MutableStateFlow4);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        this._legacyShadeTracking = MutableStateFlow5;
        this.legacyShadeTracking = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._qsShadeTracking = MutableStateFlow6;
        this.qsShadeTracking = FlowKt.asStateFlow(MutableStateFlow6);
        this.legacyLockscreenShadeTracking = StateFlowKt.MutableStateFlow(bool);
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(bool);
        this._legacyQsTracking = MutableStateFlow7;
        this.legacyQsTracking = FlowKt.asStateFlow(MutableStateFlow7);
        MutableStateFlow MutableStateFlow8 = StateFlowKt.MutableStateFlow(bool);
        this._legacyExpandedOrAwaitingInputTransfer = MutableStateFlow8;
        MutableStateFlow MutableStateFlow9 = StateFlowKt.MutableStateFlow(bool);
        this._legacyExpandedOrAwaitingInputTransferForQS = MutableStateFlow9;
        MutableStateFlow MutableStateFlow10 = StateFlowKt.MutableStateFlow(fValueOf);
        this._separateQsExpansion = MutableStateFlow10;
        this.legacyExpandedOrAwaitingInputTransfer = FlowKt.asStateFlow(MutableStateFlow8);
        this.legacyExpandedOrAwaitingInputTransferForQS = FlowKt.asStateFlow(MutableStateFlow9);
        this.separateQsExpansion = FlowKt.asStateFlow(MutableStateFlow10);
        MutableStateFlow MutableStateFlow11 = StateFlowKt.MutableStateFlow(bool);
        this._legacyIsQsExpanded = MutableStateFlow11;
        this.legacyIsQsExpanded = FlowKt.asStateFlow(MutableStateFlow11);
        MutableStateFlow MutableStateFlow12 = StateFlowKt.MutableStateFlow(bool);
        this._legacyExpandImmediate = MutableStateFlow12;
        this.legacyExpandImmediate = FlowKt.asStateFlow(MutableStateFlow12);
        MutableStateFlow MutableStateFlow13 = StateFlowKt.MutableStateFlow(bool);
        this._legacyQsFullscreen = MutableStateFlow13;
        this.legacyQsFullscreen = FlowKt.asStateFlow(MutableStateFlow13);
        MutableStateFlow MutableStateFlow14 = StateFlowKt.MutableStateFlow(bool);
        this._legacyIsClosing = MutableStateFlow14;
        this.legacyIsClosing = FlowKt.asStateFlow(MutableStateFlow14);
    }

    @Deprecated
    public static /* synthetic */ void getLegacyExpandImmediate$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyExpandedOrAwaitingInputTransfer$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyExpandedOrAwaitingInputTransferForQS$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyIsClosing$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyIsQsExpanded$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyLockscreenShadeTracking$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyQsFullscreen$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyQsTracking$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyShadeExpansion$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLegacyShadeTracking$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getQsExpansion$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getQsShadeTracking$annotations() {
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public void addShadeBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener) {
        shadeOverlayBoundsListener.onShadeOverlayBoundsChanged(this.shadeOverlayBounds);
        this.shadeOverlayBoundsListeners.add(shadeOverlayBoundsListener);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("currentFling: " + getCurrentFling().getReplayCache());
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("legacyExpandImmediate: ", this._legacyExpandImmediate.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("legacyExpandedOrAwaitingInputTransfer: ", this._legacyExpandedOrAwaitingInputTransfer.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("legacyIsClosing: ", this._legacyIsClosing.getValue(), printWriter);
        printWriter.println("legacyIsQsExpanded: " + this._legacyIsQsExpanded.getValue());
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("legacyLockscreenShadeTracking: ", getLegacyLockscreenShadeTracking().getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("legacyQsFullscreen: ", this._legacyQsFullscreen.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("legacyQsTracking: ", this._legacyQsTracking.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("legacyShadeExpansion: ", this._legacyShadeExpansion.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("legacyShadeTracking: ", this._legacyShadeTracking.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("lockscreenShadeExpansion: ", this._lockscreenShadeExpansion.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("qsExpansion: ", this._qsExpansion.getValue(), printWriter);
        printWriter.println("shadeOverlayBounds: " + this.shadeOverlayBounds);
        printWriter.println("shadeOverlayBoundsListeners: " + this.shadeOverlayBoundsListeners.size() + " listeners");
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("udfpsTransitionToFullShadeProgress: ", this._udfpsTransitionToFullShadeProgress.getValue(), printWriter);
    }

    public final CoroutineScope getBackgroundScope() {
        return this.backgroundScope;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyExpandImmediate() {
        return this.legacyExpandImmediate;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyExpandedOrAwaitingInputTransfer() {
        return this.legacyExpandedOrAwaitingInputTransfer;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyExpandedOrAwaitingInputTransferForQS() {
        return this.legacyExpandedOrAwaitingInputTransferForQS;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyIsClosing() {
        return this.legacyIsClosing;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyIsQsExpanded() {
        return this.legacyIsQsExpanded;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public MutableStateFlow getLegacyLockscreenShadeTracking() {
        return this.legacyLockscreenShadeTracking;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyQsFullscreen() {
        return this.legacyQsFullscreen;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyQsTracking() {
        return this.legacyQsTracking;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyShadeExpansion() {
        return this.legacyShadeExpansion;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLegacyShadeTracking() {
        return this.legacyShadeTracking;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getLockscreenShadeExpansion() {
        return this.lockscreenShadeExpansion;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getQsExpansion() {
        return this.qsExpansion;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getQsShadeTracking() {
        return this.qsShadeTracking;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getSeparateQsExpansion() {
        return this.separateQsExpansion;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public StateFlow getUdfpsTransitionToFullShadeProgress() {
        return this.udfpsTransitionToFullShadeProgress;
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public void removeShadeBoundsListener(ShadeOverlayBoundsListener shadeOverlayBoundsListener) {
        this.shadeOverlayBoundsListeners.remove(shadeOverlayBoundsListener);
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public void setCurrentFling(FlingInfo flingInfo) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(flingInfo, null), 3);
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyExpandImmediate(boolean z) {
        this._legacyExpandImmediate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyExpandedOrAwaitingInputTransfer(boolean z) {
        this._legacyExpandedOrAwaitingInputTransfer.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyExpandedOrAwaitingInputTransferForQS(boolean z) {
        this._legacyExpandedOrAwaitingInputTransferForQS.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyIsClosing(boolean z) {
        this._legacyIsClosing.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyIsQsExpanded(boolean z) {
        this._legacyIsQsExpanded.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyLockscreenShadeTracking(boolean z) {
        getLegacyLockscreenShadeTracking().setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyQsFullscreen(boolean z) {
        this._legacyQsFullscreen.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyQsTracking(boolean z) {
        this._legacyQsTracking.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyShadeExpansion(float f) {
        this._legacyShadeExpansion.setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setLegacyShadeTracking(boolean z) {
        this._legacyShadeTracking.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public void setLockscreenShadeExpansion(float f) {
        this._lockscreenShadeExpansion.setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public void setQsExpansion(float f) {
        this._qsExpansion.setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    @Deprecated
    public void setQsShadeTracking(boolean z) {
        this._qsShadeTracking.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public void setSeparateQsExpansion(float f) {
        this._separateQsExpansion.setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public void setShadeOverlayBounds(Rect rect) {
        if (Intrinsics.areEqual(this.shadeOverlayBounds, rect)) {
            return;
        }
        this.shadeOverlayBounds = rect;
        Iterator<T> it = this.shadeOverlayBoundsListeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public void setUdfpsTransitionToFullShadeProgress(float f) {
        this._udfpsTransitionToFullShadeProgress.setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.shade.data.repository.ShadeRepository
    public MutableSharedFlow getCurrentFling() {
        return this.currentFling;
    }
}
