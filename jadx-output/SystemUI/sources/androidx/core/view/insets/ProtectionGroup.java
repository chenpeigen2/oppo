package androidx.core.view.insets;

import androidx.core.graphics.Insets;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ProtectionGroup {
    public int mAnimationCount;
    public boolean mDisposed;
    public Insets mInsets;
    public Insets mInsetsIgnoringVisibility;
    public SystemBarStateMonitor mMonitor;
    public ArrayList mProtections;

    public final void addProtections(List list, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Protection protection = (Protection) arrayList.get(i);
            protection.getClass();
            if ((protection instanceof ColorProtection) == z) {
                Object controller = protection.getController();
                if (controller != null) {
                    throw new IllegalStateException(protection + " (" + (i + 1) + "/" + size + ") is already controlled by " + controller + " but is still added to " + this);
                }
                protection.setController(this);
                this.mProtections.add(protection);
            }
        }
    }

    public final void updateInsets() {
        Insets insetsMax = Insets.NONE;
        for (int size = this.mProtections.size() - 1; size >= 0; size--) {
            Protection protection = (Protection) this.mProtections.get(size);
            Insets insets = this.mInsets;
            Insets insets2 = this.mInsetsIgnoringVisibility;
            protection.mInsets = insets;
            protection.mInsetsIgnoringVisibility = insets2;
            protection.mAttributes.setMargin(insetsMax);
            insetsMax = Insets.max(insetsMax, protection.updateLayout());
        }
    }
}
