package com.android.systemui.notetask;

import android.app.role.RoleManager;
import com.android.systemui.R;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.impl.notes.domain.interactor.NotesTileDataInteractor;
import com.android.systemui.qs.tiles.impl.notes.domain.interactor.NotesTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.notes.ui.mapper.NotesTileMapper;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NoteTaskModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String NOTES_TILE_SPEC = "notes";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String NOTES_TILE_SPEC = "notes";

        public final boolean provideIsNoteTaskEnabled(FeatureFlags featureFlags, RoleManager roleManager) {
            return roleManager.isRoleAvailable("android.app.role.NOTES") && featureFlags.isEnabled(Flags.NOTE_TASKS);
        }

        public final QSTileConfig provideNotesTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("notes"), new QSTileUIConfig.Resource(R.drawable.ic_qs_notes, R.string.quick_settings_notes_label), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideNotesTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, NotesTileMapper notesTileMapper, NotesTileDataInteractor notesTileDataInteractor, NotesTileUserActionInteractor notesTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("notes"), notesTileUserActionInteractor, notesTileDataInteractor, notesTileMapper, null);
        }
    }
}
