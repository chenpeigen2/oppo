package androidx.fragment.app.strictmode;

import androidx.fragment.app.Fragment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Violation extends RuntimeException {
    private final Fragment fragment;

    public Violation(Fragment fragment, String str) {
        super(str);
        this.fragment = fragment;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }
}
