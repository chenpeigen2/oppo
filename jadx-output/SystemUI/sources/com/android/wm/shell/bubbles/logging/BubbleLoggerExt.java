package com.android.wm.shell.bubbles.logging;

import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleLoggerExt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntryPoint.values().length];
            try {
                iArr[EntryPoint.TASKBAR_ICON_MENU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntryPoint.LAUNCHER_ICON_MENU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntryPoint.ALL_APPS_ICON_MENU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntryPoint.HOTSEAT_ICON_MENU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntryPoint.TASKBAR_ICON_DRAG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntryPoint.ALL_APPS_ICON_DRAG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EntryPoint.NOTIFICATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EntryPoint.NOTIFICATION_BUBBLE_BUTTON.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final BubbleLogger.Event toBubbleBarUiEvent(EntryPoint entryPoint) {
        switch (WhenMappings.$EnumSwitchMapping$0[entryPoint.ordinal()]) {
            case 1:
                return BubbleLogger.Event.BUBBLE_BAR_CREATED_FROM_TASKBAR_ICON_MENU;
            case 2:
                return BubbleLogger.Event.BUBBLE_BAR_CREATED_FROM_LAUNCHER_ICON_MENU;
            case 3:
                return BubbleLogger.Event.BUBBLE_BAR_CREATED_FROM_ALL_APPS_ICON_MENU;
            case 4:
                return BubbleLogger.Event.BUBBLE_BAR_CREATED_FROM_HOTSEAT_ICON_MENU;
            case 5:
                return BubbleLogger.Event.BUBBLE_BAR_CREATED_FROM_TASKBAR_ICON_DRAG;
            case 6:
                return BubbleLogger.Event.BUBBLE_BAR_CREATED_FROM_ALL_APPS_ICON_DRAG;
            case 7:
                return BubbleLogger.Event.BUBBLE_BAR_CREATED_FROM_NOTIF;
            case 8:
                return BubbleLogger.Event.BUBBLE_BAR_CREATED_FROM_NOTIF_BUBBLE_BUTTON;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    public static final BubbleLogger.Event toFloatingBubblesUiEvent(EntryPoint entryPoint) {
        switch (WhenMappings.$EnumSwitchMapping$0[entryPoint.ordinal()]) {
            case 1:
            case 5:
            case 6:
                return null;
            case 2:
                return BubbleLogger.Event.BUBBLE_CREATED_FROM_LAUNCHER_ICON_MENU;
            case 3:
                return BubbleLogger.Event.BUBBLE_CREATED_FROM_ALL_APPS_ICON_MENU;
            case 4:
                return BubbleLogger.Event.BUBBLE_CREATED_FROM_HOTSEAT_ICON_MENU;
            case 7:
                return BubbleLogger.Event.BUBBLE_CREATED_FROM_NOTIF;
            case 8:
                return BubbleLogger.Event.BUBBLE_CREATED_FROM_NOTIF_BUBBLE_BUTTON;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }
}
