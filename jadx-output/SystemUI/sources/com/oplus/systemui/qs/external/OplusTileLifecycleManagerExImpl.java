package com.oplus.systemui.qs.external;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.qs.external.TileLifecycleManagerEx;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusTileLifecycleManagerExImpl extends TileLifecycleManagerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusTileLifecycleManagerExImpl";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusTileLifecycleManagerExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.qs.external.TileLifecycleManagerEx
    public void startPackageReplaceListening(BroadcastReceiver broadcastReceiver, AtomicBoolean atomicBoolean, BroadcastDispatcher broadcastDispatcher, UserHandle userHandle) {
        Object objM10817constructorimpl;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusTileLifecycleManagerExImpl-->startPackageReplaceListening");
        }
        if (atomicBoolean.get()) {
            return;
        }
        try {
            BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, broadcastReceiver, intentFilter, null, userHandle, 0, 48);
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e(LogUtil.TAG_QS, TAG, "Could not register package receiver", thM10818exceptionOrNullimpl);
            objM10817constructorimpl = Boolean.FALSE;
        }
        atomicBoolean.set(((Boolean) objM10817constructorimpl).booleanValue());
    }

    @Override // com.android.systemui.qs.external.TileLifecycleManagerEx
    public void stopPackageReplaceListening(BroadcastReceiver broadcastReceiver, AtomicBoolean atomicBoolean, BroadcastDispatcher broadcastDispatcher) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusTileLifecycleManagerExImpl-->stopPackageReplaceListening");
        }
        if (atomicBoolean.compareAndSet(true, false)) {
            broadcastDispatcher.unregisterReceiver(broadcastReceiver);
        }
    }
}
