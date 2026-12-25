package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.capsule.metaball.CapsuleMetaBallController;
import com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleAnimParams;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ContainerAlgorithm {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StackScrollAlgorithm";
    private final Context context;
    private final ContainerAnimatorViewHelper hostLayoutHelper;
    private final ViewGroup hostView;
    public int itemHeight;
    public int itemWidth;
    private final CapsuleAlgorithmState tempAlgorithmState = new CapsuleAlgorithmState();
    private final CapsuleMetaBallController metaBallController = new CapsuleMetaBallController();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CapsuleAlgorithmState {
        public int scrollX;
        private final ArrayList<CapsuleItemView> visibleChildren = new ArrayList<>();
        private final ArrayList<CapsuleItemView> needIgnore = new ArrayList<>();
        public int baseIndex = -1;
        public int nextIndex = -1;

        public final int getBaseIndex() {
            return this.baseIndex;
        }

        public final ArrayList<CapsuleItemView> getNeedIgnore() {
            return this.needIgnore;
        }

        public final int getNextIndex() {
            return this.nextIndex;
        }

        public final int getScrollX() {
            return this.scrollX;
        }

        public final ArrayList<CapsuleItemView> getVisibleChildren() {
            return this.visibleChildren;
        }

        public final void setBaseIndex(int i) {
            this.baseIndex = i;
        }

        public final void setNextIndex(int i) {
            this.nextIndex = i;
        }

        public final void setScrollX(int i) {
            this.scrollX = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final void debugLog(String str) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, ContainerAlgorithm.TAG, str, null, 8);
        }

        public final void debugLogView(View view, String str) {
            String str2 = view instanceof CapsuleItemView ? CapsuleItemView.TAG : null;
            if (str2 == null) {
                String string = view != null ? view.toString() : null;
                str2 = string == null ? "View is null" : string;
            }
            debugLog(str2 + " " + str);
        }

        public final float getBLUR_H_SCROLL_MAX_RADIUS() {
            return CapsuleAnimParams.CapsuleScrollParams.INSTANCE.getBLUR_MAX().get().floatValue();
        }
    }

    public ContainerAlgorithm(Context context, ViewGroup viewGroup, ContainerAnimatorViewHelper containerAnimatorViewHelper) {
        this.context = context;
        this.hostView = viewGroup;
        this.hostLayoutHelper = containerAnimatorViewHelper;
        initView(context);
    }

    public static int getTouchFeedBackSize(float f, int i) {
        return (int) ((((1.0f - ExtStateAnimParams.CommonParams.INSTANCE.getTOUCH_SCALE().get().floatValue()) * i) * f) / 2.0f);
    }

    public final List<CapsuleItemView> getIgnoreViews() {
        return this.tempAlgorithmState.getNeedIgnore();
    }

    public final CapsuleMetaBallController getMetaBallController() {
        return this.metaBallController;
    }

    public final CapsuleAlgorithmState getTempAlgorithmState() {
        return this.tempAlgorithmState;
    }

    public final List<ExpandableView> getVisibleChildren() {
        return this.tempAlgorithmState.getVisibleChildren();
    }

    public final void initView(Context context) {
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resetViewStates(com.oplus.systemui.notification.lockscreen.capsule.animtor.LockScreenAmbientState r14) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.animtor.ContainerAlgorithm.resetViewStates(com.oplus.systemui.notification.lockscreen.capsule.animtor.LockScreenAmbientState):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateChild(int r20, com.oplus.systemui.notification.lockscreen.capsule.animtor.ContainerAlgorithm.CapsuleAlgorithmState r21, com.oplus.systemui.notification.lockscreen.capsule.animtor.LockScreenAmbientState r22) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.animtor.ContainerAlgorithm.updateChild(int, com.oplus.systemui.notification.lockscreen.capsule.animtor.ContainerAlgorithm$CapsuleAlgorithmState, com.oplus.systemui.notification.lockscreen.capsule.animtor.LockScreenAmbientState):void");
    }
}
