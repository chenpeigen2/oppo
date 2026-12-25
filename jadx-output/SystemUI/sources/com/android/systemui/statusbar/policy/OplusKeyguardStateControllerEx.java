package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.os.SystemProperties;
import com.android.systemui.R;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusKeyguardStateControllerEx {
    public static final Companion Companion = new Companion();
    private final Context context;
    public boolean isUnlockAnimationRunning;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        default void onKeyguardFpSuppressStateChanged(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKeyguardStateControllerEx(Context context) {
        this.context = context;
    }

    public void addCallback(Callback callback) {
    }

    public void clearKeyguardFpSuppressionFlags(int i) {
    }

    public void dump(PrintWriter printWriter) {
    }

    public boolean isBlockAlphaFlag() {
        return false;
    }

    public boolean isDeviceInteractive() {
        return true;
    }

    public boolean isKeyguardFpSuppressed() {
        return false;
    }

    public boolean isKeyguardScreenRotationAllowed() {
        return SystemProperties.getBoolean("lockscreen.rot_override", false) || this.context.getResources().getBoolean(R.bool.config_enableLockScreenRotation);
    }

    public boolean isUnOccludeAnimation() {
        return false;
    }

    public boolean isUnlockAnimationRunning() {
        return this.isUnlockAnimationRunning;
    }

    public void notifyKeyguardUnOccludeAnimation(boolean z) {
    }

    public void removeCallback(Callback callback) {
    }

    public void setBlockAlphaFlag(boolean z) {
    }

    public void setKeyguardFpSuppressionFlags(int i) {
    }

    public void setUnlockAnimationRunning(boolean z) {
        this.isUnlockAnimationRunning = z;
    }
}
