package com.android.systemui.plugins.statusbar;

import android.content.BroadcastReceiver;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import androidx.annotation.Keep;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes3.dex */
public interface UserProxy {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TAG = "UserProxy";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TAG = "UserProxy";

        private Companion() {
        }
    }

    default ContentProviderClient acquireUnstableContentProviderClient(Context context, int i, Uri uri) {
        return context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    default void bindService(Context context, int i, Intent intent, ServiceConnection serviceConnection) {
        context.bindService(intent, serviceConnection, -1);
    }

    default UserHandle getUserHandle(int i) {
        return UserHandle.getUserHandleForUid(Binder.getCallingUid());
    }

    default void notifyChange(Context context, int i, Uri uri, ContentObserver contentObserver) {
        context.getContentResolver().notifyChange(uri, contentObserver);
    }

    default void registerContentObserver(Context context, int i, Uri uri, boolean z, ContentObserver contentObserver) {
        context.getContentResolver().registerContentObserver(uri, z, contentObserver);
    }

    default void registerReceiver(Context context, int i, BroadcastReceiver broadcastReceiver) {
        context.registerReceiver(broadcastReceiver, null);
    }

    default void sendBroadcast(Context context, int i, Intent intent) {
        context.sendBroadcast(intent);
    }

    default void startActivity(Context context, int i, Intent intent) {
        context.startActivity(intent);
    }

    default boolean startActivityFromTask(Context context, int i, int i2, Bundle bundle) {
        return false;
    }

    default void startService(Context context, int i, Intent intent) {
        context.startService(intent);
    }

    default void unbindService(Context context, int i, ServiceConnection serviceConnection) {
        context.unbindService(serviceConnection);
    }

    default void unregisterContentObserver(Context context, int i, ContentObserver contentObserver) {
        Log.d("UserProxy", "registerContentObserver UserContextImp " + context + " userId " + i);
        context.getContentResolver().unregisterContentObserver(contentObserver);
    }

    default void unregisterReceiver(Context context, int i, BroadcastReceiver broadcastReceiver) {
        context.unregisterReceiver(broadcastReceiver);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static ContentProviderClient acquireUnstableContentProviderClient(UserProxy userProxy, Context context, int i, Uri uri) {
            return UserProxy.super.acquireUnstableContentProviderClient(context, i, uri);
        }

        @Deprecated
        public static void bindService(UserProxy userProxy, Context context, int i, Intent intent, ServiceConnection serviceConnection) {
            UserProxy.super.bindService(context, i, intent, serviceConnection);
        }

        @Deprecated
        public static UserHandle getUserHandle(UserProxy userProxy, int i) {
            return UserProxy.super.getUserHandle(i);
        }

        @Deprecated
        public static void notifyChange(UserProxy userProxy, Context context, int i, Uri uri, ContentObserver contentObserver) {
            UserProxy.super.notifyChange(context, i, uri, contentObserver);
        }

        @Deprecated
        public static void registerContentObserver(UserProxy userProxy, Context context, int i, Uri uri, boolean z, ContentObserver contentObserver) {
            UserProxy.super.registerContentObserver(context, i, uri, z, contentObserver);
        }

        @Deprecated
        public static void registerReceiver(UserProxy userProxy, Context context, int i, BroadcastReceiver broadcastReceiver) {
            UserProxy.super.registerReceiver(context, i, broadcastReceiver);
        }

        @Deprecated
        public static void sendBroadcast(UserProxy userProxy, Context context, int i, Intent intent) {
            UserProxy.super.sendBroadcast(context, i, intent);
        }

        @Deprecated
        public static void startActivity(UserProxy userProxy, Context context, int i, Intent intent) {
            UserProxy.super.startActivity(context, i, intent);
        }

        @Deprecated
        public static boolean startActivityFromTask(UserProxy userProxy, Context context, int i, int i2, Bundle bundle) {
            return UserProxy.super.startActivityFromTask(context, i, i2, bundle);
        }

        @Deprecated
        public static void startService(UserProxy userProxy, Context context, int i, Intent intent) {
            UserProxy.super.startService(context, i, intent);
        }

        @Deprecated
        public static void unbindService(UserProxy userProxy, Context context, int i, ServiceConnection serviceConnection) {
            UserProxy.super.unbindService(context, i, serviceConnection);
        }

        @Deprecated
        public static void unregisterContentObserver(UserProxy userProxy, Context context, int i, ContentObserver contentObserver) {
            UserProxy.super.unregisterContentObserver(context, i, contentObserver);
        }

        @Deprecated
        public static void unregisterReceiver(UserProxy userProxy, Context context, int i, BroadcastReceiver broadcastReceiver) {
            UserProxy.super.unregisterReceiver(context, i, broadcastReceiver);
        }

        @Deprecated
        public static void bindService(UserProxy userProxy, Context context, int i, Intent intent, ServiceConnection serviceConnection, int i2) {
            UserProxy.super.bindService(context, i, intent, serviceConnection, i2);
        }

        @Deprecated
        public static void notifyChange(UserProxy userProxy, Context context, int i, Uri uri, ContentObserver contentObserver, int i2) {
            UserProxy.super.notifyChange(context, i, uri, contentObserver, i2);
        }

        @Deprecated
        public static void registerReceiver(UserProxy userProxy, Context context, int i, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
            UserProxy.super.registerReceiver(context, i, broadcastReceiver, intentFilter);
        }

        @Deprecated
        public static void startActivity(UserProxy userProxy, Context context, int i, Intent intent, Bundle bundle) {
            UserProxy.super.startActivity(context, i, intent, bundle);
        }

        @Deprecated
        public static ContentProviderClient acquireUnstableContentProviderClient(UserProxy userProxy, Context context, int i, String str) {
            return UserProxy.super.acquireUnstableContentProviderClient(context, i, str);
        }
    }

    default void startActivity(Context context, int i, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    default void bindService(Context context, int i, Intent intent, ServiceConnection serviceConnection, int i2) {
        context.bindService(intent, serviceConnection, i2);
    }

    default void registerReceiver(Context context, int i, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        context.registerReceiver(broadcastReceiver, intentFilter, null, null);
    }

    default void notifyChange(Context context, int i, Uri uri, ContentObserver contentObserver, int i2) {
        context.getContentResolver().notifyChange(uri, contentObserver, i2);
    }

    default ContentProviderClient acquireUnstableContentProviderClient(Context context, int i, String str) {
        return context.getContentResolver().acquireUnstableContentProviderClient(str);
    }
}
