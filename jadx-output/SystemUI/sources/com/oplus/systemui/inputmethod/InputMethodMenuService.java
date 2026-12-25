package com.oplus.systemui.inputmethod;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.adapter.ChoiceListAdapter;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class InputMethodMenuService extends Service implements DialogInterface.OnShowListener, CompoundButton.OnCheckedChangeListener, DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
    public static final Uri URI_FOLDING_MODE = Settings.Global.getUriFor("oplus_system_folding_mode");
    public final AnonymousClass4 mCheckFocusRunnable;
    public final AnonymousClass1 mContentObserver;
    public int mCurrentUiMode;
    public boolean mDebug;
    public final ReceiveHandler mHandler;
    public Intent mIntent;
    public final Messenger mReceiveMessenger;
    public final AnonymousClass2 mScreenObserver;
    public int mScreenState;
    public Messenger mSendMessenger;
    public AlertDialog mSwitchingDialog;
    public final AnonymousClass3 mWakefulnessObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.inputmethod.InputMethodMenuService$2, reason: invalid class name */
    public final class AnonymousClass2 implements ScreenLifecycle.Observer {
        public /* synthetic */ InputMethodMenuService this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
            InputMethodMenuService inputMethodMenuService = this.this$0;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_MINI_CAPSULE, "InputMethodMenuService", "onScreenTurnedOff() called , mScreenState = [" + inputMethodMenuService.mScreenState + "]");
            }
            if (inputMethodMenuService.mScreenState != 0) {
                inputMethodMenuService.mScreenState = 0;
                inputMethodMenuService.cancelMenu();
            }
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            InputMethodMenuService inputMethodMenuService = this.this$0;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_MINI_CAPSULE, "InputMethodMenuService", "onScreenTurnedOn() called , mScreenState = [" + inputMethodMenuService.mScreenState + "]");
            }
            if (inputMethodMenuService.mScreenState != 2) {
                inputMethodMenuService.mScreenState = 2;
                inputMethodMenuService.cancelMenu();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.inputmethod.InputMethodMenuService$3, reason: invalid class name */
    public final class AnonymousClass3 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ InputMethodMenuService this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_MINI_CAPSULE, "InputMethodMenuService", "onFinishedGoingToSleep() called");
            }
            InputMethodMenuService inputMethodMenuService = this.this$0;
            Uri uri = InputMethodMenuService.URI_FOLDING_MODE;
            inputMethodMenuService.cancelMenu();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.inputmethod.InputMethodMenuService$4, reason: invalid class name */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ InputMethodMenuService this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Window window;
            InputMethodMenuService inputMethodMenuService = this.this$0;
            inputMethodMenuService.mHandler.removeCallbacks(inputMethodMenuService.mCheckFocusRunnable);
            AlertDialog alertDialog = this.this$0.mSwitchingDialog;
            if (alertDialog == null || (window = alertDialog.getWindow()) == null) {
                return;
            }
            boolean zHasWindowFocus = window.getDecorView().hasWindowFocus();
            InputMethodMenuService inputMethodMenuService2 = this.this$0;
            if (zHasWindowFocus) {
                inputMethodMenuService2.mHandler.postDelayed(this, 1000L);
            } else {
                inputMethodMenuService2.debugLog("Lost window focus, dialog will cancel.");
                this.this$0.cancelMenu();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReceiveHandler extends Handler {
        public ReceiveHandler() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            Bundle data = message.getData();
            int i = message.what;
            InputMethodMenuService inputMethodMenuService = InputMethodMenuService.this;
            if (i == 1) {
                boolean z = data.getBoolean("switch_show");
                Uri uri = InputMethodMenuService.URI_FOLDING_MODE;
                inputMethodMenuService.debugLog(" showSwitch: " + z);
                return;
            }
            if (i != 2) {
                return;
            }
            boolean z2 = data.getBoolean("switch_check");
            Uri uri2 = InputMethodMenuService.URI_FOLDING_MODE;
            inputMethodMenuService.debugLog(" checkSwitch: " + z2);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.inputmethod.InputMethodMenuService$1] */
    public InputMethodMenuService() {
        ReceiveHandler receiveHandler = new ReceiveHandler();
        this.mHandler = receiveHandler;
        this.mReceiveMessenger = new Messenger(receiveHandler);
        this.mContentObserver = new ContentObserver(receiveHandler) { // from class: com.oplus.systemui.inputmethod.InputMethodMenuService.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                super.onChange(z, uri);
                InputMethodMenuService inputMethodMenuService = InputMethodMenuService.this;
                String strM = FileProvider$$ExternalSyntheticOutline0.m(uri, "onChange ");
                Uri uri2 = InputMethodMenuService.URI_FOLDING_MODE;
                inputMethodMenuService.debugLog(strM);
                if (InputMethodMenuService.URI_FOLDING_MODE.equals(uri)) {
                    InputMethodMenuService.this.cancelMenu();
                }
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckFocusRunnable = anonymousClass4;
        this.mCurrentUiMode = 0;
        this.mScreenState = 0;
    }

    public final void cancelMenu() {
        AlertDialog alertDialog = this.mSwitchingDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.mSwitchingDialog.getWindow().setWindowAnimations(0);
        debugLog("cancelMenu");
        this.mSwitchingDialog.cancel();
    }

    public final void debugLog(String str) {
        if (this.mDebug) {
            Log.d("InputMethodMenuService", hashCode() + " " + str);
        }
    }

    public final void hideMenu() {
        AlertDialog alertDialog = this.mSwitchingDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.mSwitchingDialog.setOnShowListener(null);
            this.mSwitchingDialog.setOnCancelListener(null);
            this.mSwitchingDialog.setOnDismissListener(null);
            debugLog("hideMenu");
            this.mSwitchingDialog = null;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Display display;
        debugLog("onBind");
        this.mIntent = intent;
        this.mSendMessenger = (Messenger) intent.getParcelableExtra("messenger");
        this.mScreenState = ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState();
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).addObserver(this.mScreenObserver);
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(this.mWakefulnessObserver);
        hideMenu();
        if (this.mSendMessenger != null) {
            CharSequence charSequenceExtra = this.mIntent.getCharSequenceExtra(ItemInfo.KEY_TITLE);
            CharSequence[][] charSequenceArr = (CharSequence[][]) this.mIntent.getSerializableExtra("items");
            int intExtra = this.mIntent.getIntExtra("check_item", 0);
            this.mIntent.getBooleanExtra("switch_show", false);
            this.mIntent.getBooleanExtra("switch_check", false);
            IBinder iBinderExtra = this.mIntent.getIBinderExtra("dialog_token");
            int intExtra2 = this.mIntent.getIntExtra("display", 0);
            CharSequence charSequenceExtra2 = this.mIntent.getCharSequenceExtra("settings_text");
            Intent intent2 = (Intent) this.mIntent.getParcelableExtra("settings_intent", Intent.class);
            if (charSequenceArr == null) {
                charSequenceArr = (CharSequence[][]) Array.newInstance((Class<?>) CharSequence.class, 0, 2);
            }
            CharSequence[] charSequenceArr2 = new CharSequence[charSequenceArr.length];
            CharSequence[] charSequenceArr3 = new CharSequence[charSequenceArr.length];
            boolean[] zArr = new boolean[charSequenceArr.length];
            int i = 0;
            while (i < charSequenceArr.length) {
                charSequenceArr2[i] = charSequenceArr[i][0];
                charSequenceArr3[i] = charSequenceArr[i][1];
                zArr[i] = i == intExtra;
                i++;
            }
            Context contextCreateDisplayContext = (intExtra2 == getDisplayId() || (display = ((DisplayManager) getSystemService("display")).getDisplay(intExtra2)) == null) ? null : createDisplayContext(display);
            if (contextCreateDisplayContext == null) {
                contextCreateDisplayContext = this;
            }
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(contextCreateDisplayContext, R.style.Theme_COUI_Main);
            COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
            ChoiceListAdapter choiceListAdapter = new ChoiceListAdapter(contextThemeWrapper, charSequenceArr2, charSequenceArr3, zArr) { // from class: com.oplus.systemui.inputmethod.InputMethodMenuService.5
                @Override // com.coui.appcompat.dialog.adapter.ChoiceListAdapter, android.widget.Adapter
                public final View getView(int i2, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
                    View view2 = super.getView(i2, view, viewGroup);
                    if (view == null) {
                        InputMethodMenuService inputMethodMenuService = InputMethodMenuService.this;
                        Uri uri = InputMethodMenuService.URI_FOLDING_MODE;
                        inputMethodMenuService.setAndroidId(view2, "list_item");
                    }
                    return view2;
                }
            };
            COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(contextThemeWrapper, R.style.COUIAlertDialog_BottomAssignment).setTitle(getResources().getText(17042037));
            title.m8896setAdapter((ListAdapter) choiceListAdapter, (DialogInterface.OnClickListener) this);
            title.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null);
            if (intent2 != null && !TextUtils.isEmpty(charSequenceExtra2)) {
                InputMethodMenuService$$ExternalSyntheticLambda0 inputMethodMenuService$$ExternalSyntheticLambda0 = new InputMethodMenuService$$ExternalSyntheticLambda0();
                inputMethodMenuService$$ExternalSyntheticLambda0.f$0 = this;
                inputMethodMenuService$$ExternalSyntheticLambda0.f$1 = intent2;
                VarHandle.storeStoreFence();
                title.m8902setPositiveButton(charSequenceExtra2, (DialogInterface.OnClickListener) inputMethodMenuService$$ExternalSyntheticLambda0);
            }
            AlertDialog alertDialogCreate = title.create();
            this.mSwitchingDialog = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(true);
            this.mSwitchingDialog.setOnShowListener(this);
            this.mSwitchingDialog.setOnCancelListener(this);
            this.mSwitchingDialog.setOnDismissListener(this);
            Window window = this.mSwitchingDialog.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.setHideOverlayWindows(true);
            window.setType(FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT);
            attributes.token = iBinderExtra;
            attributes.privateFlags |= 16;
            if (charSequenceExtra == null) {
                charSequenceExtra = "Select input method";
            }
            attributes.setTitle(charSequenceExtra);
            window.setAttributes(attributes);
            window.addFlags(131072);
            this.mSwitchingDialog.show();
            title.updateViewAfterShown();
            this.mCurrentUiMode = getResources().getConfiguration().uiMode & 48;
            debugLog("showMenu");
            if (ActivityManager.isUserAMonkey()) {
                this.mHandler.postDelayed(this.mCheckFocusRunnable, 1000L);
            }
            try {
                View viewFindViewById = this.mSwitchingDialog.findViewById(R.id.rootView);
                View viewFindViewById2 = this.mSwitchingDialog.findViewById(R.id.select_dialogx_listview);
                debugLog("changeViewIdForTest: rootView=" + viewFindViewById + ", listView=" + viewFindViewById2);
                setAndroidId(viewFindViewById, "container");
                setAndroidId(viewFindViewById2, "list");
            } catch (Exception e) {
                debugLog("changeViewIdForTest: e = " + e.getMessage());
            }
        }
        return this.mReceiveMessenger.getBinder();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) throws RemoteException {
        debugLog("onCancel");
        if (dialogInterface == this.mSwitchingDialog) {
            replyMessage(12, null);
            this.mSwitchingDialog = null;
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws RemoteException {
        debugLog("onCheckedChanged " + z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("switch_check", z);
        replyMessage(13, bundle);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws RemoteException {
        debugLog("onItemClick " + i);
        Bundle bundle = new Bundle();
        bundle.putInt("check_item", i);
        replyMessage(14, bundle);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        debugLog("onConfigurationChanged");
        if ((configuration.uiMode & 48) != this.mCurrentUiMode) {
            cancelMenu();
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.mDebug = SystemProperties.getBoolean("persist.sys.assert.imelog", false);
        getContentResolver().registerContentObserver(URI_FOLDING_MODE, false, this.mContentObserver);
        debugLog("onCreate");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        getContentResolver().unregisterContentObserver(this.mContentObserver);
        debugLog("onDestroy");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws RemoteException {
        debugLog("onDismiss");
        if (dialogInterface == this.mSwitchingDialog) {
            replyMessage(12, null);
            this.mSwitchingDialog = null;
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) throws RemoteException {
        debugLog("onShow");
        if (dialogInterface == this.mSwitchingDialog) {
            replyMessage(11, null);
        } else if (dialogInterface != null) {
            dialogInterface.dismiss();
            debugLog("dismiss by expired");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        debugLog("onUnbind");
        this.mSendMessenger = null;
        this.mHandler.removeCallbacks(this.mCheckFocusRunnable);
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).removeObserver(this.mScreenObserver);
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).removeObserver(this.mWakefulnessObserver);
        hideMenu();
        return super.onUnbind(intent);
    }

    public final void replyMessage(int i, Bundle bundle) throws RemoteException {
        if (this.mSendMessenger != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.setData(bundle);
            try {
                this.mSendMessenger.send(messageObtain);
            } catch (RemoteException e) {
                debugLog("replyMessage " + e.getMessage());
            }
        }
    }

    public final void setAndroidId(View view, String str) {
        int identifier;
        if (view == null || (identifier = getResources().getIdentifier(str, PictorialAppInfo.ID, "android")) == 0) {
            return;
        }
        view.setId(identifier);
    }
}
