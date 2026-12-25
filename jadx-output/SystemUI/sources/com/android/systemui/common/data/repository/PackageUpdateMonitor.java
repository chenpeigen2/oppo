package com.android.systemui.common.data.repository;

import android.content.Context;
import android.os.Handler;
import android.os.UserHandle;
import com.android.internal.content.PackageMonitor;
import com.android.systemui.common.shared.model.PackageChangeModel;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PackageUpdateMonitor extends PackageMonitor {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private final MutableSharedFlow _packageChanged;
    private final CoroutineDispatcher bgDispatcher;
    private final Handler bgHandler;
    private final Context context;
    public boolean isActive;
    private final PackageUpdateLogger logger;
    private final CoroutineScope scope;
    private final SystemClock systemClock;
    private final UserHandle user;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        PackageUpdateMonitor create(UserHandle userHandle);
    }

    public PackageUpdateMonitor(UserHandle userHandle, CoroutineDispatcher coroutineDispatcher, Handler handler, Context context, CoroutineScope coroutineScope, PackageUpdateLogger packageUpdateLogger, SystemClock systemClock) {
        this.user = userHandle;
        this.bgDispatcher = coroutineDispatcher;
        this.bgHandler = handler;
        this.context = context;
        this.scope = coroutineScope;
        this.logger = packageUpdateLogger;
        this.systemClock = systemClock;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 100, null, 4);
        StateFlow subscriptionCount = mutableSharedFlowMutableSharedFlow$default.getSubscriptionCount();
        PackageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1 packageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1 = new PackageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1();
        packageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = subscriptionCount;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(packageUpdateMonitor$_packageChanged$lambda$1$$inlined$map$1), new PackageUpdateMonitor$_packageChanged$1$2(this, null)), coroutineDispatcher), coroutineScope);
        this._packageChanged = mutableSharedFlowMutableSharedFlow$default;
    }

    public final Flow getPackageChanged() {
        return FlowKt.onEach(this._packageChanged, new PackageUpdateMonitor$packageChanged$1(2, this.logger, PackageUpdateLogger.class, "logChange", "logChange(Lcom/android/systemui/common/shared/model/PackageChangeModel;)V", 4));
    }

    public void onPackageAdded(String str, int i) {
        super.onPackageAdded(str, i);
        MutableSharedFlow mutableSharedFlow = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        mutableSharedFlow.tryEmit(new PackageChangeModel.Installed(str, i, System.currentTimeMillis()));
    }

    public boolean onPackageChanged(String str, int i, String[] strArr) {
        super.onPackageChanged(str, i, strArr);
        MutableSharedFlow mutableSharedFlow = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        mutableSharedFlow.tryEmit(new PackageChangeModel.Changed(str, i, System.currentTimeMillis()));
        return false;
    }

    public void onPackageRemoved(String str, int i) {
        super.onPackageRemoved(str, i);
        MutableSharedFlow mutableSharedFlow = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        mutableSharedFlow.tryEmit(new PackageChangeModel.Uninstalled(str, i, System.currentTimeMillis()));
    }

    public void onPackageUpdateFinished(String str, int i) {
        super.onPackageUpdateFinished(str, i);
        MutableSharedFlow mutableSharedFlow = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        mutableSharedFlow.tryEmit(new PackageChangeModel.UpdateFinished(str, i, System.currentTimeMillis()));
    }

    public void onPackageUpdateStarted(String str, int i) {
        super.onPackageUpdateStarted(str, i);
        MutableSharedFlow mutableSharedFlow = this._packageChanged;
        ((SystemClockImpl) this.systemClock).getClass();
        mutableSharedFlow.tryEmit(new PackageChangeModel.UpdateStarted(str, i, System.currentTimeMillis()));
    }
}
