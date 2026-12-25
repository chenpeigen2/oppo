package com.android.systemui.screenrecord;

import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor.ScreenRecordTileDataInteractor;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor.ScreenRecordTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.ui.mapper.ScreenRecordTileMapper;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenrecord.ScreenRecordPermissionContentManager;
import com.android.systemui.screenrecord.ScreenRecordPermissionDialogDelegate;
import com.android.systemui.screenrecord.data.repository.ScreenRecordRepository;
import com.android.systemui.screenrecord.data.repository.ScreenRecordingStartStopRepository;
import com.android.systemui.settings.UserTracker;
import com.heytap.accessory.constant.AFConstants;
import dagger.Lazy;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenRecordModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String SCREEN_RECORD_TILE_SPEC = "screenrecord";

        public final LogBuffer provideRecordingControllerLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "RecordingControllerLog", 50, false, null, 28);
        }

        public final ScreenRecordRepository provideScreenRecordRepository(Lazy lazy, Lazy lazy2, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
            if (!screenCaptureRecordFeaturesInteractor.getShouldShowNewRecordingToolbar()) {
                lazy = lazy2;
            }
            return (ScreenRecordRepository) lazy.get();
        }

        public final QSTileConfig provideScreenRecordTileConfig(QsEventLogger qsEventLogger) {
            return new QSTileConfig(TileSpec.Companion.create("screenrecord"), new QSTileUIConfig.Resource(R.drawable.qs_screen_record_icon_off, R.string.quick_settings_screen_record_label), qsEventLogger.getNewInstanceId(), TileCategory.DISPLAY, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final QSTileViewModel provideScreenRecordTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, ScreenRecordTileMapper screenRecordTileMapper, ScreenRecordTileDataInteractor screenRecordTileDataInteractor, ScreenRecordTileUserActionInteractor screenRecordTileUserActionInteractor) {
            return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("screenrecord"), screenRecordTileUserActionInteractor, screenRecordTileDataInteractor, screenRecordTileMapper, null);
        }

        public final ScreenRecordUxController provideScreenRecordUxController(Executor executor, BroadcastDispatcher broadcastDispatcher, Lazy lazy, UserTracker userTracker, RecordingControllerLogger recordingControllerLogger, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate, ScreenRecordPermissionDialogDelegate.Factory factory, ScreenRecordPermissionContentManager.Factory factory2) {
            return new ScreenRecordLegacyUxControllerImpl(executor, broadcastDispatcher, lazy, userTracker, recordingControllerLogger, mediaProjectionMetricsLogger, screenCaptureDisabledDialogDelegate, factory, factory2);
        }

        public final ScreenRecordingStartStopRepository provideScreenRecordingStartStopRepository(Lazy lazy, Lazy lazy2) {
            return (ScreenRecordingStartStopRepository) lazy2.get();
        }
    }
}
