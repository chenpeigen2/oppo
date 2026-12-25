package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewRootImpl;
import android.widget.FrameLayout;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class KeyguardPresentationRoot extends FrameLayout {
    public static final Companion Companion = new Companion();
    public static final String TAG = "KeyguardPresentationRoot";
    public boolean forceDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getDEBUG() {
            Companion companion = KeyguardPresentationRoot.Companion;
            return false;
        }
    }

    public /* synthetic */ KeyguardPresentationRoot(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        ViewRootImpl viewRootImpl;
        if (this.forceDrawable && (viewRootImpl = getViewRootImpl()) != null) {
            viewRootImpl.setReportNextDraw(true, TAG);
        }
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        ViewRootImpl viewRootImpl;
        super.onDescendantInvalidated(view, view2);
        if (!this.forceDrawable || (viewRootImpl = getViewRootImpl()) == null) {
            return;
        }
        viewRootImpl.setReportNextDraw(true, TAG);
    }

    public final void setForceDrawable(Display display) {
        DisplayInfo displayInfo = new DisplayInfo();
        display.getDisplayInfo(displayInfo);
        this.forceDrawable = (displayInfo.flags & 8) == 8;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setForceDrawable: forceDrawable=", "KeyguardPresentationRoot-->", "SystemUi--Keyguard", this.forceDrawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KeyguardPresentationRoot(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public KeyguardPresentationRoot(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
