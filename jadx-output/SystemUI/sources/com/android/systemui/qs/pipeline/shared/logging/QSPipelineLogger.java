package com.android.systemui.qs.pipeline.shared.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedUpgrade;
import com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedUpgradeKt;
import com.android.systemui.qs.pipeline.shared.InternetTileMigration;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSPipelineLogger {
    public static final String AUTO_ADD_TAG = "QSAutoAddableLog";
    public static final String CUSTOM_TILE_REPOSITORY_UPGRADE_TAG = "CustomTileAddedRepositoryUpgrader";
    public static final Companion Companion = new Companion();
    public static final String REPOSITORY_TAG = "TileSpecRepositoryLog";
    public static final String RESTORE_TAG = "QSRestoreLog";
    public static final String TILE_LIST_TAG = "QSTileListLog";
    public static final String UPGRADER_TAG = "QSUpgraderLog";
    private final LogBuffer restoreLogBuffer;
    private final LogBuffer tileAutoAddLogBuffer;
    private final LogBuffer tileListLogBuffer;
    private final LogBuffer upgraderLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class RestorePreprocessorStep {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RestorePreprocessorStep[] $VALUES;
        public static final RestorePreprocessorStep POSTPROCESSING;
        public static final RestorePreprocessorStep PREPROCESSING;

        static {
            RestorePreprocessorStep restorePreprocessorStep = new RestorePreprocessorStep("PREPROCESSING", 0);
            PREPROCESSING = restorePreprocessorStep;
            RestorePreprocessorStep restorePreprocessorStep2 = new RestorePreprocessorStep("POSTPROCESSING", 1);
            POSTPROCESSING = restorePreprocessorStep2;
            RestorePreprocessorStep[] restorePreprocessorStepArr = {restorePreprocessorStep, restorePreprocessorStep2};
            $VALUES = restorePreprocessorStepArr;
            $ENTRIES = EnumEntriesKt.enumEntries(restorePreprocessorStepArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static RestorePreprocessorStep valueOf(String str) {
            return (RestorePreprocessorStep) Enum.valueOf(RestorePreprocessorStep.class, str);
        }

        public static RestorePreprocessorStep[] values() {
            return (RestorePreprocessorStep[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class TileDestroyedReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TileDestroyedReason[] $VALUES;
        public static final TileDestroyedReason CUSTOM_TILE_NOT_INSTALLED;
        public static final TileDestroyedReason CUSTOM_TILE_USER_CHANGED;
        public static final TileDestroyedReason EXISTING_TILE_NOT_AVAILABLE;
        public static final TileDestroyedReason NEW_TILE_NOT_AVAILABLE;
        public static final TileDestroyedReason TILE_FILTERED;
        public static final TileDestroyedReason TILE_NOT_ALLOWED_FOR_HSU;
        public static final TileDestroyedReason TILE_NOT_PRESENT_IN_NEW_USER;
        public static final TileDestroyedReason TILE_REMOVED;
        private final String readable;

        static {
            TileDestroyedReason tileDestroyedReason = new TileDestroyedReason("TILE_REMOVED", 0, "Tile removed from  current set");
            TILE_REMOVED = tileDestroyedReason;
            TileDestroyedReason tileDestroyedReason2 = new TileDestroyedReason("CUSTOM_TILE_USER_CHANGED", 1, "User changed for custom tile");
            CUSTOM_TILE_USER_CHANGED = tileDestroyedReason2;
            TileDestroyedReason tileDestroyedReason3 = new TileDestroyedReason("NEW_TILE_NOT_AVAILABLE", 2, "New tile not available");
            NEW_TILE_NOT_AVAILABLE = tileDestroyedReason3;
            TileDestroyedReason tileDestroyedReason4 = new TileDestroyedReason("EXISTING_TILE_NOT_AVAILABLE", 3, "Existing tile not available");
            EXISTING_TILE_NOT_AVAILABLE = tileDestroyedReason4;
            TileDestroyedReason tileDestroyedReason5 = new TileDestroyedReason("TILE_NOT_PRESENT_IN_NEW_USER", 4, "Tile not present in new user");
            TILE_NOT_PRESENT_IN_NEW_USER = tileDestroyedReason5;
            TileDestroyedReason tileDestroyedReason6 = new TileDestroyedReason("CUSTOM_TILE_NOT_INSTALLED", 5, "Component not installed for custom tile");
            CUSTOM_TILE_NOT_INSTALLED = tileDestroyedReason6;
            TileDestroyedReason tileDestroyedReason7 = new TileDestroyedReason("TILE_FILTERED", 6, "Tile filtered from current set");
            TILE_FILTERED = tileDestroyedReason7;
            TileDestroyedReason tileDestroyedReason8 = new TileDestroyedReason("TILE_NOT_ALLOWED_FOR_HSU", 7, "Tile not allowed for headless system user");
            TILE_NOT_ALLOWED_FOR_HSU = tileDestroyedReason8;
            TileDestroyedReason[] tileDestroyedReasonArr = {tileDestroyedReason, tileDestroyedReason2, tileDestroyedReason3, tileDestroyedReason4, tileDestroyedReason5, tileDestroyedReason6, tileDestroyedReason7, tileDestroyedReason8};
            $VALUES = tileDestroyedReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tileDestroyedReasonArr);
        }

        public TileDestroyedReason(String str, int i, String str2) {
            this.readable = str2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TileDestroyedReason valueOf(String str) {
            return (TileDestroyedReason) Enum.valueOf(TileDestroyedReason.class, str);
        }

        public static TileDestroyedReason[] values() {
            return (TileDestroyedReason[]) $VALUES.clone();
        }

        public final String getReadable() {
            return this.readable;
        }
    }

    public QSPipelineLogger(LogBuffer logBuffer, LogBuffer logBuffer2, LogBuffer logBuffer3, LogBuffer logBuffer4) {
        this.tileListLogBuffer = logBuffer;
        this.tileAutoAddLogBuffer = logBuffer2;
        this.restoreLogBuffer = logBuffer3;
        this.upgraderLogBuffer = logBuffer4;
    }

    public final void logAutoAddTilesParsed(int i, Set<? extends TileSpec> set) {
        LogBuffer logBuffer = this.tileAutoAddLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(AUTO_ADD_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(set.toString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logAutoAddTilesRestoredReconciled(int i, Set<? extends TileSpec> set) {
        LogBuffer logBuffer = this.tileAutoAddLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(19);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(AUTO_ADD_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(set.toString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logCustomTileAddedRepositoryUpgradeError(CustomTileAddedUpgrade customTileAddedUpgrade, int i) {
        LogBuffer logBuffer = this.upgraderLogBuffer;
        LogLevel logLevel = LogLevel.ERROR;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CustomTileAddedRepositoryUpgrader", logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(CustomTileAddedUpgradeKt.describe(customTileAddedUpgrade));
        logBuffer.commit(logMessageObtain);
    }

    public final void logCustomTileAddedRepositoryUpgradeFinished(int i, int i2) {
        LogBuffer logBuffer = this.upgraderLogBuffer;
        LogLevel logLevel = LogLevel.INFO;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(15);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CustomTileAddedRepositoryUpgrader", logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i2);
        logMessageObtain.setInt2(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logCustomTileAddedRepositoryUpgradeList(List<? extends CustomTileAddedUpgrade> list) {
        LogBuffer logBuffer = this.upgraderLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CustomTileAddedRepositoryUpgrader", logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(CollectionsKt___CollectionsKt.joinToString$default(list, ",", null, null, new QSPipelineLogger$$ExternalSyntheticLambda0(4), 30));
        logBuffer.commit(logMessageObtain);
    }

    public final void logCustomTileAddedRepositoryUpgradeStarted(int i, int i2) {
        LogBuffer logBuffer = this.upgraderLogBuffer;
        LogLevel logLevel = LogLevel.INFO;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(13);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CustomTileAddedRepositoryUpgrader", logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i2);
        logMessageObtain.setInt2(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logInternetTileMigrationOnRestore(int i) {
        LogBuffer logBuffer = this.restoreLogBuffer;
        LogLevel logLevel = LogLevel.INFO;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(18);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(RESTORE_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(InternetTileMigration.getMigrationString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logInternetTileMigrationOnTileLoad(int i) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.INFO;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(20);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(InternetTileMigration.getMigrationString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logParsedTiles(List<? extends TileSpec> list, boolean z, int i) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(25);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(list.toString());
        logMessageObtain.setBool1(z);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logProcessTileChange(UserTileSpecRepository.ChangeAction changeAction, List<? extends TileSpec> list, int i) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(changeAction.toString());
        logMessageObtain.setStr2(list.toString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logRestoreProcessorApplied(String str, RestorePreprocessorStep restorePreprocessorStep) {
        LogBuffer logBuffer = this.restoreLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(RESTORE_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(restorePreprocessorStep.name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logSettingsRestored(RestoreData restoreData) {
        LogBuffer logBuffer = this.restoreLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(RESTORE_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(restoreData.getUserId());
        logMessageObtain.setStr1(restoreData.getRestoredTiles().toString());
        logMessageObtain.setStr2(restoreData.getRestoredAutoAddedTiles().toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logSettingsRestoredOnUserSetupComplete(int i) {
        LogBuffer logBuffer = this.restoreLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(17);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(RESTORE_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileAutoAdded(int i, TileSpec tileSpec, int i2, AutoAddSignal.AutoAddSize autoAddSize) {
        LogBuffer logBuffer = this.tileAutoAddLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(22);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(AUTO_ADD_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logMessageObtain.setStr1(tileSpec.toString());
        logMessageObtain.setStr2(autoAddSize.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileAutoRemoved(int i, TileSpec tileSpec) {
        LogBuffer logBuffer = this.tileAutoAddLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(24);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(AUTO_ADD_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(tileSpec.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileCreated(TileSpec tileSpec) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(23);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(tileSpec.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileDestroyed(TileSpec tileSpec, TileDestroyedReason tileDestroyedReason) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(26);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(tileSpec.toString());
        logMessageObtain.setStr2(tileDestroyedReason.getReadable());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileDestroyedIgnored(TileSpec tileSpec) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(tileSpec.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileMarked(int i, TileSpec tileSpec) {
        LogBuffer logBuffer = this.tileAutoAddLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(AUTO_ADD_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(tileSpec.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileNotFoundInFactory(TileSpec tileSpec) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(tileSpec.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileSpecRespoitoryCreatedForUser(int i) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(16);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(REPOSITORY_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileUnmarked(int i, TileSpec tileSpec) {
        LogBuffer logBuffer = this.tileAutoAddLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(21);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(AUTO_ADD_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(tileSpec.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileUserChanged(TileSpec tileSpec, int i) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(12);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(tileSpec.toString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTilesNotInstalled(Collection<? extends TileSpec> collection, int i) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(collection.toString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTilesRestoredAndReconciled(List<? extends TileSpec> list, List<? extends TileSpec> list2, int i) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(list.toString());
        logMessageObtain.setStr2(list2.toString());
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUsingRetailTiles() {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSPipelineLogger$$ExternalSyntheticLambda0 qSPipelineLogger$$ExternalSyntheticLambda0 = new QSPipelineLogger$$ExternalSyntheticLambda0(14);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TILE_LIST_TAG, logLevel, qSPipelineLogger$$ExternalSyntheticLambda0, null));
    }
}
