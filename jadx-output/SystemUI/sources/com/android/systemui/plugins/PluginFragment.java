package com.android.systemui.plugins;

import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.android.systemui.plugins.annotations.ProtectedReturn;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PluginFragment extends Fragment implements Plugin {
    private Context pluginContext;

    @Override // android.app.Fragment
    public Context getContext() {
        Context context = this.pluginContext;
        context.getClass();
        return context;
    }

    @Override // com.android.systemui.plugins.Plugin
    @ProtectedReturn(statement = "return -1;")
    public int getVersion() {
        return super.getVersion();
    }

    @Override // com.android.systemui.plugins.Plugin
    public void onCreate(Context context, Context context2) {
        this.pluginContext = context2;
    }

    @Override // android.app.Fragment, com.android.systemui.plugins.Plugin
    public void onDestroy() {
        super.onDestroy();
        super.onDestroy();
    }

    @Override // android.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle).cloneInContext(getContext());
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }
}
