package com.coui.appcompat.touchhelper;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.coui.appcompat.progressbar.COUILoadingView;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIViewExplorerByTouchHelper extends ExploreByTouchHelper {
    public COUIViewTalkBalkInteraction mCOUIViewTalkBalkInteraction;
    public COUILoadingView mHostView;
    public Rect mTempRect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface COUIViewTalkBalkInteraction {
        CharSequence getClassName();

        int getCurrentPosition();

        int getDisablePosition();

        int getItemCounts();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[RETURN] */
    @Override // androidx.customview.widget.ExploreByTouchHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getVirtualViewAt(float r3, float r4) {
        /*
            r2 = this;
            com.coui.appcompat.touchhelper.COUIViewExplorerByTouchHelper$COUIViewTalkBalkInteraction r2 = r2.mCOUIViewTalkBalkInteraction
            com.coui.appcompat.progressbar.COUILoadingView$1 r2 = (com.coui.appcompat.progressbar.COUILoadingView.AnonymousClass1) r2
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 < 0) goto L1f
            com.coui.appcompat.progressbar.COUILoadingView r2 = r2.this$0
            int r1 = r2.mWidth
            float r1 = (float) r1
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto L22
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r3 < 0) goto L22
            int r2 = r2.mHeight
            float r2 = (float) r2
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L22
            r2 = 0
            goto L23
        L1f:
            r2.getClass()
        L22:
            r2 = -1
        L23:
            if (r2 < 0) goto L26
            return r2
        L26:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.touchhelper.COUIViewExplorerByTouchHelper.getVirtualViewAt(float, float):int");
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void getVisibleVirtualViews(List list) {
        for (int i = 0; i < ((COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction).getItemCounts(); i++) {
            list.add(Integer.valueOf(i));
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
        if (i2 != 16) {
            return false;
        }
        this.mCOUIViewTalkBalkInteraction.getClass();
        return true;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
        String simpleName = ((COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction).this$0.mAccessDescription;
        if (simpleName == null) {
            simpleName = COUILoadingView.AnonymousClass1.class.getSimpleName();
        }
        accessibilityEvent.setContentDescription(simpleName);
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Rect rect = this.mTempRect;
        if (i >= 0 && i < ((COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction).getItemCounts()) {
            COUILoadingView.AnonymousClass1 anonymousClass1 = (COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction;
            if (i == 0) {
                COUILoadingView cOUILoadingView = anonymousClass1.this$0;
                rect.set(0, 0, cOUILoadingView.mWidth, cOUILoadingView.mHeight);
            } else {
                anonymousClass1.getClass();
            }
        }
        String simpleName = ((COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction).this$0.mAccessDescription;
        if (simpleName == null) {
            simpleName = COUILoadingView.AnonymousClass1.class.getSimpleName();
        }
        accessibilityNodeInfoCompat.setContentDescription(simpleName);
        accessibilityNodeInfoCompat.setBoundsInParent(this.mTempRect);
        if (((COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction).getClassName() != null) {
            accessibilityNodeInfoCompat.setClassName(((COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction).getClassName());
        }
        accessibilityNodeInfoCompat.addAction(16);
        if (i == ((COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction).getCurrentPosition()) {
            accessibilityNodeInfoCompat.setSelected(true);
        }
        if (i == ((COUILoadingView.AnonymousClass1) this.mCOUIViewTalkBalkInteraction).getDisablePosition()) {
            accessibilityNodeInfoCompat.setEnabled(false);
        }
    }

    public void setCOUIViewTalkBalkInteraction(COUIViewTalkBalkInteraction cOUIViewTalkBalkInteraction) {
        this.mCOUIViewTalkBalkInteraction = cOUIViewTalkBalkInteraction;
    }

    public void setFocusedVirtualView(int i) {
        getAccessibilityNodeProvider(this.mHostView).performAction(i, 64, null);
    }
}
