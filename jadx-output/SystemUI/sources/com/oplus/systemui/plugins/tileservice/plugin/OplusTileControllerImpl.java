package com.oplus.systemui.plugins.tileservice.plugin;

import android.content.ComponentName;
import android.content.Context;
import android.os.IBinder;
import android.service.quicksettings.Tile;
import android.util.Log;
import com.oplus.quicksettings.OplusBaseTileService;
import com.oplus.quicksettings.OplusTileManager;
import com.oplus.systemui.plugins.tileservice.plugin.OplusTileController;
import com.oplus.systemui.plugins.tileservice.plugin.TileStateController;
import com.oplus.systemui.plugins.tileservice.util.OplusTileXMLParser;
import com.oplus.systemui.plugins.tileservice.util.TileThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusTileControllerImpl implements OplusTileController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusTileControllerImpl";
    private final Context context;
    private final OplusBaseTileService service;
    private final TileStateController.TileStateChangeListener tileStateChangeListener;
    private final TileStateController tileStateController;
    private OplusTileController.ITileServicesWrapper wrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.tileservice.plugin.OplusTileControllerImpl$addTile$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ComponentName $componentName;
        public /* synthetic */ Context $userContext;
        public /* synthetic */ OplusTileControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.$userContext;
            if (context != null) {
                ComponentName componentName = this.$componentName;
                OplusTileControllerImpl oplusTileControllerImpl = this.this$0;
                TileStateController.OplusCustomTileServiceInfo oplusCustomTileServiceInfo = OplusTileXMLParser.Companion.getInstance().parse(componentName, context);
                if (oplusCustomTileServiceInfo != null) {
                    oplusTileControllerImpl.tileStateController.addInfo(componentName, oplusCustomTileServiceInfo);
                } else {
                    oplusTileControllerImpl.tileStateController.removeInfo(componentName);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.tileservice.plugin.OplusTileControllerImpl$removeTile$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC21951 implements Runnable {
        public /* synthetic */ ComponentName $componentName;
        public /* synthetic */ OplusTileControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.tileStateController.removeInfo(this.$componentName);
        }
    }

    public OplusTileControllerImpl(Context context) {
        this.context = context;
        OplusBaseTileService oplusBaseTileService = new OplusBaseTileService() { // from class: com.oplus.systemui.plugins.tileservice.plugin.OplusTileControllerImpl$service$1
            public Tile getOplusTile(ComponentName componentName) {
                OplusTileController.ITileServicesWrapper iTileServicesWrapper;
                if (componentName == null || (iTileServicesWrapper = this.this$0.wrapper) == null) {
                    return null;
                }
                return iTileServicesWrapper.getQsTile(componentName);
            }

            public void setDeathRecipientToken(IBinder iBinder, ComponentName componentName) {
                if (componentName != null) {
                    this.this$0.tileStateController.setDeathRecipientToken(iBinder, componentName);
                }
            }

            public void updateOplusTile(Tile tile, ComponentName componentName) {
                if (tile != null) {
                    OplusTileControllerImpl oplusTileControllerImpl = this.this$0;
                    if (componentName != null) {
                        oplusTileControllerImpl.getClass();
                        Log.d("OplusTileControllerImpl", "updateOplusTile: " + ("Tile(icon=" + tile.getIcon() + ", state=" + tile.getState() + ", label=" + ((Object) tile.getLabel()) + ", subTile=" + ((Object) tile.getSubtitle()) + ")") + ", componentName: " + componentName);
                        OplusTileController.ITileServicesWrapper iTileServicesWrapper = oplusTileControllerImpl.wrapper;
                        if (iTileServicesWrapper != null) {
                            iTileServicesWrapper.updateQsTile(componentName, tile);
                        }
                    }
                }
            }
        };
        this.service = oplusBaseTileService;
        OplusTileControllerImpl$tileStateChangeListener$1 oplusTileControllerImpl$tileStateChangeListener$1 = new OplusTileControllerImpl$tileStateChangeListener$1();
        oplusTileControllerImpl$tileStateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.tileStateChangeListener = oplusTileControllerImpl$tileStateChangeListener$1;
        Log.d(TAG, "init: context = " + context);
        TileStateController tileStateController = new TileStateController(context);
        tileStateController.setTileStateChangeListener(oplusTileControllerImpl$tileStateChangeListener$1);
        this.tileStateController = tileStateController;
        OplusTileManager.getInstance().registerOplusTileService(oplusBaseTileService);
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController
    public void addTile(ComponentName componentName, Context context) {
        Log.d(TAG, "addTile component:" + componentName);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$userContext = context;
        anonymousClass1.$componentName = componentName;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        TileThreadUtil.runOnWorkThread(anonymousClass1);
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController
    public boolean bindAppWhenListening(ComponentName componentName) {
        return this.tileStateController.bindAppWhenListening(componentName);
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController
    public void removeTile(ComponentName componentName) {
        Log.d(TAG, "removeTile component:" + componentName);
        RunnableC21951 runnableC21951 = new RunnableC21951();
        runnableC21951.this$0 = this;
        runnableC21951.$componentName = componentName;
        VarHandle.storeStoreFence();
        TileThreadUtil.runOnWorkThread(runnableC21951);
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController
    public void setListening(boolean z, ComponentName componentName, Context context) {
        this.tileStateController.setListening(z, componentName, context);
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController
    public void setWrapper(OplusTileController.ITileServicesWrapper iTileServicesWrapper) {
        this.wrapper = iTileServicesWrapper;
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController
    public boolean shouldDisableTile(ComponentName componentName) {
        return this.tileStateController.shouldDisableTile(componentName);
    }

    @Override // com.oplus.systemui.plugins.tileservice.plugin.OplusTileController
    public void updateCurrentStateIsNotDirty(ComponentName componentName) {
        this.tileStateController.updateCurrentStateIsNotDirty(componentName);
    }
}
