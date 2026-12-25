package com.android.systemui.dreams.conditions;

import android.app.DreamManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.shared.condition.Condition;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamCondition extends Condition {
    private final DreamManager _dreamManager;
    private final KeyguardUpdateMonitorCallback _updateCallback;
    private final KeyguardUpdateMonitor _updateMonitor;

    public DreamCondition(CoroutineScope coroutineScope, DreamManager dreamManager, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        super(coroutineScope, (Boolean) null, 6);
        this._dreamManager = dreamManager;
        this._updateMonitor = keyguardUpdateMonitor;
        DreamCondition$_updateCallback$1 dreamCondition$_updateCallback$1 = new DreamCondition$_updateCallback$1();
        dreamCondition$_updateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._updateCallback = dreamCondition$_updateCallback$1;
    }

    @Override // com.android.systemui.shared.condition.Condition
    public int getStartStrategy() {
        return 0;
    }

    @Override // com.android.systemui.shared.condition.Condition
    public Object start(Continuation continuation) {
        this._updateMonitor.registerCallback(this._updateCallback);
        updateCondition(this._dreamManager.isDreaming());
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.shared.condition.Condition
    public final void stop() {
        this._updateMonitor.removeCallback(this._updateCallback);
    }
}
