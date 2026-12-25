package com.android.systemui.qs.external;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.util.Log;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tile.OplusTileServiceRequestControllerEx;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.oplus.transition.ShellContinuousTransitionController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TileServiceRequestController {
    public static final Companion Companion = new Companion();
    private final CommandQueue commandQueue;
    private final TileServiceRequestController$commandQueueCallback$1 commandQueueCallback;
    private final CommandRegistry commandRegistry;
    private Function1 dialogCanceller;
    private final TileRequestDialogEventLogger eventLogger;
    private final IconTilesInteractor iconTilesInteractor;
    private final QSHost qsHost;
    private final TileRequestDialogDelegate.Factory tileRequestDialogComposeDelegateFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private final CommandQueue commandQueue;
        private final CommandRegistry commandRegistry;
        private final IconTilesInteractor iconTilesInteractor;
        private final TileRequestDialogDelegate.Factory tileRequestDialogComposeDelegateFactory;

        public Builder(IconTilesInteractor iconTilesInteractor, CommandQueue commandQueue, CommandRegistry commandRegistry, TileRequestDialogDelegate.Factory factory) {
            this.iconTilesInteractor = iconTilesInteractor;
            this.commandQueue = commandQueue;
            this.commandRegistry = commandRegistry;
            this.tileRequestDialogComposeDelegateFactory = factory;
        }

        public final TileServiceRequestController create(QSHost qSHost) {
            return new TileServiceRequestController(qSHost, this.iconTilesInteractor, this.commandQueue, this.commandRegistry, new TileRequestDialogEventLogger(new UiEventLoggerImpl(), new InstanceIdSequence(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE)), this.tileRequestDialogComposeDelegateFactory);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SingleShotConsumer implements Consumer {
        private final Consumer<Object> consumer;
        private final AtomicBoolean dispatched = new AtomicBoolean(false);

        public SingleShotConsumer(Consumer<Object> consumer) {
            this.consumer = consumer;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            if (this.dispatched.compareAndSet(false, true)) {
                this.consumer.accept(obj);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface TileRequestResponse {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NegativeTileRequestResponse implements TileRequestResponse {
            public final int result;

            public NegativeTileRequestResponse(int i) {
                this.result = i;
            }

            public final NegativeTileRequestResponse copy(int i) {
                return new NegativeTileRequestResponse(i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof NegativeTileRequestResponse) && this.result == ((NegativeTileRequestResponse) obj).result;
            }

            @Override // com.android.systemui.qs.external.TileServiceRequestController.TileRequestResponse
            public int getResult() {
                return this.result;
            }

            public final int hashCode() {
                return Integer.hashCode(this.result);
            }

            public String toString() {
                return ActionsConstraints$$ExternalSyntheticOutline0.m(this.result, "NegativeTileRequestResponse(result=", ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PositiveTileRequestResponse implements TileRequestResponse {
            public final boolean asLarge;

            public PositiveTileRequestResponse(boolean z) {
                this.asLarge = z;
            }

            public final PositiveTileRequestResponse copy(boolean z) {
                return new PositiveTileRequestResponse(z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof PositiveTileRequestResponse) && this.asLarge == ((PositiveTileRequestResponse) obj).asLarge;
            }

            public final boolean getAsLarge() {
                return this.asLarge;
            }

            @Override // com.android.systemui.qs.external.TileServiceRequestController.TileRequestResponse
            public int getResult() {
                return 2;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.asLarge);
            }

            public String toString() {
                return OplusLockIconView$$ExternalSyntheticOutline0.m("PositiveTileRequestResponse(asLarge=", ")", this.asLarge);
            }
        }

        int getResult();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class TileServiceRequestCommand implements Command {
        public /* synthetic */ TileServiceRequestController this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(list.get(0));
            if (componentNameUnflattenFromString != null) {
                this.this$0.requestTileAdd(0, componentNameUnflattenFromString, list.get(1), list.get(2), null, TileServiceRequestController$TileServiceRequestCommand$execute$1.INSTANCE);
                return;
            }
            Log.w("TileServiceRequestController", "Malformed componentName " + ((Object) list.get(0)));
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            printWriter.println("Usage: adb shell cmd statusbar tile-service-add <componentName> <appName> <label>");
        }
    }

    public static Unit $r8$lambda$ZDcV1NneKR5itvbwoHurBmWkSZk(String str, Dialog dialog, TileServiceRequestController tileServiceRequestController, String str2) {
        if (Intrinsics.areEqual(str, str2)) {
            dialog.cancel();
        }
        tileServiceRequestController.dialogCanceller = null;
        return Unit.INSTANCE;
    }

    public static SystemUIDialog $r8$lambda$i5rbAzKSIPsd5sLQD5HehiitnCc(TileServiceRequestController tileServiceRequestController, TileData tileData, SingleShotConsumer singleShotConsumer) {
        TileServiceRequestController$createComposeDialog$dialogClickListener$1 tileServiceRequestController$createComposeDialog$dialogClickListener$1 = new TileServiceRequestController$createComposeDialog$dialogClickListener$1();
        tileServiceRequestController$createComposeDialog$dialogClickListener$1.$responseHandler = singleShotConsumer;
        VarHandle.storeStoreFence();
        SystemUIDialog systemUIDialogCreateDialog = tileServiceRequestController.tileRequestDialogComposeDelegateFactory.create(tileData, tileServiceRequestController$createComposeDialog$dialogClickListener$1).createDialog();
        systemUIDialogCreateDialog.setShowForAllUsers(true);
        systemUIDialogCreateDialog.setCanceledOnTouchOutside(true);
        TileServiceRequestController$createComposeDialog$1$1 tileServiceRequestController$createComposeDialog$1$1 = new TileServiceRequestController$createComposeDialog$1$1();
        tileServiceRequestController$createComposeDialog$1$1.$responseHandler = singleShotConsumer;
        VarHandle.storeStoreFence();
        systemUIDialogCreateDialog.setOnCancelListener(tileServiceRequestController$createComposeDialog$1$1);
        TileServiceRequestController$createComposeDialog$1$2 tileServiceRequestController$createComposeDialog$1$2 = new TileServiceRequestController$createComposeDialog$1$2();
        tileServiceRequestController$createComposeDialog$1$2.$responseHandler = singleShotConsumer;
        VarHandle.storeStoreFence();
        systemUIDialogCreateDialog.setOnDismissListener(tileServiceRequestController$createComposeDialog$1$2);
        return systemUIDialogCreateDialog;
    }

    public TileServiceRequestController(QSHost qSHost, IconTilesInteractor iconTilesInteractor, CommandQueue commandQueue, CommandRegistry commandRegistry, TileRequestDialogEventLogger tileRequestDialogEventLogger, TileRequestDialogDelegate.Factory factory) {
        this.qsHost = qSHost;
        this.iconTilesInteractor = iconTilesInteractor;
        this.commandQueue = commandQueue;
        this.commandRegistry = commandRegistry;
        this.eventLogger = tileRequestDialogEventLogger;
        this.tileRequestDialogComposeDelegateFactory = factory;
        TileServiceRequestController$commandQueueCallback$1 tileServiceRequestController$commandQueueCallback$1 = new TileServiceRequestController$commandQueueCallback$1();
        tileServiceRequestController$commandQueueCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallback = tileServiceRequestController$commandQueueCallback$1;
    }

    public static final void access$addTile(TileServiceRequestController tileServiceRequestController, ComponentName componentName, boolean z) {
        if (z) {
            tileServiceRequestController.iconTilesInteractor.addLargeTile(TileSpec.Companion.create(componentName));
        }
        tileServiceRequestController.qsHost.addTile(componentName, true);
    }

    public final void init() {
        CommandRegistry commandRegistry = this.commandRegistry;
        TileServiceRequestController$$ExternalSyntheticLambda0 tileServiceRequestController$$ExternalSyntheticLambda0 = new TileServiceRequestController$$ExternalSyntheticLambda0();
        tileServiceRequestController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("tile-service-add", tileServiceRequestController$$ExternalSyntheticLambda0);
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallback);
    }

    public final Dialog requestTileAdd(int i, ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, Consumer<Integer> consumer) {
        InstanceId instanceIdNewInstanceId = this.eventLogger.newInstanceId();
        String packageName = componentName.getPackageName();
        if (this.qsHost.indexOf(CustomTile.toSpec(componentName)) != -1) {
            consumer.accept(1);
            this.eventLogger.logTileAlreadyAdded(packageName, instanceIdNewInstanceId);
            return null;
        }
        TileServiceRequestController$requestTileAdd$dialogResponse$1 tileServiceRequestController$requestTileAdd$dialogResponse$1 = new TileServiceRequestController$requestTileAdd$dialogResponse$1();
        tileServiceRequestController$requestTileAdd$dialogResponse$1.this$0 = this;
        tileServiceRequestController$requestTileAdd$dialogResponse$1.$componentName = componentName;
        tileServiceRequestController$requestTileAdd$dialogResponse$1.$packageName = packageName;
        tileServiceRequestController$requestTileAdd$dialogResponse$1.$instanceId = instanceIdNewInstanceId;
        tileServiceRequestController$requestTileAdd$dialogResponse$1.$callback = consumer;
        VarHandle.storeStoreFence();
        SingleShotConsumer singleShotConsumer = new SingleShotConsumer(tileServiceRequestController$requestTileAdd$dialogResponse$1);
        TileData tileData = new TileData(i, charSequence, charSequence2, icon, componentName.getPackageName());
        OplusTileServiceRequestControllerEx tileServiceRequestControllerEx = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getTileServiceRequestControllerEx();
        Context applicationContext = this.qsHost.getContext().getApplicationContext();
        TileServiceRequestController$$ExternalSyntheticLambda1 tileServiceRequestController$$ExternalSyntheticLambda1 = new TileServiceRequestController$$ExternalSyntheticLambda1();
        tileServiceRequestController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Dialog dialogCreateTileRequestDialog = tileServiceRequestControllerEx.createTileRequestDialog(applicationContext, tileData, singleShotConsumer, tileServiceRequestController$$ExternalSyntheticLambda1);
        TileServiceRequestController$$ExternalSyntheticLambda2 tileServiceRequestController$$ExternalSyntheticLambda2 = new TileServiceRequestController$$ExternalSyntheticLambda2();
        tileServiceRequestController$$ExternalSyntheticLambda2.f$0 = packageName;
        tileServiceRequestController$$ExternalSyntheticLambda2.f$1 = dialogCreateTileRequestDialog;
        tileServiceRequestController$$ExternalSyntheticLambda2.f$2 = this;
        VarHandle.storeStoreFence();
        this.dialogCanceller = tileServiceRequestController$$ExternalSyntheticLambda2;
        dialogCreateTileRequestDialog.show();
        this.eventLogger.logDialogShown(packageName, instanceIdNewInstanceId);
        return dialogCreateTileRequestDialog;
    }
}
