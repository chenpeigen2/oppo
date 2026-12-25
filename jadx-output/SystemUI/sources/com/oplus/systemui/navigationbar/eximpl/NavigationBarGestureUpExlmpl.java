package com.oplus.systemui.navigationbar.eximpl;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.navigationbar.NavigationBarGestureUpEx;
import com.oplus.systemui.navigationbar.gesture.swipeupgesture.GestureUpGuideBarView;
import com.oplus.systemui.navigationbar.gesture.swipeupgesture.SwipeUpGestureManager;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureBarTypeObserver;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureKeysModeObserver;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplusos.systemui.navigationbar.OplusNavigationBarView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavigationBarGestureUpExlmpl extends NavigationBarGestureUpEx {
    private Context context;
    private GestureUpGuideBarView mGestureUpGuideBarView;

    public NavigationBarGestureUpExlmpl(Context context) {
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureUpEx
    public boolean getShowGuideBar() {
        return SwipeUpGestureBarTypeObserver.INSTANCE.getSwipeUpGestureBarType() == 0;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureUpEx
    public final void initGestureUpGuideBarView() throws Resources.NotFoundException {
        GestureUpGuideBarView gestureUpGuideBarView;
        Context context = this.context;
        if (!NavBarUtils.isSubDisplayId(context, context.getDisplayId()) || (gestureUpGuideBarView = this.mGestureUpGuideBarView) == null) {
            return;
        }
        gestureUpGuideBarView.init(this.context);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureUpEx
    public void onFinishInflate(OplusNavigationBarView oplusNavigationBarView) {
        if (this.mGestureUpGuideBarView == null) {
            this.mGestureUpGuideBarView = (GestureUpGuideBarView) oplusNavigationBarView.findViewById(R.id.gesture_guide_bar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d3  */
    @Override // com.android.systemui.navigationbar.NavigationBarGestureUpEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMotionEvent(android.view.MotionEvent r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.eximpl.NavigationBarGestureUpExlmpl.onMotionEvent(android.view.MotionEvent):void");
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureUpEx
    public final void setGestureKeysMode() throws Resources.NotFoundException {
        GestureUpGuideBarView gestureUpGuideBarView = this.mGestureUpGuideBarView;
        if (gestureUpGuideBarView != null) {
            boolean z = SwipeUpGestureKeysModeObserver.INSTANCE.getSwipeUpGestureKeysMode() == 1;
            if (gestureUpGuideBarView.mOnlyHomeBar != z) {
                gestureUpGuideBarView.mOnlyHomeBar = z;
                gestureUpGuideBarView.init(gestureUpGuideBarView.mContext);
                gestureUpGuideBarView.updateButtonViews();
            }
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureUpEx
    public void setVisibility(int i) {
        GestureUpGuideBarView gestureUpGuideBarView = this.mGestureUpGuideBarView;
        if (gestureUpGuideBarView != null) {
            gestureUpGuideBarView.setVisibility(i);
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureUpEx
    public final void updateSwipeUpGestureDisplaySize(int i) {
        SwipeUpGestureManager.getInstance(this.context).updateSwipeUpGestureDisplaySize(i);
    }
}
