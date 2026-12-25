package androidx.transition;

import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransitionValues {
    public final View view;
    public final Map values = new HashMap();
    public final ArrayList mTargetedTransitions = new ArrayList();

    public TransitionValues(View view) {
        this.view = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        return this.view == transitionValues.view && this.values.equals(transitionValues.values);
    }

    public final int hashCode() {
        return this.values.hashCode() + (this.view.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbM16m.append(this.view);
        sbM16m.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
        String strConcat = sbM16m.toString().concat("    values:");
        for (String str : this.values.keySet()) {
            strConcat = strConcat + "    " + str + IssueRecordingState.TAG_TITLE_DELIMITER + this.values.get(str) + OplusKeyguardSimInputViewController.LINE_BREAKS;
        }
        return strConcat;
    }
}
