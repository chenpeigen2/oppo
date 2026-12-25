package com.oplus.backup.sdk.component;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.backup.sdk.common.host.BREngineConfig;
import com.oplus.backup.sdk.common.load.BRPluginLoader;
import com.oplus.backup.sdk.common.plugin.BRPluginConfig;
import com.oplus.backup.sdk.common.plugin.BRPluginConfigParser;
import com.oplus.backup.sdk.common.utils.BRLog;
import com.oplus.backup.sdk.common.utils.FileUtils;
import com.oplus.backup.sdk.common.utils.ReflectUtils;
import com.oplus.backup.sdk.common.utils.StaticHandler;
import com.oplus.backup.sdk.host.BRPluginServiceInfo;
import com.oplus.backup.sdk.host.BRPluginSource;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BRPluginService extends Service {
    public WorkHandler mAsyncHandler;
    public HandlerThread mAsyncThread;
    public BREngineConfig mBREngineConfig;
    public Object mBRPlugin;
    public BRPluginHandlerImpl mBRPluginHandler;
    public IBinder mBinder;
    public ClassLoader mClassLoader;
    public MessengerHandler mHandler;
    public InvocationBRPluginHandlerImpl mInvocationBRPluginHandler;
    public BRPluginLoader mLoader;
    public Messenger mMessenger;
    public Class mPluginClass;
    public Messenger mSendMessenger;
    public WorkHandler mSyncHandler;
    public HandlerThread mSyncThread;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class BRPluginHandlerImpl implements BRPluginHandler {
        public /* synthetic */ BRPluginService this$0;

        @Override // com.oplus.backup.sdk.component.BRPluginHandler
        public final void error(Bundle bundle) throws RemoteException {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("args", bundle);
            BRPluginService.access$1000(this.this$0, 4, bundle2, true);
        }

        @Override // com.oplus.backup.sdk.component.BRPluginHandler
        public final void sendMsg(Intent intent, boolean z) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putParcelable("args", intent);
            BRPluginService.access$1000(this.this$0, 2, bundle, z);
        }

        @Override // com.oplus.backup.sdk.component.BRPluginHandler
        public final void updateProgress(Bundle bundle) throws RemoteException {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("args", bundle);
            BRPluginService.access$1000(this.this$0, 3, bundle2, true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class InvocationBRPluginHandlerImpl implements InvocationHandler {
        public /* synthetic */ BRPluginService this$0;

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws RemoteException {
            if ("updateProgress".equals(method.getName())) {
                this.this$0.mBRPluginHandler.updateProgress((Bundle) objArr[0]);
                return null;
            }
            if (LockScreenStatisticUtil.REPORT_ERROR.equals(method.getName())) {
                this.this$0.mBRPluginHandler.error((Bundle) objArr[0]);
                return null;
            }
            if (!"sendMsg".equals(method.getName())) {
                return null;
            }
            this.this$0.mBRPluginHandler.sendMsg((Intent) objArr[0], ((Boolean) objArr[1]).booleanValue());
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MessengerHandler extends StaticHandler {
        public WorkHandler mAsyncHandler;
        public WorkHandler mSyncHandler;

        @Override // com.oplus.backup.sdk.common.utils.StaticHandler
        public final void handleMessage(Message message, Object obj) {
            BRLog.d("BRPluginService", "MessagerHandler handleMessage " + message.what + ", msg.arg1:" + message.arg1);
            int i = message.arg1;
            if (i == 0) {
                this.mAsyncHandler.sendMessage(Message.obtain(message));
            } else {
                if (i != 1) {
                    return;
                }
                this.mSyncHandler.sendMessage(Message.obtain(message));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class WorkHandler extends StaticHandler {
        @Override // com.oplus.backup.sdk.common.utils.StaticHandler
        public final void handleMessage(Message message, Object obj) throws RemoteException {
            String string;
            Bundle bundle;
            BRPluginService bRPluginService = (BRPluginService) obj;
            Messenger messenger = message.replyTo;
            if (messenger == null) {
                BRLog.w("BRPluginService", "handleMessage, messenger is null, return");
                return;
            }
            bRPluginService.mSendMessenger = messenger;
            Object obj2 = message.obj;
            if (obj2 != null) {
                Bundle bundle2 = (Bundle) obj2;
                bundle = bundle2.getBundle("args");
                string = bundle2.getString("method");
            } else {
                string = null;
                bundle = null;
            }
            Bundle bundle3 = new Bundle();
            BRLog.d("BRPluginService", "WorkHandler handleMessage " + message.what + ", msg.arg1:" + message.arg1 + ", " + bundle + ", method:" + string);
            Object obj3 = bRPluginService.mBRPlugin;
            Class cls = bRPluginService.mPluginClass;
            int i = message.what;
            if (i == 0) {
                Bundle bundle4 = bundle.getBundle(FantasyWindowDBConstants.ClientField.CONFIG);
                if (bundle4 != null) {
                    BREngineConfig bREngineConfig = new BREngineConfig(bundle4);
                    bRPluginService.mBREngineConfig = bREngineConfig;
                    BRLog.setLogLevel(bREngineConfig.getLogLevel());
                }
                bundle3.putBundle("return", BRPluginService.access$400(bRPluginService, bundle));
            } else if (i != 1) {
                if (i != 2) {
                    switch (i) {
                        case 6:
                            BRLog.d("BRPluginService", "" + new BREngineConfig(bundle.getBundle(FantasyWindowDBConstants.ClientField.CONFIG)));
                            if (obj3 != null) {
                                bundle3.putBundle("return", (Bundle) BRPluginService.access$500(bRPluginService, obj3, cls, "onPrepare", bundle));
                                break;
                            }
                            break;
                        case 7:
                            if (obj3 != null) {
                                BRPluginService.access$500(bRPluginService, obj3, cls, "onBackup", bundle);
                                break;
                            }
                            break;
                        case 8:
                            if (obj3 != null) {
                                BRPluginService.access$500(bRPluginService, obj3, cls, "onRestore", bundle);
                                break;
                            }
                            break;
                        case 9:
                            if (obj3 != null) {
                                BRPluginService.access$500(bRPluginService, obj3, cls, "onPause", bundle);
                                break;
                            }
                            break;
                        case 10:
                            if (obj3 != null) {
                                BRPluginService.access$500(bRPluginService, obj3, cls, "onContinue", bundle);
                                break;
                            }
                            break;
                        case 11:
                            HandlerThread handlerThread = bRPluginService.mSyncThread;
                            if (handlerThread != null) {
                                String str = "before onCancel, Thread state = " + handlerThread.getState();
                                if (BRLog.sLevel <= 4) {
                                    Log.i("BRPluginService", str);
                                }
                            }
                            if (obj3 != null) {
                                BRPluginService.access$500(bRPluginService, obj3, cls, "onCancel", bundle);
                            }
                            HandlerThread handlerThread2 = bRPluginService.mSyncThread;
                            if (handlerThread2 != null) {
                                Thread.State state = handlerThread2.getState();
                                String str2 = "after onCancel, Thread state = " + state;
                                if (BRLog.sLevel <= 4) {
                                    Log.i("BRPluginService", str2);
                                }
                                if (Thread.State.BLOCKED == state || Thread.State.WAITING == state) {
                                    StringBuilder sb = new StringBuilder("getStackTrace:\n");
                                    StackTraceElement[] stackTrace = handlerThread2.getStackTrace();
                                    StringBuilder sb2 = new StringBuilder();
                                    if (stackTrace != null) {
                                        for (StackTraceElement stackTraceElement : stackTrace) {
                                            sb2.append(stackTraceElement.toString() + OplusKeyguardSimInputViewController.LINE_BREAKS);
                                        }
                                    }
                                    sb.append(sb2.toString());
                                    BRLog.w("BRPluginService", sb.toString());
                                    break;
                                }
                            }
                            break;
                        case 12:
                            if (obj3 != null) {
                                bundle3.putBundle("return", (Bundle) BRPluginService.access$500(bRPluginService, obj3, cls, "onDestroy", bundle));
                                break;
                            }
                            break;
                        case 13:
                            if (obj3 != null) {
                                bundle3.putBundle("return", (Bundle) BRPluginService.access$500(bRPluginService, obj3, cls, "onPreview", bundle));
                                break;
                            }
                            break;
                    }
                } else {
                    boolean z = message.arg1 == 0;
                    Intent intent = (Intent) bundle.get("intent");
                    Object obj4 = bRPluginService.mBRPlugin;
                    Class cls2 = bRPluginService.mPluginClass;
                    if (obj4 != null && cls2 != null) {
                        ReflectUtils.invoke(obj4, cls2, "onReveiveMsg", new Class[]{Intent.class, Boolean.TYPE}, new Object[]{intent, Boolean.valueOf(z)});
                    }
                }
            } else if (obj3 != null) {
                bundle3.putBundle("return", (Bundle) BRPluginService.access$500(bRPluginService, obj3, cls, string, bundle));
            }
            if (message.arg1 == 1) {
                try {
                    messenger.send(Message.obtain(null, message.what, 1, 0, bundle3));
                } catch (RemoteException e) {
                    BRLog.e("BRPluginService", "returnMsg, e =" + e.getMessage());
                }
            }
        }
    }

    public static void access$1000(BRPluginService bRPluginService, int i, Bundle bundle, boolean z) throws RemoteException {
        Message messageObtain = Message.obtain(null, i, !z ? 1 : 0, 0, bundle);
        Messenger messenger = bRPluginService.mSendMessenger;
        if (messenger == null) {
            BRLog.e("BRPluginService", "mSendMessenger == null");
            return;
        }
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e) {
            BRLog.e("BRPluginService", "sendMsg, e =" + e.getMessage());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:9)(2:6|(1:8))|(4:74|10|11|(1:78))|(5:(2:35|(1:(1:38)(2:39|40))(3:76|41|42))(5:29|(2:31|(1:79)(1:34))|80|35|(0)(0))|72|63|67|(1:81)(2:70|71))(1:15)|43|(1:45)(1:46)|72|63|67|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0132, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0133, code lost:
    
        com.oplus.backup.sdk.common.utils.BRLog.e("BRPluginService", "load, e =" + r11.getMessage());
        r11 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle access$400(com.oplus.backup.sdk.component.BRPluginService r10, android.os.Bundle r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.backup.sdk.component.BRPluginService.access$400(com.oplus.backup.sdk.component.BRPluginService, android.os.Bundle):android.os.Bundle");
    }

    public static Object access$500(BRPluginService bRPluginService, Object obj, Class cls, String str, Bundle bundle) {
        if (obj == null || cls == null) {
            return null;
        }
        return ReflectUtils.invoke(obj, cls, str, new Class[]{Bundle.class}, new Object[]{bundle});
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BRPluginConfig getLocalPluginConfig() throws Throwable {
        String[] list;
        BRPluginConfig bRPluginConfig;
        String[] list2;
        Throwable th;
        InputStream inputStreamOpen;
        StringBuilder sb;
        ServiceInfo serviceInfo;
        Context applicationContext = getApplicationContext();
        BRPluginConfig[] bRPluginConfigArr = BRPluginSource.sBRPluginConfigs;
        int i = 0;
        if (bRPluginConfigArr != null) {
            bRPluginConfig = 0;
            break;
        }
        FileUtils.setPermissionsReadOnly(applicationContext.getDir("br_cache", 0).getAbsolutePath());
        BRPluginConfig[] bRPluginConfigArr2 = new BRPluginConfig[0];
        ArrayList arrayList = new ArrayList();
        try {
            list = applicationContext.getAssets().list("br_plugins");
        } catch (IOException e) {
            BRLog.e("BRPluginSource", "getLocalBRPlugins, e =" + e.getMessage());
            list = null;
        }
        if (list != null) {
            int length = list.length;
            int i2 = 0;
            while (i2 < length) {
                BRLog.d("BRPluginSource", list[i2]);
                try {
                    list2 = applicationContext.getAssets().list("br_plugins/" + list[i2]);
                } catch (IOException e2) {
                    BRLog.e("BRPluginSource", "getLocalBRPlugins, e =" + e2.getMessage());
                    list2 = null;
                }
                if (list2 != null) {
                    int length2 = list2.length;
                    for (int i3 = i; i3 < length2; i3++) {
                        if (list2[i3].endsWith(".config")) {
                            BRLog.d("BRPluginSource", list2[i3]);
                            try {
                                inputStreamOpen = applicationContext.getAssets().open("br_plugins/" + list[i2] + "/" + list2[i3]);
                                try {
                                    try {
                                        BRPluginConfig bRPluginConfig2 = BRPluginConfigParser.parse(inputStreamOpen);
                                        if (bRPluginConfig2 != null) {
                                            arrayList.add(bRPluginConfig2);
                                            BRLog.d("BRPluginSource", "add success");
                                        } else {
                                            BRLog.w("BRPluginSource", "BRPluginConfigParser.parse(inputStream) failed:");
                                        }
                                        if (inputStreamOpen != null) {
                                            try {
                                                inputStreamOpen.close();
                                            } catch (IOException e3) {
                                                e = e3;
                                                sb = new StringBuilder("getLocalBRPlugins, e =");
                                                sb.append(e.getMessage());
                                                BRLog.e("BRPluginSource", sb.toString());
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (inputStreamOpen == null) {
                                            throw th;
                                        }
                                        try {
                                            inputStreamOpen.close();
                                            throw th;
                                        } catch (IOException e4) {
                                            BRLog.e("BRPluginSource", "getLocalBRPlugins, e =" + e4.getMessage());
                                            throw th;
                                        }
                                    }
                                } catch (IOException e5) {
                                    e = e5;
                                    BRLog.e("BRPluginSource", "getLocalBRPlugins, e =" + e.getMessage());
                                    if (inputStreamOpen != null) {
                                        try {
                                            inputStreamOpen.close();
                                        } catch (IOException e6) {
                                            e = e6;
                                            sb = new StringBuilder("getLocalBRPlugins, e =");
                                            sb.append(e.getMessage());
                                            BRLog.e("BRPluginSource", sb.toString());
                                        }
                                    }
                                }
                            } catch (IOException e7) {
                                e = e7;
                                inputStreamOpen = null;
                            } catch (Throwable th3) {
                                th = th3;
                                inputStreamOpen = null;
                            }
                        }
                    }
                    i2++;
                    i = 0;
                }
            }
            bRPluginConfig = 0;
            bRPluginConfigArr = (BRPluginConfig[]) arrayList.toArray(new BRPluginConfig[arrayList.size()]);
            BRPluginSource.sBRPluginConfigs = bRPluginConfigArr;
        }
        bRPluginConfigArr = bRPluginConfigArr2;
        bRPluginConfig = 0;
        break;
        try {
            serviceInfo = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            BRLog.e("BRPluginService", "imposible! no this service? " + this + ", " + getClass());
            serviceInfo = bRPluginConfig;
        }
        if (serviceInfo != null) {
            BRPluginServiceInfo bRPluginServiceInfo = new BRPluginServiceInfo();
            bRPluginServiceInfo.mThreadID = -1;
            bRPluginServiceInfo.mUIGroup = -1;
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            bRPluginServiceInfo.mPackageName = str;
            bRPluginServiceInfo.mClassName = str2;
            Intent intent = new Intent();
            bRPluginServiceInfo.mIntent = intent;
            intent.setClassName(str, str2);
            bRPluginServiceInfo.setMetaData(serviceInfo.metaData);
            if (bRPluginConfigArr != null && bRPluginConfigArr.length > 0) {
                for (BRPluginConfig bRPluginConfig3 : bRPluginConfigArr) {
                    if (bRPluginServiceInfo.getUniqueID().equals(bRPluginConfig3.getUniqueID())) {
                        return bRPluginConfig3;
                    }
                }
            }
        }
        return bRPluginConfig;
    }

    public final Class findClass(BRPluginConfig bRPluginConfig, int i) {
        ClassLoader classLoader;
        BRPluginLoader bRPluginLoader = new BRPluginLoader();
        HashMap map = new HashMap();
        bRPluginLoader.mPluginMap = map;
        this.mLoader = bRPluginLoader;
        if (bRPluginConfig == null) {
            BRLog.e("BRPluginLoader", "pluginConfig is null!");
            classLoader = null;
        } else if (map.containsKey(bRPluginConfig)) {
            classLoader = (ClassLoader) map.get(bRPluginConfig);
        } else {
            BRLog.w("BRPluginLoader", "pluginConfig no dexPaths!");
            classLoader = getClassLoader();
            map.put(bRPluginConfig, classLoader);
        }
        this.mClassLoader = classLoader;
        if (i == 0) {
            this.mLoader.getClass();
            return BRPluginLoader.findClass(bRPluginConfig, classLoader, 0);
        }
        if (i != 1) {
            return null;
        }
        this.mLoader.getClass();
        return BRPluginLoader.findClass(bRPluginConfig, classLoader, 1);
    }

    public BRPluginLoader getBRPluginLoader() {
        return this.mLoader;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (this.mBinder == null) {
            if (BRLog.sLevel <= 4) {
                Log.i("BRPluginService", "onBind ");
            }
            this.mBinder = this.mMessenger.getBinder();
        }
        return this.mBinder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        BRLog.d("BRPluginService", "onCreate ");
        HandlerThread handlerThread = new HandlerThread("br_plugin_messager_thread");
        this.mSyncThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = new HandlerThread("br_plugin_async_thread");
        this.mAsyncThread = handlerThread2;
        handlerThread2.start();
        this.mAsyncHandler = new WorkHandler(this, this.mAsyncThread.getLooper());
        this.mSyncHandler = new WorkHandler(this, this.mSyncThread.getLooper());
        Looper mainLooper = getMainLooper();
        WorkHandler workHandler = this.mAsyncHandler;
        WorkHandler workHandler2 = this.mSyncHandler;
        MessengerHandler messengerHandler = new MessengerHandler(this, mainLooper);
        messengerHandler.mAsyncHandler = workHandler;
        messengerHandler.mSyncHandler = workHandler2;
        this.mHandler = messengerHandler;
        this.mMessenger = new Messenger(this.mHandler);
        BRPluginHandlerImpl bRPluginHandlerImpl = new BRPluginHandlerImpl();
        bRPluginHandlerImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBRPluginHandler = bRPluginHandlerImpl;
        InvocationBRPluginHandlerImpl invocationBRPluginHandlerImpl = new InvocationBRPluginHandlerImpl();
        invocationBRPluginHandlerImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInvocationBRPluginHandler = invocationBRPluginHandlerImpl;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (BRLog.sLevel <= 4) {
            Log.i("BRPluginService", "onDestroy");
        }
        HandlerThread handlerThread = this.mSyncThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        HandlerThread handlerThread2 = this.mAsyncThread;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
        }
    }
}
