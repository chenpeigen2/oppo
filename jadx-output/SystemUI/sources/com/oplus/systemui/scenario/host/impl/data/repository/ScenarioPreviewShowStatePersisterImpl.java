package com.oplus.systemui.scenario.host.impl.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import com.oplus.systemui.scenario.host.api.data.repository.ScenarioPreviewShowStatePersister;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScenarioPreviewShowStatePersisterImpl implements ScenarioPreviewShowStatePersister {
    public static final Companion Companion = new Companion();
    private static final String FILE_NAME = "scenario_preview_show_state";
    private final SharedPreferences sharedPreferences;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScenarioPreviewShowStatePersisterImpl(Context context) {
        this.sharedPreferences = context.getSharedPreferences(FILE_NAME, 0);
    }

    @Override // com.oplus.systemui.scenario.host.api.data.repository.ScenarioPreviewShowStatePersister
    public Boolean getState(String str) {
        return Boolean.valueOf(this.sharedPreferences.getBoolean(str, false));
    }

    @Override // com.oplus.systemui.scenario.host.api.data.repository.ScenarioPreviewShowStatePersister
    public void removeState(String str) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    @Override // com.oplus.systemui.scenario.host.api.data.repository.ScenarioPreviewShowStatePersister
    public void setState(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }
}
