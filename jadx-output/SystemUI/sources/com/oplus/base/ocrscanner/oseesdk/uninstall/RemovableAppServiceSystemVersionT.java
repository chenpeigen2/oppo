package com.oplus.base.ocrscanner.oseesdk.uninstall;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.ApplicationHolder;
import com.oplus.base.ocrscanner.oseesdk.utils.LogHelper;
import com.oplus.exsystemservice.removableapp.aidl.a;
import com.oplus.exsystemservice.removableapp.aidl.b;
import com.oplus.exsystemservice.removableapp.aidl.c;
import com.oplus.exsystemservice.removableapp.aidl.e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemovableAppServiceSystemVersionT {
    private static final String INSTALL_CMD = "installer";
    public static final RemovableAppServiceSystemVersionT INSTANCE = new RemovableAppServiceSystemVersionT();
    private static final String SAFE_CENTER_CLASS = "com.oplus.exsystemservice.removableapp.service.RemovableAppService";
    private static final String SAFE_CENTER_PACKAGE = "com.oplus.exsystemservice";
    private static final String TAG = "RemovableAppServiceSystemVersionT";
    private static boolean isConnected;
    private static boolean isRestored;
    private static c mIRemovableApp;
    private static ServiceConnection mServiceConnection;

    private RemovableAppServiceSystemVersionT() {
    }

    public final void binderService() {
        Object objM10817constructorimpl;
        LogHelper logHelper = LogHelper.INSTANCE;
        LogHelper.d$default(logHelper, TAG, "binderService()", null, 4, null);
        Intent intent = new Intent();
        mServiceConnection = new ServiceConnection() { // from class: com.oplus.base.ocrscanner.oseesdk.uninstall.RemovableAppServiceSystemVersionT.binderService.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                c aVar;
                LogHelper.d$default(LogHelper.INSTANCE, RemovableAppServiceSystemVersionT.TAG, "onServiceConnected", null, 4, null);
                RemovableAppServiceSystemVersionT removableAppServiceSystemVersionT = RemovableAppServiceSystemVersionT.INSTANCE;
                int i = b.a;
                if (iBinder == null) {
                    aVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.exsystemservice.removableapp.aidl.IRemovableApp");
                    aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new a(iBinder) : (c) iInterfaceQueryLocalInterface;
                }
                RemovableAppServiceSystemVersionT.mIRemovableApp = aVar;
                RemovableAppServiceSystemVersionT.INSTANCE.setConnected(true);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                LogHelper.d$default(LogHelper.INSTANCE, RemovableAppServiceSystemVersionT.TAG, "onServiceDisconnected", null, 4, null);
                RemovableAppServiceSystemVersionT.INSTANCE.setConnected(false);
            }
        };
        intent.setComponent(new ComponentName("com.oplus.exsystemservice", SAFE_CENTER_CLASS));
        try {
            ApplicationHolder applicationHolder = ApplicationHolder.INSTANCE;
            Application app = applicationHolder.getApp();
            LogHelper.d$default(logHelper, TAG, "appname=" + (app != null ? app.getPackageName() : null), null, 4, null);
            Application app2 = applicationHolder.getApp();
            objM10817constructorimpl = Result.m10817constructorimpl(app2 != null ? Boolean.valueOf(app2.bindService(intent, mServiceConnection, 1)) : null);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogHelper.e$default(LogHelper.INSTANCE, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("binderService failed : ", thM10818exceptionOrNullimpl), null, 4, null);
        }
    }

    public final boolean isConnected() {
        return isConnected;
    }

    public final boolean isRestored() {
        return isRestored;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.oplus.base.ocrscanner.oseesdk.uninstall.RemovableAppServiceSystemVersionT$restoreApp$1] */
    public final void restoreApp(String str, final Function1 function1) {
        LogHelper.d$default(LogHelper.INSTANCE, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isConnected = ", isConnected), null, 4, null);
        if (isConnected) {
            try {
                Bundle bundle = new Bundle();
                Application app = ApplicationHolder.INSTANCE.getApp();
                bundle.putString(INSTALL_CMD, app != null ? app.getPackageName() : null);
                c cVar = mIRemovableApp;
                if (cVar != null) {
                    ((a) cVar).a(str, new e() { // from class: com.oplus.base.ocrscanner.oseesdk.uninstall.RemovableAppServiceSystemVersionT.restoreApp.1
                        @Override // com.oplus.exsystemservice.removableapp.aidl.f
                        public void onRestoreFinished(int i, String str2, Intent intent) {
                            RemovableAppServiceSystemVersionT removableAppServiceSystemVersionT = RemovableAppServiceSystemVersionT.INSTANCE;
                            removableAppServiceSystemVersionT.setRestored(i == 1);
                            LogHelper logHelper = LogHelper.INSTANCE;
                            boolean zIsRestored = removableAppServiceSystemVersionT.isRestored();
                            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "package ", str2, " returnCode=", " isRestore ");
                            sbM4621m.append(zIsRestored);
                            LogHelper.d$default(logHelper, RemovableAppServiceSystemVersionT.TAG, sbM4621m.toString(), null, 4, null);
                            function1.invoke(Boolean.valueOf(removableAppServiceSystemVersionT.isRestored()));
                            removableAppServiceSystemVersionT.unbindService();
                            if (removableAppServiceSystemVersionT.isRestored()) {
                                return;
                            }
                            LogHelper.d$default(logHelper, RemovableAppServiceSystemVersionT.TAG, "install failed", null, 4, null);
                        }
                    }, bundle);
                }
            } catch (RemoteException e) {
                LogHelper.e$default(LogHelper.INSTANCE, TAG, "restoreApp failed: " + e, null, 4, null);
            }
        }
    }

    public final void setConnected(boolean z) {
        isConnected = z;
    }

    public final void setRestored(boolean z) {
        isRestored = z;
    }

    public final void unbindService() {
        Object objM10817constructorimpl;
        LogHelper.d$default(LogHelper.INSTANCE, TAG, "unbindService()", null, 4, null);
        try {
            ServiceConnection serviceConnection = mServiceConnection;
            Unit unit = null;
            if (serviceConnection != null) {
                Application app = ApplicationHolder.INSTANCE.getApp();
                if (app != null) {
                    app.unbindService(serviceConnection);
                }
                mServiceConnection = null;
                unit = Unit.INSTANCE;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(unit);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogHelper.e$default(LogHelper.INSTANCE, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("unbindService failed : ", thM10818exceptionOrNullimpl), null, 4, null);
        }
    }
}
