package com.oplus.systemui.qs.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.net.wifi.OplusWifiManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Telephony;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.Window;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.verizon.loginenginesvc.clientsdk.MhsAuthorizedClient;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsOperatorUtils {
    private static final String KEY_APN = "apn";
    private static final String PROFILE_NAME = "3G_HOT";
    private static final String PROFILE_TYPE = "dun";
    private static final String PROFILE_VISIBLE = "0";
    private static final String QUERY_CONDITION = "type = ? and numeric = ? and user_visible != ? and name != ?";
    private static final String TAG = "QsOperatorUtils";
    private static AlertDialog mMhsAuthProgressDialog;
    private static MhsAuthorizedClientCallback mMhsAuthorizedCallBack;
    private static MhsAuthorizedClient mMhsAuthorizedClient;
    private static AlertDialog mTetheringErrorDialog;
    public static final QsOperatorUtils INSTANCE = new QsOperatorUtils();
    private static final Object showProgressToken = new Object();
    private static final Handler mHandler = new Handler(Looper.getMainLooper());
    private static final DialogInterface.OnClickListener dialogClickListener = QsOperatorUtils$dialogClickListener$1.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface MhsAuthResultCallback {
        void onAuthResult(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MhsAuthorizedClientCallback {
        private final Context context;
        private MhsAuthResultCallback mAuthResultCallback;
        public int mType;

        public MhsAuthorizedClientCallback(Context context) {
            this.context = context;
        }

        public final MhsAuthResultCallback getMAuthResultCallback() {
            return this.mAuthResultCallback;
        }

        public final int getMType() {
            return this.mType;
        }

        public void onError(int i, String str) {
            String string;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("MHS SU error == ", str, "QsOperatorUtils-->", "SystemUi--QuickSettings");
            }
            QsOperatorUtils.mHandler.removeCallbacksAndMessages(QsOperatorUtils.showProgressToken);
            MhsAuthResultCallback mhsAuthResultCallback = this.mAuthResultCallback;
            if (mhsAuthResultCallback != null) {
                mhsAuthResultCallback.onAuthResult(false);
            }
            int i2 = this.mType;
            Context context = this.context;
            if (i2 == 1) {
                string = context.getString(R.string.vzw_hotspot_mhs_error_usb);
                string.getClass();
            } else {
                string = context.getString(R.string.vzw_hotspot_mhs_error);
                string.getClass();
            }
            Toast.makeText(this.context, string, 1).show();
            QsOperatorUtils.dismissMhsProgressDialog();
        }

        public final void onSuccess(boolean z) {
            String string;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("Is SU MHS Allowed == ", "QsOperatorUtils-->", "SystemUi--QuickSettings", z);
            }
            QsOperatorUtils.mHandler.removeCallbacksAndMessages(QsOperatorUtils.showProgressToken);
            if (z) {
                MhsAuthResultCallback mhsAuthResultCallback = this.mAuthResultCallback;
                if (mhsAuthResultCallback != null) {
                    mhsAuthResultCallback.onAuthResult(true);
                }
            } else {
                int i = this.mType;
                Context context = this.context;
                if (i == 1) {
                    string = context.getString(R.string.vzw_hotspot_mhs_error_usb);
                    string.getClass();
                } else {
                    string = context.getString(R.string.vzw_hotspot_mhs_error);
                    string.getClass();
                }
                Toast.makeText(this.context, string, 1).show();
                MhsAuthResultCallback mhsAuthResultCallback2 = this.mAuthResultCallback;
                if (mhsAuthResultCallback2 != null) {
                    mhsAuthResultCallback2.onAuthResult(false);
                }
            }
            QsOperatorUtils.dismissMhsProgressDialog();
        }

        public final void onTimeout() {
            String string;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "QsOperatorUtils-->MHS SU time out");
            }
            QsOperatorUtils.mHandler.removeCallbacksAndMessages(QsOperatorUtils.showProgressToken);
            MhsAuthResultCallback mhsAuthResultCallback = this.mAuthResultCallback;
            if (mhsAuthResultCallback != null) {
                mhsAuthResultCallback.onAuthResult(false);
            }
            int i = this.mType;
            Context context = this.context;
            if (i == 1) {
                string = context.getString(R.string.vzw_hotspot_mhs_timeout_usb);
                string.getClass();
            } else {
                string = context.getString(R.string.vzw_hotspot_mhs_timeout);
                string.getClass();
            }
            Toast.makeText(this.context, string, 1).show();
            QsOperatorUtils.dismissMhsProgressDialog();
        }

        public final void setMAuthResultCallback(MhsAuthResultCallback mhsAuthResultCallback) {
            this.mAuthResultCallback = mhsAuthResultCallback;
        }

        public final void setMType(int i) {
            this.mType = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.utils.QsOperatorUtils$isVZWHotspotUnAuth$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $appContext;
        public /* synthetic */ boolean $isKeyguardShowing;

        @Override // java.lang.Runnable
        public final void run() {
            QsOperatorUtils.access$showMhsProgressDialog(this.$appContext, this.$isKeyguardShowing);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.utils.QsOperatorUtils$showTetheringErrorDialog$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC22361 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ boolean $isKeyguardShowing;
        public /* synthetic */ int $messageId;
        public /* synthetic */ int $titleId;

        @Override // java.lang.Runnable
        public final void run() {
            QsOperatorUtils.showTetheringErrorDialog(this.$context, this.$titleId, this.$messageId, this.$isKeyguardShowing);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.utils.QsOperatorUtils$showTetheringErrorDialog$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogInterface.OnDismissListener {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            QsOperatorUtils.mTetheringErrorDialog = null;
        }
    }

    public static final void access$showMhsProgressDialog(Context context, boolean z) {
        Window window;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, R.style.COUIAlertDialog_Center);
        cOUIAlertDialogBuilder.setView(R.layout.dialog_tethering_entitlement_loading);
        cOUIAlertDialogBuilder.m8897setNegativeButton(android.R.string.cancel, dialogClickListener);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.setCancelable(false).create();
        mMhsAuthProgressDialog = alertDialogCreate;
        if (alertDialogCreate != null && (window = alertDialogCreate.getWindow()) != null) {
            window.setType(2009);
        }
        AlertDialog alertDialog = mMhsAuthProgressDialog;
        if (alertDialog != null) {
            alertDialog.setOnDismissListener(QsOperatorUtils$showMhsProgressDialog$1.INSTANCE);
        }
        SystemUIDialog.setShowForAllUsers(mMhsAuthProgressDialog, true);
        SystemUIDialog.registerDismissListener(mMhsAuthProgressDialog, null);
        SystemUIDialog.setWindowOnTop(mMhsAuthProgressDialog, z);
        AlertDialog alertDialog2 = mMhsAuthProgressDialog;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
    }

    public static final void dismissMhsProgressDialog() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = mMhsAuthProgressDialog;
        if (alertDialog2 == null || !alertDialog2.isShowing() || (alertDialog = mMhsAuthProgressDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void dismissTetheringErrorDialog() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = mTetheringErrorDialog;
        if (alertDialog2 == null || alertDialog2 == null || !alertDialog2.isShowing() || (alertDialog = mTetheringErrorDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final boolean isATTHotspotUnAuth(Context context, int i, int i2) throws NoSuchMethodException, SecurityException {
        Context applicationContext;
        boolean z = false;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            int i3 = !CustomizeFeatureOption.checkSlotIdValid(i2) ? -1 : CustomizeFeatureOption.sTetheringEntitlement[i2];
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i3, "Check TetheringEntitlement sCarrier = ", " ,", "QsOperatorUtils-->", "SystemUi--QuickSettings");
            }
            if (i3 == 0 || i3 == 1) {
                try {
                    OplusWifiManager oplusWifiManager = new OplusWifiManager(applicationContext);
                    Class<?> cls = oplusWifiManager.getClass();
                    Class<?> cls2 = Integer.TYPE;
                    Method declaredMethod = cls.getDeclaredMethod("attRequestAuthenticationBeforeTurnOnHotspot", cls2, Boolean.TYPE, cls2);
                    declaredMethod.setAccessible(true);
                    boolean zBooleanValue = ((Boolean) declaredMethod.invoke(oplusWifiManager, Integer.valueOf(i), Boolean.TRUE, Integer.valueOf(i3))).booleanValue();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "QsOperatorUtils-->".concat("isTetheringEntitlementSuccess: result = " + zBooleanValue));
                    }
                    z = zBooleanValue;
                } catch (IllegalAccessException e) {
                    Log.e(TAG, "get tethering entitlement status error: " + e);
                } catch (NoSuchMethodException e2) {
                    Log.e(TAG, "get tethering entitlement status error: " + e2);
                } catch (InvocationTargetException e3) {
                    Log.e(TAG, "get tethering entitlement status error: " + e3);
                }
                return !z;
            }
        }
        return false;
    }

    public static final boolean isSprintHotspotUnAuth(Context context, boolean z, int i, boolean z2) {
        Context applicationContext;
        String simOperator;
        Object objM10817constructorimpl;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            if (z) {
                showTetheringErrorDialog(applicationContext, R.string.hotspot_operator_dialog_nosim_title, R.string.hotspot_auth_dialog_nosim_msg, z2);
                return true;
            }
            TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getApplicationContext().getSystemService(TelephonyManager.class);
            if (telephonyManager == null || (simOperator = telephonyManager.getSimOperator()) == null) {
                simOperator = "";
            }
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(applicationContext.getContentResolver().query(Telephony.Carriers.CONTENT_URI, new String[]{KEY_APN}, QUERY_CONDITION, new String[]{PROFILE_TYPE, simOperator, "0", PROFILE_NAME}, null));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            Cursor cursor = (Cursor) objM10817constructorimpl;
            if (cursor != null) {
                int count = cursor.getCount();
                cursor.close();
                if (count <= 0) {
                    if (i == 0) {
                        showTetheringErrorDialog(applicationContext, R.string.hotspot_auth_dialog_othererror_title, R.string.hotspot_auth_dialog_othererror_msg, z2);
                    } else if (i == 1) {
                        showTetheringErrorDialog(applicationContext, R.string.usb_tethering_operator_dialog_error_title, R.string.usb_tethering_operator_dialog_error_msg, z2);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean isVZWHotspotUnAuth(Context context, MhsAuthResultCallback mhsAuthResultCallback, int i, int i2, boolean z) {
        Context applicationContext;
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return false;
        }
        Handler handler = mHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$appContext = applicationContext;
        anonymousClass1.$isKeyguardShowing = z;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, showProgressToken, 1001L);
        MhsAuthorizedClientCallback mhsAuthorizedClientCallback = mMhsAuthorizedCallBack;
        if (mhsAuthorizedClientCallback == null) {
            mhsAuthorizedClientCallback = new MhsAuthorizedClientCallback(context);
            mMhsAuthorizedCallBack = mhsAuthorizedClientCallback;
        }
        mhsAuthorizedClientCallback.setMAuthResultCallback(mhsAuthResultCallback);
        mhsAuthorizedClientCallback.setMType(i2);
        MhsAuthorizedClient mhsAuthorizedClient = new MhsAuthorizedClient(context, Integer.valueOf(i), Looper.getMainLooper());
        mhsAuthorizedClient.mCallback = mhsAuthorizedClientCallback;
        VarHandle.storeStoreFence();
        mMhsAuthorizedClient = mhsAuthorizedClient;
        synchronized (mhsAuthorizedClient) {
            if (mhsAuthorizedClient.mInProgress) {
                return true;
            }
            ComponentName serviceComponentName = mhsAuthorizedClient.getServiceComponentName();
            if (serviceComponentName == null) {
                mhsAuthorizedClient.postError("service not found", null);
                return true;
            }
            mhsAuthorizedClient.mInProgress = true;
            mhsAuthorizedClient.mHandler.postDelayed(mhsAuthorizedClient.mTimeoutRunnable, 25000L);
            mhsAuthorizedClient.performBind(serviceComponentName);
            return true;
        }
    }

    public static final void showTetheringErrorDialog(Context context, int i, int i2, boolean z) {
        Window window;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = mHandler;
        if (!Intrinsics.areEqual(looperMyLooper, handler.getLooper())) {
            RunnableC22361 runnableC22361 = new RunnableC22361();
            runnableC22361.$context = context;
            runnableC22361.$titleId = i;
            runnableC22361.$messageId = i2;
            runnableC22361.$isKeyguardShowing = z;
            VarHandle.storeStoreFence();
            handler.post(runnableC22361);
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, R.style.COUIAlertDialog_Center);
        if (i > 0) {
            cOUIAlertDialogBuilder.setTitle(i);
        }
        if (i2 > 0) {
            cOUIAlertDialogBuilder.setMessage(i2);
        }
        cOUIAlertDialogBuilder.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.setCancelable(false).create();
        mTetheringErrorDialog = alertDialogCreate;
        if (alertDialogCreate != null && (window = alertDialogCreate.getWindow()) != null) {
            window.setType(2009);
        }
        AlertDialog alertDialog = mTetheringErrorDialog;
        if (alertDialog != null) {
            alertDialog.setOnDismissListener(AnonymousClass2.INSTANCE);
        }
        SystemUIDialog.setShowForAllUsers(mTetheringErrorDialog, true);
        SystemUIDialog.registerDismissListener(mTetheringErrorDialog, null);
        SystemUIDialog.setWindowOnTop(mTetheringErrorDialog, z);
        AlertDialog alertDialog2 = mTetheringErrorDialog;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
    }
}
