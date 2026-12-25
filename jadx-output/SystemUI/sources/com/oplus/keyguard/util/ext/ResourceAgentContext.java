package com.oplus.keyguard.util.ext;

import android.content.AttributionSource;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ResourceAgentContext extends ContextWrapper {
    private final Context resourceContext;

    public ResourceAgentContext(Context context, Context context2) {
        super(context);
        this.resourceContext = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context createConfigurationContext(Configuration configuration) {
        return new ApplicationAgentContext(this.resourceContext.createConfigurationContext(configuration), getBaseContext());
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.resourceContext.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AttributionSource getAttributionSource() {
        return this.resourceContext.getAttributionSource();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getAttributionTag() {
        return this.resourceContext.getAttributionTag();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.resourceContext.getResources();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        return this.resourceContext.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        this.resourceContext.setTheme(i);
    }
}
