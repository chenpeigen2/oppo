package com.android.systemui.shared.plugins;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginActionManager$removePkg$1 implements Runnable {
    public /* synthetic */ String $pkg;
    public /* synthetic */ PluginInstance $pluginInstance;
    public /* synthetic */ PluginActionManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        PluginActionManager.access$onPluginDisconnected(this.this$0, this.$pluginInstance);
        this.this$0.pluginInstanceFactory.clearClassLoader(this.$pkg);
    }
}
