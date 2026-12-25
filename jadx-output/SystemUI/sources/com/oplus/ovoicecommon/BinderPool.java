package com.oplus.ovoicecommon;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.oplus.ovoicemanager.service.IBinderPool;
import com.oplus.ovoiceskillservice.OVoiceSkillProxy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BinderPool {
    public static volatile BinderPool sInstance;
    public IBinderCallback mBinderCallback;
    public IBinderPool mBinderPool;
    public AnonymousClass1 mConnection;
    public Context mContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ovoicecommon.BinderPool$1, reason: invalid class name */
    public final class AnonymousClass1 implements ServiceConnection {
        public /* synthetic */ BinderPool this$0;
        public /* synthetic */ IBinderCallback val$callback;
        public /* synthetic */ Object val$lock;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d("OVSS.BinderPool", "onServiceConnected");
            this.this$0.mBinderPool = IBinderPool.Stub.asInterface(iBinder);
            this.val$callback.onServiceConnected(componentName, iBinder);
            Object obj = this.val$lock;
            if (obj != null) {
                synchronized (obj) {
                    this.val$lock.notifyAll();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.d("OVSS.BinderPool", "onServiceDisconnected");
            this.val$callback.onServiceDisconnected(componentName);
            Object obj = this.val$lock;
            if (obj != null) {
                synchronized (obj) {
                    this.val$lock.notifyAll();
                }
            }
        }
    }

    public final void connectAndReleaseLock(OVoiceSkillProxy oVoiceSkillProxy) {
        IBinderCallback iBinderCallback = this.mBinderCallback;
        Log.d("OVSS.BinderPool", "connectService");
        IBinderPool iBinderPool = this.mBinderPool;
        if (iBinderPool != null && iBinderPool.asBinder().isBinderAlive() && this.mBinderPool.asBinder().pingBinder()) {
            Log.d("OVSS.BinderPool", "mBinderPool is alive");
            iBinderCallback.onServiceConnected(null, null);
            if (oVoiceSkillProxy != null) {
                synchronized (oVoiceSkillProxy) {
                    oVoiceSkillProxy.notifyAll();
                }
                return;
            }
            return;
        }
        if (this.mContext == null) {
            return;
        }
        Intent intentM = UtilsKt$$ExternalSyntheticOutline0.m("com.oplus.intent.action.OVoiceSkillService", "com.oplus.ovoicemanager");
        String packageName = AppUtils.getPackageName(this.mContext);
        String appID = AppUtils.getAppID(this.mContext);
        Log.d("OVSS.BinderPool", CarZone$$ExternalSyntheticOutline0.m("connectService,packageName[", packageName, "]appName[", appID, "]"));
        intentM.putExtra("packageName", packageName);
        intentM.putExtra("appName", appID);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$callback = iBinderCallback;
        anonymousClass1.val$lock = oVoiceSkillProxy;
        VarHandle.storeStoreFence();
        this.mConnection = anonymousClass1;
        this.mContext.bindService(intentM, anonymousClass1, 1);
    }
}
