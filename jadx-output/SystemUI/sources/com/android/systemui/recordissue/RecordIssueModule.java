package com.android.systemui.recordissue;

import com.android.systemui.R;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.impl.irecording.domain.interactor.IssueRecordingDataInteractor;
import com.android.systemui.qs.tiles.impl.irecording.domain.interactor.IssueRecordingUserActionInteractor;
import com.android.systemui.qs.tiles.impl.irecording.ui.mapper.IssueRecordingMapper;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RecordIssueModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TILE_SPEC = "record_issue";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TILE_SPEC = "record_issue";

        public final QSTileViewModel provideIssueRecordingTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, IssueRecordingMapper issueRecordingMapper, IssueRecordingDataInteractor issueRecordingDataInteractor, IssueRecordingUserActionInteractor issueRecordingUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("record_issue"), issueRecordingUserActionInteractor, issueRecordingDataInteractor, issueRecordingMapper, null);
        }

        public final QSTileConfig provideRecordIssueTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("record_issue"), new QSTileUIConfig.Resource(R.drawable.qs_record_issue_icon_off, R.string.qs_record_issue_label), qsEventLogger.getNewInstanceId(), TileCategory.UTILITIES, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }
    }
}
