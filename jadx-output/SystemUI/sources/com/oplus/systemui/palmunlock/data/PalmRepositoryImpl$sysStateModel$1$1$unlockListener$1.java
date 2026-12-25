package com.oplus.systemui.palmunlock.data;

import android.util.Log;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PalmRepositoryImpl$sysStateModel$1$1$unlockListener$1 implements IMultiUserListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $model;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.oplus.systemui.palmunlock.data.SysStateModel, java.lang.Object] */
    @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
    public final void onPresent() {
        Ref$ObjectRef ref$ObjectRef = this.$model;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PalmRepositoryImpl-->SysStateModel ... onPresent() called");
        }
        SysStateModel sysStateModel = (SysStateModel) ref$ObjectRef.element;
        ?? Copy = sysStateModel.copy(sysStateModel.screenTurnedOn, true);
        ref$ObjectRef.element = Copy;
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Copy);
    }
}
