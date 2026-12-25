package com.oplus.flashback.monitor;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.dispatch.OCDHandler;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.manager.FlavorsHelper;
import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.monitor.MonitorController;
import com.oplus.flashback.seedling.SeedlingDataController;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbackmsgsdk.BasicMessage;
import com.oplus.flashbackmsgsdk.IMonitorListener;
import com.oplus.flashbackmsgsdk.IMonitorService;
import com.oplus.flashbackmsgsdk.ISendCallback;
import com.oplus.flashbackmsgsdk.MessageStub;
import com.oplus.flashbackmsgsdk.MessageTag;
import com.oplus.flashbackmsgsdk.MonitorOptions;
import com.oplus.flashbacksdk.IViewsSession;
import com.oplus.os.OplusBuild;
import com.oplus.pantanal.seedling.intelligent.IntelligentData;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.oplus.refreshrate.AdfrV32FrameRateUtils;
import com.oplus.utrace.lib.PackageNames;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MonitorManager implements IDumper {
    public static final List CONTENTS_AUTO_NAVI_TAKE_TAXI = new ArrayList();
    public Uri domainSwitchListUri;
    public Uri domainSwitchUri;
    public boolean isDomainSwitchReliable;
    public boolean isMasterSwitchReliable;
    public boolean isSeedlingSupportReliable;
    public int mActionId;
    public AnonymousClass3 mAirViewMainSwitchObserver;
    public boolean mAirViewMainSwitchObserverRegistered;
    public boolean mAutoNaviObserverRegistered;
    public Context mContext;
    public SimpleDateFormat mDateFormatter;
    public List mDomainList;
    public AnonymousClass3 mDomainSwitchObserver;
    public MessageStub mLastMessageStub;
    public long mLastTimeNaviUpdate;
    public ViewState mLastViewState;
    public AnonymousClass3 mMasterSwitchObserver;
    public Map mMessageMap;
    public AnonymousClass1 mMonitorCallback;
    public MonitorController mMonitorController;
    public MonitorHandler mMonitorHandler;
    public MonitorHelper mMonitorHelper;
    public IBinder mMonitorService;
    public int mRegisterRetryCount;
    public boolean mScreenOn;
    public boolean masterSwitchOpen;
    public Uri masterSwitchUri;
    public Uri masterSwitchUriNew;
    public boolean navigationSwitchOpen;
    public boolean supportSeedling;
    public boolean takeTaxiSwitchOpen;
    public long topMessageId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.monitor.MonitorManager$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Handler.Callback {
        public /* synthetic */ MonitorManager this$0;

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            MonitorManager monitorManager = this.this$0;
            Object obj = message.obj;
            if (obj != null) {
                if (obj instanceof MessageStub) {
                    MessageStub messageStub = (MessageStub) obj;
                    LogUtils.d("MonitorManager", "handle message: " + messageStub);
                    OCDHandler oCDHandler = monitorManager.mMonitorController.mHandler;
                    oCDHandler.obtainMessage(1, messageStub).sendToTarget();
                    if (MonitorController.TAG_REMOTE_CALLBACK_MAP.size() > 0) {
                        int tag = messageStub.getMessage().getTag();
                        for (Integer num : MessageTag.TAGS) {
                            int iIntValue = num.intValue();
                            if ((tag & iIntValue) != 0 && MonitorController.TAG_REMOTE_CALLBACK_MAP.containsKey(num)) {
                                Message messageObtainMessage = oCDHandler.obtainMessage(2, messageStub);
                                messageObtainMessage.arg1 = iIntValue;
                                messageObtainMessage.sendToTarget();
                            }
                        }
                    }
                    HashMap map = MonitorController.PACKAGE_REMOTE_CALLBACK_MAP;
                    if (!map.isEmpty()) {
                        String packageName = messageStub.getMessage().getPackageName();
                        if (map.containsKey(packageName)) {
                            Message messageObtainMessage2 = oCDHandler.obtainMessage(3, messageStub);
                            Bundle bundle = new Bundle();
                            bundle.putString("package", packageName);
                            messageObtainMessage2.setData(bundle);
                            messageObtainMessage2.sendToTarget();
                            return true;
                        }
                    }
                }
            } else if (message.what == 200) {
                monitorManager.checkAndEnableMainSwitch();
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.monitor.MonitorManager$2, reason: invalid class name */
    class AnonymousClass2 extends IMonitorService.Stub {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$registerListener$0(IMonitorListener iMonitorListener) {
            MonitorManager.this.mMonitorController.getClass();
            RemoteCallbackList remoteCallbackList = MonitorController.REMOTE_CALLBACK_LIST;
            synchronized (remoteCallbackList) {
                if (iMonitorListener != null) {
                    try {
                        remoteCallbackList.register(iMonitorListener);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            MonitorController.checkCallbackIfEmpty();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$registerListenerWithOption$1(IMonitorListener iMonitorListener, Bundle bundle) {
            MonitorOptions monitorOptions;
            MonitorController monitorController = MonitorManager.this.mMonitorController;
            if (bundle != null) {
                monitorOptions = new MonitorOptions();
                monitorOptions.mMonitorSize = 4;
                monitorOptions.mIgnoreMedia = false;
                monitorOptions.mMonitorTarget = Integer.MAX_VALUE;
                monitorOptions.mMonitorTag = Integer.MAX_VALUE;
                monitorOptions.mMonitorPackage = "";
                monitorOptions.mMonitorSize = bundle.getInt("monitor.monitor_size", 4);
                monitorOptions.mIgnoreMedia = bundle.getBoolean("monitor.ignore_media", false);
                monitorOptions.mMonitorTarget = bundle.getInt("monitor.target", Integer.MAX_VALUE);
                monitorOptions.mMonitorTag = bundle.getInt("monitor.tag", Integer.MAX_VALUE);
                monitorOptions.mMonitorPackage = bundle.getString("monitor.package", "");
            } else {
                monitorOptions = null;
            }
            monitorController.getClass();
            RemoteCallbackList remoteCallbackList = MonitorController.REMOTE_CALLBACK_LIST;
            synchronized (remoteCallbackList) {
                if (iMonitorListener != null) {
                    try {
                        remoteCallbackList.register(iMonitorListener);
                        MonitorController.MONITOR_OPTIONS_LIST.put(iMonitorListener, monitorOptions);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            MonitorController.checkCallbackIfEmpty();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$registerPackageListener$5(String str, IMonitorListener iMonitorListener) {
            MonitorManager.this.mMonitorController.getClass();
            HashMap map = MonitorController.PACKAGE_REMOTE_CALLBACK_MAP;
            synchronized (map) {
                if (iMonitorListener != null) {
                    try {
                        if (!TextUtils.isEmpty(str)) {
                            RemoteCallbackList remoteCallbackList = (RemoteCallbackList) map.get(str);
                            if (remoteCallbackList == null) {
                                remoteCallbackList = new RemoteCallbackList();
                                map.put(str, remoteCallbackList);
                            }
                            remoteCallbackList.register(iMonitorListener);
                            MonitorController.checkCallbackIfEmpty();
                        }
                    } finally {
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$registerTagListener$3(int i, IMonitorListener iMonitorListener) {
            MonitorManager.this.mMonitorController.getClass();
            synchronized (MonitorController.TAG_REMOTE_CALLBACK_MAP) {
                try {
                    if (iMonitorListener == null) {
                        return;
                    }
                    for (Integer num : MessageTag.TAGS) {
                        if ((num.intValue() & i) != 0) {
                            HashMap map = MonitorController.TAG_REMOTE_CALLBACK_MAP;
                            RemoteCallbackList remoteCallbackList = (RemoteCallbackList) map.get(num);
                            if (remoteCallbackList == null) {
                                remoteCallbackList = new RemoteCallbackList();
                                map.put(num, remoteCallbackList);
                            }
                            remoteCallbackList.register(iMonitorListener);
                        }
                    }
                    MonitorController.checkCallbackIfEmpty();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$unregisterListener$2(IMonitorListener iMonitorListener) {
            MonitorManager.this.mMonitorController.getClass();
            RemoteCallbackList remoteCallbackList = MonitorController.REMOTE_CALLBACK_LIST;
            synchronized (remoteCallbackList) {
                if (iMonitorListener != null) {
                    try {
                        remoteCallbackList.unregister(iMonitorListener);
                        MonitorController.MONITOR_OPTIONS_LIST.remove(iMonitorListener);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            MonitorController.checkCallbackIfEmpty();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$unregisterPackageListener$6(String str, IMonitorListener iMonitorListener) {
            MonitorManager.this.mMonitorController.getClass();
            HashMap map = MonitorController.PACKAGE_REMOTE_CALLBACK_MAP;
            synchronized (map) {
                if (iMonitorListener != null) {
                    try {
                        if (!map.isEmpty() && !TextUtils.isEmpty(str)) {
                            RemoteCallbackList remoteCallbackList = (RemoteCallbackList) map.get(str);
                            if (remoteCallbackList != null) {
                                remoteCallbackList.unregister(iMonitorListener);
                            }
                            MonitorController.checkCallbackIfEmpty();
                        }
                    } finally {
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$unregisterTagListener$4(int i, IMonitorListener iMonitorListener) {
            RemoteCallbackList remoteCallbackList;
            MonitorManager.this.mMonitorController.getClass();
            HashMap map = MonitorController.TAG_REMOTE_CALLBACK_MAP;
            synchronized (map) {
                if (iMonitorListener != null) {
                    try {
                        if (map.size() > 0) {
                            for (Integer num : MessageTag.TAGS) {
                                if ((num.intValue() & i) != 0 && (remoteCallbackList = (RemoteCallbackList) MonitorController.TAG_REMOTE_CALLBACK_MAP.get(num)) != null) {
                                    remoteCallbackList.unregister(iMonitorListener);
                                }
                            }
                            MonitorController.checkCallbackIfEmpty();
                        }
                    } finally {
                    }
                }
            }
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public boolean isSupported() {
            boolean featureEnable = FlashBackModule.INSTANCE.getFeatureEnable();
            ConfigurationManager$$ExternalSyntheticOutline0.m("check if feature supported: ", "MonitorManager", featureEnable);
            return featureEnable;
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService.Stub, android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (isSupported()) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            LogUtils.d("MonitorManager", "mMonitorService onTransact feature not support just return!");
            return false;
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void registerListener(IMonitorListener iMonitorListener) {
            LogUtils.d("MonitorManager", "registerListener");
            MonitorManager.this.checkCaller(Binder.getCallingUid());
            if (!isSupported()) {
                LogUtils.d("MonitorManager", "registerListener feature not support just return!");
                MonitorManager.access$100(MonitorManager.this, iMonitorListener);
                return;
            }
            MonitorHandler monitorHandler = MonitorManager.this.mMonitorHandler;
            MonitorManager$2$$ExternalSyntheticLambda0 monitorManager$2$$ExternalSyntheticLambda0 = new MonitorManager$2$$ExternalSyntheticLambda0(1);
            monitorManager$2$$ExternalSyntheticLambda0.f$0 = this;
            monitorManager$2$$ExternalSyntheticLambda0.f$1 = iMonitorListener;
            VarHandle.storeStoreFence();
            monitorHandler.post(monitorManager$2$$ExternalSyntheticLambda0);
            MonitorManager.access$300(MonitorManager.this);
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void registerListenerWithOption(IMonitorListener iMonitorListener, Bundle bundle) {
            LogUtils.d("MonitorManager", "registerListenerWithOption bundle : " + bundle);
            MonitorManager.this.checkCaller(Binder.getCallingUid());
            if (!isSupported()) {
                LogUtils.d("MonitorManager", "registerListenerWithOption feature not support just return!");
                MonitorManager.access$100(MonitorManager.this, iMonitorListener);
                return;
            }
            MonitorHandler monitorHandler = MonitorManager.this.mMonitorHandler;
            MonitorManager$2$$ExternalSyntheticLambda3 monitorManager$2$$ExternalSyntheticLambda3 = new MonitorManager$2$$ExternalSyntheticLambda3(2);
            monitorManager$2$$ExternalSyntheticLambda3.f$0 = this;
            monitorManager$2$$ExternalSyntheticLambda3.f$2 = iMonitorListener;
            monitorManager$2$$ExternalSyntheticLambda3.f$1 = bundle;
            VarHandle.storeStoreFence();
            monitorHandler.post(monitorManager$2$$ExternalSyntheticLambda3);
            MonitorManager.access$300(MonitorManager.this);
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void registerPackageListener(String str, IMonitorListener iMonitorListener) {
            LogUtils.d("MonitorManager", "registerPackageListener packageName : " + str + " listener : " + iMonitorListener);
            boolean zIsSupported = isSupported();
            MonitorManager monitorManager = MonitorManager.this;
            if (!zIsSupported) {
                MonitorManager.access$100(monitorManager, iMonitorListener);
                LogUtils.d("MonitorManager", "registerPackageListener feature not support just return!");
                return;
            }
            MonitorHandler monitorHandler = monitorManager.mMonitorHandler;
            MonitorManager$2$$ExternalSyntheticLambda3 monitorManager$2$$ExternalSyntheticLambda3 = new MonitorManager$2$$ExternalSyntheticLambda3(1);
            monitorManager$2$$ExternalSyntheticLambda3.f$0 = this;
            monitorManager$2$$ExternalSyntheticLambda3.f$1 = str;
            monitorManager$2$$ExternalSyntheticLambda3.f$2 = iMonitorListener;
            VarHandle.storeStoreFence();
            monitorHandler.post(monitorManager$2$$ExternalSyntheticLambda3);
            MonitorManager.access$300(MonitorManager.this);
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void registerTagListener(int i, IMonitorListener iMonitorListener) {
            LogUtils.d("MonitorManager", "registerTagListener listener. tag: ".concat(MessageTag.tagToString(i)));
            boolean zIsSupported = isSupported();
            MonitorManager monitorManager = MonitorManager.this;
            if (!zIsSupported) {
                MonitorManager.access$100(monitorManager, iMonitorListener);
                LogUtils.d("MonitorManager", "registerTagListener feature not support just return!");
                return;
            }
            MonitorHandler monitorHandler = monitorManager.mMonitorHandler;
            MonitorManager$$ExternalSyntheticLambda2 monitorManager$$ExternalSyntheticLambda2 = new MonitorManager$$ExternalSyntheticLambda2(1);
            monitorManager$$ExternalSyntheticLambda2.f$0 = this;
            monitorManager$$ExternalSyntheticLambda2.f$2 = i;
            monitorManager$$ExternalSyntheticLambda2.f$1 = iMonitorListener;
            VarHandle.storeStoreFence();
            monitorHandler.post(monitorManager$$ExternalSyntheticLambda2);
            MonitorManager.access$300(MonitorManager.this);
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void send(MessageStub messageStub, int i, ISendCallback iSendCallback) {
            LogUtils.d("MonitorManager", "send button id: " + i + " MessageStub : " + messageStub);
            boolean zIsSupported = isSupported();
            MonitorManager monitorManager = MonitorManager.this;
            if (!zIsSupported) {
                List list = MonitorManager.CONTENTS_AUTO_NAVI_TAKE_TAXI;
                monitorManager.getClass();
                MonitorManager.sendCallbackIfNeed(iSendCallback, 8);
                LogUtils.d("MonitorManager", "send feature not support just return!");
                return;
            }
            List list2 = MonitorManager.CONTENTS_AUTO_NAVI_TAKE_TAXI;
            monitorManager.getClass();
            if (messageStub == null) {
                if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
                    LogUtils.e("MonitorManager", "message is null, binder call fail?");
                }
                MonitorManager.sendCallbackIfNeed(iSendCallback, 4);
                return;
            }
            int template = messageStub.getMessage().getTemplate();
            if (template != 2 && template != 3 && template != 4 && template != 5) {
                if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
                    LogUtils.e("MonitorManager", "no button message call button event, skip...");
                }
                MonitorManager.sendCallbackIfNeed(iSendCallback, 6);
                return;
            }
            long messageId = messageStub.getMessage().getMessageId();
            if (messageStub.getMessage().getUid() < 1000 && messageStub.getMessage().getUid() > 0) {
                i = messageStub.getMessage().getUid();
            }
            for (MessageContainer messageContainer : monitorManager.mMessageMap.values()) {
                if (messageContainer.getStub().getMessage().getMessageId() == messageId) {
                    try {
                        if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
                            LogUtils.d("MonitorManager", "notifyButtonEvent onClick " + i);
                        }
                        messageContainer.getSession().onClick(i);
                        MonitorManager.sendCallbackIfNeed(iSendCallback, 0);
                    } catch (RemoteException e) {
                        MonitorManager.sendCallbackIfNeed(iSendCallback, 4);
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void unregisterListener(IMonitorListener iMonitorListener) {
            LogUtils.d("MonitorManager", "unregisterListener");
            boolean zIsSupported = isSupported();
            MonitorManager monitorManager = MonitorManager.this;
            if (!zIsSupported) {
                MonitorManager.access$100(monitorManager, iMonitorListener);
                LogUtils.d("MonitorManager", "unregisterListener feature not support just return!");
                return;
            }
            MonitorHandler monitorHandler = monitorManager.mMonitorHandler;
            MonitorManager$2$$ExternalSyntheticLambda0 monitorManager$2$$ExternalSyntheticLambda0 = new MonitorManager$2$$ExternalSyntheticLambda0(0);
            monitorManager$2$$ExternalSyntheticLambda0.f$0 = this;
            monitorManager$2$$ExternalSyntheticLambda0.f$1 = iMonitorListener;
            VarHandle.storeStoreFence();
            monitorHandler.post(monitorManager$2$$ExternalSyntheticLambda0);
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void unregisterPackageListener(String str, IMonitorListener iMonitorListener) {
            LogUtils.d("MonitorManager", "unregisterPackageListener packageName : " + str + " listener : " + iMonitorListener);
            boolean zIsSupported = isSupported();
            MonitorManager monitorManager = MonitorManager.this;
            if (!zIsSupported) {
                MonitorManager.access$100(monitorManager, iMonitorListener);
                LogUtils.d("MonitorManager", "unregisterPackageListener feature not support just return!");
                return;
            }
            MonitorHandler monitorHandler = monitorManager.mMonitorHandler;
            MonitorManager$2$$ExternalSyntheticLambda3 monitorManager$2$$ExternalSyntheticLambda3 = new MonitorManager$2$$ExternalSyntheticLambda3(0);
            monitorManager$2$$ExternalSyntheticLambda3.f$0 = this;
            monitorManager$2$$ExternalSyntheticLambda3.f$1 = str;
            monitorManager$2$$ExternalSyntheticLambda3.f$2 = iMonitorListener;
            VarHandle.storeStoreFence();
            monitorHandler.post(monitorManager$2$$ExternalSyntheticLambda3);
        }

        @Override // com.oplus.flashbackmsgsdk.IMonitorService
        public void unregisterTagListener(int i, IMonitorListener iMonitorListener) {
            LogUtils.d("MonitorManager", "unregisterTagListener listener. tag: ".concat(MessageTag.tagToString(i)));
            boolean zIsSupported = isSupported();
            MonitorManager monitorManager = MonitorManager.this;
            if (!zIsSupported) {
                MonitorManager.access$100(monitorManager, iMonitorListener);
                LogUtils.d("MonitorManager", "unregisterTagListener feature not support just return!");
                return;
            }
            MonitorHandler monitorHandler = monitorManager.mMonitorHandler;
            MonitorManager$$ExternalSyntheticLambda2 monitorManager$$ExternalSyntheticLambda2 = new MonitorManager$$ExternalSyntheticLambda2(2);
            monitorManager$$ExternalSyntheticLambda2.f$0 = this;
            monitorManager$$ExternalSyntheticLambda2.f$2 = i;
            monitorManager$$ExternalSyntheticLambda2.f$1 = iMonitorListener;
            VarHandle.storeStoreFence();
            monitorHandler.post(monitorManager$$ExternalSyntheticLambda2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.monitor.MonitorManager$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass3 extends ContentObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ MonitorManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(MonitorManager monitorManager, int i) {
            super(null);
            this.$r8$classId = i;
            this.this$0 = monitorManager;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    super.onChange(z);
                    LogUtils.d("MonitorManager", "masterSwitch selfChange : " + z);
                    Handler handler = BgHandlerThread.getInstance().getHandler();
                    MonitorManager$3$$ExternalSyntheticLambda0 monitorManager$3$$ExternalSyntheticLambda0 = new MonitorManager$3$$ExternalSyntheticLambda0(0);
                    monitorManager$3$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler.post(monitorManager$3$$ExternalSyntheticLambda0);
                    break;
                case 1:
                    super.onChange(z);
                    LogUtils.d("MonitorManager", "domainSwitch selfChange : " + z);
                    Handler handler2 = BgHandlerThread.getInstance().getHandler();
                    MonitorManager$3$$ExternalSyntheticLambda0 monitorManager$3$$ExternalSyntheticLambda02 = new MonitorManager$3$$ExternalSyntheticLambda0(1);
                    monitorManager$3$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler2.post(monitorManager$3$$ExternalSyntheticLambda02);
                    break;
                default:
                    super.onChange(z);
                    LogUtils.d("MonitorManager", "mAirViewMainSwitchObserver onChange !");
                    if (this.this$0.mMonitorHandler.hasMessages(200)) {
                        this.this$0.mMonitorHandler.removeMessages(200);
                    }
                    this.this$0.mMonitorHandler.sendEmptyMessage(200);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MonitorHandler extends OCDHandler {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Singleton {
        public static final MonitorManager INSTANCE;

        static {
            MonitorManager monitorManager = new MonitorManager();
            monitorManager.mMessageMap = new LinkedHashMap();
            monitorManager.topMessageId = 0L;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = monitorManager;
            VarHandle.storeStoreFence();
            monitorManager.mMonitorCallback = anonymousClass1;
            monitorManager.masterSwitchOpen = true;
            monitorManager.navigationSwitchOpen = true;
            monitorManager.takeTaxiSwitchOpen = true;
            monitorManager.masterSwitchUri = Uri.parse("content://".concat("com.oplus.advice.settings").concat("/").concat("master_switch_status"));
            monitorManager.masterSwitchUriNew = Uri.parse("content://".concat("com.oplus.advice.settings.combine.external.pas").concat("/").concat("master_switch_status"));
            monitorManager.domainSwitchUri = Uri.parse("content://com.oplus.pantanal.ums.settings/query_subdomain_switch");
            monitorManager.domainSwitchListUri = Uri.parse("content://com.oplus.pantanal.ums.settings");
            monitorManager.mDomainList = new ArrayList();
            monitorManager.mScreenOn = true;
            monitorManager.mLastTimeNaviUpdate = -1L;
            monitorManager.mDateFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            monitorManager.mMonitorService = monitorManager.new AnonymousClass2();
            monitorManager.mActionId = -1;
            monitorManager.mMasterSwitchObserver = new AnonymousClass3(monitorManager, 0);
            monitorManager.mDomainSwitchObserver = new AnonymousClass3(monitorManager, 1);
            monitorManager.mAirViewMainSwitchObserver = new AnonymousClass3(monitorManager, 2);
            if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
                LogUtils.d("MonitorManager", "start flash view monitor thread");
            }
            MonitorHandler monitorHandler = new MonitorHandler("FlashViewMonitorThread", anonymousClass1);
            monitorManager.mMonitorHandler = monitorHandler;
            MonitorController monitorController = new MonitorController();
            monitorController.mHandler = new MonitorController.MainHandler(monitorHandler.getOcdMessageQueue());
            VarHandle.storeStoreFence();
            monitorManager.mMonitorController = monitorController;
            MonitorHelper monitorHelper = new MonitorHelper();
            monitorHelper.mMessageMap = new LinkedHashMap();
            VarHandle.storeStoreFence();
            monitorManager.mMonitorHelper = monitorHelper;
            DumpHelper.registerDumper("monitor", monitorManager);
            VarHandle.storeStoreFence();
            INSTANCE = monitorManager;
        }
    }

    public static void access$100(MonitorManager monitorManager, IMonitorListener iMonitorListener) {
        monitorManager.getClass();
        if (iMonitorListener != null) {
            try {
                iMonitorListener.onChanged(null, 8);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public static void access$300(MonitorManager monitorManager) {
        monitorManager.getClass();
        if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
            LogUtils.d("MonitorManager", "update all when register listener");
        }
        monitorManager.notifyAll(12);
    }

    public static MonitorManager getInstance() {
        return Singleton.INSTANCE;
    }

    public static void sendCallbackIfNeed(ISendCallback iSendCallback, int i) {
        if (iSendCallback != null) {
            try {
                iSendCallback.onResult(i);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public static void sendSeedling(MessageStub messageStub) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            LogUtils.d("MonitorManager", "sendSeedling message : " + messageStub.getMessage());
            jSONObject.put("primaryInfo", messageStub.getMessage().getTitle());
            jSONObject.put("secondaryInfo", messageStub.getMessage().getTextContent());
            if (messageStub.getMessage().getReturnIntent() != null) {
                jSONObject.put("flashPackageName", messageStub.getMessage().getReturnIntent().getComponent().getPackageName());
            }
        } catch (JSONException e) {
            LogUtils.d("MonitorManager", "sendSeedling JsonException: " + e);
        }
        SeedlingDataController.Companion.getINSTANCE().setJsonObject(jSONObject);
    }

    public final void checkAndEnableMainSwitch() {
        Context context = this.mContext;
        if (context == null) {
            LogUtils.e("MonitorManager", "checkAndEnableMainSwitch. context is null");
            return;
        }
        try {
            int toggleState = SettingsUtils.getToggleState(context, "air_view_toggle");
            LogUtils.d("MonitorManager", "checkAndEnableMainSwitch mainSwitchValue : " + toggleState);
            if (toggleState != 1) {
                LogUtils.d("MonitorManager", "checkAndEnableMainSwitch enable air view main switch by default !");
                Settings.Secure.putInt(this.mContext.getContentResolver(), "air_view_toggle", 1);
            }
            registerMainSwitchObserver();
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("checkAndEnableMainSwitch get an exception : "), "MonitorManager");
        }
    }

    public final void checkCaller(int i) {
        String[] packagesForUid = getContext() != null ? getContext().getPackageManager().getPackagesForUid(i) : null;
        if (packagesForUid == null || packagesForUid.length <= 0) {
            return;
        }
        MessageCompat messageCompat = MessageCompat.getInstance();
        String str = packagesForUid[0];
        if (messageCompat.mCompatHealth.get()) {
            messageCompat.mCompatHealth.set(!"com.heytap.health".equals(str));
        }
    }

    public final void clearCachedData(FlashViewsImpl flashViewsImpl, int i) {
        MonitorHelper monitorHelper = this.mMonitorHelper;
        if (monitorHelper == null || i != 7) {
            return;
        }
        ViewState viewState = flashViewsImpl.getViewState();
        LogUtils.d("MonitorManager", "clearCachedData ViewState : " + viewState);
        monitorHelper.getMessageMap().remove(viewState);
    }

    @Override // com.oplus.flashback.utils.IDumper
    public final void dump(PrintWriter printWriter, String... strArr) {
        if (strArr != null && strArr.length > 1) {
            if (strArr.length == 3 && "compat".equals(strArr[1])) {
                if ("1".equals(strArr[2])) {
                    MessageCompat.getInstance().setCompact(true);
                    return;
                } else {
                    if ("0".equals(strArr[2])) {
                        MessageCompat.getInstance().setCompact(false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("MonitorController", "Message Compat: ", printWriter);
        sbM.append(MessageCompat.getInstance().mCompatHealth.get());
        printWriter.println(sbM.toString());
        printWriter.println("Monitor Default List:");
        MonitorController monitorController = this.mMonitorController;
        monitorController.getRemoteCallbackList().dump(printWriter, " ");
        if (MonitorController.TAG_REMOTE_CALLBACK_MAP.size() > 0) {
            printWriter.println("Monitor Tag List:");
            HashMap<Integer, RemoteCallbackList<IMonitorListener>> tagRemoteCallbackMap = monitorController.getTagRemoteCallbackMap();
            MonitorManager$$ExternalSyntheticLambda0 monitorManager$$ExternalSyntheticLambda0 = new MonitorManager$$ExternalSyntheticLambda0(0);
            monitorManager$$ExternalSyntheticLambda0.f$0 = printWriter;
            VarHandle.storeStoreFence();
            tagRemoteCallbackMap.forEach(monitorManager$$ExternalSyntheticLambda0);
        }
        if (!MonitorController.PACKAGE_REMOTE_CALLBACK_MAP.isEmpty()) {
            printWriter.println("Monitor Package List:");
            HashMap<String, RemoteCallbackList<IMonitorListener>> packageRemoteCallbackMap = monitorController.getPackageRemoteCallbackMap();
            MonitorManager$$ExternalSyntheticLambda0 monitorManager$$ExternalSyntheticLambda02 = new MonitorManager$$ExternalSyntheticLambda0(1);
            monitorManager$$ExternalSyntheticLambda02.f$0 = printWriter;
            VarHandle.storeStoreFence();
            packageRemoteCallbackMap.forEach(monitorManager$$ExternalSyntheticLambda02);
        }
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m("MessageMap:", " binder token size: ", printWriter);
        sbM2.append(this.mMessageMap.size());
        printWriter.println(sbM2.toString());
        printWriter.println(" view state size: " + this.mMonitorHelper.getMessageMap().size());
        if (this.mLastMessageStub != null) {
            printWriter.print(" lastMessage=");
            printWriter.println(this.mLastMessageStub);
        }
        if (this.mLastViewState != null) {
            printWriter.print(" lastViewState=");
            printWriter.println(this.mLastViewState);
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public MonitorController getMonitorController() {
        return this.mMonitorController;
    }

    public Handler getMonitorHandler() {
        return this.mMonitorHandler;
    }

    public IBinder getMonitorService() {
        return this.mMonitorService;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleSendViewEvent(com.oplus.flashback.model.data.FlashViewsImpl r18, int r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.monitor.MonitorManager.handleSendViewEvent(com.oplus.flashback.model.data.FlashViewsImpl, int):void");
    }

    @Override // com.oplus.flashback.utils.IDumper
    public final void help(PrintWriter printWriter) {
        printWriter.print("adb shell dumpsys activity service FlashViewsService monitor");
        printWriter.print("adb shell dumpsys activity service FlashViewsService monitor compat 0/1");
    }

    public final boolean isCombineVersionMetaData() {
        return OplusBuild.getOplusOSVERSION() >= 34 && SettingsUtils.getMetaDataFromApp(this.mContext, "com.coloros.assistantscreen") && SettingsUtils.getMetaDataFromApp(this.mContext, PackageNames.SCENE_SERVICE);
    }

    public final boolean isLaunchSeedlingNeeded(MessageStub messageStub, boolean z) {
        boolean z2;
        boolean z3 = this.mScreenOn;
        try {
            String title = messageStub.getMessage().getTitle();
            String textContent = messageStub.getMessage().getTextContent();
            if (TextUtils.isEmpty(title)) {
                z2 = false;
            } else {
                Iterator it = CONTENTS_AUTO_NAVI_TAKE_TAXI.iterator();
                while (it.hasNext()) {
                    if (title.contains((String) it.next())) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("isLaunchSeedlingNeeded messageTitle : ");
            sb.append(title);
            sb.append(" messageContent : ");
            sb.append(textContent);
            sb.append(" mScreenOn : ");
            sb.append(z3);
            sb.append(" status : ");
            SeedlingDataController.Companion companion = SeedlingDataController.Companion;
            sb.append(companion.getINSTANCE().getStatus());
            sb.append(" updateData : ");
            sb.append(z);
            sb.append(" isTakeTaxiScene: ");
            sb.append(z2);
            sb.append(" mLastTimeNaviUpdate : ");
            sb.append(this.mDateFormatter.format(Long.valueOf(this.mLastTimeNaviUpdate)));
            LogUtils.d("MonitorManager", sb.toString());
            if (!TextUtils.isEmpty(title) && !TextUtils.isEmpty(textContent) && !z2) {
                JSONObject jsonObject = companion.getINSTANCE().getJsonObject();
                LogUtils.d("MonitorManager", "isLaunchSeedlingNeeded historyData : " + jsonObject);
                if (jsonObject != null) {
                    boolean z4 = (TextUtils.equals(jsonObject.has("primaryInfo") ? jsonObject.getString("primaryInfo") : null, title) && TextUtils.equals(jsonObject.has("secondaryInfo") ? jsonObject.getString("secondaryInfo") : null, textContent)) ? false : true;
                    boolean z5 = (companion.getINSTANCE().getStatus() || z || z3) ? false : true;
                    boolean z6 = System.currentTimeMillis() - this.mLastTimeNaviUpdate >= 10000;
                    LogUtils.d("MonitorManager", "isLaunchSeedlingNeeded contentChange : " + z4 + " cardStillNotCreate : " + z5 + " updateTimeUp : " + z6);
                    if (z4 || z5 || z6) {
                    }
                }
                return true;
            }
            return false;
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("isLaunchSeedlingNeeded get an exception : "), "MonitorManager");
            return false;
        }
    }

    public final void notifyAll(int i) {
        FlashBackManager flashBackManager = FlashBackManager.INSTANCE;
        MonitorManager$$ExternalSyntheticLambda5 monitorManager$$ExternalSyntheticLambda5 = new MonitorManager$$ExternalSyntheticLambda5();
        monitorManager$$ExternalSyntheticLambda5.f$0 = this;
        monitorManager$$ExternalSyntheticLambda5.f$1 = i;
        VarHandle.storeStoreFence();
        flashBackManager.forAllElements(monitorManager$$ExternalSyntheticLambda5);
    }

    public final void queryDomainSwitch() {
        try {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("subdomains", (ArrayList) this.mDomainList);
            Context context = this.mContext;
            Bundle bundleCall = context != null ? context.getContentResolver().call(this.domainSwitchListUri, "query_subdomain_list_switch", (String) null, bundle) : null;
            if (bundleCall == null) {
                this.isDomainSwitchReliable = false;
                LogUtils.d("MonitorManager", "queryDomainSwitch no queryResults !");
                return;
            }
            String string = bundleCall.getString("result");
            LogUtils.d("MonitorManager", "queryDomainSwitch queryResults : " + bundleCall + " results : " + string);
            if (TextUtils.isEmpty(string)) {
                this.isDomainSwitchReliable = false;
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string2 = jSONObject.getString("subdomain");
                int i2 = jSONObject.getInt("subdomainSwitch");
                if (string2.equals("publictransit")) {
                    this.navigationSwitchOpen = i2 == 1;
                } else if (string2.equals("ridehailing")) {
                    this.takeTaxiSwitchOpen = i2 == 1;
                }
                this.isDomainSwitchReliable = true;
                LogUtils.d("MonitorManager", "queryDomainSwitch subdomain : " + string2 + " switchValue : " + i2 + " navigationSwitchOpen: " + this.navigationSwitchOpen + " takeTaxiSwitchOpen: " + this.takeTaxiSwitchOpen);
            }
        } catch (Exception e) {
            this.isDomainSwitchReliable = false;
            LogUtils.d("MonitorManager", "queryDomainSwitch get an exception : " + e.getMessage());
        }
    }

    public final void queryMasterSwitch() {
        Cursor cursorQuery = null;
        try {
            try {
                if (getContext() != null) {
                    cursorQuery = getContext().getContentResolver().query(isCombineVersionMetaData() ? this.masterSwitchUriNew : this.masterSwitchUri, null, null, null, null);
                }
                if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                    this.isMasterSwitchReliable = false;
                    LogUtils.d("MonitorManager", "queryMasterSwitch no data found !");
                } else {
                    while (cursorQuery.moveToNext()) {
                        int columnIndex = cursorQuery.getColumnIndex("master_switch_status");
                        if (columnIndex != -1) {
                            this.masterSwitchOpen = cursorQuery.getInt(columnIndex) == 1;
                            this.isMasterSwitchReliable = true;
                        }
                        LogUtils.d("MonitorManager", "queryMasterSwitch columnIndex : " + columnIndex + " masterSwitchOpen : " + this.masterSwitchOpen);
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                this.isMasterSwitchReliable = false;
                LogUtils.d("MonitorManager", "queryMasterSwitch get an exception : " + e.getMessage());
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        } finally {
        }
    }

    public final void registerAirViewMainSwitchObserver() {
        AnonymousClass3 anonymousClass3 = this.mAirViewMainSwitchObserver;
        try {
            Context context = this.mContext;
            if (context == null) {
                LogUtils.e("MonitorManager", "registerAirViewMainSwitchObserver context is null");
                return;
            }
            context.getContentResolver().unregisterContentObserver(anonymousClass3);
            Uri uriFor = Settings.Secure.getUriFor("air_view_toggle");
            LogUtils.d("MonitorManager", "registerAirViewMainSwitchObserver mainSwitchUri : " + uriFor);
            this.mContext.getContentResolver().registerContentObserver(uriFor, false, anonymousClass3);
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("registerAirViewMainSwitchObserver register content observer exception : "), "MonitorManager");
        }
    }

    public final void registerAndQuerySwitchStateForAutoNavi() {
        AnonymousClass3 anonymousClass3 = this.mDomainSwitchObserver;
        AnonymousClass3 anonymousClass32 = this.mMasterSwitchObserver;
        this.mAutoNaviObserverRegistered = true;
        try {
            this.mContext.getContentResolver().unregisterContentObserver(anonymousClass32);
            this.mContext.getContentResolver().unregisterContentObserver(anonymousClass3);
            boolean zIsCombineVersionMetaData = isCombineVersionMetaData();
            LogUtils.d("MonitorManager", "registerAndQuerySwitchStateForAutoNavi isCombineVersion : " + zIsCombineVersionMetaData);
            this.mContext.getContentResolver().registerContentObserver(zIsCombineVersionMetaData ? this.masterSwitchUriNew : this.masterSwitchUri, false, anonymousClass32);
            this.mContext.getContentResolver().registerContentObserver(this.domainSwitchUri, false, anonymousClass3);
        } catch (Exception e) {
            this.mAutoNaviObserverRegistered = false;
            LogUtils.d("MonitorManager", "registerAndQuerySwitchStateForAutoNavi get an exception : " + e.getMessage());
        }
        StringBuilder sb = new StringBuilder("registerAndQuerySwitchStateForAutoNavi mAutoNaviObserverRegistered : ");
        sb.append(this.mAutoNaviObserverRegistered);
        sb.append(" mRegisterRetryCount: ");
        sb.append(this.mRegisterRetryCount);
        sb.append(" isExpRegion");
        FlavorsHelper.INSTANCE.getClass();
        sb.append(FlavorsHelper.isExpRegion);
        LogUtils.d("MonitorManager", sb.toString());
        if (!this.mAutoNaviObserverRegistered) {
            int i = this.mRegisterRetryCount;
            if (i < 6) {
                this.mRegisterRetryCount = i + 1;
                Handler handler = BgHandlerThread.getInstance().getHandler();
                MonitorManager$$ExternalSyntheticLambda3 monitorManager$$ExternalSyntheticLambda3 = new MonitorManager$$ExternalSyntheticLambda3(2);
                monitorManager$$ExternalSyntheticLambda3.f$0 = this;
                VarHandle.storeStoreFence();
                handler.postDelayed(monitorManager$$ExternalSyntheticLambda3, 500L);
                return;
            }
            return;
        }
        this.mRegisterRetryCount = 0;
        LogUtils.d("MonitorManager", "registerAndQuerySwitchStateForAutoNavi to query switch state !");
        Handler handler2 = BgHandlerThread.getInstance().getHandler();
        MonitorManager$$ExternalSyntheticLambda3 monitorManager$$ExternalSyntheticLambda32 = new MonitorManager$$ExternalSyntheticLambda3(0);
        monitorManager$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        handler2.post(monitorManager$$ExternalSyntheticLambda32);
        Handler handler3 = BgHandlerThread.getInstance().getHandler();
        MonitorManager$$ExternalSyntheticLambda3 monitorManager$$ExternalSyntheticLambda33 = new MonitorManager$$ExternalSyntheticLambda3(1);
        monitorManager$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        handler3.post(monitorManager$$ExternalSyntheticLambda33);
    }

    public final void registerMainSwitchObserver() {
        int i;
        LogUtils.d("MonitorManager", "registerMainSwitchObserver mAirViewMainSwitchObserverRegistered : " + this.mAirViewMainSwitchObserverRegistered);
        if (this.mAirViewMainSwitchObserverRegistered) {
            return;
        }
        try {
            this.mAirViewMainSwitchObserverRegistered = true;
            registerAirViewMainSwitchObserver();
        } catch (Exception e) {
            this.mAirViewMainSwitchObserverRegistered = false;
            LogUtils.d("MonitorManager", "registerMainSwitchObserver get an exception : " + e.getMessage());
        }
        if (this.mAirViewMainSwitchObserverRegistered || (i = this.mRegisterRetryCount) >= 6) {
            return;
        }
        this.mRegisterRetryCount = i + 1;
        registerMainSwitchObserver();
    }

    public final void removeToken(IBinder iBinder) {
        synchronized (this.mMessageMap) {
            try {
                if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
                    LogUtils.d("MonitorManager", "removeToken: " + iBinder);
                }
                this.mMessageMap.remove(iBinder);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void sendMessage(MessageStub messageStub, FlashViewsImpl flashViewsImpl, int i) {
        if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
            LogUtils.d("MonitorManager", "send message: ".concat(MessageUtils.shortMessageLog(messageStub)));
        }
        this.mLastMessageStub = messageStub;
        this.mLastViewState = flashViewsImpl.getViewState();
        synchronized (this.mMessageMap) {
            try {
                if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_MONITOR) {
                    LogUtils.d("MonitorManager", "record message: ".concat(MessageUtils.shortMessageLog(messageStub)));
                }
                MessageContainer messageContainer = (MessageContainer) this.mMessageMap.get(flashViewsImpl.getViewsSession().asBinder());
                if (messageContainer != null) {
                    messageContainer.setSession(flashViewsImpl.getViewsSession());
                    messageContainer.setStub(messageStub);
                } else {
                    IViewsSession viewsSession = flashViewsImpl.getViewsSession();
                    MessageContainer messageContainer2 = new MessageContainer();
                    messageContainer2.session = viewsSession;
                    messageContainer2.stub = messageStub;
                    this.mMessageMap.put(flashViewsImpl.getViewsSession().asBinder(), messageContainer2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mMonitorHandler.sendMessage(this.mMonitorHandler.obtainMessage(i, messageStub));
        clearCachedData(flashViewsImpl, i);
    }

    public final void sendMessageToFlashbackMonitor(MessageStub messageStub) {
        MonitorHandler monitorHandler = this.mMonitorHandler;
        this.mMonitorController.getClass();
        if (!MonitorController.hasRegister()) {
            LogUtils.d("MonitorManager", "sendMessageToFlashbackMonitor no register, skip send view event");
            return;
        }
        LogUtils.d("MonitorManager", "sendMessageToFlashbackMonitor msg : " + messageStub);
        Message messageObtainMessage = monitorHandler.obtainMessage();
        messageObtainMessage.obj = messageStub;
        monitorHandler.sendMessage(messageObtainMessage);
    }

    public final void sendViewEvent(FlashViewsImpl flashViewsImpl, int i) throws JSONException {
        String str;
        this.mMonitorHelper.getClass();
        switch (i) {
            case 2:
                str = "init";
                break;
            case 3:
                str = "add_view";
                break;
            case 4:
                str = "show_view";
                break;
            case 5:
                str = "request_focus";
                break;
            case 6:
                str = "hide_view";
                break;
            case 7:
                str = "destroy_view";
                break;
            case 8:
                str = "apply_view_action";
                break;
            case 9:
                str = "move_to_top";
                break;
            case 10:
                str = "data_change";
                break;
            case 11:
                str = "size_change";
                break;
            case 12:
                str = "register_listener";
                break;
            default:
                str = "default";
                break;
        }
        LogUtils.d("MonitorManager", "send view event ".concat(str));
        if (Looper.myLooper() != Looper.getMainLooper()) {
            handleSendViewEvent(flashViewsImpl, i);
            return;
        }
        MonitorHandler monitorHandler = this.mMonitorHandler;
        MonitorManager$$ExternalSyntheticLambda2 monitorManager$$ExternalSyntheticLambda2 = new MonitorManager$$ExternalSyntheticLambda2(0);
        monitorManager$$ExternalSyntheticLambda2.f$0 = this;
        monitorManager$$ExternalSyntheticLambda2.f$1 = flashViewsImpl;
        monitorManager$$ExternalSyntheticLambda2.f$2 = i;
        VarHandle.storeStoreFence();
        monitorHandler.post(monitorManager$$ExternalSyntheticLambda2);
    }

    public void setLastTimeNaviUpdate(long j) {
        this.mLastTimeNaviUpdate = j;
    }

    public void setSupportSeedling(boolean z) {
        this.isSeedlingSupportReliable = true;
        this.supportSeedling = z;
    }

    public final void startSeedling(Context context, boolean z, MessageStub messageStub) throws JSONException {
        boolean zIsLaunchSeedlingNeeded;
        if (z) {
            SeedlingDataController.Companion.getINSTANCE().setJsonObject(null);
            zIsLaunchSeedlingNeeded = true;
        } else {
            LogUtils.d("MonitorManager", "startSeedling status is false to save data!");
            zIsLaunchSeedlingNeeded = isLaunchSeedlingNeeded(messageStub, false);
            sendSeedling(messageStub);
        }
        if (zIsLaunchSeedlingNeeded) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("provider", "268439612").put("intent_id", "16111004").put("policy_name", "AMAP_AOD_PROMPT").put("is_exited", z);
            } catch (JSONException e) {
                String message = e.getMessage();
                Objects.requireNonNull(message);
                LogUtils.d("MonitorManager", message);
            }
            BasicMessage message2 = messageStub.getMessage();
            JSONObject jsonObject = SeedlingDataController.Companion.getINSTANCE().getJsonObject();
            LogUtils.d("MonitorManager", "startSeedling current destroy is: " + z + " message : " + message2 + " businessData : " + jsonObject);
            SeedlingTool.INSTANCE.updateIntelligentData(context.getApplicationContext(), new IntelligentData(0L, AdfrV32FrameRateUtils.TYPE_TRANSITION_ANIMATION, "INTENT", jSONObject, z ? null : jsonObject, null));
            this.mLastTimeNaviUpdate = z ? -1L : System.currentTimeMillis();
        }
    }
}
