package com.android.systemui.media.taptotransfer.sender;

import android.content.Context;
import android.media.MediaRoute2Info;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IUndoMediaTransferCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.shared.model.TintedIcon;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.taptotransfer.common.IconInfo;
import com.android.systemui.media.taptotransfer.common.MediaTttUtils;
import com.android.systemui.media.taptotransfer.sender.ChipStateSender;
import com.android.systemui.media.taptotransfer.sender.SenderEndItem;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.ViewPriority;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import com.android.systemui.temporarydisplay.chipbar.ChipbarEndItem;
import com.android.systemui.temporarydisplay.chipbar.ChipbarInfo;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaTttSenderCoordinator implements CoreStartable {
    private final ChipbarCoordinator chipbarCoordinator;
    private final CommandQueue commandQueue;
    private final MediaTttSenderCoordinator$commandQueueCallbacks$1 commandQueueCallbacks;
    private final Context context;
    public final int defaultTimeout;
    private final TemporaryViewDisplayController.Listener displayListener;
    private final DumpManager dumpManager;
    private final MediaTttSenderLogger logger;
    private Map<String, Pair<InstanceId, ChipStateSender>> stateMap = new LinkedHashMap();
    private final MediaTttSenderUiEventLogger uiEventLogger;

    public MediaTttSenderCoordinator(ChipbarCoordinator chipbarCoordinator, CommandQueue commandQueue, Context context, DumpManager dumpManager, MediaTttSenderLogger mediaTttSenderLogger, MediaTttSenderUiEventLogger mediaTttSenderUiEventLogger) {
        this.chipbarCoordinator = chipbarCoordinator;
        this.commandQueue = commandQueue;
        this.context = context;
        this.dumpManager = dumpManager;
        this.logger = mediaTttSenderLogger;
        this.uiEventLogger = mediaTttSenderUiEventLogger;
        this.defaultTimeout = context.getResources().getInteger(R.integer.heads_up_notification_decay);
        MediaTttSenderCoordinator$commandQueueCallbacks$1 mediaTttSenderCoordinator$commandQueueCallbacks$1 = new MediaTttSenderCoordinator$commandQueueCallbacks$1();
        mediaTttSenderCoordinator$commandQueueCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallbacks = mediaTttSenderCoordinator$commandQueueCallbacks$1;
        MediaTttSenderCoordinator$displayListener$1 mediaTttSenderCoordinator$displayListener$1 = new MediaTttSenderCoordinator$displayListener$1();
        mediaTttSenderCoordinator$displayListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayListener = mediaTttSenderCoordinator$displayListener$1;
    }

    public static final void access$updateMediaTapToTransferSenderDisplay(MediaTttSenderCoordinator mediaTttSenderCoordinator, int i, MediaRoute2Info mediaRoute2Info, IUndoMediaTransferCallback iUndoMediaTransferCallback) throws Throwable {
        String strName;
        InstanceId newInstanceId;
        MediaRoute2Info mediaRoute2Info2;
        String strName2;
        ChipStateSender.Companion companion = ChipStateSender.Companion;
        ChipStateSender senderStateFromId = companion.getSenderStateFromId(i);
        if (senderStateFromId == null || (strName = senderStateFromId.name()) == null) {
            strName = "Invalid";
        }
        mediaTttSenderCoordinator.logger.logStateChange(strName, mediaRoute2Info.getId(), mediaRoute2Info.getClientPackageName());
        if (senderStateFromId == null) {
            mediaTttSenderCoordinator.logger.logStateChangeError(i);
            return;
        }
        Pair<InstanceId, ChipStateSender> pair = mediaTttSenderCoordinator.stateMap.get(mediaRoute2Info.getId());
        ChipbarEndItem button = null;
        ChipStateSender second = pair != null ? pair.getSecond() : null;
        Pair<InstanceId, ChipStateSender> pair2 = mediaTttSenderCoordinator.stateMap.get(mediaRoute2Info.getId());
        if (pair2 == null || (newInstanceId = pair2.getFirst()) == null) {
            newInstanceId = mediaTttSenderCoordinator.chipbarCoordinator.getTempViewUiEventLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getNewInstanceId();
        }
        String str = "FAR_FROM_RECEIVER";
        if (!companion.isValidStateTransition(second, senderStateFromId)) {
            MediaTttSenderLogger mediaTttSenderLogger = mediaTttSenderCoordinator.logger;
            if (second != null && (strName2 = second.name()) != null) {
                str = strName2;
            }
            mediaTttSenderLogger.logInvalidStateTransitionError(str, senderStateFromId.name());
            return;
        }
        mediaTttSenderCoordinator.uiEventLogger.logSenderStateChange(senderStateFromId, newInstanceId);
        if (senderStateFromId == ChipStateSender.FAR_FROM_RECEIVER) {
            if (second == null) {
                return;
            }
            if (second.getTransferStatus() != TransferStatus.IN_PROGRESS && second.getTransferStatus() != TransferStatus.SUCCEEDED) {
                mediaTttSenderCoordinator.removeIdFromStore(mediaRoute2Info.getId(), "FAR_FROM_RECEIVER");
                mediaTttSenderCoordinator.chipbarCoordinator.removeView(mediaRoute2Info.getId(), "FAR_FROM_RECEIVER");
                return;
            }
            mediaTttSenderCoordinator.logger.logRemovalBypass("FAR_FROM_RECEIVER", "transferStatus=" + second.getTransferStatus().name());
            return;
        }
        mediaTttSenderCoordinator.stateMap.put(mediaRoute2Info.getId(), new Pair<>(newInstanceId, senderStateFromId));
        mediaTttSenderCoordinator.logger.logStateMap(mediaTttSenderCoordinator.stateMap);
        mediaTttSenderCoordinator.chipbarCoordinator.registerListener(mediaTttSenderCoordinator.displayListener);
        ChipbarCoordinator chipbarCoordinator = mediaTttSenderCoordinator.chipbarCoordinator;
        Context context = mediaTttSenderCoordinator.context;
        MediaTttSenderLogger mediaTttSenderLogger2 = mediaTttSenderCoordinator.logger;
        int i2 = mediaTttSenderCoordinator.defaultTimeout;
        String clientPackageName = mediaRoute2Info.getClientPackageName();
        String string = StringsKt__StringsKt.isBlank(mediaRoute2Info.getName()) ? context.getString(R.string.media_ttt_default_device_type) : mediaRoute2Info.getName().toString();
        string.getClass();
        MediaTttUtils.Companion companion2 = MediaTttUtils.Companion;
        MediaTttSenderCoordinator$$ExternalSyntheticLambda0 mediaTttSenderCoordinator$$ExternalSyntheticLambda0 = new MediaTttSenderCoordinator$$ExternalSyntheticLambda0();
        mediaTttSenderCoordinator$$ExternalSyntheticLambda0.f$0 = clientPackageName;
        mediaTttSenderCoordinator$$ExternalSyntheticLambda0.f$1 = mediaTttSenderLogger2;
        VarHandle.storeStoreFence();
        IconInfo iconInfoFromPackageName = companion2.getIconInfoFromPackageName(context, clientPackageName, false, mediaTttSenderCoordinator$$ExternalSyntheticLambda0);
        int iOrdinal = senderStateFromId.getTimeoutLength().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            i2 *= 2;
        }
        int i3 = i2;
        TintedIcon tintedIcon = iconInfoFromPackageName.toTintedIcon();
        Text chipTextString = senderStateFromId.getChipTextString(context, string);
        SenderEndItem endItem = senderStateFromId.getEndItem();
        if (endItem != null) {
            if (endItem instanceof SenderEndItem.Loading) {
                button = ChipbarEndItem.Loading.INSTANCE;
            } else if (endItem instanceof SenderEndItem.Error) {
                button = ChipbarEndItem.Error.INSTANCE;
            } else {
                if (!(endItem instanceof SenderEndItem.UndoButton)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                if (iUndoMediaTransferCallback != null) {
                    UiEventLogger.UiEventEnum uiEventOnClick = ((SenderEndItem.UndoButton) senderStateFromId.getEndItem()).getUiEventOnClick();
                    int newState = ((SenderEndItem.UndoButton) senderStateFromId.getEndItem()).getNewState();
                    MediaTttSenderCoordinator$getUndoButton$onClickListener$1 mediaTttSenderCoordinator$getUndoButton$onClickListener$1 = new MediaTttSenderCoordinator$getUndoButton$onClickListener$1();
                    mediaTttSenderCoordinator$getUndoButton$onClickListener$1.this$0 = mediaTttSenderCoordinator;
                    mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$uiEvent = uiEventOnClick;
                    mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$instanceId = newInstanceId;
                    mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$undoCallback = iUndoMediaTransferCallback;
                    mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$newState = newState;
                    mediaRoute2Info2 = mediaRoute2Info;
                    mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$routeInfo = mediaRoute2Info2;
                    VarHandle.storeStoreFence();
                    button = new ChipbarEndItem.Button(new Text.Resource(R.string.media_transfer_undo), mediaTttSenderCoordinator$getUndoButton$onClickListener$1);
                }
            }
            mediaRoute2Info2 = mediaRoute2Info;
        } else {
            mediaRoute2Info2 = mediaRoute2Info;
        }
        chipbarCoordinator.displayView(new ChipbarInfo(tintedIcon, chipTextString, button, senderStateFromId.getTransferStatus().getVibrationEffect(), true, MediaTttUtils.WINDOW_TITLE_SENDER, MediaTttUtils.WAKE_REASON_SENDER, i3, mediaRoute2Info2.getId(), ViewPriority.NORMAL, newInstanceId));
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Current sender states:");
        printWriter.println(this.stateMap.toString());
    }

    public final void removeIdFromStore(String str, String str2) {
        this.logger.logStateMapRemoval(str, str2);
        this.stateMap.remove(str);
        this.logger.logStateMap(this.stateMap);
        if (this.stateMap.isEmpty()) {
            this.chipbarCoordinator.unregisterListener(this.displayListener);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallbacks);
        this.dumpManager.registerNormalDumpable(this);
    }
}
