package androidx.cursoradapter.widget;

import android.view.LayoutInflater;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {
    public int mDropDownLayout;
    public LayoutInflater mInflater;
    public int mLayout;

    public void setDropDownViewResource(int i) {
        this.mDropDownLayout = i;
    }

    public void setViewResource(int i) {
        this.mLayout = i;
    }
}
