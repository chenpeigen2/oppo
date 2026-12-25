package com.android.systemui.notetask;

import com.android.internal.logging.UiEventLogger;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NoteTaskEventLogger {
    private final UiEventLogger uiEventLogger;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class NoteTaskUiEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NoteTaskUiEvent[] $VALUES;
        public static final NoteTaskUiEvent NOTE_CLOSED_VIA_STYLUS_TAIL_BUTTON;
        public static final NoteTaskUiEvent NOTE_CLOSED_VIA_STYLUS_TAIL_BUTTON_LOCKED;
        public static final NoteTaskUiEvent NOTE_OPENED_VIA_ACTION_CORNER;
        public static final NoteTaskUiEvent NOTE_OPENED_VIA_KEYGUARD_QUICK_AFFORDANCE;
        public static final NoteTaskUiEvent NOTE_OPENED_VIA_SHORTCUT;
        public static final NoteTaskUiEvent NOTE_OPENED_VIA_STYLUS_TAIL_BUTTON;
        public static final NoteTaskUiEvent NOTE_OPENED_VIA_STYLUS_TAIL_BUTTON_LOCKED;
        private final int _id;

        static {
            NoteTaskUiEvent noteTaskUiEvent = new NoteTaskUiEvent("NOTE_OPENED_VIA_KEYGUARD_QUICK_AFFORDANCE", 0, 1294);
            NOTE_OPENED_VIA_KEYGUARD_QUICK_AFFORDANCE = noteTaskUiEvent;
            NoteTaskUiEvent noteTaskUiEvent2 = new NoteTaskUiEvent("NOTE_OPENED_VIA_STYLUS_TAIL_BUTTON", 1, 1295);
            NOTE_OPENED_VIA_STYLUS_TAIL_BUTTON = noteTaskUiEvent2;
            NoteTaskUiEvent noteTaskUiEvent3 = new NoteTaskUiEvent("NOTE_OPENED_VIA_STYLUS_TAIL_BUTTON_LOCKED", 2, 1296);
            NOTE_OPENED_VIA_STYLUS_TAIL_BUTTON_LOCKED = noteTaskUiEvent3;
            NoteTaskUiEvent noteTaskUiEvent4 = new NoteTaskUiEvent("NOTE_OPENED_VIA_SHORTCUT", 3, 1297);
            NOTE_OPENED_VIA_SHORTCUT = noteTaskUiEvent4;
            NoteTaskUiEvent noteTaskUiEvent5 = new NoteTaskUiEvent("NOTE_CLOSED_VIA_STYLUS_TAIL_BUTTON", 4, 1311);
            NOTE_CLOSED_VIA_STYLUS_TAIL_BUTTON = noteTaskUiEvent5;
            NoteTaskUiEvent noteTaskUiEvent6 = new NoteTaskUiEvent("NOTE_CLOSED_VIA_STYLUS_TAIL_BUTTON_LOCKED", 5, 1312);
            NOTE_CLOSED_VIA_STYLUS_TAIL_BUTTON_LOCKED = noteTaskUiEvent6;
            NoteTaskUiEvent noteTaskUiEvent7 = new NoteTaskUiEvent("NOTE_OPENED_VIA_ACTION_CORNER", 6, 2541);
            NOTE_OPENED_VIA_ACTION_CORNER = noteTaskUiEvent7;
            NoteTaskUiEvent[] noteTaskUiEventArr = {noteTaskUiEvent, noteTaskUiEvent2, noteTaskUiEvent3, noteTaskUiEvent4, noteTaskUiEvent5, noteTaskUiEvent6, noteTaskUiEvent7};
            $VALUES = noteTaskUiEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(noteTaskUiEventArr);
        }

        public NoteTaskUiEvent(String str, int i, int i2) {
            this._id = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static NoteTaskUiEvent valueOf(String str) {
            return (NoteTaskUiEvent) Enum.valueOf(NoteTaskUiEvent.class, str);
        }

        public static NoteTaskUiEvent[] values() {
            return (NoteTaskUiEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this._id;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteTaskEntryPoint.values().length];
            try {
                NoteTaskEntryPoint noteTaskEntryPoint = NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT;
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                NoteTaskEntryPoint noteTaskEntryPoint2 = NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                NoteTaskEntryPoint noteTaskEntryPoint3 = NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT;
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                NoteTaskEntryPoint noteTaskEntryPoint4 = NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT;
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                NoteTaskEntryPoint noteTaskEntryPoint5 = NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT;
                iArr[7] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                NoteTaskEntryPoint noteTaskEntryPoint6 = NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT;
                iArr[4] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                NoteTaskEntryPoint noteTaskEntryPoint7 = NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT;
                iArr[5] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                NoteTaskEntryPoint noteTaskEntryPoint8 = NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT;
                iArr[6] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NoteTaskEventLogger(UiEventLogger uiEventLogger) {
        this.uiEventLogger = uiEventLogger;
    }

    public final void logNoteTaskClosed(NoteTaskInfo noteTaskInfo) {
        NoteTaskEntryPoint entryPoint = noteTaskInfo.getEntryPoint();
        switch (entryPoint == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entryPoint.ordinal()]) {
            case -1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                break;
            case 0:
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                break;
            case 1:
                this.uiEventLogger.log(noteTaskInfo.isKeyguardLocked ? NoteTaskUiEvent.NOTE_CLOSED_VIA_STYLUS_TAIL_BUTTON_LOCKED : NoteTaskUiEvent.NOTE_CLOSED_VIA_STYLUS_TAIL_BUTTON, noteTaskInfo.getUid(), noteTaskInfo.getPackageName());
                break;
        }
    }

    public final void logNoteTaskOpened(NoteTaskInfo noteTaskInfo) {
        NoteTaskUiEvent noteTaskUiEvent;
        NoteTaskEntryPoint entryPoint = noteTaskInfo.getEntryPoint();
        switch (entryPoint == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entryPoint.ordinal()]) {
            case -1:
            case 6:
            case 7:
            case 8:
                return;
            case 0:
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            case 1:
                if (!noteTaskInfo.isKeyguardLocked) {
                    noteTaskUiEvent = NoteTaskUiEvent.NOTE_OPENED_VIA_STYLUS_TAIL_BUTTON;
                    break;
                } else {
                    noteTaskUiEvent = NoteTaskUiEvent.NOTE_OPENED_VIA_STYLUS_TAIL_BUTTON_LOCKED;
                    break;
                }
            case 2:
            case 3:
                noteTaskUiEvent = NoteTaskUiEvent.NOTE_OPENED_VIA_SHORTCUT;
                break;
            case 4:
                noteTaskUiEvent = NoteTaskUiEvent.NOTE_OPENED_VIA_KEYGUARD_QUICK_AFFORDANCE;
                break;
            case 5:
                noteTaskUiEvent = NoteTaskUiEvent.NOTE_OPENED_VIA_ACTION_CORNER;
                break;
        }
        this.uiEventLogger.log(noteTaskUiEvent, noteTaskInfo.getUid(), noteTaskInfo.getPackageName());
    }
}
