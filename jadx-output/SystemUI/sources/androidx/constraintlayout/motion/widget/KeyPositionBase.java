package androidx.constraintlayout.motion.widget;

import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyPositionBase extends Key {
    public int mCurveFit;

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void getAttributeNames(HashSet hashSet) {
    }

    public abstract float getPositionX();

    public abstract float getPositionY();
}
