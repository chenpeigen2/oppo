package com.oplus.keyguard.util.ext;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.Display;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ApplicationAgentContext extends ContextWrapper {
    private final Context applicationContext;

    public ApplicationAgentContext(Context context, Context context2) {
        super(context);
        this.applicationContext = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context createWindowContext(int i, Bundle bundle) {
        return new ResourceAgentContext(this.applicationContext.createWindowContext(i, bundle), getBaseContext());
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this.applicationContext.getApplicationContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Display getDisplay() {
        return this.applicationContext.getDisplay();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        return "window".equals(str) ? this.applicationContext.getSystemService(str) : super.getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.applicationContext.registerComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        this.applicationContext.unregisterComponentCallbacks(componentCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context createWindowContext(Display display, int i, Bundle bundle) {
        return new ResourceAgentContext(this.applicationContext.createWindowContext(display, i, bundle), getBaseContext());
    }
}
