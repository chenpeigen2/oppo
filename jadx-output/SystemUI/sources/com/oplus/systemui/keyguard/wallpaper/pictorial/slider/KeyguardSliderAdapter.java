package com.oplus.systemui.keyguard.wallpaper.pictorial.slider;

import android.view.View;
import android.view.ViewGroup;
import com.android.internal.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardSliderAdapter extends PagerAdapter {
    public List mPagers;

    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj instanceof IKeyguardSliderPager) {
            ((IKeyguardSliderPager) obj).detached();
        }
        viewGroup.removeView((View) obj);
    }

    public int getCount() {
        return this.mPagers.size();
    }

    public final int getItemPosition(Object obj) {
        return -2;
    }

    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        IKeyguardSliderPager iKeyguardSliderPager;
        View view;
        if (this.mPagers.isEmpty() || (iKeyguardSliderPager = (IKeyguardSliderPager) ((ArrayList) this.mPagers).get(i)) == null || (view = iKeyguardSliderPager.getView()) == null) {
            return null;
        }
        iKeyguardSliderPager.attached();
        viewGroup.addView(view, viewGroup.getChildCount());
        return view;
    }

    public final boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public void setPageData(List<IKeyguardSliderPager> list) {
        if (list == null || list.isEmpty()) {
            this.mPagers.clear();
            notifyDataSetChanged();
        } else {
            this.mPagers = new ArrayList(list);
            notifyDataSetChanged();
        }
    }
}
