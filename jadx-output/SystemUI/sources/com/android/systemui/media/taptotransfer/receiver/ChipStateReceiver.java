package com.android.systemui.media.taptotransfer.receiver;

import android.util.Log;
import com.android.internal.logging.UiEventLogger;
import java.util.NoSuchElementException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChipStateReceiver {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChipStateReceiver[] $VALUES;
    public static final ChipStateReceiver CLOSE_TO_SENDER;
    public static final Companion Companion;
    private final int stateInt;
    private final UiEventLogger.UiEventEnum uiEvent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ChipStateReceiver getReceiverStateFromId(int i) {
            try {
                for (ChipStateReceiver chipStateReceiver : ChipStateReceiver.values()) {
                    if (chipStateReceiver.getStateInt() == i) {
                        return chipStateReceiver;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            } catch (NoSuchElementException e) {
                Log.e("ChipStateReceiver", "Could not find requested state " + i, e);
                return null;
            }
        }

        public final int getReceiverStateIdFromName(String str) {
            return ChipStateReceiver.valueOf(str).getStateInt();
        }
    }

    static {
        ChipStateReceiver chipStateReceiver = new ChipStateReceiver("CLOSE_TO_SENDER", 0, 0, MediaTttReceiverUiEvents.MEDIA_TTT_RECEIVER_CLOSE_TO_SENDER);
        CLOSE_TO_SENDER = chipStateReceiver;
        ChipStateReceiver[] chipStateReceiverArr = {chipStateReceiver, new ChipStateReceiver("FAR_FROM_SENDER", 1, 1, MediaTttReceiverUiEvents.MEDIA_TTT_RECEIVER_FAR_FROM_SENDER), new ChipStateReceiver("TRANSFER_TO_RECEIVER_SUCCEEDED", 2, 2, MediaTttReceiverUiEvents.MEDIA_TTT_RECEIVER_TRANSFER_TO_RECEIVER_SUCCEEDED), new ChipStateReceiver("TRANSFER_TO_RECEIVER_FAILED", 3, 3, MediaTttReceiverUiEvents.MEDIA_TTT_RECEIVER_TRANSFER_TO_RECEIVER_FAILED)};
        $VALUES = chipStateReceiverArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chipStateReceiverArr);
        Companion = new Companion();
    }

    public ChipStateReceiver(String str, int i, int i2, MediaTttReceiverUiEvents mediaTttReceiverUiEvents) {
        this.stateInt = i2;
        this.uiEvent = mediaTttReceiverUiEvents;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ChipStateReceiver valueOf(String str) {
        return (ChipStateReceiver) Enum.valueOf(ChipStateReceiver.class, str);
    }

    public static ChipStateReceiver[] values() {
        return (ChipStateReceiver[]) $VALUES.clone();
    }

    public final int getStateInt() {
        return this.stateInt;
    }

    public final UiEventLogger.UiEventEnum getUiEvent() {
        return this.uiEvent;
    }
}
