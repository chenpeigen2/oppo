package com.android.systemui.recordissue;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;
import com.android.systemui.settings.UserContextProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class UserAwareConnection implements ServiceConnection {
    private Messenger binder;
    private final Intent intent;
    public boolean shouldUnBind;
    private final UserContextProvider userContextProvider;

    public UserAwareConnection(UserContextProvider userContextProvider, Intent intent) {
        this.userContextProvider = userContextProvider;
        this.intent = intent;
    }

    public static /* synthetic */ void getBinder$annotations() {
    }

    public final void doBind() {
        if (this.shouldUnBind) {
            return;
        }
        try {
            this.shouldUnBind = this.userContextProvider.getUserContext().bindService(this.intent, this, 33554465);
        } catch (Exception e) {
            Log.e("UserAwareConnection", "failed to bind to the service", e);
        }
    }

    public final void doUnBind() {
        if (this.shouldUnBind) {
            try {
                this.userContextProvider.getUserContext().unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("UserAwareConnection", "Can't disconnect because service wasn't connected anyways.", e);
            }
            this.shouldUnBind = false;
        }
    }

    public final Messenger getBinder() {
        return this.binder;
    }

    public final UserContextProvider getUserContextProvider() {
        return this.userContextProvider;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.binder = new Messenger(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.binder = null;
    }

    public final void setBinder(Messenger messenger) {
        this.binder = messenger;
    }
}
