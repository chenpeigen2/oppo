package com.oplus.systemui.qs.external;

import android.content.ComponentName;
import android.content.Context;
import android.service.quicksettings.Tile;
import android.util.Log;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.external.TileServices;
import com.android.systemui.qs.tile.TileServicesEx;
import com.oplus.systemui.plugins.tileservice.plugin.OplusTileController;
import com.oplus.systemui.plugins.tileservice.plugin.OplusTileControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TileServicesWrapper extends TileServicesEx implements OplusTileController.ITileServicesWrapper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TileServicesWrapper";
    private final Context context;
    private final Lazy oplusTileController$delegate;
    private final ConcurrentHashMap<ComponentName, CustomTile> tileMap;
    private TileServices tileServices;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static OplusTileControllerImpl $r8$lambda$GHZYud08SevZ0jtYScWLxOLOXbY(TileServicesWrapper tileServicesWrapper) {
        OplusTileControllerImpl oplusTileControllerImpl = new OplusTileControllerImpl(tileServicesWrapper.context);
        oplusTileControllerImpl.setWrapper(tileServicesWrapper);
        return oplusTileControllerImpl;
    }

    public TileServicesWrapper(Context context) {
        this.context = context;
        TileServicesWrapper$$ExternalSyntheticLambda0 tileServicesWrapper$$ExternalSyntheticLambda0 = new TileServicesWrapper$$ExternalSyntheticLambda0();
        tileServicesWrapper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusTileController$delegate = LazyKt__LazyJVMKt.lazy(tileServicesWrapper$$ExternalSyntheticLambda0);
        this.tileMap = new ConcurrentHashMap<>();
    }

    private final OplusTileControllerImpl getOplusTileController() {
        return (OplusTileControllerImpl) this.oplusTileController$delegate.getValue();
    }

    @Override // com.android.systemui.qs.tile.TileServicesEx
    public boolean bindAppWhenListening(ComponentName componentName) {
        return getOplusTileController().bindAppWhenListening(componentName);
    }

    @Override // com.android.systemui.qs.tile.TileServicesEx
    public void create(TileServices tileServices) {
        this.tileServices = tileServices;
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController.ITileServicesWrapper
    public Tile getQsTile(ComponentName componentName) {
        TileServices tileServices;
        if (componentName == null || (tileServices = this.tileServices) == null) {
            return null;
        }
        return tileServices.getTile(componentName);
    }

    @Override // com.android.systemui.qs.tile.TileServicesEx
    public void onTileAddOrChange(ComponentName componentName) {
        if (this.tileMap.containsKey(componentName)) {
            OplusTileControllerImpl oplusTileController = getOplusTileController();
            CustomTile customTile = this.tileMap.get(componentName);
            oplusTileController.addTile(componentName, customTile != null ? customTile.getUserContext() : null);
        }
    }

    @Override // com.android.systemui.qs.tile.TileServicesEx
    public void onTileRemove(CustomTile customTile) {
        ComponentName component = customTile.getComponent();
        if (Intrinsics.areEqual(this.tileMap.get(component), customTile)) {
            this.tileMap.remove(component);
            getOplusTileController().removeTile(component);
        }
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController.ITileServicesWrapper
    public void refreshState(ComponentName componentName) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileServicesWrapper-->".concat("refreshState: " + componentName));
        }
        TileServices tileServices = this.tileServices;
        if (tileServices != null) {
            tileServices.refreshState(componentName);
        }
    }

    @Override // com.android.systemui.qs.tile.TileServicesEx
    public void setListening(boolean z, ComponentName componentName, Context context) {
        getOplusTileController().setListening(z, componentName, context);
    }

    @Override // com.android.systemui.qs.tile.TileServicesEx
    public boolean shouldDisableTile(ComponentName componentName) {
        return getOplusTileController().shouldDisableTile(componentName);
    }

    @Override // com.android.systemui.qs.tile.TileServicesEx
    public void updateCurrentStateIsNotDirty(ComponentName componentName) {
        getOplusTileController().updateCurrentStateIsNotDirty(componentName);
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController.ITileServicesWrapper
    public void updateQsTile(ComponentName componentName, Tile tile) {
        if (componentName == null || tile == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileServicesWrapper-->".concat("updateQsTile: " + componentName + ", state: " + tile.getState()));
        }
        TileServices tileServices = this.tileServices;
        if (tileServices != null) {
            tileServices.updateQsTile(componentName, tile);
        }
    }

    @Override // com.android.systemui.qs.tile.TileServicesEx
    public void onTileAddOrChange(CustomTile customTile) {
        ComponentName component = customTile.getComponent();
        this.tileMap.put(component, customTile);
        getOplusTileController().addTile(component, customTile.getUserContext());
    }
}
