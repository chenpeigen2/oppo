package com.android.systemui.statusbar.phone;

import android.content.Context;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.statusbar.window.StatusBarWindowStateListener;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.io.PrintWriter;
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
/* loaded from: classes2.dex */
public final class StatusBarHideIconsForBouncerManager implements Dumpable {
    public boolean bouncerShowing;
    public boolean bouncerWasShowingWhenHidden;
    private final CommandQueue commandQueue;
    private final Context context;
    public int displayId;
    public boolean hideIconsForBouncer;
    public boolean isOccluded;
    private final DelayableExecutor mainExecutor;
    private final PerDisplayRepository perDisplaySubcomponentRepository;
    private final CoroutineScope scope;
    private final ShadeInteractor shadeInteractor;
    public boolean statusBarWindowHidden;
    private StatusBarWindowStateController statusBarWindowStateController;
    private final StatusBarWindowStateListener statusBarWindowStateListener;
    public boolean topAppHidesStatusBar;
    public boolean wereIconsJustHidden;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C04991 implements FlowCollector {
            public /* synthetic */ StatusBarHideIconsForBouncerManager this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                this.this$0.updateHideIconsForBouncer(false);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatusBarHideIconsForBouncerManager.this.new AnonymousClass1(continuation);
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
                StateFlow stateFlowIsAnyExpanded = StatusBarHideIconsForBouncerManager.this.getShadeInteractor().isAnyExpanded();
                StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = StatusBarHideIconsForBouncerManager.this;
                C04991 c04991 = new C04991();
                c04991.this$0 = statusBarHideIconsForBouncerManager;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsAnyExpanded.collect(c04991, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager$updateHideIconsForBouncer$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public final class RunnableC16511 implements Runnable {
        public /* synthetic */ StatusBarHideIconsForBouncerManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = this.this$0;
            boolean z = false;
            statusBarHideIconsForBouncerManager.wereIconsJustHidden = false;
            CommandQueue commandQueue = statusBarHideIconsForBouncerManager.commandQueue;
            StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager2 = this.this$0;
            int i = statusBarHideIconsForBouncerManager2.displayId;
            if (ScrimUtil.isMiddleOrHighAnimLevel(statusBarHideIconsForBouncerManager2.context, false) && !ScrimUtil.isC3AnimLevel()) {
                z = true;
            }
            commandQueue.recomputeDisableFlags(i, z);
        }
    }

    public StatusBarHideIconsForBouncerManager(Context context, CoroutineScope coroutineScope, CommandQueue commandQueue, DelayableExecutor delayableExecutor, PerDisplayRepository perDisplayRepository, ShadeInteractor shadeInteractor, DumpManager dumpManager) {
        this.context = context;
        this.scope = coroutineScope;
        this.commandQueue = commandQueue;
        this.mainExecutor = delayableExecutor;
        this.perDisplaySubcomponentRepository = perDisplayRepository;
        this.shadeInteractor = shadeInteractor;
        dumpManager.registerDumpable(this);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
        StatusBarHideIconsForBouncerManager$statusBarWindowStateListener$1 statusBarHideIconsForBouncerManager$statusBarWindowStateListener$1 = new StatusBarHideIconsForBouncerManager$statusBarWindowStateListener$1();
        statusBarHideIconsForBouncerManager$statusBarWindowStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarWindowStateListener = statusBarHideIconsForBouncerManager$statusBarWindowStateListener$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatusBarStateAndTriggerUpdate(int i) {
        this.statusBarWindowHidden = i == 2;
        updateHideIconsForBouncer(false);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("---- State variables set externally ----");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isShadeOrQsExpanded=", ((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isOccluded=", this.isOccluded);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "bouncerShowing=", this.bouncerShowing);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "topAppHideStatusBar=", this.topAppHidesStatusBar);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "statusBarWindowHidden=", this.statusBarWindowHidden);
        printWriter.println("displayId=" + this.displayId);
        printWriter.println("---- State variables calculated internally ----");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "hideIconsForBouncer=", this.hideIconsForBouncer);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "bouncerWasShowingWhenHidden=", this.bouncerWasShowingWhenHidden);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "wereIconsJustHidden=", this.wereIconsJustHidden);
    }

    public final ShadeInteractor getShadeInteractor() {
        return this.shadeInteractor;
    }

    public final boolean getShouldHideStatusBarIconsForBouncer() {
        return this.hideIconsForBouncer || this.wereIconsJustHidden;
    }

    public final boolean getTopAppHidesStatusBar() {
        return this.topAppHidesStatusBar;
    }

    public final void setBouncerShowingAndTriggerUpdate(boolean z) {
        this.bouncerShowing = z;
        updateHideIconsForBouncer(true);
    }

    public final void setDisplayId(int i) {
        StatusBarWindowStateController statusBarWindowStateController = this.statusBarWindowStateController;
        if (statusBarWindowStateController != null) {
            statusBarWindowStateController.removeListener(this.statusBarWindowStateListener);
        }
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.perDisplaySubcomponentRepository.get(i);
        StatusBarWindowStateController statusBarWindowStateController2 = systemUIDisplaySubcomponent != null ? systemUIDisplaySubcomponent.getStatusBarWindowStateController() : null;
        this.statusBarWindowStateController = statusBarWindowStateController2;
        if (statusBarWindowStateController2 != null) {
            statusBarWindowStateController2.addListener(this.statusBarWindowStateListener);
        }
        this.displayId = i;
    }

    public final void setIsOccludedAndTriggerUpdate(boolean z) {
        this.isOccluded = z;
        updateHideIconsForBouncer(false);
    }

    public final void setTopAppHidesStatusBarAndTriggerUpdate(boolean z) {
        this.topAppHidesStatusBar = z;
        if (!z && this.wereIconsJustHidden) {
            boolean z2 = false;
            this.wereIconsJustHidden = false;
            CommandQueue commandQueue = this.commandQueue;
            int i = this.displayId;
            if (ScrimUtil.isMiddleOrHighAnimLevel(this.context, false) && !ScrimUtil.isC3AnimLevel()) {
                z2 = true;
            }
            commandQueue.recomputeDisableFlags(i, z2);
        }
        updateHideIconsForBouncer(true);
    }

    public final void updateHideIconsForBouncer(boolean z) {
        boolean z2 = (this.topAppHidesStatusBar && this.isOccluded && (this.statusBarWindowHidden || this.bouncerShowing)) || (!((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue() && !this.isOccluded && this.bouncerShowing);
        if (this.hideIconsForBouncer != z2) {
            this.hideIconsForBouncer = z2;
            if (z2 || !this.bouncerWasShowingWhenHidden) {
                this.commandQueue.recomputeDisableFlags(this.displayId, z);
            } else {
                this.wereIconsJustHidden = true;
                DelayableExecutor delayableExecutor = this.mainExecutor;
                RunnableC16511 runnableC16511 = new RunnableC16511();
                runnableC16511.this$0 = this;
                VarHandle.storeStoreFence();
                delayableExecutor.executeDelayed(runnableC16511, 500L);
            }
        }
        if (z2) {
            this.bouncerWasShowingWhenHidden = this.bouncerShowing;
        }
    }
}
