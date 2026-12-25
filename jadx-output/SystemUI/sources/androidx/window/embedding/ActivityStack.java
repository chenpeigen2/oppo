package androidx.window.embedding;

import android.app.Activity;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.WindowSdkExtensions;
import androidx.window.extensions.embedding.ActivityStack;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActivityStack {
    private final List<Activity> activitiesInProcess;
    public final boolean isEmpty;
    private final ActivityStack.Token token;

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityStack(List<? extends Activity> list, boolean z, ActivityStack.Token token) {
        this.activitiesInProcess = list;
        this.isEmpty = z;
        this.token = token;
    }

    public final boolean contains(Activity activity) {
        return this.activitiesInProcess.contains(activity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityStack)) {
            return false;
        }
        ActivityStack activityStack = (ActivityStack) obj;
        return Intrinsics.areEqual(this.activitiesInProcess, activityStack.activitiesInProcess) && this.isEmpty == activityStack.isEmpty && Intrinsics.areEqual(this.token, activityStack.token);
    }

    public final List<Activity> getActivitiesInProcess$window() {
        return this.activitiesInProcess;
    }

    @RequiresWindowSdkExtension
    public final ActivityStack.Token getToken$window() {
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(5);
        ActivityStack.Token token = this.token;
        token.getClass();
        return token;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.activitiesInProcess.hashCode() * 31, 31, this.isEmpty);
        ActivityStack.Token token = this.token;
        return iM + (token != null ? token.hashCode() : 0);
    }

    public String toString() {
        return "ActivityStack{activitiesInProcess=" + this.activitiesInProcess + ", isEmpty=" + this.isEmpty + ", token=" + this.token + '}';
    }

    public ActivityStack(List<? extends Activity> list, boolean z) {
        this(list, z, null);
    }
}
