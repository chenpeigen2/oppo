package com.oplus.systemui.seedlingservice.baseservice;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.seedlingservice.datamanager.SeedlingDataManager;
import com.oplus.systemui.seedlingservice.dnd.DndTip;
import com.oplus.systemui.seedlingservice.eventmanager.EventDispatch;
import com.oplus.systemui.seedlingservice.eventmanager.EventReceiver;
import com.oplus.systemui.seedlingservice.flashlight.FlashlightTip;
import com.oplus.systemui.seedlingservice.mediaControl.MediaControlTip;
import com.oplus.systemui.seedlingservice.opthreekey.RingModeTip;
import com.oplus.systemui.seedlingservice.statemanager.CardStateManager;
import com.oplus.systemui.seedlingservice.statemanager.StateManager;
import com.oplus.systemui.seedlingservice.utils.LogUtil;
import com.oplus.systemui.seedlingservice.utils.ThreadUtil;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BaseService extends Service {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_EVENT = "event";
    private static final String KEY_GUARD_OCCLUDE_STATE = "isKeyguardOccluded";
    private static final String KEY_GUARD_SHOWING_STATE = "isKeyguardShowing";
    private static final int MSG_WHAT_SEEDLING_DESTROY = 4;
    private static final int MSG_WHAT_SEEDLING_KEY_GUARD_STATE_CHANGE = 3;
    private static final int MSG_WHAT_SEEDLING_UPDATA = 1;
    private static final String TAG = "BaseService";
    private Locale curLanguage;
    private EventReceiver eventReceiver;
    private final Messenger messenger = new Messenger(new ServiceHandler(ThreadUtil.INSTANCE.getWorkThread().getLooper()));
    private final CardStateManager cardStateManager = CardStateManager.Companion.getInstance();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ServiceHandler extends Handler {
        public ServiceHandler(Looper looper) {
            super(looper);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String handleMessage$lambda$0(Message message) {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(message.what, "handleMessage msg=");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String handleMessage$lambda$1(Bundle bundle) {
            return "on Keyguard Change. data=" + bundle;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string;
            BaseService$ServiceHandler$$ExternalSyntheticLambda0 baseService$ServiceHandler$$ExternalSyntheticLambda0 = new BaseService$ServiceHandler$$ExternalSyntheticLambda0(0);
            baseService$ServiceHandler$$ExternalSyntheticLambda0.f$0 = message;
            VarHandle.storeStoreFence();
            LogUtil.d(BaseService.TAG, baseService$ServiceHandler$$ExternalSyntheticLambda0);
            int i = message.what;
            int i2 = 1;
            if (i == 1) {
                Bundle data = message.getData();
                EventReceiver eventReceiver = BaseService.this.eventReceiver;
                if (eventReceiver != null) {
                    data.getClass();
                    eventReceiver.onReceive(data);
                }
                BaseService.this.cardStateManager.initClientMessenger(data.getString("seedling_event"), message.replyTo);
                return;
            }
            if (i != 3) {
                if (i != 4 || (string = message.getData().getString(BaseService.KEY_EVENT)) == null) {
                    return;
                }
                StateManager.INSTANCE.destroyEventCard(string);
                return;
            }
            Bundle data2 = message.getData();
            BaseService$ServiceHandler$$ExternalSyntheticLambda0 baseService$ServiceHandler$$ExternalSyntheticLambda02 = new BaseService$ServiceHandler$$ExternalSyntheticLambda0(i2);
            baseService$ServiceHandler$$ExternalSyntheticLambda02.f$0 = data2;
            VarHandle.storeStoreFence();
            LogUtil.d(BaseService.TAG, baseService$ServiceHandler$$ExternalSyntheticLambda02);
            if (data2 != null) {
                StateManager.INSTANCE.onKeyGuardStatusChange(data2.getBoolean(BaseService.KEY_GUARD_SHOWING_STATE), data2.getBoolean(BaseService.KEY_GUARD_OCCLUDE_STATE));
            }
        }
    }

    private final Locale getLanguage() {
        Configuration configuration = getApplicationContext().getResources().getConfiguration();
        if (configuration.getLocales().isEmpty()) {
            return null;
        }
        return configuration.getLocales().get(0);
    }

    private final void initReceiver() {
        this.eventReceiver = new EventReceiver();
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (printWriter != null) {
            SeedlingDataManager.INSTANCE.dump(printWriter);
            EventDispatch.INSTANCE.dump(printWriter);
            FlashlightTip.INSTANCE.dump(printWriter);
            RingModeTip.INSTANCE.dump(printWriter);
            DndTip.INSTANCE.dump(printWriter);
            MediaControlTip.INSTANCE.dump(printWriter);
            CardStateManager.Companion.getInstance().dump(printWriter);
            StateManager.INSTANCE.dump(printWriter);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LogUtil.i(TAG, "onBind");
        return this.messenger.getBinder();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.getLocales().isEmpty()) {
            return;
        }
        Locale locale = configuration.getLocales().get(0);
        if (Intrinsics.areEqual(this.curLanguage, locale)) {
            return;
        }
        this.curLanguage = locale;
        ThreadUtil.INSTANCE.getWorkHandler().post(new Runnable() { // from class: com.oplus.systemui.seedlingservice.baseservice.BaseService.onConfigurationChanged.1
            @Override // java.lang.Runnable
            public final void run() {
                EventReceiver eventReceiver = BaseService.this.eventReceiver;
                if (eventReceiver != null) {
                    eventReceiver.onLocaleChanged();
                }
            }
        });
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        LogUtil.i(TAG, "onCreate");
        initReceiver();
        StateManager.INSTANCE.init(this);
        SeedlingDataManager.INSTANCE.start(this);
        LogUtil.registerLogObserver(this);
        this.curLanguage = getLanguage();
    }

    @Override // android.app.Service
    public void onDestroy() {
        LogUtil.i(TAG, "onDestroy");
        super.onDestroy();
        this.eventReceiver = null;
        StateManager.INSTANCE.onDestroy();
        LogUtil.unRegisterLogObserver(this);
        SeedlingDataManager.INSTANCE.stop(this);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        LogUtil.i(TAG, "onUnbind");
        ThreadUtil.INSTANCE.getWorkHandler().post(new Runnable() { // from class: com.oplus.systemui.seedlingservice.baseservice.BaseService.onUnbind.1
            @Override // java.lang.Runnable
            public final void run() {
                BaseService.this.cardStateManager.clearCard();
            }
        });
        return super.onUnbind(intent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
