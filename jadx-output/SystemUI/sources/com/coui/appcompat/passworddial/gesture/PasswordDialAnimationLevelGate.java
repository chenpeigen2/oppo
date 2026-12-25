package com.coui.appcompat.passworddial.gesture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PasswordDialAnimationLevelGate {
    public static final PasswordDialAnimationLevelGate INSTANCE = new PasswordDialAnimationLevelGate();
    public static boolean touchSwipeChainEnabled;

    public final boolean getTouchSwipeChainEnabled$coui_support_passworddial_release() {
        return touchSwipeChainEnabled;
    }

    public final void setTouchSwipeChainEnabled$coui_support_passworddial_release(boolean z) {
        touchSwipeChainEnabled = z;
    }
}
