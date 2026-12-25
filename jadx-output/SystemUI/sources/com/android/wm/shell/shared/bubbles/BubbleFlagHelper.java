package com.android.wm.shell.shared.bubbles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BubbleFlagHelper {
    private BubbleFlagHelper() {
    }

    public static boolean enableBubbleAnything() {
        return false;
    }

    public static boolean enableBubbleToFullscreen() {
        return enableBubbleAnything();
    }

    public static boolean enableCreateAnyBubble() {
        enableBubbleAnything();
        return true;
    }

    public static boolean enableRootTaskForBubble() {
        return true;
    }

    public static boolean isBubbleTransitionPlannerEnabled() {
        enableCreateAnyBubble();
        return false;
    }
}
