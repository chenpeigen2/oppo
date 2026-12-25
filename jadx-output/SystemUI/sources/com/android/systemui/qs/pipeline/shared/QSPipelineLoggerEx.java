package com.android.systemui.qs.pipeline.shared;

import android.content.ComponentName;
import android.util.Log;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.plugins.qs.TileSpecOperate;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.repository.TileSpecRepository;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSPipelineLoggerEx {
    private final LogBuffer restoreLogBuffer;
    private final LogBuffer tileAutoAddLogBuffer;
    private final LogBuffer tileListLogBuffer;

    public QSPipelineLoggerEx(LogBuffer logBuffer, LogBuffer logBuffer2, LogBuffer logBuffer3) {
        this.tileListLogBuffer = logBuffer;
        this.tileAutoAddLogBuffer = logBuffer2;
        this.restoreLogBuffer = logBuffer3;
    }

    public final void logAddTile(int i, TileSpec tileSpec, int i2, TileSpecRepository tileSpecRepository) {
        String str = "Add Tile " + tileSpec + " to position " + i2 + " for User(id=" + i + ") when repo is " + tileSpecRepository;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logModifyTiles(int i, List<? extends TileSpec> list, List<? extends TileSpecOperate> list2, TileSpecRepository tileSpecRepository) {
        String str = "Modify Tiles" + list + " with Operates" + list2 + " for User(id=" + i + ") when repo is " + tileSpecRepository;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logOnCreateTilesEnd(int i, List<? extends TileSpec> list, List<TileModel> list2) {
        StringBuilder sb = new StringBuilder("onCreateTiles: end process - resolvedSpecs=");
        sb.append(list);
        sb.append(" and newResolvedTiles=");
        sb.append(list2);
        sb.append(" for User(id=");
        String strM = SurfaceContainer$$ExternalSyntheticOutline0.m(i, ")", sb);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QSTileListLog-->".concat(strM));
        }
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.DEBUG, strM, (Throwable) null);
    }

    public final void logOnCreateTilesStart(int i, List<? extends TileSpec> list, Set<ComponentName> set, boolean z) {
        String str = "onCreateTiles: start process - newTileList=" + list + " and components=" + set + " for User(id=" + i + ", changed=" + z + ") ";
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QSTileListLog-->".concat(str));
        }
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.DEBUG, str, (Throwable) null);
    }

    public final void logPrependDefault(int i, TileSpecRepository tileSpecRepository) {
        String str = "Prepend Default for User(id=" + i + ") when repo is " + tileSpecRepository;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logQSHostUserChanged(int i, int i2) {
        String strM = MutableVectorKt$$ExternalSyntheticOutline0.m("the User of QSHost changed from User(id=", i, i2, ") to User(id=", ")");
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, strM, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.DEBUG, strM, (Throwable) null);
    }

    public final void logReconcileRestore(RestoreData restoreData, Set<? extends TileSpec> set) {
        String str = "Reconcile restore: restoreData=" + restoreData + ", currentAutoAdded=" + set;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.RESTORE_TAG, str, null, 8);
        this.restoreLogBuffer.log(QSPipelineLogger.RESTORE_TAG, LogLevel.DEBUG, str, (Throwable) null);
    }

    public final void logRemovePackage(int i, String str, TileSpecRepository tileSpecRepository) {
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "Remove package(", str, ") for User(id=", ") when repo is ");
        sbM4621m.append(tileSpecRepository);
        String string = sbM4621m.toString();
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, string, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, string, (Throwable) null);
    }

    public final void logRemoveTiles(int i, Collection<? extends TileSpec> collection, TileSpecRepository tileSpecRepository) {
        String str = "Remove Tiles" + collection + " for User(id=" + i + ") when repo is " + tileSpecRepository;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logResetToDefault(int i, TileSpecRepository tileSpecRepository) {
        String str = "Reset to Default for User(id=" + i + ") when repo is " + tileSpecRepository;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logSetTiles(int i, List<? extends TileSpec> list, TileSpecRepository tileSpecRepository) {
        String str = "Set Tiles" + list + " for User(id=" + i + ") when repo is " + tileSpecRepository;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logSettingsRestored(RestoreData restoreData) {
        String str = "Restored settings data: " + restoreData;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.RESTORE_TAG, str, null, 8);
        this.restoreLogBuffer.log(QSPipelineLogger.RESTORE_TAG, LogLevel.DEBUG, str, (Throwable) null);
    }

    public final void logUpdateStandardQSTileSpecRepo(TileSpecRepository tileSpecRepository) {
        String str = "Update StandardQS tile spec repo to " + tileSpecRepository;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logUpdateTileSpecRepo(TileSpecRepository tileSpecRepository) {
        String str = "Update tile spec repo to " + tileSpecRepository;
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logUsingPowerSaveTiles(int i, List<? extends TileSpec> list) {
        String str = "Using PowerSave tiles" + list + " fot User(id=" + i + ")";
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }

    public final void logUsingRealTiles(int i) {
        String strM = ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Using real tiles fot User(id=", ")");
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, strM, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, strM, (Throwable) null);
    }

    public final void logWellBeingAssistantTiles(int i, List<? extends TileSpec> list) {
        String str = "Using WellBeing tiles" + list + " fot User(id=" + i + ")";
        LogUtil.i$default(LogUtil.TAG_QS, QSPipelineLogger.TILE_LIST_TAG, str, null, 8);
        this.tileListLogBuffer.log(QSPipelineLogger.TILE_LIST_TAG, LogLevel.INFO, str, (Throwable) null);
    }
}
