package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepTileMatchedStateSharedPreferenceRepository {
    public static final Companion Companion = new Companion();
    private static final String FILE_NAME = "sep_tiles_prefs";
    private static final String KEY_MATCHED = "matched";
    private final OplusSeparateQSPlugin.IStub stub;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SepTileMatchedStateSharedPreferenceRepository(OplusSeparateQSPlugin.IStub iStub) {
        this.stub = iStub;
    }

    public final boolean isMatched(int i) {
        return this.stub.getSharedPreferences(FILE_NAME, 0, i).getBoolean(KEY_MATCHED, false);
    }

    public final void setMatched(int i, boolean z) {
        this.stub.getSharedPreferences(FILE_NAME, 0, i).edit().putBoolean(KEY_MATCHED, z).apply();
    }
}
