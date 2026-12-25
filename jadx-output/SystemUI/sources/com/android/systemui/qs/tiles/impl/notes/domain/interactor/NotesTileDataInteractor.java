package com.android.systemui.qs.tiles.impl.notes.domain.interactor;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.notes.domain.model.NotesTileModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotesTileDataInteractor implements QSTileDataInteractor {
    private final Context context;
    public final boolean isNoteTaskEnabled;

    public NotesTileDataInteractor(boolean z, Context context) {
        this.isNoteTaskEnabled = z;
        this.context = context;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(isAvailable()));
    }

    public final NotesTileModel getCurrentTileModel() {
        return NotesTileModel.INSTANCE;
    }

    public final boolean isAvailable() throws Resources.NotFoundException {
        boolean z = this.context.getResources().getBoolean(R.bool.config_enableDefaultNotes);
        boolean normalDebug = LogUtil.getNormalDebug();
        boolean z2 = this.isNoteTaskEnabled;
        if (normalDebug && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("isAvailable: enableNoteQsTile=false, configEnable=", ", isNoteTaskEnabled=", "NotesTileDataInteractor-->", z, z2));
        }
        return z && z2;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return FlowKt.flowOf(NotesTileModel.INSTANCE);
    }
}
