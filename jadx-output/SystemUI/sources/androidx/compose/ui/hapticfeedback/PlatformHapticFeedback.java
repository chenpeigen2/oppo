package androidx.compose.ui.hapticfeedback;

import android.view.View;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.core.view.ViewCompat;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PlatformHapticFeedback implements HapticFeedback {
    private final View view;

    public PlatformHapticFeedback(View view) {
        this.view = view;
    }

    /* renamed from: performHapticFeedback-CdsT49E, reason: not valid java name */
    public final void m3365performHapticFeedbackCdsT49E(int i) {
        HapticFeedbackType.Companion companion = HapticFeedbackType.Companion;
        int i2 = i == companion.m3352getConfirm5zf0vsI() ? 16 : i == companion.m3353getContextClick5zf0vsI() ? 6 : i == companion.m3354getGestureEnd5zf0vsI() ? 13 : i == companion.m3355getGestureThresholdActivate5zf0vsI() ? 23 : i == companion.m3356getKeyboardTap5zf0vsI() ? 3 : i == companion.m3357getLongPress5zf0vsI() ? 0 : i == companion.m3358getReject5zf0vsI() ? 17 : i == companion.m3359getSegmentFrequentTick5zf0vsI() ? 27 : i == companion.m3360getSegmentTick5zf0vsI() ? 26 : i == companion.m3361getTextHandleMove5zf0vsI() ? 9 : i == companion.m3362getToggleOff5zf0vsI() ? 22 : i == companion.m3363getToggleOn5zf0vsI() ? 21 : i == companion.m3364getVirtualKey5zf0vsI() ? 1 : -1;
        View view = this.view;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (i2 == -1) {
            i2 = -1;
        }
        if (i2 == -1) {
            return;
        }
        view.performHapticFeedback(i2);
    }
}
