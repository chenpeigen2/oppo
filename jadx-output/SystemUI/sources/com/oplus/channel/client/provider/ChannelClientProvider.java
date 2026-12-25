package com.oplus.channel.client.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.channel.client.ClientChannel;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.utils.Constants;
import com.oplus.channel.client.utils.LogUtil;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ChannelClientProvider extends ContentProvider {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "ChannelClientProvider";

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Object next;
        Bundle bundle2 = new Bundle();
        if (!Intrinsics.areEqual(str, Constants.METHOD_PULL)) {
            LogUtil.w(TAG, "call, failed with method=" + str + ", arg=" + ((Object) str2) + ", extras=" + bundle);
            bundle2.putInt(Constants.CALL_RESULT, 1);
            return bundle2;
        }
        if (str2 == null) {
            LogUtil.w(TAG, "call, failed with method=" + str + ", arg=" + ((Object) str2) + ", extras=" + bundle);
            bundle2.putInt(Constants.CALL_RESULT, 1);
            return bundle2;
        }
        Iterator<T> it = ClientChannel.INSTANCE.getClientList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((ClientProxy) next).getClientName(), str2)) {
                break;
            }
        }
        ClientProxy clientProxy = (ClientProxy) next;
        if (clientProxy == null) {
            LogUtil.w(TAG, "call, failed with clientProxy=" + clientProxy + ", clientName=" + ((Object) str2));
            bundle2.putInt(Constants.CALL_RESULT, 1);
            return bundle2;
        }
        if (bundle == null || bundle.getByteArray(Constants.RESULT_COMMAND_LIST) == null) {
            LogUtil.i(TAG, "call, has no RESULT_COMMAND_LIST in extras, clientProxy=" + clientProxy + ", clientName=" + ((Object) str2) + ", method=" + str);
            clientProxy.pullAndRunCommand();
            bundle2.putInt(Constants.CALL_RESULT, 0);
            return bundle2;
        }
        LogUtil.i(TAG, "call, has RESULT_COMMAND_LIST in extras, clientProxy=" + clientProxy + ", clientName=" + ((Object) str2) + ", method=" + str);
        clientProxy.processCommandList(clientProxy.handlePullCommand(bundle).getCommandClients());
        bundle2.putInt(Constants.CALL_RESULT, 0);
        bundle2.putBoolean(Constants.CONSUMED, true);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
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
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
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
