package com.oplus.systemui.keyguard;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardCpuFrequencyController implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardCpuFrequencyController";
    private final Context context;
    private final Handler handler;
    private Boolean isFreqLimited;
    private final Runnable limitFreqTask;
    private final ScreenLifecycle.Observer screenLifecycleListener;
    private final Runnable unlimitFreqTask;
    private final WakefulnessLifecycle.Observer wakefulnessLifeLifecycleListener;
    private final Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardCpuFrequencyController(Context context, Handler handler) {
        this.context = context;
        this.handler = handler;
        OplusKeyguardCpuFrequencyController$limitFreqTask$1 oplusKeyguardCpuFrequencyController$limitFreqTask$1 = new OplusKeyguardCpuFrequencyController$limitFreqTask$1(0);
        oplusKeyguardCpuFrequencyController$limitFreqTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.limitFreqTask = oplusKeyguardCpuFrequencyController$limitFreqTask$1;
        OplusKeyguardCpuFrequencyController$limitFreqTask$1 oplusKeyguardCpuFrequencyController$limitFreqTask$12 = new OplusKeyguardCpuFrequencyController$limitFreqTask$1(4);
        oplusKeyguardCpuFrequencyController$limitFreqTask$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.unlimitFreqTask = oplusKeyguardCpuFrequencyController$limitFreqTask$12;
        OplusKeyguardCpuFrequencyController$screenLifecycleListener$1 oplusKeyguardCpuFrequencyController$screenLifecycleListener$1 = new OplusKeyguardCpuFrequencyController$screenLifecycleListener$1();
        oplusKeyguardCpuFrequencyController$screenLifecycleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenLifecycleListener = oplusKeyguardCpuFrequencyController$screenLifecycleListener$1;
        OplusKeyguardCpuFrequencyController$wakefulnessLifeLifecycleListener$1 oplusKeyguardCpuFrequencyController$wakefulnessLifeLifecycleListener$1 = new OplusKeyguardCpuFrequencyController$wakefulnessLifeLifecycleListener$1();
        oplusKeyguardCpuFrequencyController$wakefulnessLifeLifecycleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessLifeLifecycleListener = oplusKeyguardCpuFrequencyController$wakefulnessLifeLifecycleListener$1;
    }

    public static final void access$applyFrequencyLimit(OplusKeyguardCpuFrequencyController oplusKeyguardCpuFrequencyController, boolean z) {
        ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).notifyScreenEvent(!z);
        oplusKeyguardCpuFrequencyController.isFreqLimited = Boolean.valueOf(z);
    }

    public static void notifyScreenEvent$default(OplusKeyguardCpuFrequencyController oplusKeyguardCpuFrequencyController, boolean z, String str, int i) {
        boolean z2 = (i & 4) == 0;
        boolean z3 = !z;
        Runnable runnable = !z ? oplusKeyguardCpuFrequencyController.limitFreqTask : oplusKeyguardCpuFrequencyController.unlimitFreqTask;
        if (z2) {
            oplusKeyguardCpuFrequencyController.workHandler.removeCallbacks(oplusKeyguardCpuFrequencyController.unlimitFreqTask);
            oplusKeyguardCpuFrequencyController.workHandler.removeCallbacks(oplusKeyguardCpuFrequencyController.limitFreqTask);
        }
        Boolean bool = oplusKeyguardCpuFrequencyController.isFreqLimited;
        if (bool == null || !bool.equals(Boolean.valueOf(z3))) {
            runnable.run();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("notifyScreenEvent: isScreenOn = ", ", forceSet = ", ", reason = ", z, z2);
                sbM.append(str);
                sbM.append(", delayDuration = ");
                sbM.append(0L);
                Log.d("SystemUi--Aod", "OplusKeyguardCpuFrequencyController-->".concat(sbM.toString()));
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(this.wakefulnessLifeLifecycleListener);
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).addObserver(this.screenLifecycleListener);
    }
}
