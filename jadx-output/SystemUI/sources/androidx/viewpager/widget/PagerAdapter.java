package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PagerAdapter {
    public DataSetObservable mObservable;
    public DataSetObserver mViewPagerObserver;

    public abstract void destroyItem(ViewPager viewPager, int i, Object obj);

    public abstract int getCount();

    public void setViewPagerObserver(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.mViewPagerObserver = dataSetObserver;
        }
    }
}
