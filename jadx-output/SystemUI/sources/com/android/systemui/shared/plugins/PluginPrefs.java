package com.android.systemui.shared.plugins;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PluginPrefs {
    public static final Companion Companion = new Companion();
    private static final String HAS_PLUGINS = "plugins";
    private static final String PLUGIN_ACTIONS = "actions";
    private static final String PREFS = "plugin_prefs";
    private final Set<String> pluginActions;
    public final SharedPreferences sharedPrefs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        @Deprecated
        public final boolean hasPlugins(Context context) {
            return new PluginPrefs(context).getHasPlugins();
        }

        @Deprecated
        public final void setHasPlugins(Context context) {
            new PluginPrefs(context).setHasPlugins(true);
        }
    }

    public PluginPrefs(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        this.sharedPrefs = sharedPreferences;
        Set<String> stringSet = sharedPreferences.getStringSet(PLUGIN_ACTIONS, null);
        this.pluginActions = stringSet == null ? new LinkedHashSet<>() : stringSet;
    }

    @Deprecated
    public static final boolean hasPlugins(Context context) {
        return Companion.hasPlugins(context);
    }

    public final synchronized void addAction(String str) {
        if (this.pluginActions.add(str)) {
            SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
            editorEdit.putStringSet(PLUGIN_ACTIONS, this.pluginActions);
            editorEdit.apply();
        }
    }

    public final boolean getHasPlugins() {
        return this.sharedPrefs.getBoolean(HAS_PLUGINS, false);
    }

    public final synchronized Set<String> getPluginList() {
        return CollectionsKt___CollectionsKt.toSet(this.pluginActions);
    }

    public final synchronized void removeAction(String str) {
        if (this.pluginActions.remove(str)) {
            SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
            editorEdit.putStringSet(PLUGIN_ACTIONS, this.pluginActions);
            editorEdit.apply();
        }
    }

    public final void setHasPlugins(boolean z) {
        SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
        editorEdit.putBoolean(HAS_PLUGINS, z);
        editorEdit.apply();
    }

    @Deprecated
    public static final void setHasPlugins(Context context) {
        Companion.setHasPlugins(context);
    }
}
