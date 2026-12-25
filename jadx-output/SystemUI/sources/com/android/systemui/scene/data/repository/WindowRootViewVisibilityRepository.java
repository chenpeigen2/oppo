package com.android.systemui.scene.data.repository;

import android.os.RemoteException;
import com.android.internal.statusbar.IStatusBarService;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WindowRootViewVisibilityRepository {
    private final MutableStateFlow _isLockscreenOrShadeVisible;
    private final MutableStateFlow _isQSVisible;
    private final StateFlow isLockscreenOrShadeVisible;
    private final StateFlow isQSVisible;
    private final IStatusBarService statusBarService;
    private final Executor uiBgExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$executeServiceCallOnUiBg$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function0 $runnable;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.$runnable.invoke();
            } catch (RemoteException unused) {
            }
        }
    }

    public static Unit $r8$lambda$W7CZdplZxLbjeC0zT9ReVeXgOjI(WindowRootViewVisibilityRepository windowRootViewVisibilityRepository) {
        windowRootViewVisibilityRepository.statusBarService.onPanelHidden();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$qR0P_0FYpRv3vEOueqfHR2lIeYs(WindowRootViewVisibilityRepository windowRootViewVisibilityRepository, boolean z, int i) {
        windowRootViewVisibilityRepository.statusBarService.onPanelRevealed(z, i);
        return Unit.INSTANCE;
    }

    public WindowRootViewVisibilityRepository(IStatusBarService iStatusBarService, Executor executor) {
        this.statusBarService = iStatusBarService;
        this.uiBgExecutor = executor;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isLockscreenOrShadeVisible = MutableStateFlow;
        this.isLockscreenOrShadeVisible = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isQSVisible = MutableStateFlow2;
        this.isQSVisible = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final void executeServiceCallOnUiBg(Function0 function0) {
        Executor executor = this.uiBgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$runnable = function0;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final StateFlow isLockscreenOrShadeVisible() {
        return this.isLockscreenOrShadeVisible;
    }

    public final StateFlow isQSVisible() {
        return this.isQSVisible;
    }

    public final void setIsLockscreenOrShadeVisible(boolean z) {
        this._isLockscreenOrShadeVisible.setValue(Boolean.valueOf(z));
    }

    public final void setIsQSVisible(boolean z) {
        this._isQSVisible.setValue(Boolean.valueOf(z));
    }
}
