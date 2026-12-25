package com.oplus.epona.ipc.remote;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.epona.Epona;
import com.oplus.epona.ipc.cursor.ProviderCursor;
import com.oplus.utils.Logger;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DispatcherProvider extends ContentProvider {
    private static final String SECURITY_PERMISSION = "com.oplus.permission.safe.SECURITY";
    private static final String TAG = "Epona->DispatcherProvider";

    private Bundle findTransfer(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE", (IBinder) Dispatcher.getInstance().mTransferBinders.get(bundle.getString("com.oplus.epona.Dispatcher.TRANSFER_KEY")));
        }
        return bundle2;
    }

    private boolean hasPermission() {
        return getContext().checkCallingPermission(SECURITY_PERMISSION) == 0;
    }

    private Bundle registerTransfer(Bundle bundle, String str) {
        boolean zContainsKey;
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            return bundle2;
        }
        String string = bundle.getString("com.oplus.epona.Dispatcher.TRANSFER_KEY");
        IBinder binder = bundle.getBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE");
        Dispatcher dispatcher = Dispatcher.getInstance();
        dispatcher.getClass();
        boolean z = true;
        try {
            try {
                Dispatcher$$ExternalSyntheticLambda0 dispatcher$$ExternalSyntheticLambda0 = new Dispatcher$$ExternalSyntheticLambda0();
                dispatcher$$ExternalSyntheticLambda0.f$0 = dispatcher;
                dispatcher$$ExternalSyntheticLambda0.f$1 = string;
                dispatcher$$ExternalSyntheticLambda0.f$2 = str;
                VarHandle.storeStoreFence();
                binder.linkToDeath(dispatcher$$ExternalSyntheticLambda0, 0);
            } catch (RemoteException e) {
                String string2 = e.toString();
                if (Logger.sDEBUG) {
                    if (string2 == null) {
                        string2 = "";
                    }
                    Log.w("Epona->Dispatcher", string2);
                }
                if (!dispatcher.mTransferBinders.containsKey(string)) {
                }
            }
            if (zContainsKey) {
                z = false;
            }
            Logger.d("Epona->Dispatcher", KeyguardLogger$$ExternalSyntheticOutline0.m("register RemoteTransfer Success: ", z), new Object[0]);
            bundle2.putBoolean("REGISTER_TRANSFER_RESULT", z);
            return bundle2;
        } finally {
            if (!dispatcher.mTransferBinders.containsKey(string)) {
                dispatcher.mTransferBinders.put(string, binder);
                dispatcher.updateComponent(string, str);
            }
        }
    }

    private Bundle unregisterTransfer(Bundle bundle, String str) {
        boolean z;
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            String string = bundle.getString("com.oplus.epona.Dispatcher.TRANSFER_KEY");
            Dispatcher dispatcher = Dispatcher.getInstance();
            if (dispatcher.mTransferBinders.containsKey(string)) {
                dispatcher.mTransferBinders.remove(string);
                List list = (List) dispatcher.mComponents.get(str);
                if (list != null) {
                    list.remove(string);
                }
                z = true;
            } else {
                z = false;
            }
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("packageName:", str, "unRegister RemoteTransfer component:", string, "unRegister Success:");
            sbM.append(z);
            Logger.d("Epona->Dispatcher", sbM.toString(), new Object[0]);
            bundle2.putBoolean("REGISTER_TRANSFER_RESULT", z);
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (hasPermission()) {
            return TextUtils.equals(str, "com.oplus.epona.Dispatcher.FIND_TRANSFER") ? findTransfer(bundle) : TextUtils.equals(str, "com.oplus.epona.Dispatcher.REGISTER_TRANSFER") ? registerTransfer(bundle, getCallingPackage()) : TextUtils.equals(str, "com.oplus.epona.Dispatcher.UNREGISTER_TRANSFER") ? unregisterTransfer(bundle, getCallingPackage()) : super.call(str, str2, bundle);
        }
        Logger.e(TAG, "<CALL> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            super.dump(fileDescriptor, printWriter, strArr);
            return;
        }
        Dispatcher dumper = Epona.getDumper(strArr[0]);
        if (dumper != null) {
            printWriter.println("--- dump package register components info ---");
            for (Map.Entry entry : ((ConcurrentHashMap) dumper.mComponents).entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    printWriter.println(str);
                    List<String> list = (List) entry.getValue();
                    if (list != null) {
                        for (String str2 : list) {
                            if (str2 != null && !str2.isEmpty()) {
                                printWriter.println("    -> ".concat(str2));
                            }
                        }
                    }
                }
            }
            printWriter.println("------------------- end ---------------------");
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!hasPermission()) {
            Logger.e(TAG, "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.size() <= 0) {
            Logger.e(TAG, FileProvider$$ExternalSyntheticOutline0.m(uri, "Could not find the uri : "), new Object[0]);
            return null;
        }
        if (!"find_transfer".equals(pathSegments.get(0))) {
            Logger.e(TAG, "The path is not /find_transfer : " + pathSegments.get(0), new Object[0]);
            return null;
        }
        Bundle bundle = new Bundle();
        if (pathSegments.size() <= 1) {
            Logger.e(TAG, FileProvider$$ExternalSyntheticOutline0.m(uri, "Get ComponentName error : "), new Object[0]);
            return null;
        }
        bundle.putBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE", (IBinder) Dispatcher.getInstance().mTransferBinders.get(pathSegments.get(1)));
        ProviderCursor providerCursor = new ProviderCursor(ProviderCursor.DEFAULT_COLUMNS);
        providerCursor.binderExtras = new Bundle(bundle);
        return providerCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        if (!hasPermission()) {
            Logger.e(TAG, "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        if (bundle != null) {
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("com.oplus.epona.Dispatcher.QUERY_METHOD");
            Bundle bundle3 = bundle.getBundle("com.oplus.epona.Dispatcher.QUERY_EXTRA");
            if (string != null) {
                if (string.equals("com.oplus.epona.Dispatcher.REGISTER_TRANSFER")) {
                    bundle2 = registerTransfer(bundle3, getCallingPackage());
                } else if (string.equals("com.oplus.epona.Dispatcher.UNREGISTER_TRANSFER")) {
                    bundle2 = unregisterTransfer(bundle3, getCallingPackage());
                }
                ProviderCursor providerCursor = new ProviderCursor(ProviderCursor.DEFAULT_COLUMNS);
                providerCursor.binderExtras = new Bundle(bundle2);
                return providerCursor;
            }
        }
        return super.query(uri, strArr, bundle, cancellationSignal);
    }
}
