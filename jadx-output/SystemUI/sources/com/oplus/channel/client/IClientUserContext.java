package com.oplus.channel.client;

import android.content.BroadcastReceiver;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.UserHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IClientUserContext {
    ContentProviderClient acquireUnstableContentProviderClient(Uri uri);

    ContentProviderClient acquireUnstableContentProviderClient(String str);

    void bindService(Intent intent);

    void bindService(Intent intent, ServiceConnection serviceConnection, int i);

    Context getContext();

    UserHandle getUserHandle();

    int getUserId();

    void notifyChange(Uri uri, ContentObserver contentObserver);

    void notifyChange(Uri uri, ContentObserver contentObserver, int i);

    void registerContentObserver(Uri uri, boolean z, ContentObserver contentObserver);

    void registerReceiver(BroadcastReceiver broadcastReceiver);

    void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter);

    void sendBroadcast(Intent intent);

    void setContext(Context context);

    void startActivity(Intent intent);

    void startService(Intent intent);

    void unbindService(ServiceConnection serviceConnection);

    void unregisterContentObserver(ContentObserver contentObserver);

    void unregisterReceiver(BroadcastReceiver broadcastReceiver);
}
