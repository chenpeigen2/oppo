package com.oplus.ovoiceskillservice;

import android.app.Activity;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.oplus.ovoicecommon.AppUtils;
import com.oplus.ovoicecommon.BinderPool;
import com.oplus.ovoicecommon.IBinderCallback;
import com.oplus.ovoicemanager.service.ActionRequest;
import com.oplus.ovoicemanager.service.IBinderPool;
import com.oplus.ovoicemanager.service.IOVoiceSkillService;
import com.oplus.ovoiceskillservice.utils.ThreadTask;
import com.oplus.ovoiceskillservice.utils.ThreadTaskPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OVoiceSkillProxy {
    private static final int MAX_SESSION_COUNT = 30;
    private static final String SEPARATOR = ";";
    private static final String TAG = "OVSS.OVoiceSkillProxy";
    private static final OVoiceSkillProxy sInstance = new OVoiceSkillProxy();
    private BinderPool mBinderPool;
    private Context mContext;
    private IOVoiceSkillService mOVoiceSkillService = null;
    private Map<String, SkillSession> mSessionMap = new ConcurrentHashMap();
    private List<String> mSessionList = new ArrayList();
    private ThreadLocal<OVoiceConnectionCallback> localConnectionCallbacks = new ThreadLocal<>();
    private ConnectStatus mStatus = ConnectStatus.NONE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum ConnectStatus {
        NONE,
        INIT,
        CONNECTED,
        DISCONNECTED
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class ConnectedTask extends ThreadTask {
        public ConnectedTask() {
        }

        @Override // com.oplus.ovoiceskillservice.utils.ThreadTask
        public ThreadTask.TaskGuard guard() {
            Log.d(OVoiceSkillProxy.TAG, "guard, status:" + OVoiceSkillProxy.this.mStatus);
            return OVoiceSkillProxy.this.mStatus == ConnectStatus.CONNECTED ? ThreadTask.TaskGuard.ENTER : OVoiceSkillProxy.this.mStatus == ConnectStatus.DISCONNECTED ? ThreadTask.TaskGuard.DISCARD : ThreadTask.TaskGuard.RETRY;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InnerBinderCallback implements IBinderCallback {
        @Override // com.oplus.ovoicecommon.IBinderCallback
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d(OVoiceSkillProxy.TAG, "onServiceConnected");
            try {
                if (OVoiceSkillProxy.getInstance().mOVoiceSkillService == null) {
                    OVoiceSkillProxy oVoiceSkillProxy = OVoiceSkillProxy.getInstance();
                    BinderPool binderPool = OVoiceSkillProxy.getInstance().mBinderPool;
                    binderPool.getClass();
                    Log.d("OVSS.BinderPool", "queryBinder: skill_provider");
                    IBinderPool iBinderPool = binderPool.mBinderPool;
                    IBinder iBinderQueryBinder = null;
                    if (iBinderPool == null) {
                        Log.e("OVSS.BinderPool", "mBinderPool == null");
                    } else {
                        try {
                            iBinderQueryBinder = iBinderPool.queryBinder("skill_provider");
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                    }
                    oVoiceSkillProxy.mOVoiceSkillService = IOVoiceSkillService.Stub.asInterface(iBinderQueryBinder);
                }
                if (OVoiceSkillProxy.getInstance().mOVoiceSkillService == null) {
                    Log.d(OVoiceSkillProxy.TAG, "mOVoiceSkillService is null");
                    OVoiceSkillProxy.getInstance().mStatus = ConnectStatus.NONE;
                    OVoiceSkillProxy.sInstance.notifyAll();
                    return;
                }
                OVoiceSkillProxy.getInstance().mStatus = ConnectStatus.CONNECTED;
                OVoiceConnectionCallback oVoiceConnectionCallback = (OVoiceConnectionCallback) OVoiceSkillProxy.getInstance().localConnectionCallbacks.get();
                if (oVoiceConnectionCallback != null) {
                    oVoiceConnectionCallback.onServiceConnected();
                }
            } catch (Exception e2) {
                Log.e(OVoiceSkillProxy.TAG, "onServiceConnected error", e2);
            }
        }

        @Override // com.oplus.ovoicecommon.IBinderCallback
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(OVoiceSkillProxy.TAG, "onServiceDisconnected");
            try {
                OVoiceConnectionCallback oVoiceConnectionCallback = (OVoiceConnectionCallback) OVoiceSkillProxy.getInstance().localConnectionCallbacks.get();
                if (oVoiceConnectionCallback != null) {
                    oVoiceConnectionCallback.onServiceDisconnected();
                }
                OVoiceSkillProxy.getInstance().mStatus = ConnectStatus.DISCONNECTED;
                OVoiceSkillProxy.getInstance().mBinderPool = null;
                OVoiceSkillProxy.getInstance().mOVoiceSkillService = null;
            } catch (Exception e) {
                Log.e(OVoiceSkillProxy.TAG, "onServiceDisconnected error", e);
            }
        }
    }

    private void afterNewSkillSession(final SkillSession skillSession, boolean z) {
        if (skillSession == null) {
            Log.e(TAG, "session is null");
            return;
        }
        Log.e(TAG, "notifyNewSkillSession, processing");
        putSession(skillSession.mSessionCode, skillSession);
        Log.e(TAG, "before thread process: " + skillSession);
        ConnectedTask connectedTask = new ConnectedTask() { // from class: com.oplus.ovoiceskillservice.OVoiceSkillProxy.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(OVoiceSkillProxy.TAG, "thread begin -> registerPendingIntent");
                Log.e(OVoiceSkillProxy.TAG, "thread processing: " + skillSession);
                if (OVoiceSkillProxy.this.isStatusValid()) {
                    SkillSession skillSession2 = skillSession;
                    if (skillSession2.mSkillActionListener != null) {
                        String str = skillSession2.mCommand;
                        if (str != null && str.equals("set_value")) {
                            Log.e(OVoiceSkillProxy.TAG, ">>> onValueChanged");
                            Log.e(OVoiceSkillProxy.TAG, "thread processing mSkillActionListener: " + skillSession.mSkillActionListener);
                            SkillSession skillSession3 = skillSession;
                            skillSession3.mSkillActionListener.onValueChanged(skillSession3, skillSession3.mCmdData);
                            return;
                        }
                        Log.e(OVoiceSkillProxy.TAG, ">>> onSessionCreated");
                        Log.e(OVoiceSkillProxy.TAG, ">>> session.mSkillActionListener: " + skillSession.mSkillActionListener);
                        SkillSession skillSession4 = skillSession;
                        skillSession4.mSkillActionListener.onSessionCreated(skillSession4);
                        Log.e(OVoiceSkillProxy.TAG, "session.mUri: " + skillSession.mUri);
                    }
                }
            }
        };
        if (z) {
            ThreadTaskPool.add(connectedTask);
        } else {
            connectedTask.run();
        }
    }

    private synchronized boolean bindService(Context context) {
        ConnectStatus connectStatus = this.mStatus;
        if (connectStatus == ConnectStatus.CONNECTED) {
            Log.d(TAG, "already connected, return");
            return true;
        }
        ConnectStatus connectStatus2 = ConnectStatus.INIT;
        if (connectStatus == connectStatus2) {
            Log.d(TAG, "under initializing, waiting");
            return true;
        }
        this.mStatus = connectStatus2;
        this.mContext = context;
        InnerBinderCallback innerBinderCallback = new InnerBinderCallback();
        if (BinderPool.sInstance == null) {
            synchronized (BinderPool.class) {
                try {
                    if (BinderPool.sInstance == null) {
                        BinderPool binderPool = new BinderPool();
                        binderPool.mConnection = null;
                        binderPool.mContext = context;
                        binderPool.mBinderCallback = innerBinderCallback;
                        BinderPool.sInstance = binderPool;
                    }
                } finally {
                }
            }
        }
        BinderPool binderPool2 = BinderPool.sInstance;
        this.mBinderPool = binderPool2;
        if (binderPool2 == null) {
            Log.e(TAG, "mBinderPool is null");
            return false;
        }
        binderPool2.connectAndReleaseLock(sInstance);
        return true;
    }

    public static OVoiceSkillProxy getInstance() {
        return sInstance;
    }

    private String getSessionCodeByIntent(Intent intent) {
        Log.d(TAG, "getSessionCodeByIntent");
        if (intent != null) {
            return intent.getStringExtra("ovms_session_code");
        }
        return null;
    }

    public static long getVersionCode(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = null;
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo("com.oplus.ovoicemanager", 0);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        if (packageInfo == null) {
            return -1L;
        }
        Log.d(TAG, String.format("mVersionCode[%d]", Long.valueOf(packageInfo.getLongVersionCode())));
        return packageInfo.getLongVersionCode();
    }

    public static String getVersionName(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            packageInfo = null;
        } else {
            try {
                packageInfo = packageManager.getPackageInfo("com.oplus.ovoicemanager", 0);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        if (packageInfo == null) {
            return null;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("mVersionName[", packageInfo.versionName, "]", TAG);
        return packageInfo.versionName;
    }

    private boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isStatusValid() {
        if (this.mStatus != ConnectStatus.CONNECTED) {
            Log.e(TAG, "not valid status." + this.mStatus);
            return false;
        }
        if (this.mOVoiceSkillService == null) {
            Log.e(TAG, "mOVoiceSkillService is null.");
            return false;
        }
        if (this.mContext != null) {
            return true;
        }
        Log.d(TAG, "mContext is null.");
        return false;
    }

    private boolean newSkillSessionByActionRequest(ActionRequest actionRequest, SkillActionListener skillActionListener) {
        SkillSession skillSession = new SkillSession(actionRequest.getSessionCode(), actionRequest.getActionId(), skillActionListener);
        Log.d(TAG, "newSkillSessionByActionRequest, mContext: " + this.mContext);
        Context context = this.mContext;
        if (context == null) {
            return false;
        }
        if (!Activity.class.isAssignableFrom(context.getClass()) && Service.class.isAssignableFrom(this.mContext.getClass())) {
            skillSession.mContextType = "service";
        } else {
            skillSession.mContextType = "activity";
        }
        afterNewSkillSession(skillSession, false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean newSkillSessionById(String str, String str2, SkillActionListener skillActionListener) {
        Log.d(TAG, CarZone$$ExternalSyntheticOutline0.m("newSkillSession[", str, "] actionID[", str2, "]"));
        if (this.mContext == null || isEmpty(str)) {
            Log.d(TAG, "mContext or newSkillSession is null");
            return false;
        }
        SkillSession skillSession = new SkillSession(str, str2, skillActionListener);
        Log.d(TAG, "newSkillSessionById, mContext: " + this.mContext);
        if (!Activity.class.isAssignableFrom(this.mContext.getClass()) && Service.class.isAssignableFrom(this.mContext.getClass())) {
            skillSession.mContextType = "service";
        } else {
            skillSession.mContextType = "activity";
        }
        afterNewSkillSession(skillSession, true);
        return true;
    }

    private boolean newSkillSessionByIntent(Intent intent, SkillActionListener skillActionListener) {
        Log.d(TAG, "newSkillSessionByIntent");
        SkillSession skillSession = new SkillSession(getSessionCodeByIntent(intent), null, skillActionListener);
        Log.d(TAG, "newSkillSessionByIntent, skillActionListener: " + skillActionListener);
        Log.d(TAG, "newSkillSessionByIntent, mContext: " + this.mContext);
        Context context = this.mContext;
        if (context == null) {
            return false;
        }
        if (!Activity.class.isAssignableFrom(context.getClass()) && Service.class.isAssignableFrom(this.mContext.getClass())) {
            skillSession.mContextType = "service";
        } else {
            skillSession.mContextType = "activity";
        }
        if (intent.getData() != null) {
            skillSession.mUri = intent.getData().toString();
            ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("mUri: "), skillSession.mUri, TAG);
        }
        if (intent.getStringExtra("ovms_skill_cmd") != null) {
            skillSession.mCommand = intent.getStringExtra("ovms_skill_cmd");
            ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("mCommand: "), skillSession.mCommand, TAG);
        }
        if (intent.getStringExtra("ovms_skill_data") != null) {
            skillSession.mCmdData = intent.getStringExtra("ovms_skill_data");
            ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("mCmdData: "), skillSession.mCmdData, TAG);
        }
        afterNewSkillSession(skillSession, true);
        return true;
    }

    private void putSession(String str, final SkillSession skillSession) {
        if (str == null || skillSession == null) {
            return;
        }
        if (!this.mSessionList.contains(str)) {
            this.mSessionList.add(str);
        }
        if (this.mSessionList.size() > 30) {
            removeSession(this.mSessionList.get(0));
        }
        this.mSessionMap.put(str, skillSession);
        ThreadTaskPool.add(new ConnectedTask() { // from class: com.oplus.ovoiceskillservice.OVoiceSkillProxy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(OVoiceSkillProxy.TAG, "thread begin -> registerListener");
                if (OVoiceSkillProxy.this.mOVoiceSkillService != null && skillSession.mSkillActionListener != null) {
                    try {
                        OVoiceSkillProxy.this.mOVoiceSkillService.registerListener(skillSession.mSessionCode, new SkillListener() { // from class: com.oplus.ovoiceskillservice.OVoiceSkillProxy.1.1
                            @Override // com.oplus.ovoiceskillservice.SkillListener, com.oplus.ovoicemanager.service.ISkillListener
                            public void onCancel(String str2) {
                                Log.d(OVoiceSkillProxy.TAG, "onCancel");
                                skillSession.cancel();
                            }

                            @Override // com.oplus.ovoiceskillservice.SkillListener, com.oplus.ovoicemanager.service.ISkillListener
                            public void onValueChanged(String str2, String str3) {
                                Log.d(OVoiceSkillProxy.TAG, "onValueChanged, sessionCode:" + str2 + ", json:" + str3);
                                skillSession.changeValue(str3);
                            }
                        });
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    Log.d(OVoiceSkillProxy.TAG, "thread end   -> registerListener");
                    return;
                }
                Log.d(OVoiceSkillProxy.TAG, "mOVoiceSkillService: " + OVoiceSkillProxy.this.mOVoiceSkillService + "; skillActionListener: " + skillSession.mSkillActionListener);
            }
        });
    }

    private void removeSession(String str) {
        if (str == null) {
            return;
        }
        this.mSessionMap.get(str).finish();
        this.mSessionList.remove(str);
        this.mSessionMap.remove(str);
    }

    public void deinitialize() {
        Log.d(TAG, "deinitialize");
        try {
            ThreadTaskPool.add(new ThreadTask() { // from class: com.oplus.ovoiceskillservice.OVoiceSkillProxy.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Log.d(OVoiceSkillProxy.TAG, "start deinitialize thread");
                        if (OVoiceSkillProxy.this.mOVoiceSkillService != null && OVoiceSkillProxy.this.mContext != null) {
                            Log.d(OVoiceSkillProxy.TAG, "mOVoiceSkillService.unregisterActionExecutionListenerByAppID, mContext: " + OVoiceSkillProxy.this.mContext);
                            OVoiceSkillProxy.this.mOVoiceSkillService.unregisterActionExecutionListenerByAppID(AppUtils.getAppID(OVoiceSkillProxy.this.mContext));
                            OVoiceSkillProxy.this.mOVoiceSkillService = null;
                        }
                        if (OVoiceSkillProxy.this.mBinderPool != null) {
                            Log.d(OVoiceSkillProxy.TAG, "mBinderPool.disconnect");
                            BinderPool binderPool = OVoiceSkillProxy.this.mBinderPool;
                            BinderPool.AnonymousClass1 anonymousClass1 = binderPool.mConnection;
                            if (anonymousClass1 != null) {
                                Context context = binderPool.mContext;
                                if (context != null) {
                                    context.unbindService(anonymousClass1);
                                }
                                binderPool.mConnection = null;
                            }
                            binderPool.mContext = null;
                            OVoiceSkillProxy.this.mBinderPool = null;
                        }
                        OVoiceSkillProxy.this.mStatus = ConnectStatus.NONE;
                        Iterator it = OVoiceSkillProxy.this.mSessionMap.values().iterator();
                        while (it.hasNext()) {
                            ((SkillSession) it.next()).finish();
                        }
                        OVoiceSkillProxy.this.mSessionList.clear();
                        OVoiceSkillProxy.this.mSessionMap.clear();
                        OVoiceSkillProxy.this.mContext = null;
                    } catch (Exception e) {
                        Log.e(OVoiceSkillProxy.TAG, "deinitialize thread process error", e);
                    }
                }
            });
            ThreadTaskPool.shutdownAndWait(500L, sInstance);
            this.localConnectionCallbacks.remove();
        } catch (Exception e) {
            Log.e(TAG, "ThreadTaskPool error", e);
            this.localConnectionCallbacks.remove();
        }
    }

    public IOVoiceSkillService getOVoiceSkillService() {
        return sInstance.mOVoiceSkillService;
    }

    public ISkillSession getSession(String str) {
        if (str == null) {
            return null;
        }
        return this.mSessionMap.get(str);
    }

    public boolean initialize(Context context, OVoiceConnectionCallback oVoiceConnectionCallback) {
        Log.d(TAG, "initialize");
        this.localConnectionCallbacks.set(oVoiceConnectionCallback);
        ThreadTaskPool.start();
        return bindService(context);
    }

    public boolean initializeByOVoiceSkillService(Context context, IOVoiceSkillService iOVoiceSkillService, OVoiceConnectionCallback oVoiceConnectionCallback) {
        Log.d(TAG, "initializeByOVoiceSkillService");
        ConnectStatus connectStatus = this.mStatus;
        ConnectStatus connectStatus2 = ConnectStatus.CONNECTED;
        if (connectStatus == connectStatus2) {
            return true;
        }
        this.mContext = context;
        this.mStatus = connectStatus2;
        this.mOVoiceSkillService = iOVoiceSkillService;
        if (oVoiceConnectionCallback != null) {
            this.localConnectionCallbacks.set(oVoiceConnectionCallback);
            oVoiceConnectionCallback.onServiceConnected();
        }
        return true;
    }

    public boolean newSkillSession(Intent intent, SkillActionListener skillActionListener) {
        return newSkillSessionByIntent(intent, skillActionListener);
    }

    public boolean registerActionExecutionCallback(String str, final SkillActionListener skillActionListener) {
        BluetoothUtils$$ExternalSyntheticOutline0.m("registerActionExecutionCallback actionIDs[", str, "]", TAG);
        if (isEmpty(str)) {
            Log.e(TAG, "actionIDs is null or empty");
            return false;
        }
        if (skillActionListener == null) {
            Log.e(TAG, "skillActionListener is null");
            return false;
        }
        if (!isStatusValid()) {
            return false;
        }
        String appID = AppUtils.getAppID(this.mContext);
        Log.d(TAG, CarZone$$ExternalSyntheticOutline0.m("registerActionExecutionCallback, packageName[", AppUtils.getPackageName(this.mContext), "]appName[", appID, "]"));
        try {
            this.mOVoiceSkillService.registerActionExecutionListener(appID, str, new SkillListener() { // from class: com.oplus.ovoiceskillservice.OVoiceSkillProxy.4
                @Override // com.oplus.ovoiceskillservice.SkillListener, com.oplus.ovoicemanager.service.ISkillListener
                public void onActionExecution(String str2, String str3, final String str4) {
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("onActionExecution: [", str2, "][", str3, "][");
                    sbM.append(str4);
                    sbM.append("]");
                    Log.d(OVoiceSkillProxy.TAG, sbM.toString());
                    if (OVoiceSkillProxy.this.mStatus != ConnectStatus.CONNECTED) {
                        Log.d(OVoiceSkillProxy.TAG, "mStatus != ConnectStatus.CONNECTED, reconnect");
                        OVoiceSkillProxy oVoiceSkillProxy = OVoiceSkillProxy.this;
                        oVoiceSkillProxy.initialize(oVoiceSkillProxy.mContext, (OVoiceConnectionCallback) OVoiceSkillProxy.this.localConnectionCallbacks.get());
                    }
                    if (OVoiceSkillProxy.this.newSkillSessionById(str2, str3, new SkillActionListener() { // from class: com.oplus.ovoiceskillservice.OVoiceSkillProxy.4.1
                        @Override // com.oplus.ovoiceskillservice.SkillActionListener
                        public void onActionExecution(ISkillSession iSkillSession, String str5) {
                            skillActionListener.onActionExecution(iSkillSession, str5);
                        }

                        @Override // com.oplus.ovoiceskillservice.SkillActionListener
                        public void onCancel(ISkillSession iSkillSession) {
                            skillActionListener.onCancel(iSkillSession);
                        }

                        @Override // com.oplus.ovoiceskillservice.SkillActionListener
                        public void onSessionCreated(ISkillSession iSkillSession) {
                            skillActionListener.onActionExecution(iSkillSession, str4);
                        }

                        @Override // com.oplus.ovoiceskillservice.SkillActionListener
                        public void onValueChanged(ISkillSession iSkillSession, String str5) {
                            skillActionListener.onValueChanged(iSkillSession, str5);
                        }
                    })) {
                        Log.e(OVoiceSkillProxy.TAG, "newSkillSessionById succeed.");
                    }
                }

                @Override // com.oplus.ovoiceskillservice.SkillListener, com.oplus.ovoicemanager.service.ISkillListener
                public void onCancel(String str2) {
                    Log.d(OVoiceSkillProxy.TAG, "onCancel");
                    ISkillSession session = OVoiceSkillProxy.this.getSession(str2);
                    if (session != null) {
                        session.cancel();
                    }
                }

                @Override // com.oplus.ovoiceskillservice.SkillListener, com.oplus.ovoicemanager.service.ISkillListener
                public void onValueChanged(String str2, String str3) {
                    Log.d(OVoiceSkillProxy.TAG, String.format("onValueChanged: [%s][%s][%s]", str2, str3));
                    ISkillSession session = OVoiceSkillProxy.this.getSession(str2);
                    if (session != null) {
                        skillActionListener.onValueChanged(session, str3);
                        return;
                    }
                    Log.e(OVoiceSkillProxy.TAG, "invalid result, ignore. sessionCode[" + str2 + "]");
                }
            });
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "RemoteException,appID[" + appID + "]");
            e.printStackTrace();
            return false;
        }
    }

    public boolean unregisterActionExecutionCallback(String str) {
        BluetoothUtils$$ExternalSyntheticOutline0.m("unregisterActionExecutionCallback, actionIDs[", str, "]", TAG);
        if (isEmpty(str)) {
            Log.e(TAG, "actionIDs is null or empty");
            return false;
        }
        if (!isStatusValid()) {
            return false;
        }
        String appID = AppUtils.getAppID(this.mContext);
        Log.d(TAG, CarZone$$ExternalSyntheticOutline0.m("unregisterActionExecutionCallback,packageName[", AppUtils.getPackageName(this.mContext), "]appName[", appID, "]"));
        try {
            this.mOVoiceSkillService.unregisterActionExecutionListener(appID, str);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "RemoteException,appID[" + appID + "]");
            e.printStackTrace();
            return false;
        }
    }

    public boolean newSkillSession(ActionRequest actionRequest, SkillActionListener skillActionListener) {
        return newSkillSessionByActionRequest(actionRequest, skillActionListener);
    }

    public boolean newSkillSession(String str, String str2, SkillActionListener skillActionListener) {
        return newSkillSessionById(str, str2, skillActionListener);
    }

    public boolean unregisterActionExecutionCallback(List<String> list) {
        String str = (String) list.stream().collect(Collectors.joining(SEPARATOR));
        BluetoothUtils$$ExternalSyntheticOutline0.m("unregisterActionExecutionCallback, actionIDs[", str, "]", TAG);
        return unregisterActionExecutionCallback(str);
    }

    public boolean unregisterActionExecutionCallback() {
        Log.d(TAG, "unregisterAllActionExecutionCallback");
        if (!isStatusValid()) {
            return false;
        }
        String appID = AppUtils.getAppID(this.mContext);
        Log.d(TAG, CarZone$$ExternalSyntheticOutline0.m("unregisterAllActionExecutionCallback,packageName[", AppUtils.getPackageName(this.mContext), "]appName[", appID, "]"));
        try {
            this.mOVoiceSkillService.unregisterActionExecutionListenerByAppID(appID);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "RemoteException,appID[" + appID + "]");
            e.printStackTrace();
            return false;
        }
    }

    public boolean registerActionExecutionCallback(List<String> list, SkillActionListener skillActionListener) {
        String str = (String) list.stream().collect(Collectors.joining(SEPARATOR));
        BluetoothUtils$$ExternalSyntheticOutline0.m("registerActionExecutionCallback actionIDs[", str, "]", TAG);
        return registerActionExecutionCallback(str, skillActionListener);
    }
}
