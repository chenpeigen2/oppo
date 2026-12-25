package com.oplus.systemui.notification.lockscreen.statemanager.touch;

import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ExtStateTouchHandlerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ExtStateTouchHandlerEx";
    private SwipeDirection lastTriggeredDirection;
    private Float lastY;
    public boolean needHandler;
    public float sameDirection;
    private Integer stateAtDown;
    private final ILockScreenExtStateController stateManager;
    private final IExtStateTouchSwipeAction swipeAction;
    private final String tag;
    private final ExtStateTouchHandlerType type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExtStateTouchHandlerType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExtStateTouchHandlerType[] $VALUES;
        public static final ExtStateTouchHandlerType CAPSULE;
        public static final ExtStateTouchHandlerType IMMERSIVE;
        public static final ExtStateTouchHandlerType STACK;
        private final String tag;

        static {
            ExtStateTouchHandlerType extStateTouchHandlerType = new ExtStateTouchHandlerType("STACK", 0, "stack");
            STACK = extStateTouchHandlerType;
            ExtStateTouchHandlerType extStateTouchHandlerType2 = new ExtStateTouchHandlerType("CAPSULE", 1, "capsule");
            CAPSULE = extStateTouchHandlerType2;
            ExtStateTouchHandlerType extStateTouchHandlerType3 = new ExtStateTouchHandlerType("IMMERSIVE", 2, "immerBg");
            IMMERSIVE = extStateTouchHandlerType3;
            ExtStateTouchHandlerType[] extStateTouchHandlerTypeArr = {extStateTouchHandlerType, extStateTouchHandlerType2, extStateTouchHandlerType3};
            $VALUES = extStateTouchHandlerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(extStateTouchHandlerTypeArr);
        }

        public ExtStateTouchHandlerType(String str, int i, String str2) {
            this.tag = str2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ExtStateTouchHandlerType valueOf(String str) {
            return (ExtStateTouchHandlerType) Enum.valueOf(ExtStateTouchHandlerType.class, str);
        }

        public static ExtStateTouchHandlerType[] values() {
            return (ExtStateTouchHandlerType[]) $VALUES.clone();
        }

        public final String getTag() {
            return this.tag;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SwipeDirection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwipeDirection[] $VALUES;
        public static final SwipeDirection DOWN;
        public static final SwipeDirection UP;

        static {
            SwipeDirection swipeDirection = new SwipeDirection("UP", 0);
            UP = swipeDirection;
            SwipeDirection swipeDirection2 = new SwipeDirection("DOWN", 1);
            DOWN = swipeDirection2;
            SwipeDirection[] swipeDirectionArr = {swipeDirection, swipeDirection2};
            $VALUES = swipeDirectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(swipeDirectionArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SwipeDirection valueOf(String str) {
            return (SwipeDirection) Enum.valueOf(SwipeDirection.class, str);
        }

        public static SwipeDirection[] values() {
            return (SwipeDirection[]) $VALUES.clone();
        }
    }

    public ExtStateTouchHandlerEx(ExtStateTouchHandlerType extStateTouchHandlerType, ILockScreenExtStateController iLockScreenExtStateController, IExtStateTouchSwipeAction iExtStateTouchSwipeAction) {
        this.type = extStateTouchHandlerType;
        this.stateManager = iLockScreenExtStateController;
        this.swipeAction = iExtStateTouchSwipeAction;
        this.tag = extStateTouchHandlerType.getTag();
    }

    private final int getCurrentState() {
        return ((ILockScreenExtStateController.ExtStateEvent) this.stateManager.getExtStateEvent().getValue()).getNewState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r0 != 3) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.statemanager.touch.ExtStateTouchHandlerEx.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void reset() {
        this.needHandler = false;
        this.sameDirection = 0.0f;
        this.lastY = null;
        this.stateAtDown = null;
        this.lastTriggeredDirection = null;
    }
}
